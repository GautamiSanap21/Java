import java.util.Scanner;
class MaxNumber{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st no");
		int n1 = sc.nextInt();
		System.out.println("Enter 2nd no");
		int n2 = sc.nextInt();
		System.out.println("Enter 3rd no");
		int n3 = sc.nextInt();
		if(n1==n2 && n1==n3){
			System.out.println("Numbers are equal");
		}else{
			if(n1 > n2 && n1>n3){
			System.out.println(n1+"is maximum");
		}else if(n2>n1 && n2>n3){
			System.out.println(n2+"is maximum");
		}
		else{
			System.out.println(n3+"is maximum");
		}
		}
		
	}
}