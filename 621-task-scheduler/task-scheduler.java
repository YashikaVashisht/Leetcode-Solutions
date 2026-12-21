
import java.util.*;

class Solution {
    public int leastInterval(char[] tasks, int n) {

        if(n == 0) {
            return tasks.length;
        }

        int[] mp = new int[26];

        // Count frequency of each task
        for(char ch : tasks) {
            mp[ch - 'A']++;
        }

        // Sort frequencies
        Arrays.sort(mp);

        int maxFreq = mp[25];

        int gap = maxFreq - 1;

        int idleSlots = n * gap;

        // Fill idle slots using other tasks
        for(int i = 24; i >= 0; i--) {
            idleSlots -= Math.min(mp[i], gap);
        }

        if(idleSlots > 0) {
            return tasks.length + idleSlots;
        }

        return tasks.length;
    }
}
