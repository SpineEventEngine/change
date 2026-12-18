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
import com.google.protobuf.Int64Value;

import static com.google.common.base.Preconditions.checkNotNull;
import static io.spine.change.ChangePreconditions.checkNotNullOrEqual;
import static io.spine.protobuf.AnyPacker.unpack;
import static io.spine.protobuf.TypeConverter.toAny;

/**
 * Utility class for working with {@code long} values in {@link ValueMismatch}es.
 */
public final class LongMismatch {

    /** Prevent instantiation of this utility class. */
    private LongMismatch() {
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
    public static ValueMismatch expectedZero(long actual, long newValue, int version) {
        return of(0L, actual, newValue, version);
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
    public static ValueMismatch expectedNonZero(long expected, long newValue, int version) {
        return of(expected, 0L, newValue, version);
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
    public static ValueMismatch unexpectedValue(long expected, long actual,
                                                long newValue, int version) {
        checkNotNullOrEqual(expected, actual);
        return of(expected, actual, newValue, version);
    }

    /**
     * Creates a new instance of {@code ValueMismatch} with the passed values for a long attribute.
     */
    public static ValueMismatch of(long expected, long actual, long newValue, int version) {
        var builder = ValueMismatch.newBuilder()
                .setExpected(toAny(expected))
                .setActual(toAny(actual))
                .setNewValue(toAny(newValue))
                .setVersion(version);
        return builder.build();
    }

    private static long unpacked(Any any) {
        var unpacked = unpack(any, Int64Value.class);
        return unpacked.getValue();
    }

    /**
     * Obtains the expected long value from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of non-long values
     */
    public static long unpackExpected(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var expected = mismatch.getExpected();
        return unpacked(expected);
    }

    /**
     * Obtains the actual long value from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of non-long values
     */
    public static long unpackActual(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var actual = mismatch.getActual();
        return unpacked(actual);
    }

    /**
     * Obtains the new long value from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of non-long values
     */
    public static long unpackNewValue(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var newValue = mismatch.getNewValue();
        return unpacked(newValue);
    }
}
