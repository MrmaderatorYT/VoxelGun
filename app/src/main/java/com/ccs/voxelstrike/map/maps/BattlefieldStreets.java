package com.ccs.voxelstrike.map.maps;

import com.ccs.voxelstrike.map.MapBuilder;
import com.ccs.voxelstrike.map.maps.BattlefieldDistricts.Region;
import com.ccs.voxelstrike.voxel.VoxelWorld;
import java.util.Random;

import static com.ccs.voxelstrike.map.MapBuilder.GROUND;
import static com.ccs.voxelstrike.voxel.Materials.*;

/** Roadside structures are built last, with setbacks from doors, streets and existing scenery. */
final class BattlefieldStreets {
    private static final int[] AVENUES = {16, 160, 320, 480, 623};
    private static final int[] ROADS = {96, 288, 480};
    private static final int[] COLORS = {TRIM_BLUE, TRIM_RED, BARREL_TEAL, SUNNY, PLASTIC_WHITE};

    private BattlefieldStreets() {}

    static void crossing(MapBuilder b, Region region, int x, int z) {
        int post = region == Region.CITY ? STEEL : WOOD_DARK;
        int deck = region == Region.CITY ? CONCRETE : DECK_WOOD;
        int trim = switch (region) {
            case CITY -> x < 320 ? TRIM_BLUE : PLASTIC_ORANGE;
            case FARM -> ROOF_TILE;
            case ALPINE -> ROOF_TEAL;
        };
        int top = GROUND + 7;
        b.slab(x - 4, z - 13, x + 4, z + 13, top, deck);
        for (int side : new int[]{-1, 1}) {
            int sx = x + 4 * side;
            b.fill(sx, top + 1, z - 13, sx, top + 1, z + 13, trim);
            for (int dz : new int[]{-10, 10}) {
                b.fill(sx, GROUND, z + dz, sx, top + 5, z + dz + 1, post);
                b.fill(sx, GROUND, z + dz, sx, GROUND + 1, z + dz + 1, STONE_LIGHT);
                b.set(sx, top + 6, z + dz, LANTERN);
            }
            int edge = z + side * 21;
            b.stairs(x - 2, GROUND, edge, side < 0 ? 2 : 3, 8, 5, deck);
            for (int dz = -9; dz < 10; dz += 3) {
                b.fill(sx, top + 2, z + dz, sx, top + 2, z + dz, post);
                b.scenery().box(sx + .35f, top + 2.9f, z + dz, .3f, .2f, 3, post);
            }
        }
        if (region == Region.ALPINE) {
            for (int dx = -5; dx <= 5; dx++) {
                int h = top + 6 + (5 - Math.abs(dx)) / 2;
                b.fill(x + dx, h, z - 12, x + dx, h, z + 12, trim);
                b.fill(x + dx, h + 1, z - 12, x + dx, h + 1, z + 12, SNOW);
            }
        } else {
            for (int dz : new int[]{-10, 10}) {
                b.fill(x - 4, top + 5, z + dz, x + 4, top + 5, z + dz, post);
                b.fill(x - 4, top + 6, z + dz - 1, x + 4, top + 6, z + dz + 1, trim);
            }
        }
        for (int dz : new int[]{-8, 0, 8})
            b.fill(x - 1, top - 1, z + dz, x + 1, top - 1, z + dz, LAMP);
        String name = switch (region) {
            case CITY -> z == 96 ? "North Walk" : z == 480 ? "South Walk" : x < 320 ? "West Arcade" : "Park Walk";
            case FARM -> z == 96 ? "Harvest Crossing" : x < 320 ? "Cider Crossing" : "Dairy Crossing";
            case ALPINE -> z == 480 ? "Pine Crossing" : x < 320 ? "Chalet Pass" : "East Pass";
        };
        b.scenery().landmark(name, x, z, 23);
    }

