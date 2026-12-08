class Solution {
    public int finalPositionOfSnake(int n, List<String> cs) {
        int pos=0;
        for(int i=0;i<cs.size();i++){
            if(cs.get(i).equals("LEFT")){
               pos--;
            }else if( cs.get(i).equals("RIGHT")){
                pos++;
            }else if(cs.get(i).equals("UP")){
                pos-=n;
            }else{
                pos+=n;
            }
        }return pos;
    }
}
