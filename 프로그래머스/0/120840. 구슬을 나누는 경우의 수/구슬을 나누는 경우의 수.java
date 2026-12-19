// class Solution {
//     public int solution(int balls, int share) {
//         int nM = balls - share;
//         double nFact = 1;
//         double nMFact = 1;
//         double mFact = 1;
        
//         for (int i = balls; i > 0; i--){
//             nFact *= i;
//         }
//         for (int i = nM; i > 0; i--){
//             nMFact *= i;
//         }
//         for (int i = share; i > 0; i--){
//             mFact *= i;
//         }
        
//         return (int) Math.round(nFact / (nMFact * mFact));
//     }
// }

import java.math.BigInteger;

class Solution {
    public int solution(int balls, int share) {
        BigInteger nFact = factorial(balls);
        BigInteger nMFact = factorial(balls - share);
        BigInteger mFact = factorial(share);

        return nFact.divide(nMFact.multiply(mFact))
                    .intValueExact();
    }

    private BigInteger factorial(int n) {
        BigInteger result = BigInteger.ONE;

        for (int i = n; i > 0; i--) {
            result = result.multiply(BigInteger.valueOf(i));
        }

        return result;
    }
}