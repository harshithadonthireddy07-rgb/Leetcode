class Solution:
    def digitSum(self, s: str, k: int) -> str:
        while len(s) > k:
            result = []

            for start in range(0, len(s), k):
                group = s[start:start + k]
                digit_sum = sum(int(ch) for ch in group)
                result.append(str(digit_sum))

            s = "".join(result)

        return s