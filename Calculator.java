import java.util.Scanner;

class Demo{
	public static void main(String[]args){
	Scanner sc = new Scanner (System.in);
	System.out.println("Enter value1 :");
	int num1 = sc.nextInt();
	System.out.println("Enter value2 :");
	int num2 = sc.nextInt();
	 
	int sum = num1+num2;
	System.out.println("Addition of two numbers is :"  +sum);
	int subtract = num1 - num2;
	System.out.println("subtraction of two numbers is :" +subtract);
	int multiply = num1 * num2;
	System.out.println("multiply of two numbers is :" +multiply);
	int divide = num1 / num2;
	System.out.println("divide of two numbers is :" +divide);



	}
}
	
