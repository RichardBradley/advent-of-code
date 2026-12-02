package y2026;

import com.google.common.base.Stopwatch;
import com.google.common.collect.Iterables;
import com.google.common.primitives.Chars;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.math3.util.Pair;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

import static aoc.Common.loadInputFromResources;
import static com.google.common.truth.Truth.assertThat;

@Slf4j
public class Y2026D02 {

    public static void main(String[] args) throws Exception {
        List<String> input = loadInputFromResources();
        Stopwatch sw = Stopwatch.createStarted();

        // 1
        assertThat(part1("obbvb")).isEqualTo(16);
        assertThat(part1("vbgyor")).isEqualTo(30);
        assertThat(part1(Iterables.getOnlyElement(input))).isEqualTo(3865);

        // 2
        assertThat(part2("rybryb")).isEqualTo(32);
        assertThat(part2(Iterables.getOnlyElement(input))).isEqualTo(6271);

        System.out.println("Took " + sw.elapsed(TimeUnit.MILLISECONDS) + "ms");
    }

    static char[] waypoints = new char[]{'r', 'o', 'y', 'g', 'b', 'v'};

    private static long part1(String input) {
        long dist = 0;

        char prev = 'r';
        for (int i = 0; i < input.length(); i++) {
            char next = input.charAt(i);
            dist += distFromTo(prev, next);
            prev = next;
        }
        return dist;
    }

    static Map<Pair<Character, Character>, Integer> distFromTo = new HashMap<>();

    private static int distFromTo(char from, char to) {
        Pair<Character, Character> key = Pair.create(from, to);
        return distFromTo.computeIfAbsent(key, k -> {
            int dist = 0;
            int wIdx = Chars.indexOf(waypoints, k.getFirst());
            do {
                dist++;
                wIdx = (wIdx + 1) % waypoints.length;
            } while (waypoints[wIdx] != k.getSecond());
            return dist;
        });
    }

    private static long part2(String input) {
        System.out.println("part2: " + input);
        Map<Character, Long> countsByChar = input.chars()
                .mapToObj(i -> (char) i)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        long dist = 0;
        char curr = 'r';

        // Greedy:
        do {
            char maxNext = '\0';
            int maxNextDist = -1;
            for (Character next : countsByChar.keySet()) {
                int nextD = distFromTo(curr, next);
                if (nextD > maxNextDist) {
                    maxNext = next;
                    maxNextDist = nextD;
                }
            }

            System.out.print(maxNext);
            long currCount = countsByChar.get(maxNext);
            if (currCount == 1) {
                countsByChar.remove(maxNext);
            } else {
                countsByChar.put(maxNext, currCount - 1);
            }
            dist += maxNextDist;
            curr = maxNext;


        } while (!countsByChar.isEmpty());
        System.out.println(" " + dist);
        return dist;
    }
}
