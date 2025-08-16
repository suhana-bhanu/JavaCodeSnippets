import java.util.*;
class GroupAnagrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        String[] words=new String[n];
        for(int i=0;i<n;i++) words[i]=sc.nextLine();

        Map<String,List<String>> map=new HashMap<>();
        for(String w: words){
            char[] ch=w.toCharArray();
            Arrays.sort(ch);
            String key=new String(ch);
            map.putIfAbsent(key,new ArrayList<>());
            map.get(key).add(w);
        }
        System.out.println(map.values());
    }
}
