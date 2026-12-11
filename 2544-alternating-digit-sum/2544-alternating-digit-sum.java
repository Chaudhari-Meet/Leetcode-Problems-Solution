class Solution {
    public int alternateDigitSum(int n) {
        int d=0;
        int num=n;
        while(num!=0){
            num=num/10;
            d++;
        }
        boolean isPositive =true;
        if(d%2==0){
            isPositive=false;
        }
        int sum=0;
        while(n!=0){
            int id=n%10;
            if(isPositive){
                sum+=id;
            }else{
                sum-=id;
                    }
                    n=n/10;
                    isPositive=!isPositive;
        }
        return sum;
    }
}

    