public class _03_primefactor {
    public static void main(String[] args) {

        Long number = 600851475143L;
        Long factor = 2L;
        while (factor * factor <= number){
            if (number % factor == 0) {
                number = number / factor;
            }
         else {
            factor ++;
         }

        }
        System.out.println(number);
    }
    
}
