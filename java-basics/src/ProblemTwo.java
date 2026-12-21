public class ProblemTwo {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;
        for(int i = 0; i < arr.length && arr[i] <= target; i++) {
            for(int j = i+1; j < arr.length && arr[j] <= target; j++) {
                if(arr[i] + arr[j] == target) {
                    System.out.println("["+i+","+j+"]");
                }
            }
        }
    }
}
