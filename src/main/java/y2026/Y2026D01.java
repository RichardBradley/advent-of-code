package y2026;

import com.google.common.base.Stopwatch;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

import static aoc.Common.loadInputFromResources;
import static com.google.common.truth.Truth.assertThat;

public class Y2026D01 {

    public static void main(String[] args) throws Exception {
        List<String> input = loadInputFromResources();
        Stopwatch sw = Stopwatch.createStarted();

        // 1
        assertThat(part1(example)).isEqualTo(186276);
        assertThat(part1(input)).isEqualTo(164978112);

        // 2
        assertThat(part2(example)).isEqualTo(193050);
        assertThat(part2(input)).isEqualTo(115458408);

        System.out.println("Took " + sw.elapsed(TimeUnit.MILLISECONDS) + "ms");
    }

    private static long part1(List<String> input) {
        // multiply together the three IDs which appear most often?
        Map<Integer, Long> counted = input.stream()
                .map(s -> Integer.parseInt(s))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return counted.entrySet().stream()
                .sorted(Comparator.comparing((Map.Entry<Integer, Long> e) -> e.getValue()).reversed())
                .limit(3)
                .mapToInt(e -> e.getKey())
                .reduce(1, (a, b) -> a * b);
    }

    private static long part2(List<String> input) {
        // multiply together the three IDs which appear least often
        Map<Integer, Long> counted = input.stream()
                .map(s -> Integer.parseInt(s))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return counted.entrySet().stream()
                .sorted(Comparator.comparing((Map.Entry<Integer, Long> e) -> e.getValue()))
                .limit(3)
                .mapToInt(e -> e.getKey())
                .reduce(1, (a, b) -> a * b);
    }

    static List<String> example = List.of(
            "57",
            "57",
            "55",
            "57",
            "76",
            "78",
            "57",
            "45",
            "43",
            "78",
            "43",
            "76",
            "43",
            "78",
            "57",
            "45",
            "57",
            "76",
            "43",
            "43",
            "76");
}
