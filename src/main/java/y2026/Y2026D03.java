package y2026;

import com.google.common.base.Stopwatch;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static aoc.Common.loadInputFromResources;
import static com.google.common.truth.Truth.assertThat;

@Slf4j
public class Y2026D03 {

    public static void main(String[] args) throws Exception {
        List<String> input = loadInputFromResources();
        Stopwatch sw = Stopwatch.createStarted();

        // 1
        assertThat(part1(example1)).isEqualTo(1);
        assertThat(part1(example2)).isEqualTo(5);
        assertThat(part1(input)).isEqualTo(322);

        // 2
        assertThat(part2(example3)).isEqualTo(1);
        // 1603 too high
        assertThat(part2(input)).isEqualTo(1281);

        System.out.println("Took " + sw.elapsed(TimeUnit.MILLISECONDS) + "ms");
    }

    static char[] waypoints = new char[]{'r', 'o', 'y', 'g', 'b', 'v'};

    private static long part1(List<String> input) {
        int squareCount = 0;
        int width = input.get(0).length();
        int height = input.size();
        for (int y1 = 0; y1 < height; y1++) {
            for (int x1 = 0; x1 < width; x1++) {
                if (hasTree(input, x1, y1)) {
                    int maxSqSideLen = Math.min(height - y1 - 1, width - x1 - 1);
                    for (int sideLen = 1; sideLen <= maxSqSideLen; sideLen++) {
                        int y2 = y1 + sideLen;
                        int x2 = x1 + sideLen;
                        if (hasTree(input, x1, y2)
                                && hasTree(input, x2, y1)
                                && hasTree(input, x2, y2)) {
                            squareCount++;
                        }
                    }
                }
            }
        }
        return squareCount;
    }


    private static long part2(List<String> input) {
        int squareCount = 0;
        int width = input.get(0).length();
        int height = input.size();
        for (int y1 = 0; y1 < height; y1++) {
            for (int x1 = 0; x1 < width; x1++) {
                if (hasTree(input, x1, y1)) {
                    int maxSideD = Math.max(height - y1 - 1, width - x1 - 1);
                    // Start d1 at 1 WLOG to avoid double-counting squares
                    for (int sideD1 = 1; sideD1 < maxSideD; sideD1++) {
                        for (int sideD2 = 0; sideD2 < maxSideD; sideD2++) {

                            if (hasTree(input, x1 + sideD1, y1 + sideD2)
                                    && hasTree(input, x1 + sideD1 - sideD2, y1 + sideD2 + sideD1)
                                    && hasTree(input, x1 - sideD2, y1 + sideD1)) {
                                squareCount++;
                            }
                        }
                    }
                }
            }
        }
        return squareCount;
    }

    static boolean hasTree(List<String> map, int x, int y) {
        if (y < 0 || y >= map.size()) {
            return false;
        }
        String row = map.get(y);
        if (x < 0 || x >= row.length()) {
            return false;
        }
        return '#' == row.charAt(x);
    }

    static List<String> example1 = List.of(
            "#.###",
            ".##.#",
            "##.##",
            ".#.#.",
            ".##.#");

    static List<String> example2 = List.of(
            "#.#.#",
            ".....",
            "#.#.#",
            ".....",
            "#.#.#");

    static List<String> example3 = List.of(
            ".#...",
            "....#",
            ".....",
            "#....",
            "...#.");
}
