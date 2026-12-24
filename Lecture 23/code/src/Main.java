public class Main {

    public static void main(String[] args) {

        TestCase[] tests = {
                new SortingTest(),
                new FileWriteTest()
        };

        for (TestCase test : tests) {
            test.run();
        }
    }
}
