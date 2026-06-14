//write a code using while loop to print the sum of first 50 natural numbers
public class Main {
    public static void main(String[] args) {
        int sum = 0;
        int num = 1;
        while (num <= 50) {
            sum = sum + num;
            num++;
        }
        System.out.println(sum);
    }
}
