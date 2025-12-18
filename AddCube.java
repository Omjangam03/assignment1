import java.util.Scanner;

class Demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value1 :");
        int num1 = sc.nextInt();
        System.out.println("Enter value2 :");
        int num2 = sc.nextInt();

        int cube1 = num1 * num1 * num1;
        int cube2 = num2 * num2 * num2;
        int cubeAdd = cube1 + cube2;

        int square1 = num1 * num1;
        int square2 = num2 * num2;
        int squareSub = square1 - square2;

        System.out.println("Addition of their cubes : " + cubeAdd);
        System.out.println("Subtraction of their squares : " + squareSub);
    }
}
