package com.java.demo.variations.variation_1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Quick Follow-Up Variation: What if duplicates must be ignored? |    O(N log N)     |     O(N)
 */
public class FourthLargestSorting {
    public static Optional<Integer> findFourthDistinctLargest(List<Integer> numbers) {
        if (numbers == null) {
            return Optional.empty();
        }

        return numbers.stream()
                .distinct()                          // Remove duplicate values
                .sorted(Comparator.reverseOrder())   // Sort highest to lowest
                .skip(3)                          // Skip top 3 distinct numbers
                .findFirst();                        // Grab the 4th (or empty if < 4 distinct)
    }










    public static void main(String[] args) {
        // Local record to hold each test case cleanly inside main
        record TestCase(String name, List<Integer> input, Optional<Integer> expected) {}

        var testCases = List.of(
                // --- Happy Scenarios (All Unique) ---
                new TestCase("Standard unsorted unique list", List.of(10, 4, 3, 50, 23, 90), Optional.of(10)),
                new TestCase("Sorted ascending", List.of(1, 2, 3, 4, 5, 6), Optional.of(3)),
                new TestCase("Sorted descending", List.of(100, 80, 60, 40, 20), Optional.of(40)),
                new TestCase("Exactly 4 distinct elements", List.of(7, 2, 9, 4), Optional.of(2)),

                // --- Duplicate-Specific Scenarios ---
                new TestCase("Duplicates in top values shift 4th distinct", List.of(50, 50, 40, 30, 20), Optional.of(20)),
                new TestCase("Heavy duplicates with 4 distinct values", List.of(5, 5, 4, 4, 3, 3, 2, 2), Optional.of(2)),
                new TestCase("More than 4 items, but only 3 distinct", List.of(10, 10, 20, 20, 30, 30), Optional.empty()),
                new TestCase("All identical elements", List.of(5, 5, 5, 5, 5), Optional.empty()),

                // --- Signs & Integer Boundaries ---
                new TestCase("Negative numbers with duplicates", List.of(-10, -2, -2, -50, -1, -5), Optional.of(-10)),
                new TestCase("Mix of negative, zero, positive", List.of(-100, 0, 50, 50, -1, 25, 10), Optional.of(0)),
                new TestCase("Contains MAX_VALUE and MIN_VALUE", List.of(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, 0, -1, 1), Optional.of(-1)),
                new TestCase("MIN_VALUE is the 4th distinct largest", List.of(10, 20, 30, Integer.MIN_VALUE), Optional.of(Integer.MIN_VALUE)),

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
            var inputList = (tc.input() == null) ? null : new ArrayList<>(tc.input());
            Optional<Integer> actual = findFourthDistinctLargest(inputList);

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
