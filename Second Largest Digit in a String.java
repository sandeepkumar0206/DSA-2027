class Solution {
    public int secondHighest(String s) {
        int max=-1,smax=-1;
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                int n=ch-'0';
                if(n>max){
                    smax=max;
                    max=n;
                }
                else if(n>smax && n<max){
                    smax=n;
                }
            }
        }
        return smax;
    }
}