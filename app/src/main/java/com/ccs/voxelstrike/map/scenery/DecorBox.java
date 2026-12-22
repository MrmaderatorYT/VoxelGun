package com.ccs.voxelstrike.map.scenery;

/** Render-only cuboid in world metres. It is never inserted into the collision/LOS volume. */
public final class DecorBox {
    public final float x, y, z, width, height, depth;
    public final int material;
    // Horizontal wind displacement at the two ends, in metres. Zero pins a corner.
    public final float bottomWind, topWind;
    public DecorBox(float x, float y, float z, float width, float height, float depth, int material) {
        this(x, y, z, width, height, depth, material, 0, 0);
    }
    DecorBox(float x, float y, float z, float width, float height, float depth, int material,
             float bottomWind, float topWind) {
        if (!(width > 0 && height > 0 && depth > 0)) throw new IllegalArgumentException("Empty decor");
        this.x = x; this.y = y; this.z = z; this.width = width; this.height = height; this.depth = depth;
        this.material = material & 255;
        this.bottomWind = bottomWind;
        this.topWind = topWind;
    }
}
