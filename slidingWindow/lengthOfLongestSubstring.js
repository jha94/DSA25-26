const lengthOfLongestSubstring = (s) => {
  let left = 0;
  let seen = new Set();
  let maxLength = 0;
  for (let index = 0; index < s.length; index++) {
    while (seen.has(s[index])) {
      seen.delete(s[left]);
      left++;
    }
    seen.add(s[index]);
    maxLength = Math.max(maxLength, index - left + 1);
  }
  return maxLength;
};
lengthOfLongestSubstring("zxyzxyz");
