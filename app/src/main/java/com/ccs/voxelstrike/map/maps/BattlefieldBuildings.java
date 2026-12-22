package com.ccs.voxelstrike.map.maps;

import com.ccs.voxelstrike.map.MapBuilder;
import com.ccs.voxelstrike.map.maps.BattlefieldDistricts.Lot;
import com.ccs.voxelstrike.map.maps.BattlefieldDistricts.Region;
import com.ccs.voxelstrike.map.scenery.DecorRecipes;
import com.ccs.voxelstrike.map.scenery.MapScenery;

import static com.ccs.voxelstrike.map.maps.BattlefieldDistricts.Style.*;
import static com.ccs.voxelstrike.voxel.Materials.*;

/** Playable shells and furniture are voxels. Only thin trim and signs use scenery. */
final class BattlefieldBuildings {
    private static final int[] PAINT = {ROOF_TEAL, TRIM_RED, ROOF_BLUE, PLASTIC_ORANGE, TRIM_BLUE};
    private static final int[] BRICK = {BRICK_TAN, BRICK_WHITE, BRICK_ORANGE, BRICK_TEAL, BRICK_BURGUNDY};
    private static final String[] SHOPS = {"BOOKS", "PIZZA", "CAFE", "MUSIC", "HOTEL", "MARKET", "BAKERY"};
    private final MapBuilder b;
    private final MapScenery s;
    private final Lot site;
    private final Region region;
    private final int x, y, z, east, south, cx, cz, tone, paint;

    BattlefieldBuildings(MapBuilder builder, Lot lot, int level, Region district) {
        b = builder;
        s = b.scenery();
        site = lot;
        region = district;
        x = lot.x;
        y = level;
        z = lot.z;
        east = x + lot.w - 1;
        south = z + lot.d - 1;
        cx = x + lot.w / 2;
        cz = z + lot.d / 2;
        tone = (x * 31 + z * 17) % PAINT.length;
        paint = PAINT[tone];
    }

    void build() {
        int yard = switch (region) {
            case CITY -> CONCRETE;
            case FARM -> DIRT;
            case ALPINE -> y > 19 ? SNOW : STONE_LIGHT;
        };
        b.slab(x - 2, z - 2, east + 2, south + 2, y - 1, yard);
        switch (site.style) {
            case APARTMENTS -> block(3, false);
            case LODGE -> block(2, true);
            case COTTAGE, CHALET -> block(1, true);
            case SHOP -> block(1, false);
            case PARKING -> garage();
            case ARCADE, STALL -> market();
            case BARN -> barn();
            case GRANARY -> granary();
            case GREENHOUSE -> greenhouse();
            case LOOKOUT -> lookout();
        }
    }

