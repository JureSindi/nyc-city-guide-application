//Written by: Jure Sindi
import java.util.List;
import javax.swing.*;
import java.awt.*;

public class POIDetailPanel extends JPanel {
	private JLabel imageLabel, nameLabel, locationLabel, categoryLabel, averageRatingLabel;
	private JTextArea infoArea, reviewsArea;
	private JTextField userField, commentField;
	private JComboBox<Integer> ratingBox;
	private JButton submitButton;
	private POI currentPOI;
	private POIManager poiManager;
	
	public POIDetailPanel(POIManager poiManager) {
		this.poiManager = poiManager;
		setLayout(new BorderLayout());
		JPanel topPanel = new JPanel(new BorderLayout());
		
		
		imageLabel = new JLabel();
		imageLabel.setHorizontalAlignment(JLabel.CENTER);
		topPanel.add(imageLabel, BorderLayout.WEST);
		
		JPanel infoPanel = new JPanel(new GridLayout(0, 1));
		nameLabel = new JLabel();
		locationLabel = new JLabel();
		categoryLabel = new JLabel();
		averageRatingLabel = new JLabel();
		infoPanel.add(nameLabel);
		infoPanel.add(locationLabel);
		infoPanel.add(categoryLabel);
		infoPanel.add(averageRatingLabel);
		topPanel.add(infoPanel, BorderLayout.CENTER);
		
		
		infoArea = new JTextArea();
		infoArea.setLineWrap(true);
		infoArea.setWrapStyleWord(true);
		infoArea.setEditable(false);
		infoArea.setFont(new Font("Serif", Font.PLAIN, 16));

		reviewsArea = new JTextArea(5, 30);
		reviewsArea.setEditable(false);
		
		JPanel reviewForm = new JPanel();
		userField = new JTextField(8);
		ratingBox = new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});
		commentField = new JTextField(15);
		submitButton = new JButton("Submit Review");
		reviewForm.add(new JLabel("Name: "));
		reviewForm.add(userField);
		reviewForm.add(new JLabel("Rating: "));
		reviewForm.add(ratingBox);
		reviewForm.add(new JLabel("Comment: "));
		reviewForm.add(commentField);
		reviewForm.add(submitButton);
		
		submitButton.addActionListener(e -> submitReview());
		
		JPanel buttomPanel = new JPanel(new BorderLayout());
		buttomPanel.add(new JLabel("Reviews: "), BorderLayout.NORTH);
		buttomPanel.add(new JScrollPane(reviewsArea), BorderLayout.CENTER);
		buttomPanel.add(reviewForm, BorderLayout.SOUTH);
		
		add(imageLabel, BorderLayout.NORTH);
		add(topPanel, BorderLayout.SOUTH);
		add(new JScrollPane(infoArea), BorderLayout.CENTER);
		add(buttomPanel, BorderLayout.SOUTH);
	}
	
	public void showPOI(POI poi) {
		this.currentPOI = poi;
		if (poi == null) {
			imageLabel.setIcon(null);
			infoArea.setText("");
			clearDisplay();
			return;
		}
		
		updateImage(poi);
		updateTextInfo(poi);
		infoArea.setText(poi.getName() + "\n" + poi.getLocation() + " (" + poi.getCategory() + ") \n\n" + poi.getInfo());
		updateReviews();
	}
	
	private void clearDisplay() {
		imageLabel.setIcon(null);
		nameLabel.setText("");
		locationLabel.setText("");
		categoryLabel.setText("");
		averageRatingLabel.setText("");
		infoArea.setText("");
		reviewsArea.setText("");
	}
	
	private void updateImage(POI poi) {
		ImageIcon icon = new ImageIcon(getClass().getResource(poi.getImage()));
		if (icon.getImage() != null) {
			Image img = icon.getImage().getScaledInstance(400, 400, Image.SCALE_SMOOTH);
			imageLabel.setIcon(new ImageIcon(img));
		}
	}
	
	private void updateTextInfo(POI poi) {
		nameLabel.setText(poi.getName());
		locationLabel.setText("Location: " + poi.getLocation());
		categoryLabel.setText("Category: " + poi.getCategory());
		averageRatingLabel.setText(String.format("Rating: %.1f/5", poiManager.getAverageRating(poi.getName())));
		infoArea.setText(poi.getInfo());
	}
	
	private void updateReviews() {
		if (currentPOI == null)
			return;
		List<Review> reviews = poiManager.getReviewsForPOI(currentPOI.getName());
		StringBuilder str = new StringBuilder();
		for (Review review : reviews) 
			str.append(review).append("\n");
		reviewsArea.setText(str.toString());
		averageRatingLabel.setText(String.format("Rating: %.1f/5", poiManager.getAverageRating(currentPOI.getName())));
	}
	
	private void submitReview() {
		if (currentPOI == null)
			return;
		String user = userField.getText().trim();
		int rating = (int) ratingBox.getSelectedItem();
		String comment = commentField.getText().trim();
		
		if (user.isEmpty() || comment.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Enter your name and comment!");
			return;
		}
		
		poiManager.addReview(new Review(user, currentPOI.getName(), rating, comment));
		userField.setText("");
		commentField.setText("");
		updateReviews();
	}
}
