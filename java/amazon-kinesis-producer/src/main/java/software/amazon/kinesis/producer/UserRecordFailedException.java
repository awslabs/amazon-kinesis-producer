/*
 * Copyright 2019 Amazon.com, Inc. or its affiliates.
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

import java.util.List;
import java.util.StringJoiner;

import org.apache.commons.lang3.StringUtils;

/**
 * The exception thrown when the max attempts to put a UserRecord into Kinesis is exhausted and the result is not
 * successful. The message includes the final attempt's error code and message when available.
 */
public class UserRecordFailedException extends KinesisProducerException {
    private static final long serialVersionUID = 3168271192277927600L;

    private UserRecordResult result;
    
    public UserRecordFailedException(UserRecordResult result, UserRecord userRecord) {
        super(failureMessage(result), userRecord);
        this.result = result;
    }

    public UserRecordFailedException(UserRecordResult result) {
        this(result, null);
    }

    public UserRecordResult getResult() {
        return result;
    }

    private static String failureMessage(UserRecordResult result) {
        StringJoiner message = new StringJoiner(": ").add("Failed to put user record");
        List<Attempt> attempts = result == null ? null : result.getAttempts();
        if (attempts != null && !attempts.isEmpty()) {
            Attempt lastAttempt = attempts.get(attempts.size() - 1);
            if (lastAttempt != null) {
                if (StringUtils.isNotBlank(lastAttempt.getErrorCode())) {
                    message.add(lastAttempt.getErrorCode());
                }
                if (StringUtils.isNotBlank(lastAttempt.getErrorMessage())) {
                    message.add(lastAttempt.getErrorMessage());
                }
            }
        }
        return message.toString();
    }
}
