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

import com.google.protobuf.ByteString;

import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkNotNull;

/**
 * Checking of parameters for working with changes.
 */
@SuppressWarnings("OverloadedMethodsWithSameNumberOfParameters")
final class ChangePreconditions {

    private static final String NEW_VALUE_CANNOT_BE_EMPTY =
            "newValue cannot be empty";

    private static final String VALUES_CANNOT_BE_EQUAL =
            "newValue cannot be equal to previousValue";

    private static final String ERR_CANNOT_BE_EQUAL =
            "`expected` and `actual` cannot be equal in ValueMismatch";

    /** Prevent instantiation of this utility class. */
    private ChangePreconditions() {
    }

    /**
     * Ensures that parameters are not equal.
     *
     * @throws IllegalArgumentException in case if values are equal
     */
    static void checkNotEqual(int previousValue, int newValue) {
        checkArgument(newValue != previousValue, VALUES_CANNOT_BE_EQUAL);
    }

    /**
     * Ensures that parameters are not equal.
     *
     * @throws IllegalArgumentException in case if values are equal
     */
    static void checkNotEqual(long previousValue, long newValue) {
        checkArgument(newValue != previousValue, VALUES_CANNOT_BE_EQUAL);
    }

    /**
     * Ensures that parameters are not equal.
     *
     * @throws IllegalArgumentException in case if values are equal
     */
    static void checkNotEqual(float previousValue, float newValue) {
        checkArgument(Float.compare(newValue, previousValue) != 0,
                      VALUES_CANNOT_BE_EQUAL);
    }

    /**
     * Ensures that parameters are not equal.
     *
     * @throws IllegalArgumentException in case if values are equal
     */
    static void checkNotEqual(double previousValue, double newValue) {
        checkArgument(Double.compare(newValue, previousValue) != 0,
                      VALUES_CANNOT_BE_EQUAL);
    }

    /**
     * Ensures that parameters are not equal.
     *
     * @throws IllegalArgumentException in case if values are equal
     */
    static <T> void checkNotEqual(T previousValue, T newValue) {
        checkNotNull(previousValue);
        checkNotNull(newValue);
        checkArgument(!newValue.equals(previousValue), VALUES_CANNOT_BE_EQUAL);
    }

    /**
     * Ensures that parameter size is more than 0.
     *
     * @throws IllegalArgumentException in case if parameter is empty
     */
    static void checkNewValueNotEmpty(ByteString newValue) {
        checkNotNull(newValue);
        checkArgument(!newValue.isEmpty(), NEW_VALUE_CANNOT_BE_EMPTY);
    }

    /**
     * Ensures that parameter size is more than 0.
     *
     * @throws IllegalArgumentException in case if parameter is empty
     */
    static void checkNewValueNotEmpty(String newValue) {
        checkNotNull(newValue);
        checkArgument(!newValue.isEmpty(), NEW_VALUE_CANNOT_BE_EMPTY);
    }

    static void checkNotNullOrEqual(Object expected, Object actual) {
        checkNotNull(expected);
        checkNotNull(actual);
        checkArgument(!expected.equals(actual), ERR_CANNOT_BE_EQUAL);
    }
}
