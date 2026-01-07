//Written by: Jure Sindi
import java.util.*;

public class TransportManager {
	private List<TransportRoute> routes;
	
	public TransportManager() {
		routes = new ArrayList<>();
		
		routes.add(new TransportRoute("Route A", "Bus", Arrays.asList("715 Broadway", "Broadway and Broome Street", "80 Lafayette", "MetroTech Roadway At Bridge Street", "6 MetroTech Center At Jay Street"), 
				8, 15));
		routes.add(new TransportRoute("Route B", "Bus", Arrays.asList("715 Broadway", "Broadway & Broome St", "80 Lafayette Street", "Cleveland Pl & Spring St.", "Lafayette & E 4th St."), 
				8, 15));
		routes.add(new TransportRoute("A", "Subway", Arrays.asList("High St", "Fulton St", "Chambers St", "Canal St", "W 4 St-Washington Sq"), 
				6, 10));
		routes.add(new TransportRoute("2", "Subway", Arrays.asList("Clark St", "Wall St", "Fulton St", "Park Place", "Chambers St"), 
				6, 10));
		routes.add(new TransportRoute("R", "Subway", Arrays.asList("Court St", "Jay St-MetroTech", "DeKalb Av", "Atlantic Av-Barclays Ctr", "Union St"), 
				6, 20));
	}
	
	public List<TransportRoute> getAllRoutes() {
		return new ArrayList<>(routes);
	}
	
	public List<TransportRoute> findRoutes(String start, String end) {
		List<TransportRoute> result = new ArrayList<>();
		for (TransportRoute route : routes) {
			List<String> stops = route.getStops();
			int startInd = -1, endInd = -1;
			for (int i = 0; i < stops.size(); i++) {
				if (stops.get(i).equalsIgnoreCase(start))
					startInd = i;
				if (stops.get(i).equalsIgnoreCase(end))
					endInd = i;
			}
			if (startInd != -1 && endInd != -1 && startInd != endInd) {
				result.add(route);
			}
		}
		return result; 
	}
	
	public int estimatedTime(TransportRoute route, String start, String end) {
		List<String> stops = route.getStops();
		int startInd = stops.indexOf(start);
		int endInd = stops.indexOf(end);
		int stopCount = Math.abs(endInd - startInd);
		int perStop = route.getType().equals("Subway") ? 2 : 3;
		return stopCount * perStop;
	}
}
