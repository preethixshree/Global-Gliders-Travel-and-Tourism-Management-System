package tourism;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CurrencyConverter extends JFrame implements ActionListener {

    JComboBox<String> fromCurrency, toCurrency;
    JTextField amountField, resultField;
    JButton convertButton, clearButton;

    String[] currencies = {"INR", "USD", "EUR", "GBP"};

    double[][] exchangeRates = {
        {1, 0.012, 0.011, 0.0098},  
        {83.0, 1, 0.92, 0.81},      
        {90.0, 1.09, 1, 0.88},      
        {102.0, 1.23, 1.14, 1}       
    };

    public CurrencyConverter() {
        setTitle("Currency Converter");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255));

        JLabel heading = new JLabel("Currency Converter");
        heading.setBounds(140, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 22));
        heading.setForeground(new Color(0, 102, 204));
        add(heading);

        JLabel fromLabel = new JLabel("From:");
        fromLabel.setBounds(50, 80, 100, 25);
        fromLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(fromLabel);

        fromCurrency = new JComboBox<>(currencies);
        fromCurrency.setBounds(120, 80, 120, 25);
        add(fromCurrency);

        JLabel toLabel = new JLabel("To:");
        toLabel.setBounds(270, 80, 50, 25);
        toLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(toLabel);

        toCurrency = new JComboBox<>(currencies);
        toCurrency.setBounds(320, 80, 120, 25);
        add(toCurrency);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(50, 130, 100, 25);
        amountLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(150, 130, 200, 25);
        add(amountField);

        JLabel resultLabel = new JLabel("Result:");
        resultLabel.setBounds(50, 180, 100, 25);
        resultLabel.setFont(new Font("Tahoma", Font.PLAIN, 16));
        add(resultLabel);

        resultField = new JTextField();
        resultField.setBounds(150, 180, 200, 25);
        resultField.setEditable(false);
        add(resultField);

        convertButton = new JButton("Convert");
        convertButton.setBounds(100, 240, 120, 30);
        convertButton.setBackground(new Color(0, 153, 76));
        convertButton.setForeground(Color.WHITE);
        convertButton.setFocusPainted(false);
        add(convertButton);

        clearButton = new JButton("Clear");
        clearButton.setBounds(260, 240, 120, 30);
        clearButton.setBackground(new Color(204, 0, 0));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        add(clearButton);

        convertButton.addActionListener(this);
        clearButton.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == convertButton) {
            try {
                double amount = Double.parseDouble(amountField.getText());
                int fromIndex = fromCurrency.getSelectedIndex();
                int toIndex = toCurrency.getSelectedIndex();
                double convertedAmount = amount * exchangeRates[fromIndex][toIndex];
                resultField.setText(String.format("%.2f", convertedAmount));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number!");
            }
        } else if (ae.getSource() == clearButton) {
            amountField.setText("");
            resultField.setText("");
        }
    }

    public static void main(String[] args) {
        new CurrencyConverter();
    }
}
