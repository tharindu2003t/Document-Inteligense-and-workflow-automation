param([string]$Label, [int]$Port)
# Starts the built jar (task-owned process), probes endpoints, stops only that process.
$ev = "C:\Projects\DocuMind\docs\ps-2022-152\03_database\T-003B\evidence"
$jar = "C:\Projects\DocuMind\backend\target\documind-enterprise-0.1.0-SNAPSHOT.jar"
$out = "$ev\${Label}_runtime_app.log"; $err = "$ev\${Label}_runtime_app.err.log"
$p = Start-Process -FilePath "java" -ArgumentList "-jar", $jar, "--server.port=$Port" -PassThru -WindowStyle Hidden -RedirectStandardOutput $out -RedirectStandardError $err
$res = @("label=$Label port=$Port pid=$($p.Id) jar_lastwrite=$((Get-Item $jar).LastWriteTime.ToString('o')) started=$(Get-Date -Format o)")
$ok = $false
for ($i = 0; $i -lt 40; $i++) { Start-Sleep -Milliseconds 750; try { $r = Invoke-WebRequest "http://localhost:$Port/api/v1/health" -UseBasicParsing; $ok = $true; break } catch { if ($_.Exception.Response) { $ok = $true; break } } }
foreach ($path in "/api/v1/health", "/actuator/health", "/actuator/env", "/api/v1/documents") {
  try { $r = Invoke-WebRequest "http://localhost:$Port$path" -UseBasicParsing; $res += "GET $path -> $($r.StatusCode) body=$($r.Content)" }
  catch { $code = if ($_.Exception.Response) { [int]$_.Exception.Response.StatusCode } else { "NO_RESPONSE" }; $res += "GET $path -> $code" }
}
Stop-Process -Id $p.Id -Force
Start-Sleep -Seconds 2
$res += "process_alive_after_stop=$([bool](Get-Process -Id $p.Id -ErrorAction SilentlyContinue)) stopped=$(Get-Date -Format o)"
$log = (Get-Content $out, $err -ErrorAction SilentlyContinue) -join "`n"
$res += "log_mentions_27017=$($log -match '27017') log_mentions_MongoClient=$($log -match 'MongoClient|mongodb\.driver|Cluster created|connection to') log_exception_lines=$((($log -split "`n") | Where-Object { $_ -match 'Exception|APPLICATION FAILED' }).Count)"
$res | Set-Content "$ev\${Label}_runtime_http_evidence.txt"
$res
