public class Recursion {
    public static void main(String[] args) {
        System.out.println("2 ^ 10 = " + exponential(2, 10));
        print(10);
        System.out.println(" ");
        printBackward(10);
        System.out.println(" ");
        printOddAscending(35);
        System.out.println(" ");
        printOddAscending(20);
        System.out.println("\n10! = " + fac(10));
        for (int i = 1; i <= 30; i++) {
            System.out.println(i + "! = " + fac(i));
        }
        System.out.println("fib(10) = " + fib(10));
        System.out.println("fibNoCursion(10) = " + fibNoCursion(10));
        System.out.println("multipl(5, 8) = " + multiply(5, 8));
        System.out.println("division(26, 4) = " + divide(26, 4));
        System.out.println("division(24, 4) = " + divide(24, 4));
        System.out.println("division(23, 4) = " + divide(23, 4));
        System.out.println("average of integers between 1 and 6 = " + average(6));
        System.out.println("average of integers between 1 and 10 = " + average(10));
        System.out.println("dogotogod is  " + palindrome("dogotogod") + " for palindrome.");
        System.out.println("dogotohod is  " + palindrome("dogotohod") + " for palindrome.");
        System.out.println("porcupipipine is changed to " + piReplace("porcupipipine"));
        System.out.println("piporcupinepinepi is changed to " + piReplace("piporcupinepinepi"));
        System.out.println("api changed to " + piReplace("api"));
    }

    //pi = 3.14
    //10 Replace pi with 3.14 on a string
    //procupine => porcu3.14ne
    //porcupipipine => porcu3.143.143.14ne
    //porcupinepinepi => porcu3.14ne3.14ne3.14
    //ppi             => p3.14
    //api             => a3.14
    public static String piReplace(String word){
        if(word.length() <= 1) return word;
        else if(word.substring(0, 2).equalsIgnoreCase("pi")) return "3.14" + piReplace(word.substring(2));
        else return word.substring(0, 1)+ piReplace(word.substring(1));
    }

    //9 Palindrome dogotogod     d         d
    //                            o       o

    //9 Palindrome dogotogod     d         w
    public static boolean palindrome(String word){
        if(word.length() == 0 || word.length() == 1) return true;
        return (word.charAt(0) == word.charAt(word.length() - 1)) && palindrome(word.substring(1, word.length() - 1));
    }

    //8 Average                         average(5) = (1 + 2 + 3 + 4 + 5) / 5 = 3
    //                                  average(6) = (1 + 2 + 3 + 4 + 5 + 6) / 6 = 3.5
    //                                  average(6) = (1 + 2 + 3 + 4 + 5) + 6) / 6
    //                                  average(6) = (average(5) * 5     + 6) / 6
    //                                  average(0) = 0
    public static double average(int n){
        if(n == 0) return 0;
        return (average(n - 1) * (n - 1) + n) / n;
    }

    //7 division 26 / 4 = 6 remainder is 2
    public static int divide(int dividend, int divisor){
        if(dividend < divisor) return 0;
        return 1 + divide(dividend - divisor, divisor);
    }

    //7.0 multiplication
    public static int multiply(int a, int b){ //5 * 8 = 5 + 5 + 5 + ... + 5
        
        if(b == 0) return 0;
        return a + multiply(a, b - 1);
    }

    // 6.2 Fibonacci without recursion
    public static int fibNoCursion(int n) {
        int[] f = new int[n + 1];
        f[0] = 0;
        f[1] = 1;
        for (int i = 2; i <= n; i++) {
            f[i] = f[i - 1] + f[i - 2];
        }
        return f[n];
    }

    // 6 Fibonancci Fib(n) = Fib(n - 1) + Fib(n -2) n > 1
    // n = 1
    // n = 0
    public static int fib(int n) {
        if (n <= 1)
            return n;
        return fib(n - 1) + fib(n - 2);
    }

    // 5 factorial
    public static int fac(int n) { // n! = n * (n-1)! n > 0
                                   // = 1 n = 0
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * fac(n - 1);
        // int is for 4 bytes; 32 bits; 2^32 is about 4,000,000,000. -2,000,000,000 to
        // 2,000,000,000.
        // long is for 8 bytes; 64 bits; 2^64 is about 16,000,000,000,000,000,000
    }

    // 4
    public static void printOddAscending(int n) {
        // 1, 3, 5, 7, 9
        if (n <= 0)
            return;
        if (n % 2 == 0) {
            n--;
        }
        printOddAscending(n - 2);
        System.out.print(n + " ");
    }

    // 3 print n to 1
    public static void printBackward(int n) {
        if (n == 0)
            return;
        System.out.print(n + " ");
        printBackward(n - 1);
    }

    // 2 print 1 to n
    public static void print(int n) {
        if (n == 0)
            return;
        print(n - 1);
        System.out.print(n + " ");
    }

    // 1
    public static int exponential(int a, int b) {
        // a ^ b = a * a * a * ... * a
        // a ^ b = a * (a ^ (b - 1)) b > 0
        // = 1 b = 0
        if (b == 0)
            return 1;
        return a * exponential(a, b - 1);
    }
}
