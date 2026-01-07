//Written by: Jure Sindi
import java.time.LocalDate;

public class Event {
	private String title;
	private LocalDate date;
	private String category;
	private String borough;
	private String info;
	
	public Event(String title, LocalDate date, String category, String borough, String info) {
		this.title = title;
		this.date = date;
		this.category = category;
		this.borough = borough;
		this.info = info;
	}
	
	public String getTitle() {
		return title;
	}
	
	public LocalDate getDate() {
		return date;
	}
	
	public String getCategory() {
		return category;
	}
	
	public String getBorough() {
		return borough;
	}
	
	public String getInfo() {
		return info;
	}
}
