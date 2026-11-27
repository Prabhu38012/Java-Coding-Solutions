import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] twoSum(int[] numbers, int target) {
        Map<Long, Integer> indexByNumber = new HashMap<>();

        for (int index = 0; index < numbers.length; index++) {
            long number = numbers[index];
            Integer matchingIndex = indexByNumber.get(target - number);

            if (matchingIndex != null) {
                return new int[] {matchingIndex, index};
            }

            indexByNumber.put(number, index);
        }

        throw new IllegalArgumentException("No two numbers add up to the target.");
    }
}
