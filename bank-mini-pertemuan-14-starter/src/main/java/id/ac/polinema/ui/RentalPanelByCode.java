/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.polinema.ui;

import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
/**
 *
 * @author TAMA
 */
public class RentalPanelByCode extends JFrame {
    public RentalPanelByCode() {
        setTitle("CARMENT - Gear Info (By Code)");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(2, 2, 6, 6));
        panel.setBorder(BorderFactory.createTitledBorder("Gear Info"));
        panel.add(new JLabel("Gear:"));
        panel.add(new JTextField(12));
        panel.add(new JLabel("Daily Rate:"));
        panel.add(new JTextField(12));

        add(panel);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new RentalPanelByCode().setVisible(true));
    }
}

