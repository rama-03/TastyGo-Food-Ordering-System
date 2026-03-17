/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package csproject.loginpage;



import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HomeButton implements ActionListener {
    private CustomerDashboard dashboard;

    public HomeButton(CustomerDashboard dashboard) {
        this.dashboard = dashboard;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        LoginPage homeBack = new LoginPage();
        homeBack.setLocation(dashboard.getLocation());
        homeBack.setSize(dashboard.getSize());
        homeBack.setVisible(true);
        dashboard.dispose();
    }}