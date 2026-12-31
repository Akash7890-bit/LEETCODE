class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer>map=new HashMap<>();
        StringBuilder sb=new StringBuilder();
        for(String s:arr){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String s:arr){
            if(map.get(s)==1){
                k--;
            }
            if(k==0){
                sb.append(s);
                break;
            }
        }
        return sb.toString();

    }
}