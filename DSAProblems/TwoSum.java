import java.util.*;
class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++) arr[i] = sc.nextInt();
        int target = sc.nextInt();

        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++) {
            int diff = target - arr[i];
            if(map.containsKey(diff)) {
                System.out.println("Indices: " + map.get(diff) + " " + i);
                return;
            }
            map.put(arr[i], i);
        }
        System.out.println("No pair found");
    }
}
