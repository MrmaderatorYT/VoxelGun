package com.ccs.voxelstrike.map.maps;

import com.ccs.voxelstrike.game.NavGrid;
import com.ccs.voxelstrike.map.GameMap;
import com.ccs.voxelstrike.map.StairFlight;
import com.ccs.voxelstrike.voxel.VoxelWorld;
import org.junit.Test;

import static com.ccs.voxelstrike.map.maps.BattlefieldDistricts.*;
import static org.junit.Assert.*;

/** Only count paths a player can also walk back along, without a one-way drop. */
public class BattlefieldDistrictsTest {
    @Test public void cityBlocksConnectToTheStreet() { verify(0, CITY, CITY_WALKS); }
    @Test public void farmyardsConnectToTheLanes() { verify(1, FARMS, FARM_WALKS); }
    @Test public void alpineTerracesConnectToTheValley() { verify(2, ALPS, ALPINE_WALKS); }

    private static void verify(int theme, Lot[] sites, int[][] bridges) {
        GameMap map = BattlefieldMaps.create(theme);
        VoxelWorld world = map.build(9L);
        try {
            NavGrid nav = new NavGrid(world);
            boolean[] reachable = fromPlaza(nav);
            for (Lot lot : sites) {
                int cx = lot.x + lot.w / 2;
                int ground = nav.nodeY(nav.node(cx, lot.z - 1, 0));
                check(nav, reachable, cx, ground, lot.z);
                check(nav, reachable, cx, ground, lot.z + lot.d / 2);
                check(nav, reachable, cx, ground, lot.z + lot.d - 1);
                switch (lot.style) {
                    case APARTMENTS -> {
                        for (int k = 1; k <= 3; k++) check(nav, reachable, cx, ground + k * 7, lot.z + 4);
                    }
                    case PARKING, LODGE -> check(nav, reachable, cx, ground + 7, lot.z + 4);
                    case LOOKOUT -> check(nav, reachable, cx, ground + 9, lot.z + 5);
                    case BARN -> check(nav, reachable, cx, ground + 6, lot.z + lot.d - 3);
                    default -> { }
                }
            }
            for (int[] p : bridges) {
                for (int dz = -13; dz <= 13; dz++) {
                    check(nav, reachable, p[0], 3, p[1] + dz);
                    check(nav, reachable, p[0], 11, p[1] + dz);
                }
            }
            for (StairFlight flight : map.stairFlights()) {
                int last = flight.steps - 1;
                check(nav, reachable, (int) flight.centerX(last), flight.feetAt(last), (int) flight.centerZ(last));
            }
        } finally { world.release(); }
    }

    private static boolean[] fromPlaza(NavGrid nav) {
        boolean[] seen = new boolean[nav.nodeCapacity()];
        int[] queue = new int[nav.openCount()];
        int[] adjacent = new int[8 * NavGrid.MAX_LEVELS];
        queue[0] = nav.nearestNode(320.5f, 3, 288.5f);
        seen[queue[0]] = true;
        int tail = 1;
        for (int head = 0; head < tail; head++) {
            int p = queue[head], n = nav.neighbours(p, adjacent);
            for (int i = 0; i < n; i++) {
                int node = adjacent[i];
                if (seen[node] || !nav.connected(node, p)) continue;
                seen[node] = true;
                queue[tail++] = node;
            }
        }
        return seen;
    }

    private static void check(NavGrid nav, boolean[] seen, int x, int y, int z) {
        for (int level = 0; level < nav.levelsAt(x, z); level++) {
            int node = nav.node(x, z, level);
            if (nav.nodeY(node) == y && seen[node]) return;
        }
        fail("No return route to plaza from " + x + ", " + y + ", " + z);
    }
}
