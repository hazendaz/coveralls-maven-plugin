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
package org.eluder.coveralls.maven.plugin.validation;

import org.eluder.coveralls.maven.plugin.validation.ValidationError.Level;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * The Class ValidationErrorTest.
 */
class ValidationErrorTest {

    /**
     * Instantiates a new validation error test.
     */
    ValidationErrorTest() {
    }

    /**
     * Missing level.
     */
    @Test
    void missingLevel() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new ValidationError(null, "message"));
    }

    /**
     * Missing message.
     */
    @Test
    void missingMessage() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> new ValidationError(Level.ERROR, null));
    }

    /**
     * Test to string.
     */
    @Test
    void toStringVerification() {
        final var error = new ValidationError(Level.WARN, "message");
        Assertions.assertEquals("WARN: message", error.toString());
    }

}