    private void block(int floors, boolean pitched) {
        boolean alpine = region == Region.ALPINE;
        int brick = BRICK[tone];
        int roof = y + floors * 7 - 1;
        int floor = alpine ? STONE_LIGHT : pitched ? DECK_WOOD : TILE_FLOOR;
        b.slab(x, z, east, south, y - 1, floor);
        for (int level = 0; level < floors; level++) {
            int base = y + 7 * level;
            if (alpine) b.walls(x, base, z, east, base + 5, south,
                    level == 0 ? PLASTER : WOOD_LIGHT);
            else b.brickWalls(x, base, z, east, base + 5, south, brick, brick + 1);
            b.quoins(x, z, east, south, base, base + 5, pitched ? WOOD_DARK : FRAME_LIGHT);
            b.slab(x, z, east, south, base + 6, pitched ? WOOD : CONCRETE);
            b.trimBand(x, z, east, south, base + 5, base + 5, pitched ? WOOD_DARK : paint);
            for (int front : new int[]{z, south}) {
                for (int wx = x + 4; wx <= east - 3; wx += 7) {
                    if (level == 0 && Math.abs(wx - cx) < 5) continue;
                    b.framedWindow(wx, base + 2, front, 1, 3, 2, level == 0);
                    if (pitched) {
                        b.set(wx - 2, base + 2, front, paint);
                        b.set(wx + 2, base + 2, front, paint);
                    }
                }
            }
            for (int wall : new int[]{x, east}) {
                if (level == 0) b.framedDoor(wall, base, cz, 0, 3, 5);
                else b.framedWindow(wall, base + 2, cz, 0, 5, 2, false);
            }
            // Furnished rooms, a cross passage at street level and a clear stair lobby.
            b.fill(x + 2, base, z + 2, x + 5, base + 1, z + 3, level == 0 ? WOOD : DECK_WOOD);
            b.fill(east - 4, base, z + 2, east - 2, base + 2, z + 3, WOOD_DARK);
            b.set(x + 3, base + 2, z + 2, level == 0 ? SCREEN : LANTERN);
            b.fill(cx - 1, base + 5, cz, cx + 1, base + 5, cz, LAMP);
            if (level > 0) {
                b.fill(east - 7, base, z + 1, east - 7, base + 5, cz - 2, PLASTER);
                b.slab(x + 2, z - 2, east - 2, z, base - 1, alpine ? WOOD : STEEL);
                b.fill(x + 2, base, z - 2, east - 2, base, z - 2, alpine ? WOOD_DARK : paint);
                b.doorway(cx, base, z, 1, 3, 4);
            }
        }
        b.framedDoor(cx, y, z, 1, 5, 5);
        b.framedDoor(cx, y, south, 1, 5, 5);
        if (floors > 1) {
            // Opposite flights occupy separate bays, leaving a continuous landing at either end.
            for (int level = 0; level < floors - (pitched ? 1 : 0); level++) {
                boolean back = level % 2 != 0;
                b.stairs(x + (back ? 9 : 3), y + 7 * level, south - (back ? 8 : 4),
                        back ? 1 : 0, 7, 3, alpine ? WOOD : STEEL);
            }
        }
        if (pitched) {
            gable(x, east, roof + 1, alpine ? (tone % 2 == 0 ? ROOF_BLUE : WOOD_DARK) : ROOF_TILE, alpine);
            b.fill(east - 4, roof + 1, cz, east - 3, roof + 5, cz + 1, BRICK_ORANGE);
            b.slab(east - 4, cz, east - 3, cz + 1, roof + 6, STEEL);
            if (site.style == LODGE) sign("LODGE", y + 5, paint);
            else {
                b.fill(x + 1, y, south - 3, x + 4, y + 1, south - 2, WOOD_DARK);
                b.slab(x + 1, south - 3, x + 4, south - 2, y + 2, CANVAS);
                DecorRecipes.flowers(s, x + 2, y, z - .9f, CORAL);
            }
        } else {
            b.walls(x, roof + 1, z, east, roof + 1, south, paint);
            if (floors == 1) {
                DecorRecipes.awning(s, x + 1, y + 4.55f, z - 1.79f, site.w - 2, paint);
                sign(SHOPS[(x + 3 * z) % SHOPS.length], y + 5, paint);
                b.fill(x + 1, y + 1, z, cx - 4, y + 3, z, GLASS);
                b.fill(cx + 4, y + 1, z, east - 1, y + 3, z, GLASS);
                b.fill(east - 5, roof + 1, south - 4, east - 2, roof + 2, south - 2, PANEL_GREY);
            } else {
                // Alternate rooftop silhouettes, keeping the western stair exit clear.
                if (tone % 2 == 0) {
                    for (int dx : new int[]{-2, 2}) for (int dz : new int[]{-2, 2})
                        b.fill(east - 6 + dx, roof + 1, cz + dz, east - 6 + dx, roof + 4, cz + dz, STEEL);
                    b.pillar(east - 6, roof + 5, cz, 5, 3, BARREL_TEAL);
                    b.disc(east - 6, roof + 10, cz, 3, STEEL);
                } else {
                    b.fill(east - 7, roof + 1, z + 3, east - 3, roof + 3, z + 8, PANEL_GREY);
                    b.fill(east - 4, roof + 4, z + 5, east - 4, roof + 9, z + 5, STEEL);
                    b.set(east - 4, roof + 10, z + 5, EMERGENCY);
                }
            }
        }
    }

    private void sign(String text, int base, int color) {
        DecorRecipes.sign(s, cx + .5f - text.length() * .45f, base + .16f, z - .12f, text, .23f, color);
    }

    /** Two pitches with a ridge running along X and a single-block overhang. */
    private void gable(int left, int right, int base, int material, boolean snow) {
        for (int zz = z - 1; zz <= south + 1; zz++) {
            int rise = Math.min(zz - z + 1, south + 1 - zz) / 2;
            if (rise > 0) {
                b.fill(left, base, zz, left, base + rise - 1, zz, WOOD);
                b.fill(right, base, zz, right, base + rise - 1, zz, WOOD);
            }
            b.fill(left - 1, base + rise, zz, right + 1, base + rise, zz, material);
            if (snow) b.fill(left - 1, base + rise + 1, zz, right + 1, base + rise + 1, zz, SNOW);
        }
    }

