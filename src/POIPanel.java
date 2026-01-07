//Written by: Jure Sindi
import java.util.List;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class POIPanel extends JPanel {
	private POIManager poiManager;
	private DefaultListModel<POI> poiListModel;
	private JList<POI> poiJList;
	private JTextField searchField;
	private POIDetailPanel detailPanel;
	
	public POIPanel() {
		this.poiManager = new POIManager();
		setLayout(new BorderLayout());
		
		JPanel searchPanel = new JPanel(new BorderLayout());
		searchField = new JTextField();
		JButton searchButton = new JButton("Search");
		searchPanel.add(new JLabel("Search POIs: "), BorderLayout.WEST);
		searchPanel.add(searchField, BorderLayout.CENTER);
		searchPanel.add(searchButton, BorderLayout.EAST);
		
		poiListModel = new DefaultListModel<>();
		poiJList = new JList<>(poiListModel);
		poiJList.setCellRenderer(new POIRenderer(poiManager));
		JScrollPane scrollPane = new JScrollPane(poiJList);
		scrollPane.setPreferredSize(new Dimension(250, 400));
		
		detailPanel = new POIDetailPanel(poiManager);
		updatePOIList(poiManager.getAllPOIs());
		
		searchButton.addActionListener(e -> performSearch());
		searchField.addActionListener(e -> performSearch());
		
		poiJList.addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting()) {
				POI selected = poiJList.getSelectedValue();
				detailPanel.showPOI(selected);
			}
		});
		
		JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, scrollPane, detailPanel);
		splitPane.setDividerLocation(250);
		
		add(searchPanel, BorderLayout.NORTH);
		add(splitPane, BorderLayout.CENTER);
	}
	
	private void performSearch() {
		String keyword = searchField.getText().trim();
		List<POI> results;
		if (keyword.isEmpty()) {
			results = poiManager.getAllPOIs();
		}
		else {
			results = poiManager.searchPOIs(keyword);
		}
		updatePOIList(results);
		detailPanel.showPOI(null);
	}
	
	private void updatePOIList(List<POI> pois) {
		poiListModel.clear();
		for (POI poi : pois) {
			poiListModel.addElement(poi);
		}
	}
}
