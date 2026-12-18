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

import com.google.protobuf.Message;

import static com.google.common.base.Preconditions.checkNotNull;
import static io.spine.change.ChangePreconditions.checkNotEqual;
import static io.spine.protobuf.AnyPacker.pack;
import static io.spine.protobuf.AnyPacker.unpack;

/**
 * Utility class for working with {@code ValueMismatch}es for {@code Message} values.
 */
public final class MessageMismatch {

    /** Prevent instantiation of this utility class. */
    private MessageMismatch() {
    }

    /**
     * Creates a {@code ValueMismatch} for the case of discovering a non-default value,
     * when the default value was expected by a command.
     *
     * @param actual   the value discovered instead of the default value
     * @param newValue the new value requested in the command
     * @param version  the version of the entity in which the mismatch is discovered
     * @return new {@code ValueMismatch} instance
     */
    public static ValueMismatch expectedDefault(Message actual, Message newValue, int version) {
        checkNotNull(actual);
        checkNotNull(newValue);
        var expectedDefault = actual.getDefaultInstanceForType();
        return of(expectedDefault, actual, newValue, version);
    }

    /**
     * Creates a {@code ValueMismatch} for a command that wanted to <em>clear</em> a value,
     * but discovered that the field already has the default value.
     *
     * @param expected the value of the field that the command wanted to clear
     * @param version  the version of the entity in which the mismatch is discovered
     * @return new {@code ValueMismatch} instance
     */
    public static ValueMismatch expectedNotDefault(Message expected, int version) {
        checkNotNull(expected);
        var defaultValue = expected.getDefaultInstanceForType();
        return of(expected, defaultValue, defaultValue, version);
    }

    /**
     * Creates a {@code ValueMismatch} for a command that wanted to <em>change</em> a field value,
     * but discovered that the field has the default value.
     *
     * @param expected the value expected by the command
     * @param newValue the value the command wanted to set
     * @param version  the version of the entity in which the mismatch is discovered
     * @return new {@code ValueMismatch} instance
     */
    public static ValueMismatch expectedNotDefault(Message expected,
                                                   Message newValue,
                                                   int version) {
        checkNotNull(expected);
        checkNotNull(newValue);
        var defaultValue = expected.getDefaultInstanceForType();
        return of(expected, defaultValue, newValue, version);
    }

    /**
     * Creates a {@code ValueMismatch} for the case of discovering a value
     * different than expected by a command.
     *
     * @param expected the value expected by the command
     * @param actual   the value discovered instead of the expected value
     * @param newValue the new value requested in the command
     * @param version  the version of the entity in which the mismatch is discovered
     * @return new {@code ValueMismatch} instance
     */
    public static ValueMismatch unexpectedValue(Message expected, Message actual,
                                                Message newValue, int version) {
        checkNotNull(expected);
        checkNotNull(actual);
        checkNotNull(newValue);
        checkNotEqual(expected, actual);

        return of(expected, actual, newValue, version);
    }

    /**
     * Creates a new instance of {@code ValueMismatch} with the passed values.
     */
    private static ValueMismatch of(Message expected, Message actual,
                                    Message newValue, int version) {
        var result = ValueMismatch.newBuilder()
                .setExpected(pack(expected))
                .setActual(pack(actual))
                .setNewValue(pack(newValue))
                .setVersion(version)
                .build();
        return result;
    }

    /**
     * Obtains the expected value as a {@code Message} from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of
     *                          non-{@code Message} values
     */
    public static Message unpackExpected(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var any = mismatch.getExpected();
        var result = unpack(any);
        return result;
    }

    /**
     * Obtains the actual value as a {@code Message} from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of
     *                          non-{@code Message} values
     */
    public static Message unpackActual(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var any = mismatch.getActual();
        var result = unpack(any);
        return result;
    }

    /**
     * Obtains the new value as a {@code Message} from the passed mismatch.
     *
     * @throws RuntimeException if the passed instance represents a mismatch of
     *                          non-{@code Message} values
     */
    public static Message unpackNewValue(ValueMismatch mismatch) {
        checkNotNull(mismatch);
        var any = mismatch.getNewValue();
        var result = unpack(any);
        return result;
    }
}
