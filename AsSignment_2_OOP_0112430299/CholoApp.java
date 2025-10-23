
import javax.swing.*;
import java.awt.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class CholoApp extends JFrame {

    private JComboBox<String> sourceBox, destinationBox;
    private JButton startRideBtn, stopRideBtn;
    private JTextArea rideInfoArea;
    private JButton[] driverButtons;
    private Driver[] drivers;
    private Ride currentRide = null;
    private ArrayList<Ride> rideHistory = new ArrayList<>();

    private String[] locations = {"Azimpur", "Gulshan", "UIU"};
    private int[][] distanceMatrix = {
            {0, 9, 5},
            {9, 0, 8},
            {5, 8, 0}
    };

    private int selectedDriverIndex = -1;

    public CholoApp() {
        setTitle("Cholo Ride-Sharing System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 500);
        setLayout(new BorderLayout());

        
        JPanel locationPanel = new JPanel();
        locationPanel.setBorder(BorderFactory.createTitledBorder("Select Locations"));
        sourceBox = new JComboBox<>(locations);
        destinationBox = new JComboBox<>(locations);
        locationPanel.add(new JLabel("Source:"));
        locationPanel.add(sourceBox);
        locationPanel.add(new JLabel("Destination:"));
        locationPanel.add(destinationBox);

         
        JPanel driverPanel = new JPanel();
        driverPanel.setBorder(BorderFactory.createTitledBorder("Available Drivers"));
        driverPanel.setLayout(new GridLayout(1, 3, 10, 10));

        drivers = new Driver[]{
                new Driver("Sakib", true),
                new Driver("Tashfia", true),
                new Driver("Rafiq", false) // Busy by default
        };

        driverButtons = new JButton[drivers.length];
        for (int i = 0; i < drivers.length; i++) {
            driverButtons[i] = new JButton(drivers[i].getName());
            updateDriverButton(driverButtons[i], drivers[i].isAvailable());
            int finalI = i;
            driverButtons[i].addActionListener(e -> handleDriverSelection(finalI));
            driverPanel.add(driverButtons[i]);
        }

         
        JPanel controlPanel = new JPanel();
        startRideBtn = new JButton("Start Ride");
        stopRideBtn = new JButton("Stop Ride");
        stopRideBtn.setEnabled(false);

        startRideBtn.addActionListener(e -> startRide());
        stopRideBtn.addActionListener(e -> stopRide());
        controlPanel.add(startRideBtn);
        controlPanel.add(stopRideBtn);

         
        rideInfoArea = new JTextArea(10, 30);
        rideInfoArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(rideInfoArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Ride Summary"));

         
        add(locationPanel, BorderLayout.NORTH);
        add(driverPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);
        add(scrollPane, BorderLayout.EAST);
    }

    
    private void updateDriverButton(JButton button, boolean available) {
        button.setBackground(available ? Color.GREEN : Color.RED);
        button.setOpaque(true);
        button.setBorderPainted(false);
    }

    private void handleDriverSelection(int index) {
        if (!drivers[index].isAvailable()) {
            System.out.println("Driver is currently busy. Please select another driver.");
            JOptionPane.showMessageDialog(this, "Driver is currently busy. Please select another driver.");
            selectedDriverIndex = -1;
        } else {
            selectedDriverIndex = index;
            System.out.println("Driver " + drivers[index].getName() + " selected.");
        }
    }

    private void startRide() {
        String source = (String) sourceBox.getSelectedItem();
        String destination = (String) destinationBox.getSelectedItem();

        if (source.equals(destination)) {
            System.out.println("Source and Destination can't be the same");
            JOptionPane.showMessageDialog(this, "Source and Destination can't be the same!");
            return;
        }

        if (selectedDriverIndex == -1) {
            System.out.println("Please select an available driver first.");
            JOptionPane.showMessageDialog(this, "Please select an available driver first.");
            return;
        }

        Driver driver = drivers[selectedDriverIndex];
        driver.setAvailable(false);
        updateDriverButton(driverButtons[selectedDriverIndex], false);

        int srcIdx = getLocationIndex(source);
        int destIdx = getLocationIndex(destination);
        int distance = distanceMatrix[srcIdx][destIdx];

        currentRide = new Ride(driver.getName(), source, destination, distance);

        System.out.println("Ride Started! Driver " + driver.getName() + " is on the way from " + source + " to " + destination + ".");
        JOptionPane.showMessageDialog(this, "Ride Started! Driver " + driver.getName() + " is on the way from " + source + " to " + destination + ".");

        stopRideBtn.setEnabled(true);
    }

    private void stopRide() {
        if (currentRide == null) {
            System.out.println("No active ride to stop. Please start a ride first.");
            JOptionPane.showMessageDialog(this, "No active ride to stop. Please start a ride first.");
            return;
        }

        Driver driver = drivers[selectedDriverIndex];
        driver.setAvailable(true);
        updateDriverButton(driverButtons[selectedDriverIndex], true);

        rideInfoArea.append(currentRide.toString() + "\n\n");
        rideHistory.add(currentRide);
        saveRideToFile(currentRide);

        System.out.println(currentRide.toString());
        JOptionPane.showMessageDialog(this, "Ride Completed! " + currentRide.getDriver() + " has finished the trip.");

        currentRide = null;
        stopRideBtn.setEnabled(false);
    }

    private void saveRideToFile(Ride ride) {
        try (FileWriter writer = new FileWriter("rides.txt", true)) {
            writer.write(ride.toString() + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private int getLocationIndex(String location) {
        for (int i = 0; i < locations.length; i++) {
            if (locations[i].equals(location)) return i;
        }
        return -1;
    }

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CholoApp app = new CholoApp();
            app.setVisible(true);
        });
    }
}


