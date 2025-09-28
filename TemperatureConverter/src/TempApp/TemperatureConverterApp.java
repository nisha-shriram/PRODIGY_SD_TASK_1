package TempApp;



import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class TemperatureConverterApp extends JFrame{
	
	    private  JTextField inputField;
	    private JComboBox<String> unitSelector;
	    private JLabel resultLabel1, resultLabel2;

	    public TemperatureConverterApp() {
	        // Frame settings
	        setTitle("Temperature Converter");
	        setSize(400, 250);
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setLocationRelativeTo(null);
	        setLayout(new GridLayout(5, 1, 10, 10));

	        // Input panel
	        JPanel inputPanel = new JPanel();
	        inputPanel.add(new JLabel("Enter Temperature:"));
	        inputField = new JTextField(10);
	        inputPanel.add(inputField);

	        // Unit selection
	        String[] units = {"Celsius", "Fahrenheit", "Kelvin"};
	        unitSelector = new JComboBox<>(units);
	        inputPanel.add(unitSelector);

	        add(inputPanel);

	        // Convert button
	        JButton convertButton = new JButton("Convert");
	        add(convertButton);

	        // Result labels
	        resultLabel1 = new JLabel("Result 1: ");
	        resultLabel2 = new JLabel("Result 2: ");
	        add(resultLabel1);
	        add(resultLabel2);

	        // Button action
	        convertButton.addActionListener(new ActionListener() {
	            @Override
	            public void actionPerformed(ActionEvent e) {
	                convertTemperature();
	            }
	        });
	    }

	    private void convertTemperature() {
	        try {
	            double temp = Double.parseDouble(inputField.getText());
	            String unit = (String) unitSelector.getSelectedItem();

	            if (unit.equals("Celsius")) {
	                double f = (temp * 9 / 5) + 32;
	                double k = temp + 273.15;
	                resultLabel1.setText("Fahrenheit: " + String.format("%.2f", f) + " °F");
	                resultLabel2.setText("Kelvin: " + String.format("%.2f", k) + " K");
	            } else if (unit.equals("Fahrenheit")) {
	                double c = (temp - 32) * 5 / 9;
	                double k = (temp - 32) * 5 / 9 + 273.15;
	                resultLabel1.setText("Celsius: " + String.format("%.2f", c) + " °C");
	                resultLabel2.setText("Kelvin: " + String.format("%.2f", k) + " K");
	            } else if (unit.equals("Kelvin")) {
	                double c = temp - 273.15;
	                double f = (temp - 273.15) * 9 / 5 + 32;
	                resultLabel1.setText("Celsius: " + String.format("%.2f", c) + " °C");
	                resultLabel2.setText("Fahrenheit: " + String.format("%.2f", f) + " °F");
	            }
	        } catch (NumberFormatException ex) {
	            JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
	        }
	    }

	    public static void main(String[] args) {
	        SwingUtilities.invokeLater(() -> {
	            new TemperatureConverterApp().setVisible(true);
	        });
	    }
	}


