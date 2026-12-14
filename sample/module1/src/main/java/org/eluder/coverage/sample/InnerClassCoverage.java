/*
 * The MIT License (MIT)
 *
 * Copyright (c) 2013 - 2023, Tapio Rautonen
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
package org.eluder.coverage.sample;

/**
 * The Class InnerClassCoverage.
 */
public class InnerClassCoverage {

    /**
     * Instantiates a new inner class coverage.
     */
    public InnerClassCoverage() {
    }

    /**
     * Anonymous.
     */
    public void anonymous() {
        InnerClass i = new InnerClass() {
            @Override
            public void run() {
                System.out.println("overridden");
            }
        };
        i.run();
    }

    /**
     * Delegate.
     *
     * @return true, if successful
     */
    public boolean delegate() {
        return new InnerClass().isInner();
    }

    /**
     * The Class InnerClass.
     */
    public static class InnerClass {

        /**
         * Instantiates a new inner class.
         */
        public InnerClass() {
        }

        /**
         * Checks if is inner.
         *
         * @return true, if successful
         */
        public boolean isInner() {
            return true;
        }

        /**
         * Run.
         */
        public void run() {
            System.out.println("run");
        }
    }

}
