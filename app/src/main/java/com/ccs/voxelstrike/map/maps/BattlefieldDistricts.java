package com.ccs.voxelstrike.map.maps;

import com.ccs.voxelstrike.map.MapBuilder;
import static com.ccs.voxelstrike.map.maps.BattlefieldDistricts.Style.*;

/** Hand-placed infill. Rectangles are wall footprints, excluding eaves and sidewalks. */
final class BattlefieldDistricts {
    private BattlefieldDistricts() {}

    enum Style { APARTMENTS, PARKING, SHOP, ARCADE, STALL, BARN, COTTAGE, GRANARY,
                 GREENHOUSE, LODGE, LOOKOUT, CHALET }

    static final class Lot {
        final Style style;
        final int x, z, w, d;
        Lot(Style style, int x, int z, int width, int depth) {
            this.style = style;
            this.x = x;
            this.z = z;
            w = width;
            d = depth;
        }
    }

    static final Lot[] CITY = {
            new Lot(PARKING, 532, 308, 34, 22), new Lot(SHOP, 584, 313, 24, 18),
            new Lot(STALL, 71, 193, 18, 14), new Lot(SHOP, 99, 118, 22, 16),
            new Lot(SHOP, 103, 182, 18, 16), new Lot(ARCADE, 118, 263, 22, 13),
            new Lot(ARCADE, 551, 69, 22, 13), new Lot(ARCADE, 432, 61, 25, 12),
            new Lot(ARCADE, 390, 106, 24, 14), new Lot(SHOP, 258, 194, 23, 14),
            new Lot(APARTMENTS, 189, 258, 26, 16), new Lot(SHOP, 174, 180, 21, 18),
            new Lot(STALL, 291, 125, 18, 14), new Lot(STALL, 182, 72, 18, 12),
            new Lot(PARKING, 183, 106, 35, 12), new Lot(SHOP, 430, 205, 18, 12),
            new Lot(APARTMENTS, 369, 153, 30, 18), new Lot(STALL, 565, 177, 18, 12),
            new Lot(STALL, 505, 174, 18, 12), new Lot(APARTMENTS, 500, 340, 24, 19),
            new Lot(STALL, 587, 341, 20, 15), new Lot(ARCADE, 537, 453, 22, 12),
            new Lot(ARCADE, 509, 414, 20, 14), new Lot(APARTMENTS, 590, 436, 24, 20),
            new Lot(APARTMENTS, 259, 395, 29, 24), new Lot(STALL, 176, 454, 18, 13),
            new Lot(PARKING, 238, 340, 32, 22), new Lot(ARCADE, 356, 370, 20, 15),
            new Lot(STALL, 442, 357, 18, 14), new Lot(SHOP, 398, 444, 23, 16),
            new Lot(STALL, 440, 334, 18, 14), new Lot(APARTMENTS, 253, 539, 25, 19),
            new Lot(SHOP, 277, 491, 22, 14), new Lot(SHOP, 378, 493, 26, 14),
            new Lot(STALL, 569, 493, 18, 12), new Lot(APARTMENTS, 120, 424, 24, 20),
            new Lot(STALL, 39, 446, 18, 13), new Lot(ARCADE, 430, 107, 18, 12),
            new Lot(STALL, 331, 29, 18, 13), new Lot(STALL, 595, 236, 18, 12),
            new Lot(STALL, 413, 304, 18, 12), new Lot(STALL, 388, 318, 18, 12),
            new Lot(ARCADE, 233, 315, 20, 13), new Lot(SHOP, 37, 266, 23, 13),
            new Lot(ARCADE, 584, 297, 18, 12),
    };

