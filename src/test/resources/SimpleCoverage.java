package org.eluder.coverage.sample;

/**
 * The Class SimpleCoverage.
 */
public class SimpleCoverage {

    /**
     * Instantiates a new simple coverage.
     */
    public SimpleCoverage() {
    }

    /**
     * Checks if is tested.
     *
     * @return true, if successful
     */
    public boolean isTested() {
        return false;
    }

    /**
     * Never run.
     */
    public void neverRun() {
        System.out.println("oops");
    }

}
