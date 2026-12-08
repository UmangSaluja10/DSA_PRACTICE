class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int children = numChildren+1;
        int time = -5;
        while(children>0){
            int additional = 0;
            if(numAdults>=4)numAdults-=4;
            else{
                additional = 4-numAdults;
                numAdults = 0;
            }
            children = children-8-additional;
            time+=5;
        }
        return time;
    }
}