
import java.util.Scanner;

public class SquareOfSortedArray {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter Elements of Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] ans = sqrofSrtArray(arr);
        System.out.print("Output: ");
        for (int nums : ans) {
            System.out.println(nums + " ");
        }

    }

    public static int[] sqrofSrtArray(int[] arr) {
        int n = arr.length;
        int[] res = new int[n];
        int lft = 0, rgt = n - 1, idx = n - 1;
        while (lft <= rgt) {
            if (Math.abs(arr[lft]) > Math.abs(arr[rgt])) {
                res[idx] = arr[lft] * arr[lft];
                lft++;

            } else {
                res[idx] = arr[rgt] * arr[rgt];
                rgt--;
            }
            idx--;
        }
        return res;

    }
}
