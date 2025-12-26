import java.util.Scanner;
public class TestServices {
	static Test[] tarr;
	static int cnt;
	static {
		tarr = new Test[5];
		Question[] qlst = new Question[10];
		qlst[0] = new Question(1,"which of the following is not data type in java","int","boolean","character","String","character",1);
		
		tarr[0] = new Test( 1, "java","22/22/22", qlst);
		cnt = 2;
	}

	public static boolean addNewTest() {
		Scanner sc = new Scanner(System.in);
		if(cnt != 5) {
		System.out.print("Enter Test ID: ");
		int testID = sc.nextInt();
		System.out.print("Enter Test Name: ");
		String testName = sc.next();
		System.out.print("Enter Test Date: ");
		String testDate = sc.next();
		
		System.out.print("Enter Question Number:" );
		int queNo = sc.nextInt();
		
		System.out.print("Enter Question:" );
		String queText = sc.next();
		System.out.print("Enter Option 1" );
		String option1 = sc.next();
		sc.nextLine();
		System.out.print("Enter Option 2" );
		String option2 = sc.next();
		sc.nextLine();
		System.out.print("Enter Option 3" );
		String option3 = sc.next();
		sc.nextLine();
		System.out.print("Enter Option 4" );
		String option4 = sc.next();
		sc.nextLine();
		System.out.print("Enter Answer" );
		String answer = sc.next();
		sc.nextLine();
		System.out.print("Enter marks" );
		int marks = sc.nextInt();
		
		
		Question q = new Question(queNo,queText,option1,option2,option3,option4,answer,marks);
		Question[] qlst = new Question[10];
		int i = 1;
		String ans = "y";
		do {
			System.out.print("Enter Question Number:" );
			queNo = sc.nextInt();
			System.out.print("Enter Question:" );
			queText = sc.next();
			System.out.print("Enter Option 1" );
			option1 = sc.next();
			System.out.print("Enter Option 2" );
			option2 = sc.next();
			System.out.print("Enter Option 3" );
			option3 = sc.next();
			System.out.print("Enter Option 4" );
			option4 = sc.next();
			System.out.print("Enter Answer" );
			answer = sc.next();
			System.out.print("Enter marks" );
			marks = sc.nextInt();
			
			qlst[i] = new Question(queNo,queText,option1,option2,option3,option4,answer,marks);
			i++;
			System.out.println("Do you want to add more?(y/n)");
			ans = sc.next();
			
		}while(ans.equals("y"));
		
		tarr[cnt] = new Test(testID,testName,testDate,qlst,i);
		cnt++;
		return true;
		}
		return false;
		
	}
	
	public static void displayAll() {
		for(Test t:tarr) {
			if(t != null) {
				System.out.println(t);
				return;
			}else {
				break;
			}
		}
	}
}
