# The Algorithmic Way: LeetCode Solutions in Java

Welcome to **The Algorithmic Way**! This repository contains clean, self-contained, and highly optimized Java solutions to 62 Capital One LeetCode problems. 

Each solution file contains:
- Detailed algorithmic explanations for both **Brute Force** and **Optimal** approaches at the top of the file as comments.
- **Time Complexity** and **Space Complexity** annotations for each method.
- A fully working `main` method with test cases, making every single class runnable independently.

---

## 📂 Project Structure

All solutions are organized into categories matching their data structures and algorithmic patterns:

```
src/
├── arrays/               # 19 Problems (Two Sum, Container With Most Water, Rotate Image, etc.)
├── strings/              # 12 Problems (Longest Substring, Longest Palindrome, Add Strings, etc.)
├── linkedlist/           # 1 Problem (Add Two Numbers)
├── trees/                # 1 Problem (Binary Tree Paths)
├── graphs/               # 5 Problems (Word Ladder, Number of Islands, Reconstruct Itinerary, etc.)
├── stack_queue/          # 4 Problems (Valid Parentheses, Simplify Path, Largest Rectangle, etc.)
├── math/                 # 7 Problems (Palindrome Number, Fizz Buzz, Minimum Time Diff, etc.)
├── dynamic_programming/  # 1 Problem (Remove Boxes)
├── design/               # 7 Problems (LRU Cache, Candy Crush, Design File System, etc.)
└── advanced/             # 6 Problems (N Computers, Segment Trees, Fenwick Trees, etc.)
```

---

## 🚀 How to Run Locally

Since every Java class contains its own `main` method and sample inputs, you can run them independently.

### 1. Compile all solutions
From the root directory, compile all source files into a `bin` folder:
```bash
mkdir -p bin
find src -name "*.java" | xargs javac -d bin
```

### 2. Run a specific solution
Run any program using its fully qualified class name:
```bash
java -cp bin arrays.Problem0001_TwoSum
java -cp bin design.Problem0146_LRUCache
java -cp bin graphs.Problem0200_NumberOfIslands
```

---

## 🛠️ Verification
All solutions have been fully compiled and validated with the Java compiler (`javac`) with no errors or warnings.

---

## 🏷️ Problem Directory Index

### Arrays
- [Problem0001_TwoSum.java](src/arrays/Problem0001_TwoSum.java)
- [Problem0011_ContainerWithMostWater.java](src/arrays/Problem0011_ContainerWithMostWater.java)
- [Problem0048_RotateImage.java](src/arrays/Problem0048_RotateImage.java)
- [Problem0054_SpiralMatrix.java](src/arrays/Problem0054_SpiralMatrix.java)
- [Problem0056_MergeIntervals.java](src/arrays/Problem0056_MergeIntervals.java)
- [Problem0075_SortColors.java](src/arrays/Problem0075_SortColors.java)
- [Problem0121_BestTimeToBuyAndSellStock.java](src/arrays/Problem0121_BestTimeToBuyAndSellStock.java)
- [Problem0128_LongestConsecutiveSequence.java](src/arrays/Problem0128_LongestConsecutiveSequence.java)
- [Problem0253_MeetingRoomsII.java](src/arrays/Problem0253_MeetingRoomsII.java)
- [Problem0435_NonOverlappingIntervals.java](src/arrays/Problem0435_NonOverlappingIntervals.java)
- [Problem0560_SubarraySumEqualsK.java](src/arrays/Problem0560_SubarraySumEqualsK.java)
- [Problem0896_MonotonicArray.java](src/arrays/Problem0896_MonotonicArray.java)
- [Problem0992_SubarraysWithKDifferentIntegers.java](src/arrays/Problem0992_SubarraysWithKDifferentIntegers.java)
- [Problem1052_GrumpyBookstoreOwner.java](src/arrays/Problem1052_GrumpyBookstoreOwner.java)
- [Problem1861_RotatingTheBox.java](src/arrays/Problem1861_RotatingTheBox.java)
- [Problem2021_BrightestPositionOnStreet.java](src/arrays/Problem2021_BrightestPositionOnStreet.java)
- [Problem2672_NumberOfAdjacentElementsWithSameColor.java](src/arrays/Problem2672_NumberOfAdjacentElementsWithSameColor.java)
- [Problem3034_NumberOfSubarraysThatMatchPatternI.java](src/arrays/Problem3034_NumberOfSubarraysThatMatchPatternI.java)
- [Problem3101_CountAlternatingSubarrays.java](src/arrays/Problem3101_CountAlternatingSubarrays.java)

