//Written by: Jure Sindi
import java.io.Serializable;

public class Review implements Serializable {
	private String userName;
	private String poiName;
	private int rating;
	private String comment;
	
	public Review(String userName, String poiName, int rating, String comment) {
		this.userName = userName;
		this.poiName = poiName;
		this.rating = rating; 
		this.comment = comment;
	}
	
	public String getUserName() {
		return userName;
	}
	
	public String getPoiName() {
		return poiName;
	}
	
	public int getRating() {
		return rating;
	}
	
	public String getComment() {
		return comment;
	}
	
	@Override
	public String toString() {
		return userName + " (" + rating + "/5): " + comment;
	}
}
