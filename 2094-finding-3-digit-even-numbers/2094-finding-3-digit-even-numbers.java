class Solution {
    public int[] findEvenNumbers(int[] digits) {
        int[] freq = new int[10];
        for (int d : digits) {
            freq[d]++;
        }

        List<Integer> result = new ArrayList<>();

        // Iterate through all 3-digit even numbers in ascending order
        for (int num = 100; num <= 998; num += 2) {
            int hundreds = num / 100;
            int tens = (num / 10) % 10;
            int units = num % 10;

            freq[hundreds]--;
            freq[tens]--;
            freq[units]--;

            if (freq[hundreds] >= 0 && freq[tens] >= 0 && freq[units] >= 0) {
                result.add(num);
            }

            // Restore counts for the next candidate number
            freq[hundreds]++;
            freq[tens]++;
            freq[units]++;
        }

        int[] ans = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }
        return ans;
    }
}