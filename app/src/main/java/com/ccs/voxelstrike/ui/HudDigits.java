package com.ccs.voxelstrike.ui;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/** Square-cut HUD numerals on a four-by-seven grid. Paths are built once per view. */
final class HudDigits {
    private static final int[][] ROWS = {
            {15, 13, 13, 13, 13, 13, 15}, {6, 14, 6, 6, 6, 6, 15},
            {15, 3, 3, 15, 12, 12, 15}, {15, 3, 3, 7, 3, 3, 15},
            {13, 13, 13, 15, 3, 3, 3}, {15, 12, 12, 15, 3, 3, 15},
            {15, 12, 12, 15, 13, 13, 15}, {15, 3, 3, 6, 6, 6, 6},
            {15, 13, 13, 15, 13, 13, 15}, {15, 13, 13, 15, 3, 3, 15}
    };
    private final Path[] glyphs = new Path[10];

    HudDigits() {
        for (int digit = 0; digit < ROWS.length; digit++) {
            Path path = new Path();
            for (int row = 0; row < 7; row++) {
                int column = 0;
                while (column < 4) {
                    int start = column;
                    while (column < 4 && (ROWS[digit][row] & (8 >> column)) != 0) column++;
                    if (column > start) path.addRect(start, row, column, row + 1, Path.Direction.CW);
                    column++;
                }
            }
            glyphs[digit] = path;
        }
    }

    /** Draws a decimal number or mm:ss string from its top-left corner. */
    void draw(Canvas canvas, String number, float x, float y, float height, Paint paint) {
        canvas.save();
        canvas.translate(x, y);
        canvas.scale(height / 7f, height / 7f);
        for (int i = 0; i < number.length(); i++) {
            char c = number.charAt(i);
            if (c == ':') {
                canvas.drawRect(0, 1, 1, 3, paint);
                canvas.drawRect(0, 4, 1, 6, paint);
                canvas.translate(2, 0);
            } else {
                canvas.drawPath(glyphs[c - '0'], paint);
                canvas.translate(5, 0);
            }
        }
        canvas.restore();
    }
}
