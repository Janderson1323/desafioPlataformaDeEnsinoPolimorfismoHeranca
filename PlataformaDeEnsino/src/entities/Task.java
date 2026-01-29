package entities;

public class Task extends Lesson{
	
	private String description;
	private int question;
	
	
	public Task() {
		
	}


	public Task(String title, String description, int question) {
		super(title);
		this.description = description;
		this.question = question;
	}


	public String getDescription() {
		return description;
	}


	public void setDescription(String description) {
		this.description = description;
	}


	public int getQuestion() {
		return question;
	}


	public void setQuestion(int question) {
		this.question = question;
	}
	
	@Override
     public int duration() {
		return question * 300;
		
	}
	
	

}
