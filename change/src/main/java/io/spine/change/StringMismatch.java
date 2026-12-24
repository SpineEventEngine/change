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
import com.google.protobuf.StringValue;

import static com.google.common.base.Preconditions.checkNotNull;
import static io.spine.change.ChangePreconditions.checkNotEqual;
import static io.spine.protobuf.AnyPacker.unpack;
import static io.spine.protobuf.TypeConverter.toAny;

/**
 * Utility class for working with string values in ValueMismatches.
 */
public final class StringMismatch {

    /** Prevent instantiation of this utility class. */
    private StringMismatch() {
    }

    /**
     * Creates a {@code ValueMismatch} for the case of discovering a non-empty value,
     * when an empty string was expected by a command.
     *
     * @param actual   the value discovered instead of the empty string
     * @param newValue the new value requested in the command
     * @param version  the version of the entity in which the mismatch is discovered
     * @return new {@code ValueMismatch} instance
     */
    public static ValueMismatch expectedEmpty(String actual, String newValue, int version) {
        checkNotNull(actual);
        checkNotNull(newValue);
        return of("", actual, newValue, version);
    }

    /**
     * Creates a {@code ValueMismatch} for a command that wanted to clear a string value,
     * but discovered that the field is already empty.
     *
     * @param expected the value of the field that the command wanted to clear
     * @param version  the version of the entity in which the mismatch is discovered
     * @return new ValueMismatch instance
     */
    public static ValueMismatch expectedNotEmpty(String expected, int version) {
        checkNotNull(expected);
        return of(expected, "", "", version);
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
    public static ValueMismatch unexpectedValue(String expected, String actual,
                                                String newValue, int version) {
        checkNotNull(expected);
        checkNotNull(actual);
        checkNotNull(newValue);
        checkNotEqual(expected, actual);

        return of(expected, actual, newValue, version);
    }

    /**
     * Creates a new instance of {@code ValueMismatch} with the passed values.
     */
    private static ValueMismatch of(String expected, String actual, String newValue, int version) {
        var builder = ValueMismatch.newBuilder()
                .setExpected(toAny(expected))
                .setActual(toAny(actual))
                .setNewValue(toAny(newValue))
                .setVersion(version);
        return builder.build();
    }

    private static String unpacked(Any any) {
        var unpacked = unpack(any, StringValue.class);
        return unpacked.getValue();
    }

    /**
     * Obtains the expected string from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of non-string values
     */
    public static String unpackExpected(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var expected = mismatch.getExpected();
        return unpacked(expected);
    }

    /**
     * Obtains the actual string from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of non-string values
     */
    public static String unpackActual(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var actual = mismatch.getActual();
        return unpacked(actual);
    }

    /**
     * Obtains the new value string from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of non-string values
     */
    public static String unpackNewValue(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var newValue = mismatch.getNewValue();
        return unpacked(newValue);
    }
}
