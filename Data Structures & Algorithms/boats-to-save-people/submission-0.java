class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int left = 0, right = people.length-1, count = 0;
        while (left <= right) {
            int capacity = limit - people[right];
            right--;
            count++;
            if (people[left] <= capacity) {
                left++;
            }
        }
        return count;
    }
}