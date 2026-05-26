public class _06_difference {
    
    public static void main(String[] args) {
        int sum =0;
        int sumofsquare=0;
        for (int i=1;i<= 100;i++){
            sum =sum +i;
            sumofsquare = sumofsquare + i*i;
        }
        int squareofsum = sum*sum;
        int difference = sumofsquare - squareofsum;
    
    System.out.println(difference);
    }
}
