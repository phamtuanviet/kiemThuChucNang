import org.example.TaxiFareCalculator;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BoundaryValueTesting {

    static Stream<Arguments> boundaryTestCases() {
        return Stream.of(

                // Test Case trong bảng

                Arguments.of(1.0, 3, 19500),       // TC1
                Arguments.of(1.1, 3, 21450),       // TC2
                Arguments.of(99.9, 3, 1467700),    // TC3
                Arguments.of(100.0, 3, 1469000),   // TC4

                Arguments.of(50.0, 1, 630000),     // TC5
                Arguments.of(50.0, 2, 724500),     // TC6
                Arguments.of(50.0, 4, 913500),     // TC7
                Arguments.of(50.0, 5, 1008000),    // TC8
                Arguments.of(50.0, 3, 819000)      // TC9
        );
    }

    @ParameterizedTest
    @MethodSource("boundaryTestCases")
    public void testCalculateFare_BoundaryValues(double km, int people, int expectedFare) {

        int actualFare = TaxiFareCalculator.calculateFare(km, people);

        assertEquals(expectedFare, actualFare);
    }
}