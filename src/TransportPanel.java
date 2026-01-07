//Written by: Jure Sindi
import java.util.List;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TransportPanel extends JPanel {
	private TransportManager transportManager;
	private DefaultListModel<TransportRoute> routeListModel;
	private JList<TransportRoute> routeJList;
	private JTextField startField, endField;
	private JTextArea infoArea;
	
	public TransportPanel() {
		transportManager = new TransportManager();
		setLayout(new BorderLayout());
		
		JPanel searchPanel = new JPanel(new FlowLayout());
		startField = new JTextField(10);
		endField = new JTextField(10);
		JButton planButton = new JButton("Plan Route");
		searchPanel.add(new JLabel("From: "));
		searchPanel.add(startField);
		searchPanel.add(new JLabel("To: "));
		searchPanel.add(endField);
		searchPanel.add(planButton);
		
		routeListModel = new DefaultListModel<>();
		routeJList = new JList<>(routeListModel);
		JScrollPane routeScroll = new JScrollPane(routeJList);
		routeScroll.setPreferredSize(new Dimension(250, 400));
		updateRouteList(transportManager.getAllRoutes());
		
		infoArea = new JTextArea();
		infoArea.setEditable(false);
		infoArea.setFont(new Font("Times New Roman", Font.PLAIN, 16));
		JScrollPane infoScroll = new JScrollPane(infoArea);
		
		routeJList.addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting()) {
				TransportRoute selected = routeJList.getSelectedValue();
				if (selected != null) {
					showRouteInfo(selected);
				}
			}
		});
		
		planButton.addActionListener(e -> {
			String from = startField.getText().trim();
			String to = endField.getText().trim();
			if (from.isEmpty() || to.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Enter the start and end stops.");
				return;
			}
			List<TransportRoute> found = transportManager.findRoutes(from, to);
			if (found.isEmpty()) {
				infoArea.setText("No direct route found between the stops.");
			}
			else {
				StringBuilder str = new StringBuilder();
				for (TransportRoute trans : found) {
					int time = transportManager.estimatedTime(trans, from, to);
					str.append("Route: ").append(trans.getName()).append(" (").append(trans.getType()).append(") \n");
					str.append("Stops: ").append(trans.getStops()).append("\n");
					str.append("Estimated Time: ").append(time).append(" minutes\n\n");
				}
				infoArea.setText(str.toString());
			}
		});
		
		JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, routeScroll, infoScroll);
		splitPane.setDividerLocation(250);

		add(searchPanel, BorderLayout.NORTH);
		add(splitPane, BorderLayout.CENTER);
	}
	
	private void updateRouteList(List<TransportRoute> routes) {
		routeListModel.clear();
		for (TransportRoute trans : routes) {
			routeListModel.addElement(trans);
		}
	}
	
	private void showRouteInfo(TransportRoute route) {
		StringBuilder str = new StringBuilder();
		str.append("Route: ").append(route.getName()).append(" (").append(route.getType()).append(") \n");
		str.append("Stops:\n");
		for (String stop : route.getStops()) {
			str.append(" - ").append(stop).append("\n");
		}
		str.append("Frequency: Every ").append(route.getFrequency()).append(" minutes\n");
		str.append("Average speed: ").append(route.getEstimatedMinutes()).append(" miles/h\n");
		infoArea.setText(str.toString());
	}
}
