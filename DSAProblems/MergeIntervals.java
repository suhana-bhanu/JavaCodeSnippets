import java.util.*;
class MergeIntervals {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][] intervals=new int[n][2];
        for(int i=0;i<n;i++){ intervals[i][0]=sc.nextInt(); intervals[i][1]=sc.nextInt(); }
        Arrays.sort(intervals,(a,b)->a[0]-b[0]);

        List<int[]> res=new ArrayList<>();
        int[] curr=intervals[0];
        for(int i=1;i<n;i++){
            if(intervals[i][0]<=curr[1]) curr[1]=Math.max(curr[1],intervals[i][1]);
            else{ res.add(curr); curr=intervals[i]; }
        }
        res.add(curr);

        for(int[] in:res) System.out.println(in[0]+" "+in[1]);
    }
}
