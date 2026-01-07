//Written by: Jure Sindi
import javax.swing.*;
import java.awt.*;

public class MainApp {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			JFrame frame = new JFrame("NYC City Guide :)");
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
			frame.setSize(1000, 900);
			
			JTabbedPane tabs = new JTabbedPane();
			tabs.addTab("City Information (POIs)", new POIPanel());
			tabs.addTab("Events", new EventPanel());
			tabs.addTab("Transport", new TransportPanel());
			
			frame.add(tabs);
			frame.setVisible(true);
		});
	}
}
