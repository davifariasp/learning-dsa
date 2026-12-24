package dsa.techniques;

import java.util.Arrays;

public class BitManipulation {

    public static void main(String[] args) {
        //runOperations();

        // Hamming Weight - quantidade de bits de valor
        //System.out.println(hammingWeight(11));

        // Saber se o número é potência de 2
        //System.out.println(isPowerOfTwo(128));

        System.out.println(Arrays.toString(countBits(5)));
    }

    public static void runOperations(){
        int a = 5; // 0101
        int b = 3; // 0011

        // LEFT (<<) E RIGHT (>>) SHIFT
        // para todos os número pares se eu der um right shift eu divido o número /2
        System.out.println(a << 1); // 10 (1010)
        System.out.println(a >> 1); // 2 (0010)

        //  AND(&), OR(|), NOT(~), XOR(^)
        System.out.println(a & b);  // 1 (0001)
        System.out.println(a | b);  // 7 (0111)
        System.out.println(~a);     // -6
        System.out.println(a ^ b);  // 6 (0110)
    }


    public static int hammingWeight(int n) {
        int count = 0;

        while(n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }

    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static int[] countBits(int n) {
        int init = 0;
        int[] res = new int[n+1]; //é n + 1 pq o contador tem que chegar em N

        while(init <= n){
            int count = 0;
            int num = init;

            while(num != 0) {
                num &= (num - 1);
                count++;
            }

            res[init] = count;
            init++;
        }

        return res;
    }
}
