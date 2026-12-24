import java.util.Arrays;

public class SortingTest extends TestCase {

    private int[] numbers;

    @Override
    protected void setUp() {
        numbers = new int[]{3, 1, 2};
    }

    @Override
    protected void executeTest() {

        Arrays.sort(numbers);

        assertTrue(
                Arrays.equals(numbers, new int[]{1, 2, 3}),
                "Sorting failed"
        );
    }
}