    private void garage() {
        b.slab(x, z, east, south, y - 1, ASPHALT);
        b.slab(x, z, east, south, y + 6, CONCRETE);
        for (int xx : new int[]{x, x + 8, east - 9, east - 1}) {
            for (int zz : new int[]{z, south - 1}) {
                b.fill(xx, y, zz, xx + 1, y + 5, zz + 1, STEEL);
                b.fill(xx, y + 1, zz, xx + 1, y + 2, zz + 1, HAZARD);
            }
            b.slab(xx, z + 1, xx, z + 6, y + 6, FRAME_LIGHT);
        }
        b.walls(x, y + 7, z, east, y + 7, south, TRIM_BLUE);
        b.stairs(x + 3, y, south - 4, 0, 7, 3, CONCRETE);
        b.stairs(east - 3, y, z + 2, 1, 7, 3, CONCRETE);
        b.parkedCar(x + 4, z + 2, paint);
        b.fill(east - 9, y + 7, south - 5, east - 4, y + 8, south - 2, PLASTIC_ORANGE);
        b.fill(east - 8, y + 9, south - 5, east - 5, y + 9, south - 2, GLASS_TINTED);
        b.slab(east - 8, south - 5, east - 5, south - 2, y + 10, STEEL);
        sign("PARK", y + 6, TRIM_BLUE);
    }

    private void market() {
        boolean city = region == Region.CITY;
        int post = city ? STEEL : WOOD_DARK;
        int canopy = city ? paint : region == Region.FARM ? ROOF_TEAL : ROOF_TILE;
        for (int xx : new int[]{x, east}) for (int zz : new int[]{z, south})
            b.fill(xx, y, zz, xx, y + 5, zz, post);
        if (region == Region.ALPINE) {
            gable(x, east, y + 6, canopy, true);
            b.fill(x, y, south, cx - 2, y + 5, south, WOOD);
            b.fill(east - 4, y, z + 2, east - 2, y + 1, z + 4, TRUNK);
            for (int i = 0; i < 4; i++)
                s.box(x + 1 + i * 1.3f, y, south - .34f, .55f, 3.5f, .26f, i % 2 == 0 ? paint : SUNNY);
        } else {
            b.slab(x - 1, z - 1, east + 1, south + 1, y + 6, canopy);
            for (int xx = x; xx < east; xx += 4)
                b.slab(xx, z - 1, xx + 1, south + 1, y + 6, FRAME_LIGHT);
            b.fill(x, y + 5, z, east, y + 5, z, canopy);
        }
        b.fill(x + 1, y, z + 1, cx - 3, y + 1, z + 2, WOOD);
        b.fill(cx + 3, y, south - 2, east - 1, y + 1, south - 1, WOOD);
        for (int xx = x + 1; xx <= cx - 3; xx += 2)
            b.set(xx, y + 2, z + 1, city ? CORAL : HAY);
        b.set(cx, y + 5, cz, LANTERN);
        if (site.style == ARCADE) {
            b.fill(x, y, z, x, y + 5, south, BRICK_TAN);
            b.doorway(x, y, cz, 0, 5, 4);
            b.fill(east, y, z, east, y + 5, south, BRICK_TAN);
            b.doorway(east, y, cz, 0, 5, 4);
            sign("ARCADE", y + 5, paint);
        }
    }

    private void barn() {
        int boards = tone % 2 == 0 ? WOOD : BRICK_BURGUNDY;
        b.slab(x, z, east, south, y - 1, DECK_WOOD);
        b.walls(x, y, z, east, y + 9, south, boards);
        b.quoins(x, z, east, south, y, y + 9, WOOD_DARK);
        for (int xx : new int[]{x, east}) b.framedDoor(xx, y, cz, 0, 5, 6);
        for (int zz : new int[]{z, south}) {
            b.framedDoor(cx, y, zz, 1, 7, 6);
            for (int xx : new int[]{x + 4, east - 4}) {
                b.framedWindow(xx, y + 2, zz, 1, 3, 2, false);
                b.framedWindow(xx, y + 7, zz, 1, 3, 2, false);
            }
        }
        // Hay loft on one side, tall vehicle bay on the other.
        b.slab(x + 1, south - 7, east - 1, south - 1, y + 5, WOOD);
        b.stairs(x + 3, y, south - 5, 0, 6, 3, WOOD_LIGHT);
        b.fill(east - 6, y + 6, south - 4, east - 2, y + 7, south - 2, HAY);
        b.fill(x + 2, y, z + 2, x + 5, y + 2, z + 5, HAY);
        b.crate(east - 6, y, z + 2, 4, CRATE, WOOD_DARK);
        b.fill(cx, y + 8, cz, cx, y + 10, cz, STEEL);
        b.set(cx, y + 7, cz, LANTERN);
        gable(x, east, y + 10, tone < 2 ? ROOF_TEAL : ROOF_TILE, false);
    }