    static void populate(MapBuilder b, Region region, int[] heights) {
        Random random = new Random(8039L + region.ordinal());
        if (region == Region.CITY) roadPaint(b);
        for (int x : new int[]{29, 610}) {
            int trim = x == 29 ? TRIM_BLUE : TRIM_RED;
            int frame = region == Region.CITY ? STEEL : WOOD_DARK;
            for (int z : new int[]{278, 297}) {
                b.fill(x, GROUND, z, x + 1, 12, z + 1, frame);
                b.fill(x, 4, z, x + 1, 6, z + 1, trim);
                b.fill(x, 13, z, x + 1, 13, z + 1, LAMP);
            }
            b.fill(x, 11, 278, x + 1, 12, 298, frame);
            b.fill(x, 12, 281, x + 1, 12, 295, trim);
            if (region == Region.CITY) {
                // Two illuminated transit signs and the short cantilever over each kerb.
                for (int dz : new int[]{281, 293}) {
                    b.fill(x - 1, 10, dz, x + 2, 11, dz + 2, RUBBER);
                    b.fill(x - 1, 10, dz + 1, x + 2, 10, dz + 1, MINT);
                }
                b.fill(x - 1, 13, 277, x + 2, 13, 299, trim);
                b.fill(x, 10, 286, x + 1, 10, 290, LAMP);
            } else if (region == Region.ALPINE) {
                for (int dz = -12; dz <= 12; dz++) {
                    int y = 13 + (12 - Math.abs(dz)) / 2;
                    b.fill(x, 13, 288 + dz, x + 1, y, 288 + dz, WOOD);
                    b.fill(x - 2, y, 288 + dz, x + 3, y, 288 + dz, ROOF_TEAL);
                    b.fill(x - 2, y + 1, 288 + dz, x + 3, y + 1, 288 + dz, SNOW);
                }
                for (int dz : new int[]{281, 295}) b.fill(x, 9, dz, x + 1, 10, dz, LANTERN);
            } else {
                for (int side : new int[]{-1, 1}) {
                    for (int j = 0; j < 4; j++) {
                        int dz = 288 + side * (9 - j);
                        b.fill(x, 7 + j, dz, x + 1, 8 + j, dz, WOOD_LIGHT);
                    }
                    int dz = 288 + 8 * side;
                    b.fill(x, 13, dz, x + 1, 16, dz, WOOD_DARK);
                    b.fill(x, 17, dz, x + 1, 17, dz, LANTERN);
                }
                b.fill(x, 9, 288, x + 1, 10, 288, COPPER);
                b.fill(x, 8, 288, x + 1, 8, 288, LANTERN);
            }
        }
        for (int z : ROADS) for (int sign : new int[]{-1, 1}) {
            for (int x = 38; x < 598; x += 15 + random.nextInt(14)) {
                int edge = z + sign * (8 + random.nextInt(5));
                shoulder(b, region, heights, random, x, edge, true);
            }
        }
        for (int x : AVENUES) for (int sign : new int[]{-1, 1}) {
            if (x == 16 && sign < 0 || x == 623 && sign > 0) continue;
            for (int z = 15; z < 551; z += 16 + random.nextInt(12)) {
                int edge = x + sign * (8 + random.nextInt(5));
                shoulder(b, region, heights, random, edge, z, false);
            }
        }
        greens(b, region, heights, random);
    }

    private static void roadPaint(MapBuilder b) {
        // Mark the existing asphalt only. Leave stone plazas and team colours intact.
        for (int z : ROADS) {
            for (int x = 5; x < b.world().sizeX() - 5; x++) {
                if (x % 16 < 7) paint(b, x, z, SUNNY);
                for (int side : new int[]{-1, 1}) paint(b, x, z + side * 6, FRAME_LIGHT);
            }
        }
        for (int x : AVENUES) {
            for (int z = 5; z < b.world().sizeZ() - 5; z++) {
                if (z % 16 < 7) paint(b, x, z, SUNNY);
            }
            for (int z : ROADS) for (int side : new int[]{-1, 1}) {
                for (int offset = -6; offset <= 6; offset += 2) for (int k = 16; k < 20; k++) {
                    paint(b, x + offset, z + side * k, FRAME_LIGHT);
                    paint(b, x + side * k, z + offset, FRAME_LIGHT);
                }
            }
        }
    }

    private static void paint(MapBuilder b, int x, int z, int color) {
        if (b.world().get(x, GROUND - 1, z) == ASPHALT) b.set(x, GROUND - 1, z, color);
    }

