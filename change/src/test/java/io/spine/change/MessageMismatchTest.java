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

import com.google.protobuf.StringValue;
import io.spine.testing.UtilityClassTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static io.spine.change.MessageMismatch.expectedDefault;
import static io.spine.change.MessageMismatch.expectedNotDefault;
import static io.spine.change.MessageMismatch.unexpectedValue;
import static io.spine.change.MessageMismatch.unpackActual;
import static io.spine.change.MessageMismatch.unpackExpected;
import static io.spine.change.MessageMismatch.unpackNewValue;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("`MessageMismatch` should")
class MessageMismatchTest extends UtilityClassTest<MessageMismatch> {

    private static final StringValue EXPECTED = StringValue.of("expected_value");
    private static final StringValue ACTUAL = StringValue.of("actual-value");
    private static final StringValue NEW_VALUE = StringValue.of("new-value");
    private static final StringValue DEFAULT_VALUE = StringValue.getDefaultInstance();
    private static final int VERSION = 1;

    MessageMismatchTest() {
        super(MessageMismatch.class);
    }

    @Nested
    @DisplayName("create `ValueMismatch` instance")
    class Create {

        @Test
        @DisplayName("for expected default value")
        void forExpectedDefault() {
            var mismatch = expectedDefault(ACTUAL, NEW_VALUE, VERSION);

            assertEquals(DEFAULT_VALUE, unpackExpected(mismatch));
            assertEquals(ACTUAL, unpackActual(mismatch));
            assertEquals(NEW_VALUE, unpackNewValue(mismatch));
            assertEquals(VERSION, mismatch.getVersion());
        }

        @Test
        @DisplayName("for unexpected default when clearing")
        void forUnexpectedDefaultWhenClearing() {
            var mismatch = expectedNotDefault(EXPECTED, VERSION);

            assertEquals(EXPECTED, unpackExpected(mismatch));

            // Check that the actual value is default.
            assertEquals(DEFAULT_VALUE, unpackActual(mismatch));

            // Check that newValue has default value as the command intends to clear the field.
            assertEquals(DEFAULT_VALUE, unpackNewValue(mismatch));

            assertEquals(VERSION, mismatch.getVersion());
        }

        @Test
        @DisplayName("for unexpected default when changing")
        void forUnexpectedDefaultWhenChanging() {
            var mismatch = expectedNotDefault(EXPECTED, NEW_VALUE, VERSION);

            assertEquals(EXPECTED, unpackExpected(mismatch));

            // Check that the actual value is default.
            assertEquals(DEFAULT_VALUE, unpackActual(mismatch));

            assertEquals(NEW_VALUE, unpackNewValue(mismatch));
            assertEquals(VERSION, mismatch.getVersion());
        }

        @Test
        @DisplayName("for unexpected value")
        void forUnexpectedValue() {
            var mismatch = unexpectedValue(EXPECTED, ACTUAL, NEW_VALUE, VERSION);

            assertEquals(EXPECTED, unpackExpected(mismatch));
            assertEquals(ACTUAL, unpackActual(mismatch));
            assertEquals(NEW_VALUE, unpackNewValue(mismatch));
            assertEquals(VERSION, mismatch.getVersion());
        }
    }
}
