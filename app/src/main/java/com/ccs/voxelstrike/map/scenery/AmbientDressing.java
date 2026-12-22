package com.ccs.voxelstrike.map.scenery;

import com.ccs.voxelstrike.map.CourseLayout;
import com.ccs.voxelstrike.map.MapBuilder;
import com.ccs.voxelstrike.voxel.VoxelWorld;

import static com.ccs.voxelstrike.map.scenery.MovingProp.Motion.*;
import static com.ccs.voxelstrike.voxel.Materials.*;

/** Map-specific silhouettes, machinery and moving details. Never writes a gameplay voxel. */
public final class AmbientDressing {
    private AmbientDressing() {}

    static void build(MapBuilder b, String id) {
        MapScenery s = b.scenery();
        VoxelWorld w = b.world();
        switch (id) {
            case "dust_yard" -> {
                for (int x : new int[]{30, 97}) {
                    flags(b, x, 48, x, 80, x == 30 ? TRIM_BLUE : TRIM_RED, SUNNY);
                    fan(s, x == 30 ? 29.98f : 98.02f, 9.85f, 59.5f, 1.5f, x == 30 ? -1 : 1);
                }
                flags(b, 52, 14, 76, 14, TRIM_BLUE, CORAL);
                flock(s, 64, 23, 64, 30, CLOTH_DARK);
            }
            case "warehouse" -> {
                for (int z : new int[]{33, 62, 94}) {
                    fan(s, 5, 17, z, 3.6f, 1);
                    fan(s, 123, 17, z, 3.6f, -1);
                }
                hoist(s, 64, 26, 51, 8, HAZARD);
            }
            case "neon_arena" -> {
                carousel(s, 64.5f, 12, 64.5f, 6, NEON_CYAN, NEON_MAGENTA, .44f);
                carousel(s, 64.5f, 14, 64.5f, 8, NEON_MAGENTA, NEON_CYAN, -.31f);
            }
            case "village" -> {
                flags(b, 52, 16, 77, 16, TRIM_RED, SUNNY);
                flags(b, 43, 108, 77, 108, ROOF_TEAL, CORAL);
                flags(b, 30, 46, 77, 46, CORAL, ROOF_BLUE);
                flock(s, 63, 29, 61, 32, CLOTH_DARK);
            }
            case "facility" -> {
                for (int z : new int[]{21, 36}) {
                    fan(s, 12, 10, z, 2.35f, 1);
                    fan(s, 117, 10, 128 - z, 2.35f, -1);
                }
                carousel(s, 64.5f, 11.8f, 64.5f, 4, NEON_CYAN, LAMP, .65f);
            }
            case "pirate_cove" -> {
                flock(s, 63, 34, 63, 39, PLASTIC_WHITE);
                flags(b, 58, 52, 70, 52, CORAL, SUNNY);
                flags(b, 70, 52, 80, 52, ROOF_TEAL, SUNNY);
                floats(b, 39, 68, 4, false);
                floats(b, 88, 72, 4, false);
                floats(b, 49, 36, 4, false);
            }
            case "sky_islands" -> {
                for (int x : new int[]{37, 105}) {
                    s.box(x, 29, x, 1, 1, 3.5f, WOOD_DARK);
                    windmill(s, x + .5f, 29.5f, x + 3.5f, 4.1f);
                }
                balloon(s, 51, 31, 94, SUNNY, ROOF_TEAL);
                balloon(s, 80, 33, 36, CORAL, PLASTIC_WHITE);
            }
            case "candy_castle" -> {
                balloon(s, 26, 29, 45, CANDY_PINK, PLASTIC_WHITE);
                balloon(s, 102, 30, 83, MINT, PLASTIC_WHITE);
                balloon(s, 70, 27, 25, GRAPE, SUNNY);
                flags(b, 36, 30, 36, 98, CANDY_PINK, MINT);
                flags(b, 92, 30, 92, 98, GRAPE, SUNNY);
            }
            case "harbor_yard" -> {
                hoist(s, 72.5f, 16, 35.5f, 6, PLASTIC_ORANGE);
                floats(b, 39, 21, 3, false);
                floats(b, 89, 112, 3, false);
                flock(s, 64, 24, 64, 36, PLASTIC_WHITE);
            }
            case "arctic_station" -> {
                radar(b, 19, 17, TRIM_BLUE);
                radar(b, 108, 104, TRIM_RED);
                radar(b, 64, 64, PLASTIC_ORANGE);
            }
            case "metro_junction" -> {
                // Suspended platform clocks on both sides of the concourse.
                clock(s, 64.5f, 12, 52.5f, TRIM_BLUE);
                clock(s, 64.5f, 12, 76.5f, TRIM_RED);
            }
            case "canyon_outpost" -> {
                flags(b, 36, 36, 64, 40, CORAL, HAY);
                flags(b, 64, 40, 91, 36, HAY, TRIM_BLUE);
                flock(s, 63, 24, 66, 34, WOOD_DARK);
            }
            case "reactor_core" -> {
                carousel(s, 64.5f, 12, 64.5f, 7.4f, LAVA, HAZARD, .61f);
                carousel(s, 64.5f, 15, 64.5f, 7.4f, NEON_CYAN, SCREEN, -.46f);
            }
            case "rooftop_district" -> {
                flags(b, 43, 42, 84, 42, ROOF_TEAL, CORAL);
                flags(b, 43, 85, 84, 85, TRIM_BLUE, SUNNY);
                radar(b, 19, 19, TRIM_RED);
                drone(s, 64, 21, 66, 36);
            }
            case "bamboo_temple" -> {
                for (int x : new int[]{54, 59, 64, 69, 74}) {
                    lantern(s, x, 11, 56);
                    if (x < 74) lantern(s, x, 11, 28);
                }
                floats(b, 48, 79, 3, true);
                floats(b, 82, 83, 3, true);
            }
            case "stone_quarry" -> {
                hoist(s, 64.5f, 12, 50.5f, 3.8f, HAZARD);
                radar(b, 109, 110, HAZARD);
                flags(b, 38, 33, 86, 31, HAZARD, RUBBER);
            }
            case "orbital_dock" -> {
                radar(b, 20, 17, NEON_CYAN);
                drone(s, 64, 19, 44, 34);
                drone(s, 64, 21, 84, 33);
            }
            case "flooded_plaza" -> {
                for (int[] p : new int[][]{{43,39},{80,41},{48,87},{90,89}})
                    floats(b, p[0], p[1], 3, true);
                flags(b, 46, 58, 81, 58, ROOF_TEAL, FRAME_LIGHT);
                flock(s, 65, 28, 64, 31, PLASTIC_WHITE);
            }
            case "train_depot" -> {
                for (int x : new int[]{32, 60, 96}) {
                    clock(s, x, 8, 60, TRIM_RED);
                    clock(s, x, 8, 68, TRIM_BLUE);
                }
                radar(b, 91, 50, PLASTIC_ORANGE);
            }
            case "volcano_forge" -> {
                hoist(s, 62, 13, 54, 4, COPPER);
                hoist(s, 67, 13, 75, 4, COPPER);
                carousel(s, 64.5f, 9.7f, 64.5f, 7.35f, LAVA, COPPER, -.32f);
            }
            case "ice_citadel" -> {
                for (int z : new int[]{38, 90}) {
                    flags(b, 42, z, 86, z, TRIM_BLUE, FRAME_LIGHT);
                    for (int x : new int[]{51, 77}) {
                        float outside = z == 38 ? 36.8f : 92.2f;
                        s.box(x - .14f, 13, Math.min(z + .5f, outside) - .2f, .28f, .32f, 2.1f, WOOD_DARK);
                        lantern(s, x, 13, outside);
                    }
                }
                flock(s, 64, 32, 64, 29, CLOTH_DARK);
            }
            case "solar_farm" -> {
                radar(b, 64, 74, NEON_CYAN);
                for (int x : new int[]{16, 111}) turbine(b, x, x == 16 ? 13 : 114);
            }
            case "bunker_13" -> {
                for (int z : new int[]{37, 64, 91}) {
                    fan(s, 48, 7.15f, z, 1.6f, 1);
                    fan(s, 80, 7.15f, z, 1.6f, -1);
                }
            }
            case "battlefield_city" -> {
                flags(b, 86, 157, 125, 157, TRIM_RED, FRAME_LIGHT);
                flags(b, 216, 148, 254, 148, ROOF_TEAL, SUNNY);
                radar(b, 376, 207, TRIM_BLUE);
                radar(b, 553, 216, TRIM_RED);
                drone(s, 320, 41, 288, 64);
                drone(s, 104, 36, 400, 58);
                flock(s, 492, 34, 400, 40, PLASTIC_WHITE);
            }
            case "battlefield_farmland" -> {
                // The mill's rotating sails are attached by FarmlandBattlefield.
                flags(b, 214, 144, 248, 144, TRIM_RED, HAY);
                flags(b, 215, 258, 250, 258, TRIM_BLUE, FRAME_LIGHT);
                flock(s, 182, 36, 163, 47, WOOD_DARK);
                flock(s, 372, 24, 262, 54, PLASTIC_WHITE);
                flock(s, 518, 28, 147, 50, CLOTH_DARK);
                balloon(s, 186, 43, 418, TRIM_RED, CANVAS);
            }
            case "battlefield_alps" -> {
                // Moving gondolas follow the two sagging cables authored by AlpineDressing.
                flags(b, 225, 177, 278, 177, TRIM_RED, FRAME_LIGHT);
                flags(b, 226, 225, 277, 225, TRIM_BLUE, FRAME_LIGHT);
                radar(b, 380, 344, TRIM_RED);
                flock(s, 444, 47, 409, 44, CLOTH_DARK);
            }
            case "movement_course_v1" -> {
                for (int i = 0; i < CourseLayout.count(); i++) {
                    int x = CourseLayout.x(i), z = CourseLayout.z(i);
                    boolean finish = i == CourseLayout.count() - 1;
                    flags(b, x, z - 7, x, z + 7, finish ? RUBBER : SKY_BLUE, FRAME_LIGHT);
                }
                balloon(s, 44, 17, 68, SKY_BLUE, SUNNY);
                balloon(s, 108, 16, 49, CORAL, PLASTIC_WHITE);
            }
            default -> { return; }
        }
        EdgeDetails.build(w, s, id);
    }

