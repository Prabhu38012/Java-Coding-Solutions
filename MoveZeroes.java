public class MoveZeroes {
    public void moveZeroes(int[] numbers) {
        int nextPosition = 0;

        for (int number : numbers) {
            if (number != 0) {
                numbers[nextPosition] = number;
                nextPosition++;
            }
        }

        while (nextPosition < numbers.length) {
            numbers[nextPosition] = 0;
            nextPosition++;
        }
    }
}
