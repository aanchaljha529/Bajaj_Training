public class _01_twoPointer {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 6, 8, 9};
        int target = 7;
        System.out.println(findTarget(arr, target));
    }
    static int findTarget(int[] arr, int target){
        int left = 0;
        int right = arr.length - 1;
        while (left < right){
            int current_sum = arr[left] + arr[right];
            if (current_sum == target) {
                System.out.println("Pair found: " + arr[left] + ", " + arr[right]);
                break;
            } else if (current_sum > target){
                right--;
            }else {
                left++;
            }
        }
        return -1;
    }
}
