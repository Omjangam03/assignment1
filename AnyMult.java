import java.util.Scanner;

class Demo {
    	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number :");
	int num = sc.nextInt();

        for(int i = 1; i <= 10; i++) {
	    int mult = i*num;
            System.out.print( mult + " ");
        }

    }
}

