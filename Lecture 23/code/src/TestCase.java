public abstract class TestCase {

    // Template Method: controls the complete test execution lifecycle.
    public final void run() {

        boolean passed = false;

        try {
            setUp();
            executeTest();
            passed = true;

        } catch (Exception | AssertionError e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            try {
                tearDown();
            } catch (Exception | AssertionError e) {
                passed = false;
                System.out.println("Cleanup failed: " + e.getMessage());
            }
        }

        reportResult(passed);
    }

    // Optional hook
    protected void setUp() throws Exception {
        // Default: Do nothing
    }

    // Mandatory operation: each test defines its own logic.
    protected abstract void executeTest() throws Exception;

    // Optional hook
    protected void tearDown() throws Exception {
        // Default: Do nothing
    }

    private void reportResult(boolean passed) {
        String testName = getClass().getSimpleName();

        System.out.println(testName + ": "
                + (passed ? "PASSED" : "FAILED"));
    }

    //verify
    protected final void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
