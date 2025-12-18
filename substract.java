import java.util.Scanner;

class Demo{
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
	System.out.println("Enter value1 :");
        int num1 = sc.nextInt();
	System.out.println("Enter value2 :");
        int num2 = sc.nextInt();

        int add = num1 + num2;
        System.out.println("Addition of two numbers is : " + add);

	int subtract;
        if(num1 > num2){
            subtract = num1 - num2;
        } else {
            subtract = num2 - num1;
        }

        System.out.println("Subtraction of two numbers is : " + subtract);
    }
}
