package com.ccs.voxelstrike.map.scenery;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** One rigid assembly, modelled around a local pivot. All angles are in radians. */
public final class MovingProp {
    public enum Motion { ROTATE_X, ROTATE_Z, ROTATE_Y, SWING, FLOAT, GLIDE, CABLE }
    /** The line runs between the two stations, with a parabolic approximation to cable sag. */
    public static final class Cable {
        final float x0, y0, z0, x1, y1, z1, sag;
        Cable(float x0, float y0, float z0, float x1, float y1, float z1, float sag) {
            this.x0 = x0; this.y0 = y0; this.z0 = z0;
            this.x1 = x1; this.y1 = y1; this.z1 = z1;
            this.sag = sag;
        }
        float x(float t) { return x0 + (x1 - x0) * t; }
        float y(float t) { return y0 + (y1 - y0) * t - 4 * sag * t * (1 - t); }
        float z(float t) { return z0 + (z1 - z0) * t; }
    }
    private final Cable line;
    public final Motion motion;
    public final float x, y, z, speed, amplitude, phase;
    private final List<DecorBox> parts = new ArrayList<>();
    private final List<DecorBox> view = Collections.unmodifiableList(parts);
    private float extentX, extentY, extentZ;

    MovingProp(Motion motion, float x, float y, float z, float speed, float amplitude) {
        this(motion, x, y, z, speed, amplitude, null);
    }

    MovingProp(Cable line, float phase) {
        this(Motion.CABLE, line.x(.5f), (line.y0 + line.y1) * .5f, line.z(.5f), .065f, phase, line);
    }

    private MovingProp(Motion motion, float x, float y, float z, float speed, float amplitude, Cable line) {
        if (motion == Motion.CABLE && line == null) throw new IllegalArgumentException("Missing cable");
        this.line = line;
        this.motion = motion;
        this.x = x;
        this.y = y;
        this.z = z;
        this.speed = speed;
        this.amplitude = amplitude;
        phase = line != null ? amplitude : (x * .61f + z * .31f + y * .17f) % 6.283185f;
    }

    public List<DecorBox> parts() { return view; }
    public float extentX() { return extentX; }
    public float extentY() { return extentY; }
    public float extentZ() { return extentZ; }

    public void box(float px, float py, float pz, float w, float h, float d, int material) {
        parts.add(new DecorBox(px, py, pz, w, h, d, material));
        float dx = Math.max(Math.abs(px), Math.abs(px + w));
        float dy = Math.max(Math.abs(py), Math.abs(py + h));
        float dz = Math.max(Math.abs(pz), Math.abs(pz + d));
        // Culling must enclose the complete sweep, including poses between frames.
        switch (motion) {
            case ROTATE_Z, SWING -> dx = dy = (float) Math.hypot(dx, dy);
            case ROTATE_X -> dy = dz = (float) Math.hypot(dy, dz);
            case ROTATE_Y -> dx = dz = (float) Math.hypot(dx, dz);
            case FLOAT -> dy += amplitude;
            case GLIDE -> { dx += amplitude; dy += .45f; }
            case CABLE -> {
                dx += Math.abs(x - line.x0);
                dy += Math.abs(y - line.y0) + line.sag;
                dz += Math.abs(z - line.z0);
            }
        }
        extentX = Math.max(extentX, dx);
        extentY = Math.max(extentY, dy);
        extentZ = Math.max(extentZ, dz);
    }

    /** Column-major rigid transform, also used for the previous frame's velocity buffer. */
    public void pose(float[] out, float seconds) {
        float angle = seconds * speed + phase;
        Arrays.fill(out, 0f);
        out[0] = out[5] = out[10] = out[15] = 1f;
        out[12] = x;
        out[13] = y;
        out[14] = z;
        switch (motion) {
            case FLOAT -> out[13] += amplitude * (float) Math.sin(angle);
            case CABLE -> {
                float t = .5f + .47f * (float) Math.sin(angle);
                out[12] = line.x(t);
                out[13] = line.y(t);
                out[14] = line.z(t);
            }
            case GLIDE -> {
                out[12] += amplitude * (float) Math.sin(angle);
                out[13] += .45f * (float) Math.sin(angle * 3f);
            }
            case ROTATE_Z, SWING -> {
                if (motion == Motion.SWING) angle = amplitude * (float) Math.sin(angle);
                out[0] = out[5] = (float) Math.cos(angle);
                out[1] = (float) Math.sin(angle);
                out[4] = -out[1];
            }
            case ROTATE_Y -> {
                out[0] = out[10] = (float) Math.cos(angle);
                out[8] = (float) Math.sin(angle);
                out[2] = -out[8];
            }
            case ROTATE_X -> {
                out[5] = out[10] = (float) Math.cos(angle);
                out[6] = (float) Math.sin(angle);
                out[9] = -out[6];
            }
        }
    }
}
