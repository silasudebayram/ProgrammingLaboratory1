/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gameregistration;


   
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

public class WorkshopRegistrationForm {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Workshop Registration");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(680, 360);
            frame.setLocationRelativeTo(null);

            // Ana Panel
            JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
            mainPanel.setBorder(new EmptyBorder(15, 20, 15, 20));
            frame.setContentPane(mainPanel);

            // Üst Başlık
            JLabel lblHeader = new JLabel("Workshop registration");
            lblHeader.setFont(new Font("SansSerif", Font.BOLD, 18));
            mainPanel.add(lblHeader, BorderLayout.NORTH);

            // Orta 3 Sütunlu Alan
            JPanel centerPanel = new JPanel(new GridLayout(1, 3, 20, 0));

            // --- 1. SÜTUN: İsim ve Atölye Seçimi ---
            JPanel col1 = new JPanel();
            col1.setLayout(new BoxLayout(col1, BoxLayout.Y_AXIS));

            JLabel lblNameTitle = new JLabel("Participant name");
            lblNameTitle.setFont(new Font("SansSerif", Font.BOLD, 13));
            lblNameTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

            JTextField txtName = new JTextField();
            txtName.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
            txtName.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel lblWorkshopTitle = new JLabel("Workshop");
            lblWorkshopTitle.setFont(new Font("SansSerif", Font.BOLD, 13));
            lblWorkshopTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

            String[] workshops = {"Robotics", "Design", "Coding"};
            JComboBox<String> cmbWorkshop = new JComboBox<>(workshops);
            cmbWorkshop.setSelectedIndex(-1); // Başlangıçta seçim yok
            cmbWorkshop.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
            cmbWorkshop.setAlignmentX(Component.LEFT_ALIGNMENT);

            col1.add(lblNameTitle);
            col1.add(Box.createVerticalStrut(5));
            col1.add(txtName);
            col1.add(Box.createVerticalStrut(15));
            col1.add(lblWorkshopTitle);
            col1.add(Box.createVerticalStrut(5));
            col1.add(cmbWorkshop);
            col1.add(Box.createVerticalGlue());

            // --- 2. SÜTUN: Oturum, Materyal, Ücret ve Butonlar ---
            JPanel col2 = new JPanel();
            col2.setLayout(new BoxLayout(col2, BoxLayout.Y_AXIS));

            JLabel lblSessionTitle = new JLabel("Session");
            lblSessionTitle.setFont(new Font("SansSerif", Font.BOLD, 13));
            lblSessionTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

            JPanel sessionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
            sessionPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
            sessionPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

            JRadioButton rbMorning = new JRadioButton("Morning");
            JRadioButton rbAfternoon = new JRadioButton("Afternoon");
            ButtonGroup sessionGroup = new ButtonGroup();
            sessionGroup.add(rbMorning);
            sessionGroup.add(rbAfternoon);

            sessionPanel.add(rbMorning);
            sessionPanel.add(Box.createHorizontalStrut(10));
            sessionPanel.add(rbAfternoon);

            JLabel lblOptTitle = new JLabel("Optional materials");
            lblOptTitle.setFont(new Font("SansSerif", Font.BOLD, 13));
            lblOptTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

            JCheckBox chkMaterials = new JCheckBox("Materials kit (+30 TL)");
            chkMaterials.setAlignmentX(Component.LEFT_ALIGNMENT);

            JPanel feePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
            feePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
            feePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

            JLabel lblFeeTitle = new JLabel("Total fee   ");
            lblFeeTitle.setFont(new Font("SansSerif", Font.BOLD, 13));
            JLabel lblTotalFee = new JLabel("0 TL");
            lblTotalFee.setFont(new Font("SansSerif", Font.BOLD, 15));

            feePanel.add(lblFeeTitle);
            feePanel.add(lblTotalFee);

            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
            buttonPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

            JButton btnConfirm = new JButton("Confirm");
            btnConfirm.setBackground(new Color(45, 45, 45));
            btnConfirm.setForeground(Color.WHITE);
            btnConfirm.setFocusPainted(false);

            JButton btnClear = new JButton("Clear");
            btnClear.setFocusPainted(false);

            buttonPanel.add(btnConfirm);
            buttonPanel.add(Box.createHorizontalStrut(10));
            buttonPanel.add(btnClear);

