import org.example.TaxiFareCalculator;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class DecisionTableTesting {

    static Stream<Arguments> taxiTestCases() {
        return Stream.of(

                // ===== INVALID INPUT =====
                Arguments.of(0.5, 3, 0, true),   // km < 1
                Arguments.of(101, 3, 0, true),   // km > 100
                Arguments.of(10, 0, 0, true),    // people < 1
                Arguments.of(10, 6, 0, true),    // people > 5

                // ===== VALID INPUT =====

                // 1-10 km
                Arguments.of(5, 1, 75000, false),

                // 10-50 km
                Arguments.of(30, 1, 390000, false),

                // 50-100 km
                Arguments.of(80, 1, 930000, false),

                // thêm người
                Arguments.of(30, 2, 448500, false),
                Arguments.of(30, 3, 507000, false),
                Arguments.of(30, 5, 624000, false)
        );
    }

    @ParameterizedTest
    @MethodSource("taxiTestCases")
    public void testCalculateFare(double km, int people, Integer expectedFare, boolean expectException) {

        if (expectException) {
            assertThrows(IllegalArgumentException.class,
                    () -> TaxiFareCalculator.calculateFare(km, people));
        } else {

            int actualFare = TaxiFareCalculator.calculateFare(km, people);

            assertEquals(expectedFare, actualFare);
        }
    }
}