    private static int top(VoxelWorld w, int x, int z) {
        int y = w.sizeY();
        while (y > 0 && !w.solid(x, y - 1, z)) y--;
        return y;
    }

    /** A shallow catenary of cloth pennants. Masts attach to existing walls or roofs. */
    private static void flags(MapBuilder b, int x0, int z0, int x1, int z1, int a, int c) {
        MapScenery s = b.scenery();
        VoxelWorld w = b.world();
        int floor0 = top(w, x0, z0), floor1 = top(w, x1, z1);
        if (floor0 < 5 || floor1 < 5) return;
        float y = Math.max(floor0, floor1) + 2.3f;
        if (y >= w.sizeY() - 1) return;
        int n = (int) Math.ceil(Math.hypot(x1 - x0, z1 - z0));
        float dx = (x1 - x0) / (float) n, dz = (z1 - z0) / (float) n;
        for (int i = 1; i < n; i++) {
            if (top(w, Math.round(x0 + i * dx), Math.round(z0 + i * dz)) > y - 2) return;
        }
        s.box(x0 + .4f, floor0, z0 + .4f, .2f, y - floor0 + .25f, .2f, WOOD_DARK);
        s.box(x1 + .4f, floor1, z1 + .4f, .2f, y - floor1 + .25f, .2f, WOOD_DARK);
        for (int i = 0; i < n; i++) {
            float t = (i + .5f) / n;
            float x = x0 + .5f + dx * (i + .5f), z = z0 + .5f + dz * (i + .5f);
            float h = y - 4 * t * (1 - t) * Math.min(1.2f, n * .04f);
            float width = Math.abs(dx), depth = Math.abs(dz);
            s.box(x - width * .5f - .04f, h, z - depth * .5f - .04f, width + .08f, .16f, depth + .08f, WOOD_DARK);
            if (i % 2 == 0) continue;
            int paint = (i % 4 == 1) ? a : c;
            for (int j = 0; j < 3; j++) {
                float span = .55f - j * .15f;
                s.windBox(x - width * span - .04f, h - (j + 1) * .34f, z - depth * span - .04f,
                        width * span * 2 + .08f, .34f, depth * span * 2 + .08f, paint,
                        (j + 1) * .13f, j * .13f);
            }
        }
    }