    private static void shoulder(MapBuilder b, Region region, int[] heights, Random r, int x, int z, boolean alongX) {
        int floor = height(b.world(), heights, x, z);
        if (!free(b.world(), heights, x, z, 2, 2, floor)) return;
        int color = COLORS[r.nextInt(COLORS.length)];
        if (r.nextInt(4) == 0 || !free(b.world(), heights, x, z, alongX ? 6 : 2, alongX ? 2 : 6, floor)) {
            int pole = region == Region.CITY ? STEEL : WOOD_DARK;
            int h = region == Region.CITY ? 8 : 5;
            b.fill(x, floor, z, x, floor + h, z, pole);
            b.fill(x - 1, floor + h, z, x + 1, floor + h, z, pole);
            b.set(x - 1, floor + h - 1, z, LANTERN);
            b.set(x + 1, floor + h - 1, z, LANTERN);
            b.set(x, floor + 1, z, color);
            return;
        }
        int dx = alongX ? 1 : 0, dz = 1 - dx;
        if (region == Region.CITY && alongX && r.nextBoolean()) {
            b.parkedCar(x - 5, z - 2, color);
        } else if (region == Region.CITY && r.nextBoolean()) {
            // Glazed stop with a bench and an open side.
            b.slab(x - 5*dx - 2*dz, z - 5*dz - 2*dx, x + 5*dx + 2*dz, z + 5*dz + 2*dx,
                    floor + 5, color);
            b.fill(x - 4*dx + dz, floor, z - 4*dz + dx, x + 4*dx + dz, floor + 4, z + 4*dz + dx, GLASS);
            for (int i : new int[]{-4, 4}) {
                int px = x + i*dx + dz, pz = z + i*dz + dx;
                b.fill(px, floor, pz, px, floor + 4, pz, STEEL);
            }
            b.fill(x - 3*dx, floor, z - 3*dz, x + 3*dx, floor, z + 3*dz, DECK_WOOD);
        } else if (region == Region.FARM && r.nextBoolean()) {
            b.fill(x - 4*dx - dz, floor, z - 4*dz - dx, x + 4*dx + dz, floor + 1, z + 4*dz + dx, HAY);
            b.fill(x - 2*dx - dz, floor + 2, z - 2*dz - dx, x + dx + dz, floor + 2, z + dz + dx, HAY);
        } else {
            int rail = region == Region.CITY ? CONCRETE : WOOD;
            for (int i = -5; i <= 5; i++) {
                int px = x + i*dx, pz = z + i*dz;
                b.set(px, floor + 1, pz, rail);
                if (region == Region.CITY) b.set(px, floor, pz, BRICK_TAN);
                if (i % 5 == 0) b.fill(px, floor, pz, px, floor + 2, pz, region == Region.CITY ? STEEL : WOOD_DARK);
                else if (region == Region.CITY) b.set(px, floor + 2, pz, LEAVES);
            }
        }
    }

    private static int height(VoxelWorld w, int[] heights, int x, int z) {
        return heights == null ? GROUND : heights[x + z * w.sizeX()] + 1;
    }

    private static boolean free(VoxelWorld w, int[] h, int x, int z, int rx, int rz, int floor) {
        for (int a : AVENUES) if (Math.abs(x - a) <= rx + 4) return false;
        for (int a : ROADS) if (Math.abs(z - a) <= rz + 4) return false;
        if ((x < 33 || x > 607) && z > 250 && z < 325) return false;
        if (Math.abs(x - 320) <= rx + 14 && (Math.abs(z - 96) <= rz + 14 || Math.abs(z - 480) <= rz + 14)) return false;
        if (Math.abs(z - 288) <= rz + 14 && Math.abs(x - Math.round(x / 160f)*160) <= rx + 14) return false;
        for (int pz = z - rz - 1; pz <= z + rz + 1; pz++) {
            for (int px = x - rx - 1; px <= x + rx + 1; px++) {
                if (height(w, h, px, pz) != floor || !w.opaqueAt(px, floor - 1, pz)) return false;
                if (w.get(px, floor - 1, pz) == ICE) return false;
                for (int k = 0; k <= 10; k++) if (w.get(px, floor + k, pz) != AIR) return false;
            }
        }
        return true;
    }

    private static void greens(MapBuilder b, Region region, int[] heights, Random random) {
        VoxelWorld w = b.world();
        // Group trees, field rows and stone-edged planting beds on unused turf.
        for (int n = 0; n < 1350; n++) {
            int x = 30 + random.nextInt(580), z = 15 + random.nextInt(546);
            int y = height(w, heights, x, z);
            int surface = w.get(x, y - 1, z);
            if (surface == HAY && region == Region.FARM && free(w, heights, x, z, 5, 3, y)) {
                for (int row : new int[]{-2, 2}) {
                    for (int k = -4; k <= 4; k++) {
                        b.set(x + k, y, z + row, HAY);
                        if (k % 3 == 0) b.set(x + k, y + 1, z + row, HAY);
                    }
                }
                continue;
            }
            if (surface != GRASS && surface != GRASS_BRIGHT) continue;
            if (region == Region.ALPINE) {
                if (!free(w, heights, x, z, 1, 1, y)) continue;
                int high = 7 + random.nextInt(5);
                b.fill(x, y, z, x, y + high - 1, z, TRUNK);
                for (int j = 3; j <= high; j++) {
                    int r = (high - j) / 3;
                    b.disc(x, y + j, z, r, j == high ? SNOW : LEAVES);
                }
            } else {
                if (!free(w, heights, x, z, 3, 3, y)) continue;
                if (region == Region.CITY) {
                    b.walls(x - 2, y, z - 2, x + 2, y, z + 2, STONE_LIGHT);
                    b.slab(x - 1, z - 1, x + 1, z + 1, y, DIRT);
                    y++;
                }
                b.tree(x, y, z, 6 + random.nextInt(5));
            }
        }
    }
}
