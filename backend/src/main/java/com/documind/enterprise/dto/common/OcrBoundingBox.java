package com.documind.enterprise.dto.common;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;

/**
 * Normalized OCR bounding box for multi-page Dual-Pane Verification Studio highlighting.
 * Coordinate system: 1-based page number, top-left origin (0,0), normalized [0.0, 1.0].
 */
public record OcrBoundingBox(
        @Min(1) int page,
        @DecimalMin("0.0") @DecimalMax("1.0") double x,
        @DecimalMin("0.0") @DecimalMax("1.0") double y,
        @DecimalMin("0.0") @DecimalMax("1.0") double width,
        @DecimalMin("0.0") @DecimalMax("1.0") double height
) {

    @AssertTrue(message = "Bounding box coordinates must be finite and fit within normalized [0.0, 1.0] page boundaries")
    public boolean isWithinNormalizedPageBounds() {
        if (!Double.isFinite(x) || !Double.isFinite(y)
                || !Double.isFinite(width) || !Double.isFinite(height)) {
            return false;
        }
        return (x + width) <= 1.0 + 1e-9 && (y + height) <= 1.0 + 1e-9;
    }
}
