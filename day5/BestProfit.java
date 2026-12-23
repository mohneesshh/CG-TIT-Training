public class BestProfit {
    public static void main(String[] args) {
        int arr[] = { -2, 1, -3, 4, -1, 2, 1, -5 };
        findBestProfit(arr);
    }

    public static void findBestProfit(int arr[]) {
        int currSum = arr[0];
        int maxProfit = arr[0];
        for (int i = 1; i < arr.length; i++) {
            currSum = Math.max(arr[i], currSum + arr[i]);
            maxProfit = Math.max(maxProfit, currSum);
        }
        System.out.println(maxProfit);
    }
}
