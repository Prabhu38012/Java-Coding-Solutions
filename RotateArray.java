public class RotateArray {
    public void rotate(int[] numbers, int steps) {
        if (numbers.length < 2) {
            return;
        }

        int shift = Math.floorMod(steps, numbers.length);
        if (shift == 0) {
            return;
        }

        reverse(numbers, 0, numbers.length - 1);
        reverse(numbers, 0, shift - 1);
        reverse(numbers, shift, numbers.length - 1);
    }

    private void reverse(int[] numbers, int left, int right) {
        while (left < right) {
            int saved = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = saved;
            left++;
            right--;
        }
    }
}
