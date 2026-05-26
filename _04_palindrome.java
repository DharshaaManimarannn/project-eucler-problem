public class _04_palindrome{
    public static boolean ispalindrome(int number) {
        int integer = number;
        int  reverse = 0;
        while(number > 0){
        int digit = number % 10;
        reverse = reverse*10 + digit;
        number /=10;
        }
        return integer == reverse;
        
        
    }
    public static void main(String[] args) {
        int max =0;
        for (int i = 100; i < 999; i++) {
            for (int j = 100; j< 999; j++) {
                int product = i*j;
                if(ispalindrome(product)&& product > max){
                   max = product;
                }  
                
            }
      
        }
        System.out.println(max);
    }
}