    /** Four cloth sails with contrasting tips. The axle is fixed to the tower. */
    public static void windmill(MapScenery s, float x, float y, float z, float r) {
        MovingProp p = s.prop(ROTATE_Z, x, y, z, 2.6f / r, 0);
        p.box(-r, -.045f*r, -.04f*r, 2*r, .09f*r, .08f*r, WOOD_DARK);
        p.box(-.045f*r, -r, -.04f*r, .09f*r, 2*r, .08f*r, WOOD_DARK);
        for (int dir : new int[]{-1, 1}) {
            float along = dir > 0 ? .26f*r : -.97f*r;
            float edge = dir > 0 ? 0 : -.23f*r;
            float tip = dir > 0 ? .89f*r : -.97f*r;
            p.box(along, edge, -.018f*r, .71f*r, .23f*r, .036f*r, CANVAS);
            p.box(-edge - .23f*r, along, -.018f*r, .23f*r, .71f*r, .036f*r, CANVAS);
            p.box(tip, edge, -.026f*r, .08f*r, .23f*r, .052f*r, TRIM_RED);
            p.box(-edge - .23f*r, tip, -.026f*r, .23f*r, .08f*r, .052f*r, TRIM_RED);
        }
        p.box(-.09f*r, -.09f*r, -.11f*r, .18f*r, .18f*r, .22f*r, COPPER);
    }

