import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class TemperatureConverter extends JFrame
{
	private Container c;
	private JLabel labHeader, labTemperature, labMsg;
	private JTextField txtTemperature;
	private JButton btnCel2Fah, btnFah2Cel;

	public TemperatureConverter()
	{

		 c 		=	getContentPane();
		FlowLayout fl 	=	new FlowLayout(FlowLayout.CENTER, 20,20);
		c.setLayout(fl);
		
		

		labHeader 	=	new JLabel("Temperature Converter Application");
		labTemperature  = 	new JLabel("Enter Temperature:");
		txtTemperature 	=	new JTextField(15);
		btnCel2Fah 	=	new JButton("Celsius to Fah");
		btnFah2Cel 	=	new JButton("Fah to Celsius");
		labMsg 		=	new JLabel("");

		
		Font 	f 	=	new Font("Times New Roman", Font.BOLD, 40);
		labHeader.setFont(f);
		labTemperature.setFont(f);
		txtTemperature.setFont(f);
		btnCel2Fah.setFont(f);
		btnFah2Cel.setFont(f);
		labMsg.setFont(f);

		
		c.add(labHeader);
		c.add(labTemperature);
		c.add(txtTemperature);
		c.add(btnCel2Fah);
		c.add(btnFah2Cel);
		c.add(labMsg);

		
		class MyListener implements ActionListener
		{


			public void actionPerformed(ActionEvent ae)
			{

				
				if(ae.getSource() == btnCel2Fah)
				{
					String msg 	=	"";
					try
					{
												double temp	=	Double.parseDouble(txtTemperature.getText());
						double res = (temp * 1.8) +32;
						msg = temp + "cel = " + res + " fah";
						labMsg.setForeground(Color.BLUE);
						labMsg.setText(msg);
						
				


					}
					catch(NumberFormatException e)
					{

						msg 	=	"Please Enter Numbers Only";		
						labMsg.setForeground(Color.RED);
						labMsg.setText(msg);	
		
					}


				}

				if(ae.getSource() == btnFah2Cel)
				{
					String msg 	=	"";
					try
					{
			
						double temp =
					Double.parseDouble(txtTemperature.getText());
	
						double res = (temp - 32)/1.8;
						msg = temp + " fah = " + res + " cel";
						labMsg.setForeground(Color.BLUE);
						labMsg.setText(msg);

					}
					catch(NumberFormatException e)	
					{
						msg 	=	"Please Enter Numbers Only";
						labMsg.setForeground(Color.RED);
						labMsg.setText(msg);

					}
					
		
				} 


			
			
			}


			
		}		
		MyListener ml 	=	new MyListener();
		btnCel2Fah.addActionListener(ml);
		btnFah2Cel.addActionListener(ml);
		setTitle("Temperature Converter App");
		setSize(650,500);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
		setVisible(true);


	}
}

class TemperatureConverteApp
	{
		public static void main(String args[])
		{
			TemperatureConverter eo 	=	new TemperatureConverter();
		}

	}