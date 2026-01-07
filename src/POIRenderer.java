//Written by: Jure Sindi
import javax.swing.*;
import java.awt.*;

public class POIRenderer extends JLabel implements ListCellRenderer<POI> {
	private POIManager poiManager;
	
	public POIRenderer(POIManager poiManager) {
		this.poiManager = poiManager;
		setOpaque(true);
	}
	
	@Override
	public Component getListCellRendererComponent(JList<? extends POI> list, POI poi, int index, boolean isSelected, boolean cellHasFocus) {
		String display = poi.getName() + " (" + poi.getCategory() + ") - " + poi.getLocation() + " | Rating: " + String.format("%.2f", poiManager.getAverageRating(poi.getName()));
		setText(display);
		
		if (isSelected) {
			setBackground(list.getSelectionBackground());
			setForeground(list.getSelectionForeground());
		}
		else {
			setBackground(list.getBackground());
			setForeground(list.getForeground());
		}
		return this;
	}
}
