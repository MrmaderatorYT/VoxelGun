package com.ccs.voxelstrike.render;

import com.ccs.voxelstrike.math.Frustum;
import com.ccs.voxelstrike.voxel.Materials;
import com.ccs.voxelstrike.voxel.VoxelWorld;
import java.util.Random;

/** A tiled, world-anchored field. Reuses spare slots in the existing particle passes. */
final class AmbientParticles {
    private enum Kind { SNOW, PETALS, EMBERS, POLLEN, NONE }
    private static final float WIDTH = 38f;
    private final Kind kind;
    private final float[] x, y, z, speed;

    AmbientParticles(String map) {
        kind = switch (map) {
            case "arctic_station", "ice_citadel", "battlefield_alps" -> Kind.SNOW;
            case "bamboo_temple" -> Kind.PETALS;
            case "volcano_forge" -> Kind.EMBERS;
            case "village", "battlefield_farmland", "sky_islands" -> Kind.POLLEN;
            default -> Kind.NONE;
        };
        int n = switch (kind) {
            case SNOW -> 360;
            case PETALS -> 165;
            case EMBERS -> 310;
            case POLLEN -> 83;
            default -> 0;
        };
        x = new float[n]; y = new float[n]; z = new float[n]; speed = new float[n];
        Random random = new Random(map.hashCode());
        for (int i = 0; i < n; i++) {
            x[i] = random.nextFloat() * WIDTH;
            y[i] = random.nextFloat();
            z[i] = random.nextFloat() * WIDTH;
            speed[i] = .75f + random.nextFloat() * .5f;
        }
    }

    private static float nearest(float p, float camera) {
        return p + WIDTH * Math.round((camera - p) / WIDTH);
    }

    int append(float[] data, int count, int budget, boolean additive, float fraction,
               VoxelWorld world, Frustum frustum, float cx, float cy, float cz, float time) {
        boolean sparks = kind == Kind.EMBERS;
        if (kind == Kind.NONE || additive != (sparks || kind == Kind.POLLEN) || count >= budget) return count;
        boolean snow = kind == Kind.SNOW;
        boolean pollen = kind == Kind.POLLEN;
        float height = sparks ? 5 : pollen ? 3.6f : 14;
        float rate = sparks ? .31f : pollen ? .09f : snow ? .12f : .076f;
        int limit = Math.min(x.length, Math.round(x.length * fraction));
        for (int i = 0; i < limit && count < budget; i++) {
            float t = time * speed[i];
            float phase = y[i] + rate * t;
            phase -= (float) Math.floor(phase);
            float px = nearest(x[i] + (sparks ? 0 : t * .47f), cx);
            float pz = nearest(z[i] + .48f * (float) Math.sin(t + x[i]), cz);
            int ground = world.height((int) px, (int) pz);
            if (ground <= 0 || (sparks && world.get((int) px, ground - 1, (int) pz) != Materials.LAVA)) continue;
            float py = ground + (sparks || pollen ? phase : 1 - phase) * height;
            if (py < ground || !frustum.containsBox(px-.1f, py-.1f, pz-.1f, px+.1f, py+.1f, pz+.1f)) continue;
            float dx = px - cx, dy = py - cy, dz = pz - cz;
            float d2 = dx * dx + dy * dy + dz * dz;
            if (d2 < 1.2f || d2 > 324) continue;
            float fade = Math.min(1, Math.min(phase, 1 - phase) * 8) * Math.min(1, (324 - d2) / 130);
            int base = count++ * InstancedQuads.FLOATS_PER_INSTANCE;
            data[base] = px;
            data[base + 1] = py;
            data[base + 2] = pz;
            data[base + 3] = (snow ? .079f : pollen ? .055f : .115f) * speed[i];
            data[base + 4] = sparks ? 3.6f : 1.2f;
            data[base + 5] = snow ? 1.35f : pollen ? .89f : sparks ? .64f : .33f;
            data[base + 6] = snow ? 1.6f : pollen ? .25f : sparks ? .07f : .58f;
            data[base + 7] = fade * (pollen ? .46f : .83f);
        }
        return count;
    }
}