    private void granary() {
        for (int zz : new int[]{z + 4, south - 4}) {
            int h = zz < cz ? 17 : 22;
            b.pillar(east - 4, y, zz, h, 4, PANEL_GREY);
            for (int j = 3; j < h; j += 5) b.disc(east - 4, y + j, zz, 4, STEEL);
            b.cone(east - 4, y + h, zz, 4, 4, paint);
        }
        int end = east - 12;
        for (int xx : new int[]{x, end}) for (int zz : new int[]{z, south})
            b.fill(xx, y, zz, xx, y + 7, zz, WOOD_DARK);
        b.slab(x, z, end, south, y + 7, WOOD);
        gable(x, end, y + 8, ROOF_TILE, false);
        b.fill(x, y, z, x, y + 6, south, BRICK_TAN);
        b.doorway(x, y, cz, 0, 5, 5);
        b.fill(x + 2, y, z + 1, x + 6, y + 3, z + 4, HAY);
        b.fill(end - 5, y, south - 4, end - 2, y + 2, south - 2, CRATE);
        b.fill(end - 4, y + 8, cz, east - 3, y + 9, cz, STEEL);
        b.fill(east - 4, y + 8, z + 4, east - 4, y + 9, south - 4, STEEL);
    }

    private void greenhouse() {
        b.walls(x, y, z, east, y + 4, south, GLASS);
        b.walls(x, y, z, east, y, south, BRICK_TAN);
        for (int xx = x; xx <= east; xx++) {
            boolean rib = xx == east || (xx - x) % 5 == 0;
            if (rib) for (int zz : new int[]{z, south})
                b.fill(xx, y, zz, xx, y + 4, zz, FRAME_LIGHT);
            for (int zz = z; zz <= south; zz++) {
                int rise = Math.min(zz - z, south - zz) / 3;
                int material = rib || zz == cz ? FRAME_LIGHT : GLASS;
                b.set(xx, y + 5 + rise, zz, material);
                if ((xx == x || xx == east) && rise > 0)
                    b.fill(xx, y + 5, zz, xx, y + 4 + rise, zz, GLASS);
            }
        }
        for (int xx : new int[]{x, east}) b.framedDoor(xx, y, cz, 0, 5, 5);
        for (int zz : new int[]{z, south}) b.framedDoor(cx, y, zz, 1, 5, 5);
        for (int zz : new int[]{z + 3, south - 4}) {
            for (int xx = x + 2; xx < east - 1; xx++) {
                if (Math.abs(xx - cx) < 3) continue;
                b.fill(xx, y, zz, xx, y, zz + 1, WOOD);
                b.fill(xx, y + 1, zz, xx, y + 1, zz + 1, LEAVES);
                if (xx % 3 == 0) b.set(xx, y + 2, zz, tone < 3 ? CORAL : SUNNY);
            }
        }
    }

    private void lookout() {
        for (int xx : new int[]{x, east}) for (int zz : new int[]{z, south})
            b.fill(xx, y, zz, xx + 1, y + 13, zz + 1, WOOD_DARK);
        b.slab(x - 1, z - 1, east + 1, south + 1, y + 8, WOOD_LIGHT);
        b.walls(x, y + 9, z, east, y + 9, south, WOOD_DARK);
        b.stairs(x + 3, y, z + 2, 0, 9, 3, WOOD);
        b.stairs(east - 3, y, south - 4, 1, 9, 3, WOOD);
        gable(x, east, y + 14, ROOF_TEAL, true);
        b.fill(cx - 1, y + 9, cz, cx + 1, y + 10, cz + 1, WOOD_DARK);
        b.set(cx, y + 11, cz, SCREEN);
        sign("VISTA", y + 8, TRIM_BLUE);
    }
}
