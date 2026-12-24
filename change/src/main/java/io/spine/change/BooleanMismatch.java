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
import com.google.protobuf.BoolValue;

import static com.google.common.base.Preconditions.checkNotNull;
import static io.spine.protobuf.AnyPacker.unpack;
import static io.spine.protobuf.TypeConverter.toAny;

/**
 * Utility class for working with {@code boolean} values in {@link ValueMismatch}es.
 */
public final class BooleanMismatch {

    /** Prevent instantiation of this utility class. */
    private BooleanMismatch() {
    }

    /**
     * Creates a {@code ValueMismatch} for the case when a command finds a false value instead of true.
     *
     * @param version the version of the entity in which the mismatch is discovered
     * @return new {@code ValueMismatch} instance
     */
    public static ValueMismatch expectedTrue(int version) {
        return of(true, false, false, version);
    }

    /**
     * Creates a {@code ValueMismatch} for the case when a command finds a true value instead of false.
     *
     * @param version the version of the entity in which the mismatch is discovered
     * @return new {@code ValueMismatch} instance
     */
    public static ValueMismatch expectedFalse(int version) {
        return of(false, true, true, version);
    }

    /**
     * Creates a {@code ValueMismatch} instance for a boolean attribute.
     *
     * @param expected the value expected by a command
     * @param actual   the value actual in an entity
     * @param newValue the value from a command, which we wanted to set instead of {@code expected}
     * @param version  the current version of the entity
     * @return new {@code ValueMismatch} instance
     */
    private static ValueMismatch of(boolean expected,
                                    boolean actual,
                                    boolean newValue,
                                    int version) {
        var builder = ValueMismatch.newBuilder()
                .setExpected(toAny(expected))
                .setActual(toAny(actual))
                .setNewValue(toAny(newValue))
                .setVersion(version);
        return builder.build();
    }

    private static boolean unpacked(Any any) {
        var unpacked = unpack(any, BoolValue.class);
        return unpacked.getValue();
    }

    /**
     * Obtains the expected boolean value from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of non-boolean values
     */
    public static boolean unpackExpected(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var expected = mismatch.getExpected();
        return unpacked(expected);
    }

    /**
     * Obtains the actual boolean value from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of non-boolean values
     */
    public static boolean unpackActual(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var actual = mismatch.getActual();
        return unpacked(actual);
    }

    /**
     * Obtains the new boolean value from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of non-boolean values
     */
    public static boolean unpackNewValue(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var newValue = mismatch.getNewValue();
        return unpacked(newValue);
    }
}