    private static void fan(MapScenery s, float x, float y, float z, float r, int dir) {
        // Vertical ventilation panels on walls facing along X.
        s.box(x + (dir < 0 ? -.22f : 0), y - r, z - r, .22f, 2*r, 2*r, STEEL);
        float h = r * .91f;
        s.box(x + (dir < 0 ? -.26f : .2f), y - h, z - h, .06f, 2*h, 2*h, RUBBER);
        MovingProp p = s.prop(ROTATE_X, x + dir * .37f, y, z, dir * 2.3f, 0);
        for (int sign : new int[]{-1, 1}) {
            float arm = (sign > 0 ? .12f : -.86f) * r;
            float offset = (sign > 0 ? -.05f : -.23f) * r;
            p.box(-.065f, arm, offset, .13f, .74f*r, .28f*r, PANEL_GREY);
            p.box(-.065f, -.28f*r - offset, arm, .13f, .28f*r, .74f*r, PANEL_GREY);
        }
        p.box(-.13f, -.15f*r, -.15f*r, .26f, .3f*r, .3f*r, PLASTIC_ORANGE);
    }

    private static void turbine(MapBuilder b, int x, int z) {
        int y = top(b.world(), x, z);
        MapScenery s = b.scenery();
        s.box(x, y, z, 1, 13, 1, PLASTIC_WHITE);
        s.box(x - .5f, y + 12, z - 1, 2, 1.8f, 3, TRIM_BLUE);
        windmill(s, x + .5f, y + 13, z - 1.2f, 8);
    }

    private static void radar(MapBuilder b, int x, int z, int color) {
        float y = top(b.world(), x, z);
        MapScenery s = b.scenery();
        s.box(x, y, z, 1, 3.2f, 1, STEEL);
        s.box(x - .5f, y + 2.7f, z - .5f, 2, .6f, 2, color);
        MovingProp p = s.prop(ROTATE_Y, x + .5f, y + 3.3f, z + .5f, .79f, 0);
        p.box(-.3f, 0, -.3f, .6f, 2.9f, .6f, STEEL);
        p.box(-3.1f, .53f, -.3f, 6.2f, 1.85f, .56f, PLASTIC_WHITE);
        for (int sign : new int[]{-1, 1}) {
            p.box(sign * 3.2f - .34f, .54f, -.27f, .68f, 1.84f, 1.1f, color);
            p.box(sign * 2 - .1f, .5f, -.39f, .2f, 1.9f, .75f, PANEL_GREY);
        }
        p.box(-.23f, 2.9f, -.23f, .46f, .42f, .46f, EMERGENCY);
    }

