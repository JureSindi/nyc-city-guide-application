//Written by: Jure Sindi
import java.util.List;

public class TransportRoute {
	private String name;
	private String type;
	private List<String> stops;
	private int frequency;
	private int estimatedMinutes;
	
	public TransportRoute(String name, String type, List<String> stops, int frequency, int estimatedMinutes) {
		this.name = name;
		this.type = type;
		this.stops = stops;
		this.frequency = frequency;
		this.estimatedMinutes = estimatedMinutes;
	}
	
	public String getName() {
		return name;
	}
	
	public String getType() {
		return type;
	}
	
	public List<String> getStops() {
		return stops;
	}
	
	public int getFrequency() {
		return frequency;
	}
	
	public int getEstimatedMinutes() {
		return estimatedMinutes;
	}
	
	@Override
	public String toString() {
		return name + " (" + type + ") - every " + frequency + "minutes"; 
	}
}
