/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentinformationsystem;



/**
 *
 * @author Asus
 */
public class StudentInformationSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        java.awt.EventQueue.invokeLater(() -> {
                        StudentGUI gui = new StudentGUI();
                        gui.setVisible(true);
                        gui.setAlwaysOnTop(true);
                        });      
    }
    
}
