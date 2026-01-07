//Written by: Jure Sindi
import java.util.ArrayList;
import java.util.List;

public class POIManager {
	private List<POI> poiList;
	private List<Review> reviews;
	
	public POIManager() {
		poiList = new ArrayList<>();
		reviews = new ArrayList<>();
		
		poiList.add(new POI("Central Park", "Urban Park", "Manhattan", "Park", "/images/central.jpg"));
		poiList.add(new POI("Empire State Building", "Famous Skyscraper", "Manhattan", "Landmark", "/images/empire.jpeg"));
		poiList.add(new POI("Stature of Liberty", "Iconic National Monument", "Liberty Island", "Landmark", "/images/liberity.jpeg"));
		poiList.add(new POI("The METS", "World-reowned Art Museum", "Manhattan", "Museum", "/images/mets.jpeg"));
		poiList.add(new POI("Brooklyn Bridge", "Historic Bridge", "Brooklyn", "Landmark", "/images/bridge.jpg"));
		poiList.add(new POI("Grand Central", "Iconic Terminal", "Manhattan", "Train Station", "/images/grand.jpg"));
		poiList.add(new POI("Times Square", "Iconic Commerical Intersection", "Manhattan", "Plaza", "/images/times.jpeg"));
		poiList.add(new POI("The High Line", "Iconic Park", "Manhattan", "Park", "/images/high.jpg"));
		poiList.add(new POI("Brooklyn Botanic Garden", "Museum of Plants", "Brooklyn", "Botanicl Garden", "/images/garden.jpg"));
		poiList.add(new POI("Chelsea Market", "Food Hall", "Manhattan", "Market", "/images/chelsea.jpeg"));
		poiList.add(new POI("SUMMIT", "Cultural Landmark", "Manhattan", "Observatory", "/images/summit.jpg"));
		poiList.add(new POI("Bronx Zoo", "Metropolitan Zoo", "Bronx", "Zoo", "/images/zoo.jpg"));
	}
	
	public List<POI> getAllPOIs() {
		return new ArrayList<>(poiList);
	}
	
	public List<POI> searchPOIs(String keyword) {
		List<POI> results = new ArrayList<>();
		for (POI poi : poiList) {
			if (poi.getName().toLowerCase().contains(keyword.toLowerCase()) ||
					poi.getCategory().toLowerCase().contains(keyword.toLowerCase())) {
				results.add(poi);
				
			}
		}
		return results;
	}
	
	public void addReview(Review review) {
		reviews.add(review);
	}
	
	public List<Review> getReviewsForPOI(String poiName) {
		List<Review> results = new ArrayList<>();
		for (Review review : reviews) {
			if (review.getPoiName().equalsIgnoreCase(poiName)) {
				results.add(review);
			}
		}
		return results;
	}
	
	public double getAverageRating(String poiName) {
		List<Review> poiReviews = getReviewsForPOI(poiName);
		if (poiReviews.isEmpty())
			return 0.0;
		int sum = 0;
		for (Review review : poiReviews)
			sum += review.getRating();
		return (double) sum / poiReviews.size();
	}
}
