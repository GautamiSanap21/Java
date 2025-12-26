
public class Question {
	private int queNo;
	private String queText;
	private String option1;
	private String option2;
	private String option3;
	private String option4;
	private String answer;
	private int marks;
	
	public Question() {
		
	}

	public Question(int queNo, String queText, String option1, String option2, String option3, String option4,
			String answer, int marks) {
		super();
		this.queNo = queNo;
		this.queText = queText;
		this.option1 = option1;
		this.option2 = option2;
		this.option3 = option3;
		this.option4 = option4;
		this.answer = answer;
		this.marks = marks;
	}
	
	
	public int getQueNo() {
		return queNo;
	}

	public String getQueText() {
		return queText;
	}

	public String getOption1() {
		return option1;
	}

	public String getOption2() {
		return option2;
	}

	public String getOption3() {
		return option3;
	}

	public String getOption4() {
		return option4;
	}

	public String getAnswer() {
		return answer;
	}

	public int getMarks() {
		return marks;
	}

	public void setQueNo(int queNo) {
		this.queNo = queNo;
	}

	public void setQueText(String queText) {
		this.queText = queText;
	}

	public void setOption1(String option1) {
		this.option1 = option1;
	}

	public void setOption2(String option2) {
		this.option2 = option2;
	}

	public void setOption3(String option3) {
		this.option3 = option3;
	}

	public void setOption4(String option4) {
		this.option4 = option4;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

	

	
	
}
