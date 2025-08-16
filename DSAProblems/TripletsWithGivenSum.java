import java.util.*;
class TripletSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++) arr[i] = sc.nextInt();
        int target = sc.nextInt();

        Arrays.sort(arr);
        for(int i=0;i<n-2;i++) {
            int l=i+1, r=n-1;
            while(l<r) {
                int sum=arr[i]+arr[l]+arr[r];
                if(sum==target) {
                    System.out.println(arr[i]+" "+arr[l]+" "+arr[r]);
                    l++; r--;
                }
                else if(sum<target) l++;
                else r--;
            }
        }
    }
}
