package org.eluder.coverage.sample;

/**
 * The Class PartialCoverage.
 */
public class PartialCoverage {

    /**
     * Instantiates a new partial coverage.
     */
    public PartialCoverage() {
    }

    /**
     * Partial.
     *
     * @param test the test
     */
    public void partial(boolean test) {
        if (test) {
            System.out.println("test");
        } else {
            System.out.println("not test");
        }
    }

}
