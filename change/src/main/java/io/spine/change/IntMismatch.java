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

import com.google.protobuf.Any;
import com.google.protobuf.Int32Value;

import static com.google.common.base.Preconditions.checkNotNull;
import static io.spine.change.ChangePreconditions.checkNotNullOrEqual;
import static io.spine.protobuf.AnyPacker.unpack;
import static io.spine.protobuf.TypeConverter.toAny;

/**
 * Utility class for working with {@code int} values in {@link ValueMismatch}es.
 */
public final class IntMismatch {

    /** Prevent instantiation of this utility class. */
    private IntMismatch() {
    }

    /**
     * Creates a {@code ValueMismatch} for the case of discovering a non-zero value,
     * when a zero amount was expected by a command.
     *
     * @param actual   the value discovered instead of zero
     * @param newValue the new value requested in the command
     * @param version  the version of the entity in which the mismatch is discovered
     * @return new {@code ValueMismatch} instance
     */
    public static ValueMismatch expectedZero(int actual, int newValue, int version) {
        return of(0, actual, newValue, version);
    }

    /**
     * Creates a {@code ValueMismatch} for the case of discovering a zero value,
     * when a non-zero amount was expected by a command.
     *
     * @param expected the value of the field that the command wanted to clear
     * @param newValue the new value requested in the command
     * @param version  the version of the entity in which the mismatch is discovered
     * @return new {@code ValueMismatch} instance
     */
    public static ValueMismatch expectedNonZero(int expected, int newValue, int version) {
        return of(expected, 0, newValue, version);
    }

    /**
     * Creates a {@code ValueMismatch} for the case of discovering a value
     * different than expected by a command.
     *
     * @param expected the value expected by the command
     * @param actual   the value discovered instead of the expected string
     * @param newValue the new value requested in the command
     * @param version  the version of the entity in which the mismatch is discovered
     * @return new {@code ValueMismatch} instance
     */
    public static ValueMismatch unexpectedValue(int expected, int actual,
                                                int newValue, int version) {
        checkNotNullOrEqual(expected, actual);
        return of(expected, actual, newValue, version);
    }

    /**
     * Creates a new instance of {@code ValueMismatch} with the passed values
     * for an integer attribute.
     */
    public static ValueMismatch of(int expected, int actual, int newValue, int version) {
        var builder = ValueMismatch.newBuilder()
                .setExpected(toAny(expected))
                .setActual(toAny(actual))
                .setNewValue(toAny(newValue))
                .setVersion(version);
        return builder.build();
    }

    private static int unpacked(Any any) {
        var unpacked = unpack(any, Int32Value.class);
        return unpacked.getValue();
    }

    /**
     * Obtains the expected int value from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of non-int values
     */
    public static int unpackExpected(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var expected = mismatch.getExpected();
        return unpacked(expected);
    }

    /**
     * Obtains the actual int value from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of non-int values
     */
    public static int unpackActual(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var actual = mismatch.getActual();
        return unpacked(actual);
    }

    /**
     * Obtains the new int value from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of non-int values
     */
    public static int unpackNewValue(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var newValue = mismatch.getNewValue();
        return unpacked(newValue);
    }
}
