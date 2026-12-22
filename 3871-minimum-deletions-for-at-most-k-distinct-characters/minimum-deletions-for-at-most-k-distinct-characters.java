
import java.util.Arrays;

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int distinct = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                distinct++;
            }
        }

        if (distinct <= k) {
            return 0;
        }

        int[] arr = new int[distinct];
        int index = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                arr[index] = freq[i];
                index++;
            }
        }

        Arrays.sort(arr);

        int ans = 0;

        for (int i = 0; i < distinct - k; i++) {
            ans += arr[i];
        }

        return ans;
    }
}

