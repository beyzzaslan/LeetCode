# 0001 - Two Sum

## Problem

Given an array of integers `nums` and an integer `target`, return the indices of the two numbers such that they add up to `target`.

- Exactly one solution exists.
- You may not use the same element twice.
- Return the answer in any order.

---

## Example

Input:
nums = [2,7,11,15]  
target = 9  

Output:
[0,1]

Explanation:
nums[0] + nums[1] = 9

---

## Approach 1: Brute Force

Loop through each element and check all remaining elements.

Time Complexity: O(n²)  
Space Complexity: O(1)

---

## Approach 2: HashMap (Optimized)

Store previously seen numbers in a HashMap.

For each element:
- Compute complement = target - current number
- If complement exists in the map, return indices
- Otherwise store the current number and index

Time Complexity: O(n)  
Space Complexity: O(n)

---

## Concepts

- Arrays
- HashMap
- Complement pattern
- Time complexity optimization

---

## Language

Java
