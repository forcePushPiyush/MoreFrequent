class MoreFrequent {
    private int gcd(int a, int b){
        if(b==0)return a;
        return gcd(b,a%b);
    }
    public int[] LargestFraction(int n, int d) {
        int bestNum=0;
        int bestDen=1;
        for(int q=1;q<=10000;q++){
            int p=(n*q-1)/d;
            if(p<=0 || p>q)continue;
            if(gcd(p, q)==1){
                if(p*bestDen>q*bestNum){
                    bestNum=p;
                    bestDen=q;
                }
            }
        }
        return new int[]{bestNum,bestDen};
    }
}