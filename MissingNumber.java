public class MissingNumber {
    public int missingNumber(int[] numbers) {
        long difference = numbers.length;

        for (int index = 0; index < numbers.length; index++) {
            difference += index;
            difference -= numbers[index];
        }

        return (int) difference;
    }
}
