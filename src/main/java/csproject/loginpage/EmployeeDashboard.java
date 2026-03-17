package csproject.loginpage;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

class EmployeeDashboard extends JFrame {
    private JButton home = new JButton("Home");
    public EmployeeDashboard() {
        setTitle("Employee Page");
        setSize(390, 500);
        getContentPane().setBackground(new Color(255, 102, 0));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Image backgroundImage = new ImageIcon(getClass().getResource("/images/BG.jpeg")).getImage();
        BackgroundPanel panel = new BackgroundPanel(backgroundImage);
        panel.setLayout(null);
        
        home.setBounds(140, 400, 100, 35);
        home.setBackground(new Color(0, 70, 60));
        home.setForeground(Color.WHITE);
        home.addActionListener(new HomeButton()); 
        panel.add(home);
        
        setLayout(null);
        setContentPane(panel);
    }

    class HomeButton implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            LoginPage homeBack = new LoginPage();  
            homeBack.setLocation(getLocation());
            homeBack.setSize(getSize());
            homeBack.setVisible(true); 
            dispose();
        }}}
