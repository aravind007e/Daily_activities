class Solution {
    public int twoEggDrop(int n) {
        int ans=0;
        for(int i=0;i<=n;i++){
            if((i*i)-i>=2*n) return i-1;
        }
        return n;
    }
}