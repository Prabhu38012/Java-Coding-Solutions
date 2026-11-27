# Java Coding Solutions

Five Java reference solutions for LeetCode practice. Each problem has its own class and uses only the Java standard library.

| Problem | Approach | Time | Extra space |
| --- | --- | --- | --- |
| [Two Sum](TwoSum.java) | Store each number's index in a hash map and look up its complement. | O(n) average | O(n) |
| [Missing Number](MissingNumber.java) | Subtract the actual total from the expected total for the range 0 through n. | O(n) | O(1) |
| [Rotate Array](RotateArray.java) | Reverse the full array, then reverse the two portions around the rotation point. | O(n) | O(1) |
| [Move Zeroes](MoveZeroes.java) | Write nonzero values in order, then fill the remaining positions with zeroes. | O(n) | O(1) |
| [Valid Palindrome](ValidPalindrome.java) | Compare characters from both ends while ignoring punctuation, spaces, and case. | O(n) | O(1) |

Compile the classes from the repository root with a JDK.

```sh
javac *.java
```

To try a solution on LeetCode, copy its method into the provided `Solution` class. Include the imports for Two Sum and the `reverse` helper for Rotate Array.
