# Minimum Channel Switches

## Problem

Given two arrays `F` and `C`, representing programs available on two different channels, find the minimum number of channel switches required to watch all programs in increasing order of their values.

- Channel 1 contains elements of array `F`.
- Channel 2 contains elements of array `C`.
- Initially, the selected channel is Channel 1.
- Switch channels whenever the next selected element belongs to a different channel.

## Algorithm

1. Read the number of test cases `T`.
2. For each test case:
   - Read `N` and `M`.
   - Read arrays `F` and `C`.
3. Initialize:
   - `channel = 1`
   - `switches = 0`
   - `i = 0`, `j = 0`
4. Compare the current elements of both arrays.
5. If `F[i] < C[j]`:
   - Select the element from Channel 1.
   - If the current channel is not 1, switch to Channel 1 and increment `switches`.
   - Increment `i`.
6. Otherwise:
   - Select the element from Channel 2.
   - If the current channel is not 2, switch to Channel 2 and increment `switches`.
   - Increment `j`.
7. Continue until one array is completely traversed.
8. Print the total number of switches.
## Example

### Input
1
3 3
1 4 7
2 5 8

### Output
5

## Time Complexity

**O(N + M)** 

## Space Complexity

**O(N + M)**
