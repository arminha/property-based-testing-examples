package erni.dev.pbtsamples.range;

import net.jqwik.api.Arbitraries;
import net.jqwik.api.Arbitrary;
import net.jqwik.api.Combinators;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.Provide;

import static org.junit.jupiter.api.Assertions.assertTrue;

class RangeTest {

    record Range(int lower, int upper) {
        Range {
            if (lower > upper) {
                throw new IllegalArgumentException();
            }
        }

        boolean contains(Range other) {
            return lower <= other.upper && other.lower <= upper;
        }
    }

    @Provide
    Arbitrary<Range> ranges() {
        return Combinators.combine(Arbitraries.integers(), Arbitraries.integers())
                .filter((lower, upper) -> lower <= upper)
                .as(Range::new);
    }

    @Property
    void rangeContainsItself(@ForAll("ranges") Range a) {
        assertTrue(a.contains(a));
    }

    @Property
    void rangeContainsIsTransitive(@ForAll("ranges") Range a, @ForAll("ranges") Range b, @ForAll("ranges") Range c) {
        if (a.contains(b) && b.contains(c)) {
            assertTrue(a.contains(c));
        }
    }
}
