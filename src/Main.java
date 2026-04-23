//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

         double inversePi = 2 * Math.sqrt(2) / 9801;
         double sum = 0f;

          for(int n = 0; n < 5 ; n++) {

              sum += (factorial(4f*n) * (1103 + 26390*n)) / (Math.pow(factorial(n),4) * Math.pow(396,(4*n)));

          }


        System.out.println(sum * inversePi);
        }


    public static double factorial(double n) {

        double factorial = 1;
        for(double x = n ; x > 0; x--){

            factorial = factorial * x;

        }

        return factorial;

    }


}