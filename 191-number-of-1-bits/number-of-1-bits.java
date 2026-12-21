class Solution {
    public int hammingWeight(int n) {
        int c = 0,r = 0;
        while(n != 0){
            r = n%2;
            if(r ==1) c++;
            n/=2;
        }
        return c;
    }
}
