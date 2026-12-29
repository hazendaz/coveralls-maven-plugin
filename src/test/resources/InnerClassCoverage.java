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