### Strings
- [Problem0003_LongestSubstringWithoutRepeatingCharacters.java](src/strings/Problem0003_LongestSubstringWithoutRepeatingCharacters.java)
- [Problem0005_LongestPalindromicSubstring.java](src/strings/Problem0005_LongestPalindromicSubstring.java)
- [Problem0017_LetterCombinationsOfAPhoneNumber.java](src/strings/Problem0017_LetterCombinationsOfAPhoneNumber.java)
- [Problem0068_TextJustification.java](src/strings/Problem0068_TextJustification.java)
- [Problem0415_AddStrings.java](src/strings/Problem0415_AddStrings.java)
- [Problem0647_PalindromicSubstrings.java](src/strings/Problem0647_PalindromicSubstrings.java)
- [Problem2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget.java](src/strings/Problem2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget.java)
- [Problem2232_MinimizeResultByAddingParenthesesToExpression.java](src/strings/Problem2232_MinimizeResultByAddingParenthesesToExpression.java)
- [Problem3019_NumberOfChangingKeys.java](src/strings/Problem3019_NumberOfChangingKeys.java)
- [Problem3042_CountPrefixAndSuffixPairsI.java](src/strings/Problem3042_CountPrefixAndSuffixPairsI.java)
- [Problem3043_FindLengthOfLongestCommonPrefix.java](src/strings/Problem3043_FindLengthOfLongestCommonPrefix.java)
- [Problem3045_CountPrefixAndSuffixPairsII.java](src/strings/Problem3045_CountPrefixAndSuffixPairsII.java)

### Linked List
- [Problem0002_AddTwoNumbers.java](src/linkedlist/Problem0002_AddTwoNumbers.java)

### Trees
- [Problem0257_BinaryTreePaths.java](src/trees/Problem0257_BinaryTreePaths.java)

### Graphs
- [Problem0127_WordLadder.java](src/graphs/Problem0127_WordLadder.java)
- [Problem0200_NumberOfIslands.java](src/graphs/Problem0200_NumberOfIslands.java)
- [Problem0332_ReconstructItinerary.java](src/graphs/Problem0332_ReconstructItinerary.java)
- [Problem0733_FloodFill.java](src/graphs/Problem0733_FloodFill.java)
- [Problem1743_RestoreArrayFromAdjacentPairs.java](src/graphs/Problem1743_RestoreArrayFromAdjacentPairs.java)

### Stack & Queue
- [Problem0020_ValidParentheses.java](src/stack_queue/Problem0020_ValidParentheses.java)
- [Problem0071_SimplifyPath.java](src/stack_queue/Problem0071_SimplifyPath.java)
- [Problem0084_LargestRectangleInHistogram.java](src/stack_queue/Problem0084_LargestRectangleInHistogram.java)
- [Problem1438_LongestContinuousSubarrayWithAbsoluteDiff.java](src/stack_queue/Problem1438_LongestContinuousSubarrayWithAbsoluteDiff.java)

### Math
- [Problem0009_PalindromeNumber.java](src/math/Problem0009_PalindromeNumber.java)
- [Problem0412_FizzBuzz.java](src/math/Problem0412_FizzBuzz.java)
- [Problem0539_MinimumTimeDifference.java](src/math/Problem0539_MinimumTimeDifference.java)
- [Problem1390_FourDivisors.java](src/math/Problem1390_FourDivisors.java)
- [Problem1814_CountNicePairsInArray.java](src/math/Problem1814_CountNicePairsInArray.java)
- [Problem2169_CountOperationsToObtainZero.java](src/math/Problem2169_CountOperationsToObtainZero.java)
- [Problem2544_AlternatingDigitSum.java](src/math/Problem2544_AlternatingDigitSum.java)

### Dynamic Programming
- [Problem0546_RemoveBoxes.java](src/dynamic_programming/Problem0546_RemoveBoxes.java)

### Design
- [Problem0146_LRUCache.java](src/design/Problem0146_LRUCache.java)
- [Problem0723_CandyCrush.java](src/design/Problem0723_CandyCrush.java)
- [Problem1166_DesignFileSystem.java](src/design/Problem1166_DesignFileSystem.java)
- [Problem1865_FindingPairsWithCertainSum.java](src/design/Problem1865_FindingPairsWithCertainSum.java)
- [Problem2043_SimpleBankSystem.java](src/design/Problem2043_SimpleBankSystem.java)
- [Problem2502_DesignMemoryAllocator.java](src/design/Problem2502_DesignMemoryAllocator.java)
- [Problem3071_MinimumOperationsToWriteYOnGrid.java](src/design/Problem3071_MinimumOperationsToWriteYOnGrid.java)

### Advanced
- [Problem2141_MaximumRunningTimeOfNComputers.java](src/advanced/Problem2141_MaximumRunningTimeOfNComputers.java)
- [Problem2251_NumberOfFlowersInFullBloom.java](src/advanced/Problem2251_NumberOfFlowersInFullBloom.java)
- [Problem2768_NumberOfBlackBlocks.java](src/advanced/Problem2768_NumberOfBlackBlocks.java)
- [Problem2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraint.java](src/advanced/Problem2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraint.java)
- [Problem3072_DistributeElementsIntoTwoArraysII.java](src/advanced/Problem3072_DistributeElementsIntoTwoArraysII.java)
- [Problem3161_BlockPlacementQueries.java](src/advanced/Problem3161_BlockPlacementQueries.java)
