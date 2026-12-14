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
package org.eluder.coveralls.maven.plugin.source;

import java.io.IOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.eluder.coveralls.maven.plugin.util.TestIoUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.CleanupMode;
import org.junit.jupiter.api.io.TempDir;

/**
 * The Class UrlSourceLoaderTest.
 */
class UrlSourceLoaderTest {

    /** The folder. */
    @TempDir(cleanup = CleanupMode.ON_SUCCESS)
    public Path folder;

    /**
     * Instantiates a new url source loader test.
     */
    UrlSourceLoaderTest() {
    }

    /**
     * Missing source file from url.
     *
     * @throws IOException
     *             Signals that an I/O exception has occurred.
     */
    @Test
    void missingSourceFileFromUrl() throws IOException {
        final var sourceLoader = new UrlSourceLoader(this.folder.toUri().toURL(),
                URI.create("https://domainthatreallydoesnotexistsdfsmshjsfsj.com").toURL(), StandardCharsets.UTF_8);
        Assertions.assertNull(sourceLoader.load("Foo.java"));
    }

    /**
     * Load source from url.
     *
     * @throws IOException
     *             Signals that an I/O exception has occurred.
     */
    @Test
    void loadSourceFromUrl() throws IOException {
        final var scripts = Files.createDirectory(this.folder.resolve("scripts"));
        final var file = Files.createFile(scripts.resolve("file.coffee")).toFile();

        TestIoUtil.writeFileContent("math =\n  root:   Math.sqrt\n  square: square", file);

        final var fileName = "scripts/file.coffee";
        final var sourceUrl = this.folder.toUri().toURL();
        final var sourceLoader = new UrlSourceLoader(this.folder.toUri().toURL(), sourceUrl, StandardCharsets.UTF_8);
        final var source = sourceLoader.load(fileName);

        Assertions.assertEquals(fileName, source.getName());
        Assertions.assertEquals(
                "259AEA51FD9A0FB9529BDDDECDD3FCAE41BFA7C5C8C79555D61E4FB2910D08363814EC6C02DA1FBF6FF539DCEB7DC180B5043E980651049C24497BDA1CA47DAA",
                source.getDigest());
        Assertions.assertEquals(3, source.getCoverage().length);
    }

}
