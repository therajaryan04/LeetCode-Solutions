class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> ans = new ArrayList<>();
        int len = words[0].length();
        int total = words.length;

        // how many times each word is needed
        Map<String, Integer> need = new HashMap<>();
        for (String w : words) {
            need.put(w, need.getOrDefault(w, 0) + 1);
        }

        // a match can start at any offset from 0 to len - 1
        for (int i = 0; i < len; i++) {
            Map<String, Integer> seen = new HashMap<>();
            int left = i;
            int count = 0;

            for (int right = i; right + len <= s.length(); right += len) {
                String word = s.substring(right, right + len);

                // not one of our words, so start fresh after it
                if (!need.containsKey(word)) {
                    seen.clear();
                    count = 0;
                    left = right + len;
                    continue;
                }

                seen.put(word, seen.getOrDefault(word, 0) + 1);
                count++;

                // too many of this word, shrink from the left
                while (seen.get(word) > need.get(word)) {
                    String first = s.substring(left, left + len);
                    seen.put(first, seen.get(first) - 1);
                    left += len;
                    count--;
                }

                if (count == total) {
                    ans.add(left);
                }
            }
        }

        return ans;
    }
}