class Solution {
    public int solution(int balls, int share) {
        int nM = balls - share;
        double nFact = 1;
        double nMFact = 1;
        double mFact = 1;
        
        for (int i = balls; i > 0; i--){
            nFact *= i;
        }
        for (int i = nM; i > 0; i--){
            nMFact *= i;
        }
        for (int i = share; i > 0; i--){
            mFact *= i;
        }
        
        return (int) Math.round(nFact / (nMFact * mFact));
    }
}