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
import com.google.protobuf.Timestamp;

import static com.google.common.base.Preconditions.checkNotNull;
import static io.spine.change.ChangePreconditions.checkNewValueNotEmpty;
import static io.spine.change.ChangePreconditions.checkNotEqual;

/**
 * Utility class for working with field changes.
 */
/* ... because we want one utility class for all the Changes classes. */
public final class Changes {

    /** Prevent instantiation of this utility class. */
    private Changes() {
    }

    /**
     * Creates {@link StringChange} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static StringChange of(String previousValue, String newValue) {
        checkNotNull(previousValue);
        checkNotNull(newValue);
        checkNewValueNotEmpty(newValue);
        checkNotEqual(previousValue, newValue);

        var result = StringChange.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link TimestampChange} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static TimestampChange of(Timestamp previousValue, Timestamp newValue) {
        checkNotNull(previousValue);
        checkNotNull(newValue);
        checkNotEqual(previousValue, newValue);

        var result = TimestampChange.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link DoubleChange} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static DoubleChange of(double previousValue, double newValue) {
        checkNotEqual(previousValue, newValue);

        var result = DoubleChange.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link FloatChange} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static FloatChange of(float previousValue, float newValue) {
        checkNotEqual(previousValue, newValue);

        var result = FloatChange.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link Int32Change} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static Int32Change ofInt32(int previousValue, int newValue) {
        checkNotEqual(previousValue, newValue);

        var result = Int32Change.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link Int64Change} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static Int64Change ofInt64(long previousValue, long newValue) {
        checkNotEqual(previousValue, newValue);

        var result = Int64Change.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link UInt32Change} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static UInt32Change ofUInt32(int previousValue, int newValue) {
        checkNotEqual(previousValue, newValue);

        var result = UInt32Change.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link UInt64Change} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static UInt64Change ofUInt64(long previousValue, long newValue) {
        checkNotEqual(previousValue, newValue);

        var result = UInt64Change.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link SInt32Change} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static SInt32Change ofSInt32(int previousValue, int newValue) {
        checkNotEqual(previousValue, newValue);

        var result = SInt32Change.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link SInt64Change} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static SInt64Change ofSInt64(long previousValue, long newValue) {
        checkNotEqual(previousValue, newValue);

        var result = SInt64Change.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link Fixed32Change} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static Fixed32Change ofFixed32(int previousValue, int newValue) {
        checkNotEqual(previousValue, newValue);

        var result = Fixed32Change.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link Fixed64Change} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static Fixed64Change ofFixed64(long previousValue, long newValue) {
        checkNotEqual(previousValue, newValue);

        var result = Fixed64Change.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link Sfixed32Change} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static Sfixed32Change ofSfixed32(int previousValue, int newValue) {
        checkNotEqual(previousValue, newValue);

        var result = Sfixed32Change.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link Sfixed64Change} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static Sfixed64Change ofSfixed64(long previousValue, long newValue) {
        checkNotEqual(previousValue, newValue);

        var result = Sfixed64Change.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link BytesChange} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static BytesChange of(ByteString previousValue, ByteString newValue) {
        checkNotNull(previousValue);
        checkNotNull(newValue);
        checkNotEqual(previousValue, newValue);

        var result = BytesChange.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }

    /**
     * Creates {@link BooleanChange} object for the passed previous and new field values.
     *
     * <p>Passed values cannot be equal.
     */
    public static BooleanChange of(boolean previousValue, boolean newValue) {
        checkNotEqual(previousValue, newValue);

        var result = BooleanChange.newBuilder()
                .setPreviousValue(previousValue)
                .setNewValue(newValue)
                .build();
        return result;
    }
}
