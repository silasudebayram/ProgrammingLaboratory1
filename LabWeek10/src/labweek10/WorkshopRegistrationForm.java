/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labweek10;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class WorkshopRegistrationForm extends JFrame {

    private static final String PLACEHOLDER_WORKSHOP = "-- Select workshop --";
    private static final int KIT_FEE = 30;

    private final JTextField nameField;
    private final JComboBox<String> workshopCombo;
    private final JRadioButton morningRadio;
    private final JRadioButton afternoonRadio;
    private final ButtonGroup sessionGroup;
    private final JCheckBox materialsCheckBox;
    private final JLabel totalFeeLabel;
    private final JLabel warningLabel;
    private final JTextArea summaryArea;
    private final JButton confirmButton;
    private final JButton clearButton;

    public WorkshopRegistrationForm() {
        setTitle("Workshop Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 420);
        setLocationRelativeTo(null);

        nameField = new JTextField(18);

        workshopCombo = new JComboBox<>(new String[]{
                PLACEHOLDER_WORKSHOP,
                "Robotics",
                "Design",
                "Coding"
        });

        morningRadio = new JRadioButton("Morning");
        afternoonRadio = new JRadioButton("Afternoon");
        sessionGroup = new ButtonGroup();
        sessionGroup.add(morningRadio);
        sessionGroup.add(afternoonRadio);

        materialsCheckBox = new JCheckBox("Materials kit (+30 TL)");

        totalFeeLabel = new JLabel("0 TL");
        totalFeeLabel.setFont(totalFeeLabel.getFont().deriveFont(Font.BOLD, 14f));

        warningLabel = new JLabel(" ");
        warningLabel.setForeground(new Color(180, 0, 0));

        summaryArea = new JTextArea(10, 24);
        summaryArea.setEditable(false);
        summaryArea.setLineWrap(true);
        summaryArea.setWrapStyleWord(true);
        summaryArea.setBorder(new EmptyBorder(8, 8, 8, 8));

        confirmButton = new JButton("Confirm");
        clearButton = new JButton("Clear");

        buildLayout();
        attachListeners();
        resetFormState();
    }

    private void buildLayout() {
        JPanel mainPanel = new JPanel(new BorderLayout(16, 0));
        mainPanel.setBorder(new EmptyBorder(16, 16, 16, 16));

        JPanel leftContainer = new JPanel(new BorderLayout(0, 10));

        JPanel controlsGrid = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        controlsGrid.add(new JLabel("Participant name"), gbc);

        gbc.gridx = 1;
        controlsGrid.add(nameField, gbc);

        gbc.gridx = 2;
        controlsGrid.add(new JLabel("Session"), gbc);

        JPanel sessionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        sessionPanel.add(morningRadio);
        sessionPanel.add(afternoonRadio);
        gbc.gridx = 3;
        controlsGrid.add(sessionPanel, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        controlsGrid.add(new JLabel("Workshop"), gbc);

        gbc.gridx = 1;
        controlsGrid.add(workshopCombo, gbc);

        gbc.gridx = 2;
        controlsGrid.add(new JLabel("Optional materials"), gbc);

        gbc.gridx = 3;
        controlsGrid.add(materialsCheckBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        controlsGrid.add(new JLabel("Total fee"), gbc);

        gbc.gridx = 1;
        controlsGrid.add(totalFeeLabel, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        buttonPanel.add(confirmButton);
        buttonPanel.add(clearButton);
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        controlsGrid.add(buttonPanel, gbc);
        gbc.gridwidth = 1;

        warningLabel.setBorder(new EmptyBorder(4, 6, 0, 6));

        leftContainer.add(controlsGrid, BorderLayout.NORTH);
        leftContainer.add(warningLabel, BorderLayout.CENTER);

        JPanel summaryPanel = new JPanel(new BorderLayout(0, 6));
        summaryPanel.setPreferredSize(new Dimension(260, 0));
        JLabel summaryTitle = new JLabel("Registration summary");
        summaryTitle.setFont(summaryTitle.getFont().deriveFont(Font.BOLD));
        summaryPanel.add(summaryTitle, BorderLayout.NORTH);
        summaryPanel.add(new JScrollPane(summaryArea), BorderLayout.CENTER);

        mainPanel.add(leftContainer, BorderLayout.CENTER);
        mainPanel.add(summaryPanel, BorderLayout.EAST);

        setContentPane(mainPanel);
    }

    private void attachListeners() {
        ActionListener feeUpdater = e -> updateTotalFee();
        workshopCombo.addActionListener(feeUpdater);
        materialsCheckBox.addActionListener(feeUpdater);

        confirmButton.addActionListener(e -> handleConfirm());
        clearButton.addActionListener(e -> resetFormState());
    }

    private int calculateTotalFee() {
        String selectedWorkshop = (String) workshopCombo.getSelectedItem();
        if (selectedWorkshop == null || PLACEHOLDER_WORKSHOP.equals(selectedWorkshop)) {
            return 0;
        }

        int baseFee = switch (selectedWorkshop) {
            case "Robotics" -> 150;
            case "Design" -> 100;
            case "Coding" -> 120;
            default -> 0;
        };

        int kitCost = materialsCheckBox.isSelected() ? KIT_FEE : 0;
        return baseFee + kitCost;
    }

    private void updateTotalFee() {
        totalFeeLabel.setText(calculateTotalFee() + " TL");
    }

    private void handleConfirm() {
        String participantName = nameField.getText().trim();
        String selectedWorkshop = (String) workshopCombo.getSelectedItem();
        String selectedSession = getSelectedSession();

        if (participantName.isEmpty()) {
            warningLabel.setText("Enter participant name.");
            return;
        }

        if (selectedWorkshop == null || PLACEHOLDER_WORKSHOP.equals(selectedWorkshop)) {
            warningLabel.setText("Select a workshop.");
            return;
        }

        if (selectedSession == null) {
            warningLabel.setText("Select a session.");
            return;
        }

        warningLabel.setText(" ");
        int totalFee = calculateTotalFee();
        String kitChoice = materialsCheckBox.isSelected() ? "Yes" : "No";

        String summary = String.format(
                "Name: %s%nWorkshop: %s%nSession: %s%nMaterials kit: %s%nTotal fee: %d TL",
                participantName,
                selectedWorkshop,
                selectedSession,
                kitChoice,
                totalFee
        );
        summaryArea.setText(summary);
    }

    private String getSelectedSession() {
        if (morningRadio.isSelected()) {
            return "Morning";
        }
        if (afternoonRadio.isSelected()) {
            return "Afternoon";
        }
        return null;
    }

    private void resetFormState() {
        nameField.setText("");
        workshopCombo.setSelectedIndex(0);
        sessionGroup.clearSelection();
        materialsCheckBox.setSelected(false);
        warningLabel.setText(" ");
        summaryArea.setText("");
        totalFeeLabel.setText("0 TL");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            WorkshopRegistrationForm frame = new WorkshopRegistrationForm();
            frame.setVisible(true);
        });
    }
}