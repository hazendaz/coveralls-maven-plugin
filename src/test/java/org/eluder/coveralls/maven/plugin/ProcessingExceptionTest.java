/*
 * The MIT License (MIT)
 *
 * Copyright (c) 2013-2026 The Coveralls Maven Plugin Project Contributors:
 *     https://github.com/hazendaz/coveralls-maven-plugin/graphs/contributors
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package org.eluder.coveralls.maven.plugin;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * The Class ProcessingExceptionTest.
 */
class ProcessingExceptionTest {

    /** The Constant MESSAGE. */
    static final String MESSAGE = "message";

    /**
     * Instantiates a new processing exception test.
     */
    ProcessingExceptionTest() {
    }

    /**
     * Exception.
     */
    @Test
    void exception() {
        final var exception = new ProcessingException();
        Assertions.assertNull(exception.getMessage());
        Assertions.assertNull(exception.getCause());
    }

    /**
     * Exception with message.
     */
    @Test
    void exceptionWithMessage() {
        final var exception = new ProcessingException(ProcessingExceptionTest.MESSAGE);
        Assertions.assertEquals(ProcessingExceptionTest.MESSAGE, exception.getMessage());
        Assertions.assertNull(exception.getCause());
    }

    /**
     * Exception with cause.
     */
    @Test
    void exceptionWithCause() {
        final var cause = new RuntimeException("cause message");
        final var exception = new ProcessingException(cause);
        Assertions.assertEquals(cause.toString(), exception.getMessage());
        Assertions.assertSame(cause, exception.getCause());
    }

    /**
     * Exception with message and cause.
     */
    @Test
    void exceptionWithMessageAndCause() {
        final var cause = new RuntimeException("cause message");
        final var exception = new ProcessingException(ProcessingExceptionTest.MESSAGE, cause);
        Assertions.assertEquals(ProcessingExceptionTest.MESSAGE, exception.getMessage());
        Assertions.assertSame(cause, exception.getCause());
    }

}
