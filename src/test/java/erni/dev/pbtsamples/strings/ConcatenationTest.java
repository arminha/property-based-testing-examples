package erni.dev.pbtsamples.strings;

import net.jqwik.api.AfterFailureMode;
import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.Report;
import net.jqwik.api.Reporting;
import net.jqwik.api.constraints.AlphaChars;
import net.jqwik.api.constraints.Chars;
import net.jqwik.api.constraints.NumericChars;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ConcatenationTest {

    String concat(List<String> strings) {
        return String.join("", strings);
    }

    @Property
    void lengthOfConcatenatedStringIsTheSumOfTheLengthOfTheParts(@ForAll List<String> strings) {
        int sumOfLengths = strings.stream().mapToInt(String::length).sum();

        var result = concat(strings);

        assertEquals(sumOfLengths, result.length());
    }

    String concat2(List<String> strings) {
        return String.join("", strings)
                .replace("我", "I")
                .replace("你", "U");
    }

    //@Report(Reporting.FALSIFIED)
    @Property(afterFailure = AfterFailureMode.RANDOM_SEED)
    void concatenatedStringContainsEachPart(@ForAll List<String> strings) {
        var result = concat2(strings);

        for (String string : strings) {
            assertThat(result).contains(string);
        }
    }

    @Report(Reporting.GENERATED)
    @Property
    void concatenatedStringContainsEachPartForAlphaNumericChars(@ForAll List<@AlphaChars @NumericChars @Chars({'.', ' ', ','}) String> strings) {
        var result = concat2(strings);

        for (String string : strings) {
            assertThat(result).contains(string);
        }
    }
}
