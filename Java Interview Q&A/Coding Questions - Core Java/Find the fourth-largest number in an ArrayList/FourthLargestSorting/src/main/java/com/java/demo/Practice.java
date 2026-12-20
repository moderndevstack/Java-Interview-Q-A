package com.java.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
/// # Find the fourth-largest number in an ArrayList
///
/// Given an `ArrayList<Integer>`, find and return the
/// **fourth-largest number** in the list.
///
/// **Interview tip:** Always clarify with the interviewer
/// whether duplicate values count separately or whether
/// the requirement is to find the fourth **distinct**
/// largest number.
///
/// ## Examples & Edge Cases
///
/// | Input ArrayList<Integer> | Sorted (Descending) | Expected Output | Notes |
/// |---|---|---|---|
/// | `[10, 4, 3, 50, 23, 90]` | `[90, 50, 23, 10, 4, 3]` | `Optional[10]` | Standard case |
/// | `[5, 5, 5, 5, 5]` | `[5, 5, 5, 5, 5]` | `Optional[5]` | Duplicates occupy separate positions |
/// | `[-10, -2, -50, -1, -5]` | `[-1, -2, -5, -10, -50]` | `Optional[-10]` | Negative numbers |
/// | `[12, 45, 7]` | `[45, 12, 7]` | `Optional.empty()` | Fewer than 4 elements |
/// | `[]` or `null` | — | `Optional.empty()` | Empty or null input |
///
/// **Important:** Avoid returning `-1` as an error code
/// because `-1` could be a valid fourth-largest number.
/// Use `Optional.empty()` when fewer than four elements exist.
///
/// ---

public class Practice {
    public static Optional<Integer> findFourthLargest(List<Integer> numbers) {
        // TODO: Practice it here
        return Optional.empty();
    }








    public static void main(String[] args) {
        // Local record to hold each test case cleanly inside main
        record TestCase(String name, List<Integer> input, Optional<Integer> expected) {}

        // Comprehensive suite covering happy paths, duplicates, boundaries, and edge cases
        var testCases = List.of(
                // --- Happy Scenarios ---
                new TestCase("Standard unsorted list", List.of(10, 4, 3, 50, 23, 90), Optional.of(10)),
                new TestCase("Sorted ascending", List.of(1, 2, 3, 4, 5, 6), Optional.of(3)),
                new TestCase("Sorted descending", List.of(100, 80, 60, 40, 20), Optional.of(40)),
                new TestCase("Exactly 4 elements", List.of(7, 2, 9, 4), Optional.of(2)),

                // --- Duplicates & Signs ---
                new TestCase("All identical elements", List.of(5, 5, 5, 5, 5), Optional.of(5)),
                new TestCase("Duplicate values in top 4", List.of(50, 50, 40, 30, 20), Optional.of(30)),
                new TestCase("All negative numbers", List.of(-10, -2, -50, -1, -5), Optional.of(-10)),
                new TestCase("Mix of negative, zero, positive", List.of(-100, 0, 50, -1, 25, 10), Optional.of(0)),

                // --- Integer Boundaries ---
                new TestCase("Contains MAX_VALUE and MIN_VALUE", List.of(Integer.MAX_VALUE, Integer.MIN_VALUE, 0, -1, 1), Optional.of(-1)),
                new TestCase("MIN_VALUE is the 4th largest", List.of(10, 20, 30, Integer.MIN_VALUE), Optional.of(Integer.MIN_VALUE)),

                // --- Edge Cases ---
                new TestCase("Fewer than 4 elements (3 items)", List.of(12, 45, 7), Optional.empty()),
                new TestCase("Single element list", List.of(42), Optional.empty()),
                new TestCase("Empty list", List.of(), Optional.empty()),
                new TestCase("Null list", null, Optional.empty())
        );

        int passedCount = 0;
        var failedDetails = new ArrayList<String>();

        // Execute every test case and record failures
        for (var tc : testCases) {
            // Wrap non-null inputs in ArrayList to match the ArrayList interview signature
            var inputList = (tc.input() == null) ? null : new ArrayList<>(tc.input());
            Optional<Integer> actual = findFourthLargest(inputList);

            if (actual.equals(tc.expected())) {
                passedCount++;
            } else {
                failedDetails.add(String.format(
                        "- [%s] Input: %s | Expected: %s, Actual: %s",
                        tc.name(), tc.input(), tc.expected(), actual
                ));
            }
        }

        // Print final score
        System.out.println("========================================");
        System.out.printf("Test Score: %d / %d passed%n", passedCount, testCases.size());
        System.out.println("========================================");

        // Print all failed cases, if any
        if (failedDetails.isEmpty()) {
            System.out.println("All test cases passed!");
        } else {
            System.out.println("Failed Test Cases:");
            failedDetails.forEach(System.out::println);
        }
    }
}