            col2.add(lblSessionTitle);
            col2.add(Box.createVerticalStrut(5));
            col2.add(sessionPanel);
            col2.add(Box.createVerticalStrut(12));
            col2.add(lblOptTitle);
            col2.add(Box.createVerticalStrut(3));
            col2.add(chkMaterials);
            col2.add(Box.createVerticalStrut(12));
            col2.add(feePanel);
            col2.add(Box.createVerticalStrut(15));
            col2.add(buttonPanel);
            col2.add(Box.createVerticalGlue());

            // --- 3. SÜTUN: Kayıt Özeti ---
            JPanel col3 = new JPanel(new BorderLayout(0, 5));
            JLabel lblSummaryTitle = new JLabel("Registration summary");
            lblSummaryTitle.setFont(new Font("SansSerif", Font.BOLD, 13));

            JTextArea txtSummary = new JTextArea();
            txtSummary.setEditable(false);
            txtSummary.setFont(new Font("SansSerif", Font.PLAIN, 13));
            txtSummary.setBackground(new Color(240, 240, 240));
            txtSummary.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                    new EmptyBorder(8, 8, 8, 8)
            ));

            col3.add(lblSummaryTitle, BorderLayout.NORTH);
            col3.add(txtSummary, BorderLayout.CENTER);

            centerPanel.add(col1);
            centerPanel.add(col2);
            centerPanel.add(col3);
            mainPanel.add(centerPanel, BorderLayout.CENTER);

            // Alt Uyarı Etiketi (JLabel)
            JLabel lblWarning = new JLabel(" ");
            lblWarning.setForeground(new Color(180, 0, 0));
            lblWarning.setFont(new Font("SansSerif", Font.BOLD, 12));
            mainPanel.add(lblWarning, BorderLayout.SOUTH);

            // --- OLAY DİNLEYİCİLERİ (EVENT LISTENERS) ---

            // Görev 2: Anlık Ücret Hesaplama
            ActionListener updateFeeListener = e -> {
                int selectedIndex = cmbWorkshop.getSelectedIndex();
                if (selectedIndex == -1) {
                    lblTotalFee.setText("0 TL");
                    return;
                }

                int fee = 0;
                String selectedWorkshop = (String) cmbWorkshop.getSelectedItem();
                if ("Robotics".equals(selectedWorkshop)) {
                    fee = 150;
                } else if ("Design".equals(selectedWorkshop)) {
                    fee = 100;
                } else if ("Coding".equals(selectedWorkshop)) {
                    fee = 120;
                }

                if (chkMaterials.isSelected()) {
                    fee += 30;
                }

                lblTotalFee.setText(fee + " TL");
            };

            cmbWorkshop.addActionListener(updateFeeListener);
            chkMaterials.addActionListener(updateFeeListener);

            // Görev 3 & 4: Doğrulama ve Özeti Gösterme
            btnConfirm.addActionListener(e -> {
                String name = txtName.getText().trim();

                if (name.isEmpty()) {
                    lblWarning.setText("Enter participant name.");
                    return;
                }
                if (cmbWorkshop.getSelectedIndex() == -1) {
                    lblWarning.setText("Select a workshop.");
                    return;
                }
                if (!rbMorning.isSelected() && !rbAfternoon.isSelected()) {
                    lblWarning.setText("Select a session.");
                    return;
                }

                lblWarning.setText(" ");

                String workshop = (String) cmbWorkshop.getSelectedItem();
                String session = rbMorning.isSelected() ? "Morning" : "Afternoon";
                String kitChoice = chkMaterials.isSelected() ? "Yes" : "No";

                int totalFee = 0;
                if ("Robotics".equals(workshop)) totalFee = 150;
                else if ("Design".equals(workshop)) totalFee = 100;
                else if ("Coding".equals(workshop)) totalFee = 120;
                if (chkMaterials.isSelected()) totalFee += 30;

                String summary = String.format(
                        "Name: %s\nWorkshop: %s\nSession: %s\nMaterials kit: %s\nTotal fee: %d TL",
                        name, workshop, session, kitChoice, totalFee
                );
                txtSummary.setText(summary);
            });

            // Görev 5: Formu Temizleme
            btnClear.addActionListener(e -> {
                txtName.setText("");
                cmbWorkshop.setSelectedIndex(-1);
                sessionGroup.clearSelection();
                chkMaterials.setSelected(false);
                lblWarning.setText(" ");
                txtSummary.setText("");
                lblTotalFee.setText("0 TL");
            });

            frame.setVisible(true);
        });
    }
}
    