    private static void carousel(MapScenery s, float x, float y, float z, float r, int a, int b, float speed) {
        MovingProp p = s.prop(ROTATE_Y, x, y, z, speed, 0);
        for (int i = 0; i < 24; i++) {
            double angle = i * Math.PI / 12;
            float dx = r * (float) Math.cos(angle), dz = r * (float) Math.sin(angle);
            float side = r * .15f;
            p.box(dx - side/2, -.25f, dz - side/2, side, .5f, side, i % 4 == 0 ? a : b);
            if (i % 4 == 0) p.box(dx - .16f, -.8f, dz - .16f, .32f, 1.6f, .32f, a);
        }
    }

    private static void hoist(MapScenery s, float x, float y, float z, float drop, int paint) {
        MovingProp p = s.prop(SWING, x, y, z, 1.1f, .09f);
        for (float dx : new float[]{-.66f, .56f}) p.box(dx, -drop, -.05f, .1f, drop, .1f, STEEL);
        p.box(-1, -drop - .88f, -.55f, 2, .9f, 1.1f, paint);
        for (float dx : new float[]{-.8f, -.12f, .56f}) p.box(dx, -drop - .87f, -.57f, .24f, .88f, 1.14f, RUBBER);
        p.box(-.16f, -drop - 1.76f, -.14f, .32f, .9f, .28f, STEEL);
        p.box(-.16f, -drop - 1.96f, -.16f, .88f, .24f, .32f, STEEL);
        p.box(.49f, -drop - 1.72f, -.14f, .23f, .4f, .28f, STEEL);
    }

    private static void clock(MapScenery s, float x, float y, float z, int paint) {
        float r = y < 10 ? .82f : 1.36f;
        float h = y - r - .49f;
        s.box(x - .1f, h + r, z - .1f, .2f, .5f, .2f, STEEL);
        s.box(x - r, h - r, z - .22f, 2*r, 2*r, .44f, paint);
        s.box(x - .88f*r, h - .88f*r, z - .24f, 1.76f*r, 1.76f*r, .48f, FRAME_LIGHT);
        for (int side : new int[]{-1, 1}) {
            s.box(x - .062f, h + side * .75f*r - .1f, z - .26f, .124f, .2f, .52f, RUBBER);
            s.box(x + side * .75f*r - .1f, h - .062f, z - .26f, .2f, .124f, .52f, RUBBER);
        }
        s.box(x - .48f*r, h - .08f, z - .29f, .54f*r, .16f, .58f, RUBBER);
        MovingProp p = s.prop(ROTATE_Z, x, h, z, -.10472f, 0);
        for (float face : new float[]{-.36f, .31f})
            p.box(-.055f, -.12f*r, face, .11f, .84f*r, .05f, TRIM_RED);
    }

    private static void lantern(MapScenery s, float x, float y, float z) {
        MovingProp p = s.prop(SWING, x, y, z, 1.7f, .16f);
        p.box(-.045f, -.86f, -.045f, .09f, .9f, .09f, WOOD_DARK);
        p.box(-.48f, -2.12f, -.48f, .96f, 1.25f, .96f, CORAL);
        p.box(-.49f, -1.87f, -.49f, .98f, .74f, .98f, LANTERN);
        for (float h : new float[]{-.97f, -2.22f}) p.box(-.4f, h, -.4f, .8f, .18f, .8f, WOOD_DARK);
        p.box(-.08f, -2.67f, -.08f, .16f, .45f, .16f, SUNNY);
    }

