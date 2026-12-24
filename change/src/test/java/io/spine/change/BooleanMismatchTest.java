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

import static io.spine.change.BooleanMismatch.expectedFalse;
import static io.spine.change.BooleanMismatch.expectedTrue;
import static io.spine.change.BooleanMismatch.unpackActual;
import static io.spine.change.BooleanMismatch.unpackExpected;
import static io.spine.change.BooleanMismatch.unpackNewValue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SuppressWarnings({"InnerClassMayBeStatic" /* JUnit nested classes cannot be static */,
                   "DuplicateStringLiteralInspection" /* A lot of similar test display names */})
@DisplayName("`BooleanMismatch` should")
class BooleanMismatchTest extends UtilityClassTest<BooleanMismatch> {

    private static final int VERSION = 2;

    BooleanMismatchTest() {
        super(BooleanMismatch.class);
    }

    @Nested
    @DisplayName("create `ValueMismatch` instance")
    class Create {

        @Test
        @DisplayName("for `expectedFalse` case")
        void forExpectedFalse() {
            var expected = false;
            var actual = true;
            var newValue = true;
            var mismatch = expectedFalse(VERSION);

            assertEquals(expected, unpackExpected(mismatch));
            assertEquals(actual, unpackActual(mismatch));
            assertEquals(newValue, unpackNewValue(mismatch));
            assertEquals(VERSION, mismatch.getVersion());
        }

        @Test
        @DisplayName("for `expectedTrue` case")
        void forExpectedTrue() {
            var expected = true;
            var actual = false;
            var newValue = false;
            var mismatch = expectedTrue(VERSION);

            assertEquals(expected, unpackExpected(mismatch));
            assertEquals(actual, unpackActual(mismatch));
            assertEquals(newValue, unpackNewValue(mismatch));
            assertEquals(VERSION, mismatch.getVersion());
        }
    }

    @Nested
    @DisplayName("if given non-boolean `ValueMismatch`, fail to unpack")
    class FailToUnpack {

        @Test
        @DisplayName("expected")
        void expectedWithWrongType() {
            var mismatch = IntMismatch.of(1, 2, 3, VERSION);
            assertThrows(RuntimeException.class, () -> BooleanMismatch.unpackExpected(mismatch));
        }

        @Test
        @DisplayName("actual boolean")
        void actualWithWrongType() {
            var mismatch = IntMismatch.of(1, 2, 3, VERSION);
            assertThrows(RuntimeException.class, () -> BooleanMismatch.unpackActual(mismatch));
        }

        @Test
        @DisplayName("new value")
        void newValueWithWrongType() {
            var mismatch = IntMismatch.of(1, 2, 3, VERSION);
            assertThrows(RuntimeException.class, () -> BooleanMismatch.unpackNewValue(mismatch));
        }
    }
}