    static final Lot[] FARMS = {
            new Lot(BARN, 41, 252, 30, 21), new Lot(COTTAGE, 104, 247, 22, 16),
            new Lot(GRANARY, 48, 312, 35, 23), new Lot(STALL, 124, 298, 18, 14),
            new Lot(BARN, 559, 258, 32, 22), new Lot(COTTAGE, 493, 259, 23, 16),
            new Lot(STALL, 558, 296, 18, 12), new Lot(COTTAGE, 25, 158, 21, 16),
            new Lot(STALL, 112, 193, 20, 13), new Lot(GREENHOUSE, 46, 230, 27, 16),
            new Lot(BARN, 94, 140, 24, 20), new Lot(STALL, 25, 68, 18, 13),
            new Lot(STALL, 50, 50, 18, 13), new Lot(BARN, 247, 21, 29, 21),
            new Lot(COTTAGE, 283, 67, 24, 17), new Lot(GREENHOUSE, 206, 47, 26, 18),
            new Lot(COTTAGE, 376, 29, 21, 17), new Lot(STALL, 349, 10, 20, 14),
            new Lot(GREENHOUSE, 515, 67, 34, 16), new Lot(BARN, 571, 12, 28, 21),
            new Lot(GREENHOUSE, 329, 145, 27, 16), new Lot(COTTAGE, 389, 158, 24, 17),
            new Lot(STALL, 455, 157, 17, 13), new Lot(GRANARY, 435, 202, 28, 19),
            new Lot(COTTAGE, 413, 257, 21, 16), new Lot(STALL, 341, 261, 18, 12),
            new Lot(COTTAGE, 282, 246, 21, 16), new Lot(STALL, 175, 241, 20, 13),
            new Lot(GREENHOUSE, 252, 306, 33, 17), new Lot(BARN, 184, 301, 26, 20),
            new Lot(STALL, 291, 306, 18, 14), new Lot(BARN, 406, 296, 33, 23),
            new Lot(GREENHOUSE, 415, 336, 30, 16), new Lot(COTTAGE, 331, 317, 24, 16),
            new Lot(GREENHOUSE, 519, 122, 28, 15), new Lot(STALL, 490, 196, 18, 12),
            new Lot(STALL, 567, 345, 18, 14), new Lot(GREENHOUSE, 522, 440, 28, 16),
            new Lot(BARN, 519, 538, 30, 20), new Lot(COTTAGE, 555, 539, 22, 16),
            new Lot(STALL, 419, 460, 20, 12), new Lot(COTTAGE, 344, 429, 22, 16),
            new Lot(GREENHOUSE, 364, 494, 29, 15), new Lot(BARN, 378, 516, 30, 22),
            new Lot(GRANARY, 272, 489, 29, 20), new Lot(STALL, 203, 540, 20, 16),
            new Lot(BARN, 128, 331, 23, 20), new Lot(STALL, 25, 437, 18, 12),
            new Lot(COTTAGE, 114, 450, 21, 16), new Lot(COTTAGE, 197, 396, 20, 16),
            new Lot(GREENHOUSE, 263, 417, 25, 16), new Lot(GREENHOUSE, 60, 496, 27, 16),
            new Lot(STALL, 40, 345, 18, 12), new Lot(STALL, 93, 331, 18, 12),
            new Lot(STALL, 538, 317, 18, 12),
    };