    private static void floats(MapBuilder b, int cx, int cz, int y, boolean lily) {
        VoxelWorld w = b.world();
        for (int radius = 0; radius <= 10; radius++) {
            for (int z = cz - radius; z <= cz + radius; z++) {
                for (int x = cx - radius; x <= cx + radius; x++) {
                    if (Math.max(Math.abs(x - cx), Math.abs(z - cz)) != radius) continue;
                    if (w.get(x, y - 1, z) != WATER || w.get(x, y, z) != AIR || w.get(x, y + 1, z) != AIR) continue;
                    MovingProp p = b.scenery().prop(FLOAT, x + .5f, y, z + .5f, 1.6f, lily ? .04f : .12f);
                    if (lily) {
                        p.box(-.49f, -.05f, -.42f, .98f, .12f, .84f, LEAVES);
                        p.box(-.28f, .06f, -.16f, .56f, .16f, .32f, CANDY_PINK);
                        p.box(-.16f, .06f, -.28f, .32f, .16f, .56f, CORAL);
                        p.box(-.12f, .22f, -.12f, .24f, .09f, .24f, SUNNY);
                    } else {
                        p.box(-.46f, -.25f, -.46f, .92f, .52f, .92f, PLASTIC_ORANGE);
                        p.box(-.31f, .27f, -.31f, .62f, .34f, .62f, FRAME_LIGHT);
                        p.box(-.19f, .61f, -.19f, .38f, .48f, .38f, PLASTIC_ORANGE);
                        p.box(-.12f, 1.09f, -.12f, .24f, .18f, .24f, LAMP);
                    }
                    return;
                }
            }
        }
    }

    private static void balloon(MapScenery s, float x, float y, float z, int a, int c) {
        MovingProp p = s.prop(GLIDE, x, y, z, .18f, 5.5f);
        p.box(-1.05f, -4.9f, -1.05f, 2.1f, 1.35f, 2.1f, WOOD);
        for (float dx : new float[]{-.94f, .84f})
            for (float dz : new float[]{-.94f, .84f})
                p.box(dx, -3.6f, dz, .1f, 2.4f, .1f, WOOD_DARK);
        p.box(-.34f, -2.15f, -.34f, .68f, 1, .68f, LANTERN);
        p.box(-1.5f, -1.5f, -1.5f, 3, 1, 3, a);
        p.box(-2.5f, -.5f, -2.5f, 5, 5, 5, c);
        for (int i = -2; i <= 2; i++) {
            float span = i == 0 ? 3.6f : 3.25f;
            p.box(i - .5f, 0, -span, 1, 4, span * 2, i % 2 == 0 ? a : c);
            p.box(-span, .01f, i - .5f, span * 2, 3.98f, 1, i % 2 == 0 ? a : c);
        }
        p.box(-1.8f, 4.5f, -1.8f, 3.6f, .75f, 3.6f, a);
    }

    private static void drone(MapScenery s, float x, float y, float z, float range) {
        MovingProp p = s.prop(GLIDE, x, y, z, .21f, range);
        p.box(-1.35f, -.5f, -.93f, 2.7f, 1, 1.86f, PLASTIC_WHITE);
        p.box(-.84f, -1.4f, -.76f, 1.68f, .9f, 1.52f, PLASTIC_ORANGE);
        p.box(-.19f, -1.41f, -.79f, .38f, .91f, 1.58f, STEEL);
        for (float dx : new float[]{-2.35f, 2.35f}) {
            p.box(dx - 1, -.2f, -1.3f, 2, .44f, 2.6f, STEEL);
            p.box(dx - .8f, -.3f, -1.01f, 1.6f, .13f, 2.02f, NEON_CYAN);
        }
    }

    /** Three gliding birds in a loose formation about a common thermal. */
    private static void flock(MapScenery s, float x, float y, float z, float radius, int plumage) {
        MovingProp p = s.prop(ROTATE_Y, x, y, z, 5.3f / radius, 0);
        for (int i = 0; i < 3; i++) {
            float dx = radius + (i == 0 ? 0 : i == 1 ? -4 : 3);
            float dy = i * .71f, dz = i * 3.4f;
            p.box(dx - .19f, dy, dz - .62f, .38f, .3f, 1.24f, plumage);
            p.box(dx - 1.08f, dy + .16f, dz - .29f, 2.16f, .16f, .54f, plumage);
            for (float side : new float[]{-1.59f, 1.02f})
                p.box(dx + side, dy + .30f, dz - .15f, .57f, .14f, .44f, CLOTH_DARK);
        }
    }
}
