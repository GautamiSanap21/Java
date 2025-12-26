
public class TestQuestion {

	public static void main(String[] args) {
		Question[] qlst = {
				new Question(1,"data type in cpp","int","boolean","character","String","character",1),
				new Question(2,"data type in java","int","boolean","character","String","character",1)
		
		};
		Test t1 = new Test(101,"WPT","01/12/2022",qlst); 
		System.out.println(t1);
	}

}
