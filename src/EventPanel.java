//Written by: Jure Sindi
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.ZoneId;

public class EventPanel extends JPanel {
	private EventManager eventManager;
	private JTable eventTable;
	private JComboBox<String> categoryFilter, boroughFilter;
	private JSpinner dateFilter;
	private JTextArea infoArea;
	
	public EventPanel() {
		eventManager = new EventManager();
		setLayout(new BorderLayout());
		
		JPanel filterPanel = new JPanel(new FlowLayout());
		
		dateFilter = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.DAY_OF_MONTH));
		JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(dateFilter, "MM/dd/yyyy");
		dateFilter.setEditor(dateEditor);
		
		filterPanel.add(new JLabel("From: "));
		filterPanel.add(dateFilter);
		
		categoryFilter = new JComboBox<>(new String[]{"All"});
		for (String category: eventManager.getCategories()) {
			categoryFilter.addItem(category);
		}
		filterPanel.add(new JLabel("Category: "));
		filterPanel.add(categoryFilter);
		
		boroughFilter = new JComboBox<>(new String[]{"All"});
		for (String borough: eventManager.getBoroughs()) {
			boroughFilter.addItem(borough);
		}
		filterPanel.add(new JLabel("Borough: "));
		filterPanel.add(boroughFilter);
		
		eventTable = new JTable();
		JScrollPane scrollPane = new JScrollPane(eventTable);
		
		infoArea = new JTextArea(5, 30);
		infoArea.setEditable(false);
		infoArea.setLineWrap(true);
		infoArea.setWrapStyleWord(true);
		infoArea.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		JScrollPane infoScrollPane = new JScrollPane(infoArea);
		
		eventTable.getSelectionModel().addListSelectionListener(e -> {
			if (!e.getValueIsAdjusting()) {
				int selectedRow = eventTable.getSelectedRow();
				if (selectedRow >= 0) {
					LocalDate selectedDate = ((Date) dateFilter.getValue()).toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
					String category = categoryFilter.getSelectedIndex() > 0 ? (String) categoryFilter.getSelectedItem() : null;
					String borough = boroughFilter.getSelectedIndex() > 0 ? (String) boroughFilter.getSelectedItem() : null;
					List<Event> filtered = eventManager.filterEvents(selectedDate, category, borough);
					if (selectedRow < filtered.size()) {
						Event selected = filtered.get(selectedRow);
						infoArea.setText(selected.getInfo());
					}
				}
			}
		});
		
		JButton updateButton = new JButton("Update Filters");
		updateButton.addActionListener(e -> updateTable());
		filterPanel.add(updateButton);
		
		JPanel infoPanel = new JPanel(new BorderLayout());
		infoPanel.add(new JLabel("Event Description: "), BorderLayout.NORTH);
		infoPanel.add(infoScrollPane, BorderLayout.CENTER);
		
		JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scrollPane, infoPanel);
		splitPane.setResizeWeight(0.7);
		
		add(filterPanel, BorderLayout.NORTH);
		add(scrollPane, BorderLayout.CENTER);
		add(new JScrollPane(infoArea), BorderLayout.EAST);
		updateTable();
	}
	
	private void updateTable() {
		LocalDate selectedDate = ((Date) dateFilter.getValue()).toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		String category = categoryFilter.getSelectedIndex() > 0 ? (String) categoryFilter.getSelectedItem() : null;
		String borough = boroughFilter.getSelectedIndex() > 0 ? (String) boroughFilter.getSelectedItem() : null;
		
		List<Event> filtered = eventManager.filterEvents(selectedDate, category, borough);
		
		Object[][] data = new Object[filtered.size()][4];
		for (int i = 0; i < filtered.size(); i++) {
			Event event = filtered.get(i);
			data[i] = new Object[]{event.getDate(), event.getTitle(), event.getCategory(), event.getBorough()};
		}
		
		DefaultTableModel model = new DefaultTableModel(data, new String[]{"Date", "Title", "Category", "Borough"}) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		eventTable.setModel(model);
		infoArea.setText("");
	}
}
