class Solution {
    public String stringHash(String s, int k) {
        int sum=0;StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i+=k){
            
            String abc=s.substring(i,i+k);
            sum=0;
            for(int j=0;j<k;j++){
                sum+=(abc.charAt(j)-'a');
            } sum%=26;
             sb.append((char)(sum+97));
        }
        return sb.toString();
    }
}
