
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class TemperatureConverter extends JFrame
{
    private Container c;
    private JLabel labHeader, labSubHeader, labTemperature, labMsg;
    private JTextField txtTemperature;
    private JButton btnCel2Fah, btnFah2Cel, btnClear;

    public TemperatureConverter()
    {
        c = getContentPane();
        c.setLayout(null);
        c.setBackground(new Color(238, 242, 247));

        // Header
        labHeader = new JLabel("Temperature Converter");
        labHeader.setFont(new Font("Arial", Font.BOLD, 30));
        labHeader.setForeground(new Color(30, 58, 95));
        labHeader.setBounds(80, 35, 490, 45);
        labHeader.setHorizontalAlignment(JLabel.CENTER);

        // Subtitle
        labSubHeader = new JLabel("Convert Celsius and Fahrenheit easily");
        labSubHeader.setFont(new Font("Arial", Font.PLAIN, 16));
        labSubHeader.setForeground(new Color(100, 116, 139));
        labSubHeader.setBounds(80, 80, 490, 25);
        labSubHeader.setHorizontalAlignment(JLabel.CENTER);

        // Main Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);
        panel.setBounds(85, 140, 480, 280);

        // Temperature Label
        labTemperature = new JLabel("Enter Temperature");
        labTemperature.setFont(new Font("Arial", Font.BOLD, 17));
        labTemperature.setForeground(new Color(45, 55, 72));
        labTemperature.setBounds(45, 30, 390, 30);

        // Temperature Input
        txtTemperature = new JTextField();
        txtTemperature.setFont(new Font("Arial", Font.PLAIN, 22));
        txtTemperature.setHorizontalAlignment(JTextField.CENTER);
        txtTemperature.setBounds(45, 70, 390, 45);

        // Celsius to Fahrenheit Button
        btnCel2Fah = new JButton("Celsius to Fahrenheit");
        btnCel2Fah.setFont(new Font("Arial", Font.BOLD, 13));
        btnCel2Fah.setBackground(new Color(37, 99, 235));
        btnCel2Fah.setForeground(Color.WHITE);
        btnCel2Fah.setFocusPainted(false);
        btnCel2Fah.setBounds(35, 135, 195, 45);

        // Fahrenheit to Celsius Button
        btnFah2Cel = new JButton("Fahrenheit to Celsius");
        btnFah2Cel.setFont(new Font("Arial", Font.BOLD, 13));
        btnFah2Cel.setBackground(new Color(16, 145, 110));
        btnFah2Cel.setForeground(Color.WHITE);
        btnFah2Cel.setFocusPainted(false);
        btnFah2Cel.setBounds(250, 135, 195, 45);

        // Result Label
        labMsg = new JLabel("Your result will appear here");
        labMsg.setFont(new Font("Arial", Font.BOLD, 16));
        labMsg.setForeground(new Color(75, 85, 99));
        labMsg.setHorizontalAlignment(JLabel.CENTER);
        labMsg.setBounds(15, 195, 450, 35);

        // Add components to Panel
        panel.add(labTemperature);
        panel.add(txtTemperature);
        panel.add(btnCel2Fah);
        panel.add(btnFah2Cel);
        panel.add(labMsg);

        // Clear Button
        btnClear = new JButton("Clear");
        btnClear.setFont(new Font("Arial", Font.BOLD, 14));
        btnClear.setBackground(new Color(220, 53, 69));
        btnClear.setForeground(Color.WHITE);
        btnClear.setFocusPainted(false);
        btnClear.setBounds(250, 435, 150, 35);

        // Add components to Container
        c.add(labHeader);
        c.add(labSubHeader);
        c.add(panel);
        c.add(btnClear);

        // Action Listener
        class MyListener implements ActionListener
        {
            public void actionPerformed(ActionEvent ae)
            {
                if(ae.getSource() == btnCel2Fah)
                {
                    try
                    {
                        double temp = Double.parseDouble(txtTemperature.getText());

                        double res = (temp * 1.8) + 32;

                        String msg = String.format(
                            "%.2f Celsius = %.2f Fahrenheit", temp, res
                        );

                        labMsg.setForeground(new Color(37, 99, 235));
                        labMsg.setText(msg);
                    }
                    catch(NumberFormatException e)
                    {
                        labMsg.setForeground(Color.RED);
                        labMsg.setText("Please enter valid numbers!");
                    }
                }

                if(ae.getSource() == btnFah2Cel)
                {
                    try
                    {
                        double temp = Double.parseDouble(txtTemperature.getText());

                        double res = (temp - 32) / 1.8;

                        String msg = String.format(
                            "%.2f Fahrenheit = %.2f Celsius", temp, res
                        );

                        labMsg.setForeground(new Color(16, 145, 110));
                        labMsg.setText(msg);
                    }
                    catch(NumberFormatException e)
                    {
                        labMsg.setForeground(Color.RED);
                        labMsg.setText("Please enter valid numbers!");
                    }
                }

                if(ae.getSource() == btnClear)
                {
                    txtTemperature.setText("");
                    labMsg.setText("Your result will appear here");
                    labMsg.setForeground(new Color(75, 85, 99));
                    txtTemperature.requestFocus();
                }
            }
        }

        // Register ActionListener
        MyListener ml = new MyListener();

        btnCel2Fah.addActionListener(ml);
        btnFah2Cel.addActionListener(ml);
        btnClear.addActionListener(ml);

        // Frame Settings
        setTitle("Temperature Converter Application");
        setSize(650, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setVisible(true);
    }
}

// Main Class
public class TemperatureConverterApp
{
    public static void main(String args[])
    {
        TemperatureConverter tc = new TemperatureConverter();
    }
}
