public class ProblemOne {
    public static void main(String[] args) {
        int[] arr = {3, 7, 2, 9, 5, 1, 8};
        int max = 0;
        for (int i : arr) {
            if (i > max) {
                max = i;
            }
        }
        System.out.println("最大值为"+max);
    }
}
