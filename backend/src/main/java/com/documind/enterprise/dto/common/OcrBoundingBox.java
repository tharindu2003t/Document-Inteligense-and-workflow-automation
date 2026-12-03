package com.documind.enterprise.dto.common;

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
}
