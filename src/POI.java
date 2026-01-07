//Written by: Jure Sindi
import javax.swing.*;

public class POI {
	private String name;
	private String info;
	private String location;
	private String category;
	private String image;
	
	public POI(String name, String info, String location, String category, String image) {
		this.name = name;
		this.info = info;
		this.location = location; 
		this.category = category;
		this.image = image;
	}
	
	public String getName() {
		return name;
	}
	
	public String getInfo() {
		return info;
	}
	
	public String getLocation() {
		return location;
	}
	
	public String getCategory() {
		return category;
	}
	
	public String getImage() {
		return image;
	}
	
	@Override
	public String toString() {
		return name;
	}
}
