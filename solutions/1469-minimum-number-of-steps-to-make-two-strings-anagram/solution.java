class Solution {
    public int minSteps(String s, String t) {
        int arr1[]=new int[26];
        int arr2[]=new int[26];
        for(int i=0;i<s.length();i++){
            arr1[s.charAt(i)-97]++;
            arr2[t.charAt(i)-97]++;
        }
        int sum=0;
        for(int i=0;i<26;i++){
            sum+=(int)Math.abs(arr1[i]-arr2[i]);
        }
        return sum/2;
    }
}
