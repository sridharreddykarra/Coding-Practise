class largestNumber {
    public static void main(String[] args) {
        int[] nums = {3,10,16,1};
        int largest = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > largest) {
                largest = nums[i];
            }
        }
        System.out.println("The largest number is: " + largest);
    }
}