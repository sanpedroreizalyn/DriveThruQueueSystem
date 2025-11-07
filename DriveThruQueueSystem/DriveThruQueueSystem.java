import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.LinkedList;
import java.util.Queue;

public class DriveThruQueueSystem {
    private Queue<String> driveThruQueue = new LinkedList<>();
    private JTextArea queueDisplay;
    private JTextField vehicleInput;
    private JLabel queueCountLabel;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DriveThruQueueSystem().createAndShowGUI());
    }

    private void createAndShowGUI() {
        JFrame frame = new JFrame(" Drive-Thru Queue System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 450);
        frame.setLayout(new BorderLayout(10, 10));
        frame.getContentPane().setBackground(new Color(240, 248, 255)); // light background

        // --- HEADER ---
        JLabel title = new JLabel(" Drive-Thru Queue Monitor", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setOpaque(true);
        title.setBackground(new Color(200, 0, 0));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        frame.add(title, BorderLayout.NORTH);

        // --- CENTER: Queue Display ---
        queueDisplay = new JTextArea();
        queueDisplay.setEditable(false);
        queueDisplay.setFont(new Font("Consolas", Font.PLAIN, 15));
        queueDisplay.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2, true));
        queueDisplay.setBackground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(queueDisplay);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        frame.add(scrollPane, BorderLayout.CENTER);

        // --- BOTTOM SECTION ---
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout(10, 10));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        bottomPanel.setBackground(new Color(240, 248, 255));

        // Input area
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        inputPanel.setBackground(new Color(240, 248, 255));
        JLabel inputLabel = new JLabel("Enter Vehicle/Plate:");
        inputLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        vehicleInput = new JTextField(20);
        vehicleInput.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        inputPanel.add(inputLabel);
        inputPanel.add(vehicleInput);
        bottomPanel.add(inputPanel, BorderLayout.NORTH);

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 0));
        buttonPanel.setBackground(new Color(240, 248, 255));

        JButton addButton = createStyledButton("Add Vehicle", new Color(46, 204, 113));  // green
        JButton serveButton = createStyledButton("Serve Vehicle", new Color(52, 152, 219)); // blue
        JButton displayButton = createStyledButton("Display Queue", new Color(241, 196, 15)); // yellow
        JButton exitButton = createStyledButton("Exit", new Color(231, 76, 60)); // red

        buttonPanel.add(addButton);
        buttonPanel.add(serveButton);
        buttonPanel.add(displayButton);
        buttonPanel.add(exitButton);
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);

        // Queue count
        queueCountLabel = new JLabel("Current Vehicles in Queue: 0");
        queueCountLabel.setHorizontalAlignment(SwingConstants.CENTER);
        queueCountLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        bottomPanel.add(queueCountLabel, BorderLayout.SOUTH);

        frame.add(bottomPanel, BorderLayout.SOUTH);

        // --- EVENT LISTENERS ---
        addButton.addActionListener(e -> addVehicle());
        serveButton.addActionListener(e -> serveVehicle());
        displayButton.addActionListener(e -> displayQueue());
        exitButton.addActionListener(e -> System.exit(0));

        // --- DISPLAY FRAME ---
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(bgColor);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void addVehicle() {
        String vehicle = vehicleInput.getText().trim();
        if (!vehicle.isEmpty()) {
            driveThruQueue.add(vehicle);
            JOptionPane.showMessageDialog(null, "✅ " + vehicle + " added to the drive-thru queue.");
            vehicleInput.setText("");
            updateQueueDisplay();
        } else {
            JOptionPane.showMessageDialog(null, " Vehicle name cannot be empty!");
        }
    }

    private void serveVehicle() {
        if (driveThruQueue.isEmpty()) {
            JOptionPane.showMessageDialog(null, " Queue is empty! No vehicles to serve.");
        } else {
            String served = driveThruQueue.poll();
            JOptionPane.showMessageDialog(null, " Vehicle " + served + " has been served!");
            updateQueueDisplay();
        }
    }

    private void displayQueue() {
        if (driveThruQueue.isEmpty()) {
            JOptionPane.showMessageDialog(null, " No vehicles currently in queue.");
        } else {
            StringBuilder sb = new StringBuilder(" Current Queue (Front → Rear):\n\n");
            int position = 1;
            for (String v : driveThruQueue) {
                sb.append(position++).append(". ").append(v).append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        }
    }

    private void updateQueueDisplay() {
        if (driveThruQueue.isEmpty()) {
            queueDisplay.setText(" No vehicles currently in queue.");
        } else {
            StringBuilder sb = new StringBuilder(" Current Queue (Front → Rear):\n\n");
            int position = 1;
            for (String v : driveThruQueue) {
                sb.append(position++).append(". ").append(v).append("\n");
            }
            queueDisplay.setText(sb.toString());
        }
        queueCountLabel.setText("Current Vehicles in Queue: " + driveThruQueue.size());
    }
}
