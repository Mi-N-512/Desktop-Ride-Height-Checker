/*Contributor 2020/07/28 conditional statements lu7/8S
 * 
1.there are 2 types of questions 1 closed- 2 possible answers yes (true)
or No as false
2. Open - more complex,see later.

we will look at an if template in  java 

if(the actual question)
    {

THE CODE THAT WILL BE DONE IF THE ANSWER TO THE QUESTION IS YES OR TRUE
    } else {
            
THE CODE THAT WILL BE DONE IF THE ANSWER TO THE QUESTION IS NO OR FALSE
            }           

EG: at gold reef city you need to be greater than or equal to 1.4 M in hieght(I)to 
ride the roler coster. Write a java class to determine if a rider is allowed.(P)(O)


 */
package conditionalstatement;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class ConditionalStatement {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String heightStr = "";
        double height = 0.0;
        heightStr = JOptionPane.showInputDialog("Enter the riders height");
        height = Double.parseDouble(heightStr);
        if(height >=1.4)
        {
       JOptionPane.showMessageDialog(null,"This person is allowed to ride");
    } else {
        JOptionPane.showMessageDialog(null,"This person is NOT allowed to ride");
}
    }
}