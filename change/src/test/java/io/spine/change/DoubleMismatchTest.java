/*
 * Copyright 2026 CodeMatters, Lda.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file
 * except in compliance with the License. You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under
 * the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 * either express or implied. See the License for the specific language governing permissions
 * and limitations under the License.
 */

package io.spine.change;

import io.spine.testing.UtilityClassTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static io.spine.change.BooleanMismatch.expectedTrue;
import static io.spine.change.DoubleMismatch.expectedNonZero;
import static io.spine.change.DoubleMismatch.expectedZero;
import static io.spine.change.DoubleMismatch.unexpectedValue;
import static io.spine.change.DoubleMismatch.unpackActual;
import static io.spine.change.DoubleMismatch.unpackExpected;
import static io.spine.change.DoubleMismatch.unpackNewValue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("`DoubleMismatch` should")
class DoubleMismatchTest extends UtilityClassTest<DoubleMismatch> {

    private static final int VERSION = 100;
    private static final double EXPECTED = 18.39;
    private static final double ACTUAL = 19.01;
    private static final double NEW_VALUE = 14.52;
    private static final double DELTA = 0.01;

    DoubleMismatchTest() {
        super(DoubleMismatch.class);
    }

    @Nested
    @DisplayName("create `ValueMismatch` instance")
    class Create {

        @Test
        @DisplayName("from given double values")
        void withDoubles() {
            var mismatch = DoubleMismatch.of(EXPECTED, ACTUAL, NEW_VALUE, VERSION);

            assertEquals(EXPECTED, unpackExpected(mismatch), DELTA);
            assertEquals(ACTUAL, unpackActual(mismatch), DELTA);
            assertEquals(NEW_VALUE, unpackNewValue(mismatch), DELTA);
            assertEquals(VERSION, mismatch.getVersion());
        }

        @Test
        @DisplayName("for expected zero amount")
        void forExpectedZero() {
            var expected = 0.0;
            var mismatch = expectedZero(ACTUAL, NEW_VALUE, VERSION);

            assertEquals(expected, unpackExpected(mismatch), DELTA);
            assertEquals(ACTUAL, unpackActual(mismatch), DELTA);
            assertEquals(NEW_VALUE, unpackNewValue(mismatch), DELTA);
            assertEquals(VERSION, mismatch.getVersion());
        }

        @Test
        @DisplayName("for expected non-zero amount")
        void forExpectedNonZero() {
            var actual = 0.0;
            var mismatch = expectedNonZero(EXPECTED, NEW_VALUE, VERSION);

            assertEquals(EXPECTED, unpackExpected(mismatch), DELTA);
            assertEquals(actual, unpackActual(mismatch), DELTA);
            assertEquals(NEW_VALUE, unpackNewValue(mismatch), DELTA);
            assertEquals(VERSION, mismatch.getVersion());
        }

        @SuppressWarnings("Duplicates") // Common test case for different Mismatches.
        @Test
        @DisplayName("for unexpected double value")
        void forUnexpectedDouble() {
            var mismatch = unexpectedValue(EXPECTED, ACTUAL, NEW_VALUE, VERSION);

            assertEquals(EXPECTED, unpackExpected(mismatch), DELTA);
            assertEquals(ACTUAL, unpackActual(mismatch), DELTA);
            assertEquals(NEW_VALUE, unpackNewValue(mismatch), DELTA);
            assertEquals(VERSION, mismatch.getVersion());
        }
    }

    @Test
    @DisplayName("not accept same expected and actual values")
    void notAcceptSameExpectedAndActual() {
        var value = 19.19;
        assertThrows(IllegalArgumentException.class,
                     () -> unexpectedValue(value, value, NEW_VALUE, VERSION));
    }

    @Nested
    @DisplayName("if given non-double ValueMismatch, fail to unpack")
    class FailToUnpack {

        @Test
        @DisplayName("expected")
        void expectedWithWrongType() {
            var mismatch = expectedTrue(VERSION);
            assertThrows(RuntimeException.class, () -> unpackExpected(mismatch));
        }

        @Test
        @DisplayName("actual double")
        void actualWithWrongType() {
            var mismatch = expectedTrue(VERSION);
            assertThrows(RuntimeException.class, () -> unpackActual(mismatch));
        }

        @Test
        @DisplayName("new value")
        void newValueWithWrongType() {
            var mismatch = expectedTrue(VERSION);
            assertThrows(RuntimeException.class, () -> unpackNewValue(mismatch));
        }
    }
}
