//Written by: Jure Sindi
import java.time.LocalDate;
import java.util.*;

public class EventManager {
	private List<Event> events;
	private final List<String> categories = Arrays.asList("Concert", "Festival", "Theater", "Museum", "Exhibition", "Sports", "Pop-Ups");
	private final List<String> boroughs = Arrays.asList("Manhattan", "Brooklyn", "Queens", "Bronx", "Staten Island");
	
	public EventManager() {
		events = new ArrayList<>();
		events.add(new Event("Central Park Concert", LocalDate.of(2025, 5, 17), "Concert", "Manhattan", "Outdoor music festival"));
		events.add(new Event("Smorgasburg", LocalDate.of(2025, 4, 2), "Food Festival", "Brooklyn", "Local cuisine showcase"));
		events.add(new Event("The Weeknd Concert", LocalDate.of(2025, 6, 7), "Concert", "Manhattan", "Indoor music festival"));
		events.add(new Event("Queens Arts Festival", LocalDate.of(2025, 5, 17), "Exhibition", "Queens", "Modern art from local artisits"));
		events.add(new Event("Macy's Flower Show", LocalDate.of(2025, 4, 27), "Exhibition", "Manhattan", "Flower show with gardens and dreamy cloudscapes"));
	}
	
	public List<Event> filterEvents(LocalDate fromDate, String category, String borough) {
		List<Event> results = new ArrayList<>();
		for (Event event : events) {
			boolean dateMatch = fromDate == null || !event.getDate().isBefore(fromDate);
			boolean categoryMatch = (category == null) || !event.getCategory().equalsIgnoreCase(category);
			boolean boroughMatch = (borough == null) || !event.getBorough().equalsIgnoreCase(borough);
			if (dateMatch && categoryMatch && boroughMatch) {
				results.add(event);
			}
		}
		return results;
	}
	
	public List<String> getCategories() {
		return new ArrayList<>(categories);
	}
	
	public List<String> getBoroughs() {
		return new ArrayList<>(boroughs);
	}
}
