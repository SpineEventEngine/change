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
import io.spine.testing.UtilityClassTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.spine.change.ChangePreconditions.checkNewValueNotEmpty;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("`ChangePreconditions` utility should")
class ChangePreconditionsTest extends UtilityClassTest<ChangePreconditions> {

    ChangePreconditionsTest() {
        super(ChangePreconditions.class);
    }

    @Test
    @DisplayName("not accept empty `ByteString` value")
    void failOnEmptyByteString() {
        var str = ByteString.EMPTY;
        assertThrows(IllegalArgumentException.class, () -> checkNewValueNotEmpty(str));
    }

    @Test
    @DisplayName("not accept empty `String` value")
    void failOnEmptyString() {
        var str = "";
        assertThrows(IllegalArgumentException.class, () -> checkNewValueNotEmpty(str));
    }
}
