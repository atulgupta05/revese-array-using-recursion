public class Solution {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 5 };
        int n = 5;

        int xorAll = 0;
        int xorArr = 0;

        for (int i = 1; i <= n; i++) {
            xorAll ^= i;
        }

        for (int num : arr) {
            xorArr ^= num;
        }

        int missing = xorAll ^ xorArr;
        System.out.println(missing);
    }
}
