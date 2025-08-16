import java.util.*;
class MajorityElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++) arr[i] = sc.nextInt();

        int count=0, candidate=0;
        for(int num : arr) {
            if(count==0) candidate=num;
            count += (num==candidate)?1:-1;
        }
        System.out.println("Majority Element = " + candidate);
    }
}
