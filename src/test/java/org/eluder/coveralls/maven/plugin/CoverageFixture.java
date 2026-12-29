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

import java.util.List;

/**
 * The Class CoverageFixture.
 */
public final class CoverageFixture {

    /**
     * Source lengths include the empty line after the final newline. Keep line numbers in sync with the XML reports.
     */
    public static final List<List<String>> JAVA_FILES = List.of(
            List.of("org/eluder/coverage/sample/SimpleCoverage.java", "31", "11,20", "27,28", "", ""),
            List.of("org/eluder/coverage/sample/InnerClassCoverage.java", "65", "11,18,21,22,24,25,33,44,53", "60,61",
                    "", ""),
            List.of("org/eluder/coverage/sample/PartialCoverage.java", "28", "11,20,21,25", "23", "20", "20"));

    /** Integration tests also cover the else branch in PartialCoverage. */
    public static final List<List<String>> JAVA_FILES_IT = List.of(JAVA_FILES.get(0), JAVA_FILES.get(1),
            List.of("org/eluder/coverage/sample/PartialCoverage.java", "28", "11,20,21,23,25", "", "20", "20"));

    /** The java files clover. */
    public static final List<List<String>> JAVA_FILES_CLOVER = List.of(
            List.of("org/eluder/coverage/sample/SimpleCoverage.java", "31", "19,20", "26,27", "", ""),
            List.of("org/eluder/coverage/sample/InnerClassCoverage.java", "65", "17,18,19,21,24,32,33,52,53", "59,60",
                    "", ""),
            List.of("org/eluder/coverage/sample/PartialCoverage.java", "28", "19,20,21,23", "", "20", "20"));

    /** The javascript files. */
    public static final List<List<String>> JAVASCRIPT_FILES = List.of(
            List.of("Localization.js", "18", "1,2,4,5,9,13", "6,10", "", ""),
            List.of("Components.js", "5", "1,2", "", "", ""));

    /**
     * Gets the total lines.
     *
     * @param fixture
     *            the fixture
     *
     * @return the total lines
     */
    public static int getTotalLines(List<List<String>> fixture) {
        var lines = 0;
        for (final List<String> file : fixture) {
            lines += Integer.parseInt(file.get(1));
        }
        return lines;
    }

    /**
     * Gets the total files.
     *
     * @param fixture
     *            the fixture
     *
     * @return the total files
     */
    public static int getTotalFiles(List<List<String>> fixture) {
        return fixture.size();
    }

    /**
     * Instantiates a new coverage fixture.
     */
    private CoverageFixture() {
        // hide constructor
    }

}
