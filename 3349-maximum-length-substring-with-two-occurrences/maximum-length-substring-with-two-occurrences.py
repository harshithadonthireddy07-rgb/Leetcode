class Solution:
    def maximumLengthSubstring(self, s: str) -> int:
        counts = {}
        left = 0
        best = 0

        for right, char in enumerate(s):
            counts[char] = counts.get(char, 0) + 1

            while counts[char] > 2:
                left_char = s[left]
                counts[left_char] -= 1
                left += 1

            best = max(best, right - left + 1)

        return best