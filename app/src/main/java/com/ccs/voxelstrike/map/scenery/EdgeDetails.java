package com.ccs.voxelstrike.map.scenery;

import com.ccs.voxelstrike.voxel.VoxelWorld;
import java.util.Random;

import static com.ccs.voxelstrike.voxel.Materials.*;

/** Small, repeatable details at the foot of real walls. Keep open sightlines clear. */
final class EdgeDetails {
    private EdgeDetails() {}

    static void build(VoxelWorld w, MapScenery s, String id) {
        boolean industrial = switch (id) {
            case "warehouse", "facility", "reactor_core", "bunker_13", "metro_junction",
                 "train_depot", "orbital_dock", "neon_arena", "volcano_forge" -> true;
            default -> false;
        };
        boolean frozen = id.equals("ice_citadel") || id.equals("arctic_station") || id.equals("battlefield_alps");
        boolean dry = id.equals("canyon_outpost") || id.equals("solar_farm") || id.equals("stone_quarry");
        int accent = switch (id) {
            case "neon_arena", "orbital_dock", "reactor_core" -> NEON_CYAN;
            case "volcano_forge" -> LAVA;
            case "bamboo_temple", "candy_castle", "village" -> CANDY_PINK;
            case "sky_islands", "pirate_cove", "flooded_plaza" -> CORAL;
            default -> SUNNY;
        };
        // A dedicated stream keeps geometry, spawn and game RNG sequences unchanged.
        Random random = new Random(id.hashCode());
        int step = w.sizeX() > 128 ? 5 : 2;
        for (int z = 4; z < w.sizeZ() - 4; z += step) {
            for (int x = 4; x < w.sizeX() - 4; x += step) {
                int px = x + random.nextInt(step), pz = z + random.nextInt(step);
                int y = id.equals("sky_islands") ? 19 : 3;
                if (!w.opaqueAt(px, y - 1, pz) || w.get(px, y, pz) != AIR || w.get(px, y + 1, pz) != AIR)
                    continue;
                int dx = 0, dz = 0;
                if (w.opaqueAt(px + 1, y, pz)) dx = 1;
                else if (w.opaqueAt(px - 1, y, pz)) dx = -1;
                else if (w.opaqueAt(px, y, pz + 1)) dz = 1;
                else if (w.opaqueAt(px, y, pz - 1)) dz = -1;
                else continue;
                float cx = px + .5f + dx * .17f, cz = pz + .5f + dz * .17f;
                if (industrial) {
                    if (random.nextInt(3) == 0) grate(s, cx, y, cz, dx != 0, accent);
                } else if (frozen) {
                    s.box(cx - .32f, y, cz - .32f, .64f, .11f, .64f, SNOW);
                    s.box(cx - .23f, y + .11f, cz - .23f, .46f, .08f + random.nextFloat() * .17f, .46f, SNOW);
                    if (random.nextBoolean()) {
                        int rim = y + 4;
                        while (rim < y + 12 && w.opaqueAt(px + dx, rim, pz + dz)) rim++;
                        if (rim > y + 4 && w.get(px, rim - 1, pz) == AIR) {
                            for (int i = -1; i <= 1; i++) {
                                float length = .46f + random.nextFloat() * .83f;
                                float ix = cx + .23f*dx + i*.21f*dz, iz = cz + .23f*dz + i*.21f*dx;
                                s.box(ix - .11f, rim - length, iz - .11f, .22f, length, .22f, ICE);
                                s.box(ix - .05f, rim - length - .3f, iz - .05f, .1f, .3f, .1f, ICE);
                            }
                        }
                    }
                } else {
                    if (random.nextInt(4) == 0) {
                        int rock = dry ? SANDSTONE : STONE_LIGHT;
                        s.box(cx - .28f, y, cz - .1f, .26f, .16f, .23f, rock);
                        s.box(cx + .1f, y, cz + .1f, .19f, .09f, .14f, rock);
                        continue;
                    }
                    boolean bloom = !dry && random.nextInt(4) == 0;
                    for (int i = -1; i <= 1; i++) {
                        float h = .17f + random.nextFloat() * .29f + (i == 0 ? .17f : 0);
                        float bx = cx - .06f + dz * i * .19f, bz = cz - .06f + dx * i * .19f;
                        int blade = dry ? (i == 0 ? HAY : CANVAS) : (i == 0 ? GRASS_BRIGHT : LEAVES);
                        s.windBox(bx, y, bz, .12f, h, .12f, blade, 0, h * .19f);
                        if (bloom && i == 0) s.windBox(bx - .06f, y + h, bz - .06f,
                                .24f, .14f, .24f, accent, h * .19f, h * .22f);
                    }
                }
            }
        }
    }

    private static void grate(MapScenery s, float x, float y, float z, boolean alongZ, int accent) {
        float w = alongZ ? .44f : .91f, d = alongZ ? .91f : .44f;
        s.box(x - w/2, y, z - d/2, w, .02f, d, RUBBER);
        for (int i = -2; i <= 2; i++) {
            float dx = alongZ ? .42f : .09f, dz = alongZ ? .09f : .42f;
            s.box(x - dx/2 + (alongZ ? 0 : i*.17f), y + .02f,
                    z - dz/2 + (alongZ ? i*.17f : 0), dx, .02f, dz, i == 2 ? accent : STEEL);
        }
    }
}
