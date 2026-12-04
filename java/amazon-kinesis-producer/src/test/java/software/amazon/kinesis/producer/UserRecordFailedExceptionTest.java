/*
 * Copyright 2026 Amazon.com, Inc. or its affiliates.
 * Licensed under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package software.amazon.kinesis.producer;

import java.util.Arrays;
import java.util.Collections;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;

public class UserRecordFailedExceptionTest {
    @Test
    public void reportsTheLastAttemptsError() {
        Attempt first = new Attempt(0, 10, "Rate exceeded", "ThrottlingException", false);
        Attempt last = new Attempt(10, 5, "Record exceeded the stream size limit", "ValidationException", false);
        UserRecordResult result = new UserRecordResult(Arrays.asList(first, last), null, null, false);
        UserRecord record = new UserRecord();

        UserRecordFailedException failure = new UserRecordFailedException(result, record);

        assertEquals("Failed to put user record: ValidationException: Record exceeded the stream size limit",
                failure.getMessage());
        assertSame(result, failure.getResult());
        assertSame(record, failure.getUserRecord());
    }

    @Test
    public void reportsAnErrorCodeWithoutAnErrorMessage() {
        Attempt attempt = new Attempt(0, 10, null, "ValidationException", false);
        UserRecordResult result = new UserRecordResult(Collections.singletonList(attempt), null, null, false);

        assertEquals("Failed to put user record: ValidationException", new UserRecordFailedException(result).getMessage());
    }

    @Test
    public void reportsAnErrorMessageWithoutAnErrorCode() {
        Attempt attempt = new Attempt(0, 10, "Record exceeded the stream size limit", " ", false);
        UserRecordResult result = new UserRecordResult(Collections.singletonList(attempt), null, null, false);

        assertEquals("Failed to put user record: Record exceeded the stream size limit",
                new UserRecordFailedException(result).getMessage());
    }

    @Test
    public void reportsAGenericFailureWithoutAttemptDetails() {
        UserRecordResult empty = new UserRecordResult(Collections.emptyList(), null, null, false);
        UserRecordResult missing = new UserRecordResult(null, null, null, false);
        Attempt blank = new Attempt(0, 10, " ", "", false);
        UserRecordResult blankDetails = new UserRecordResult(Collections.singletonList(blank), null, null, false);

        for (UserRecordResult result : Arrays.asList(empty, missing, blankDetails, null)) {
            assertEquals("Failed to put user record", new UserRecordFailedException(result).getMessage());
        }
    }
}
