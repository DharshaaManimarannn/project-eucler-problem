
public class _10_summation {

    public static boolean isprime(int number) {
        if (number < 2) {
            return false;
        }
        for (int i = 2;i*i<=number;i++){
        if (number % i == 0) {
            return false;
        }
    }
        return true;
        
    }

    public static void main(String[] args) {
        long count = 0;
        for (int i = 1; i <= 2000000; i++) {
            if (isprime(i)) {
                count = count + i;
            }
            System.out.println(count);
        }
    }
}
