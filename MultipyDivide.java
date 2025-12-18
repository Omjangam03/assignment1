import java.util.Scanner;

class Demo{
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
	System.out.println("Enter value1 :");
        int num1 = sc.nextInt();
	System.out.println("Enter value2 :");
        int num2 = sc.nextInt();

        int multiply = num1 * num2;
        System.out.println("Addition of two numbers is : " + multiply);

	int divide;
        if(num1 > num2){
            divide = num1 / num2;
        } else {
            divide = num2 / num1;
        }

        System.out.println("Subtraction of two numbers is : " + divide);
    }
}