    static final Lot[] ALPS = {
            new Lot(LODGE, 50, 263, 25, 17), new Lot(CHALET, 96, 221, 22, 16),
            new Lot(STALL, 573, 318, 18, 14), new Lot(LODGE, 209, 261, 27, 16),
            new Lot(CHALET, 271, 256, 20, 16), new Lot(STALL, 173, 227, 17, 14),
            new Lot(LODGE, 213, 119, 28, 20), new Lot(CHALET, 279, 143, 22, 15),
            new Lot(LOOKOUT, 259, 299, 25, 16), new Lot(LODGE, 341, 297, 24, 17),
            new Lot(CHALET, 395, 299, 22, 17), new Lot(LOOKOUT, 424, 298, 25, 15),
            new Lot(STALL, 391, 259, 18, 13), new Lot(STALL, 358, 187, 18, 12),
            new Lot(CHALET, 442, 189, 21, 16), new Lot(CHALET, 345, 122, 21, 15),
            new Lot(STALL, 419, 106, 18, 12), new Lot(LODGE, 492, 69, 27, 18),
            new Lot(CHALET, 549, 37, 20, 16), new Lot(STALL, 592, 118, 18, 14),
            new Lot(CHALET, 489, 163, 21, 16), new Lot(STALL, 515, 224, 17, 13),
            new Lot(CHALET, 436, 31, 22, 16), new Lot(STALL, 347, 61, 18, 12),
            new Lot(CHALET, 189, 66, 22, 16), new Lot(STALL, 133, 72, 18, 12),
            new Lot(LODGE, 39, 55, 27, 18), new Lot(STALL, 96, 105, 18, 13),
            new Lot(CHALET, 27, 166, 21, 16), new Lot(LOOKOUT, 122, 164, 24, 16),
            new Lot(STALL, 62, 223, 19, 14), new Lot(CHALET, 104, 190, 19, 16),
            new Lot(CHALET, 40, 112, 22, 16), new Lot(CHALET, 119, 381, 21, 17),
            new Lot(LOOKOUT, 75, 395, 25, 16), new Lot(STALL, 53, 457, 19, 14),
            new Lot(CHALET, 169, 384, 21, 16), new Lot(CHALET, 218, 429, 21, 16),
            new Lot(CHALET, 337, 411, 21, 16), new Lot(LODGE, 375, 442, 28, 19),
            new Lot(STALL, 455, 458, 17, 12), new Lot(CHALET, 499, 430, 21, 16),
            new Lot(CHALET, 586, 356, 21, 15), new Lot(CHALET, 529, 456, 22, 16),
            new Lot(CHALET, 512, 524, 21, 16), new Lot(STALL, 277, 550, 18, 13),
            new Lot(LOOKOUT, 190, 533, 25, 16), new Lot(CHALET, 74, 525, 21, 16),
            new Lot(CHALET, 394, 494, 21, 16), new Lot(STALL, 246, 333, 19, 13),
            new Lot(CHALET, 574, 258, 21, 16), new Lot(LODGE, 505, 302, 28, 19),
            new Lot(STALL, 49, 245, 18, 12),
    };

    // Each crossing has stairs on both shoulders. The road beneath stays level.
    static final int[][] CITY_WALKS = {{90,288}, {402,288}, {294,96}, {246,480}};
    static final int[][] FARM_WALKS = {{94,288}, {542,288}, {222,96}};
    static final int[][] ALPINE_WALKS = {{85,288}, {562,288}, {227,480}};

    /** Keep avalanche screens, rocks and pine branches out of the new paths and interiors. */
    static boolean alpineSite(int x, int z) {
        for (int[] walk : ALPINE_WALKS) {
            if (Math.abs(walk[0] - x) <= 6 && Math.abs(walk[1] - z) <= 25) return true;
        }
        for (Lot lot : ALPS) {
            if (x >= lot.x - 2 && x <= lot.x + lot.w + 1
                    && z >= lot.z - 2 && z <= lot.z + lot.d + 1) return true;
        }
        return false;
    }

    /** Cut small level terraces into the already graded slope, then blend their edges. */
    static void terrace(int[] heights, int stride) {
        for (Lot lot : ALPS) {
            int low = Integer.MAX_VALUE;
            for (int z = lot.z - 2; z <= lot.z + lot.d + 1; z++)
                for (int x = lot.x - 2; x <= lot.x + lot.w + 1; x++)
                    low = Math.min(low, heights[z * stride + x]);
            for (int z = lot.z - 2; z <= lot.z + lot.d + 1; z++)
                java.util.Arrays.fill(heights, z * stride + lot.x - 2, z * stride + lot.x + lot.w + 2, low);
        }
        for (int[] walk : ALPINE_WALKS) {
            for (int z = walk[1] - 25; z <= walk[1] + 25; z++)
                java.util.Arrays.fill(heights, z * stride + walk[0] - 6, z * stride + walk[0] + 7, 2);
        }
    }

    enum Region { CITY, FARM, ALPINE }

    static void build(MapBuilder b, Region region, int[] terrain) {
        Lot[] sites = switch (region) {
            case CITY -> CITY;
            case FARM -> FARMS;
            case ALPINE -> ALPS;
        };
        int[][] walks = switch (region) {
            case CITY -> CITY_WALKS;
            case FARM -> FARM_WALKS;
            case ALPINE -> ALPINE_WALKS;
        };
        for (Lot lot : sites) {
            int y = terrain == null ? MapBuilder.GROUND : terrain[lot.x + lot.z * b.world().sizeX()] + 1;
            new BattlefieldBuildings(b, lot, y, region).build();
        }
        for (int[] walk : walks) BattlefieldStreets.crossing(b, region, walk[0], walk[1]);
        BattlefieldStreets.populate(b, region, terrain);
    }
}
