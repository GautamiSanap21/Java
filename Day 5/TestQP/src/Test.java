
public class Test {
	private int testID;
	private String testName;
	private String testDate;
	private Question[] queList = new Question[10];
	
	
	public Test(int testID2, String testName2, String testDate2, Question[] qlst, int i) {
		super();
	}
	
	public Test(int testID, String testName, String testDate, Question[] qlst) {
		super();
		this.testID = testID;
		this.testName = testName;
		this.testDate = testDate;
		this.queList = qlst;
	}
	public void setTestID(int testID) {
		this.testID = testID;
	}
	
	public void setTestName(String testName) {
		this.testName = testName;
	}
	
	public void setTestDate(String testDate) {
		this.testDate = testDate;
	}
	
	public void setQueList(Question[] queList) {
		this.queList = queList;
	}

	public int getTestID() {
		return testID;
	}

	public String getTestName() {
		return testName;
	}

	public String getTestDate() {
		return testDate;
	}

	public Question[] getQueList() {
		return queList;
	}

	
	
	
	
	
}
