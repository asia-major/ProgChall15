import javax.swing.JOptionPane;
/**
 * ProgChall15 class does the following:
 * 1)steps
 *
 * @author Asia Major, amajor@student.sdccd.edu
 * @version v1.0
 * @since 9/13/2025
 */
public class ProgChall15
{
   public static void main(String[] args){
       final double COMM_RATE = 0.02;
       String temp;
       double total, pricePerShare, commission, totalCostshares;
       int numShares;
       
       temp = JOptionPane.showInputDialog("Enter number of shares " +
       "purchased: ");
       numShares = Integer.parseInt(temp);
       temp = JOptionPane.showInputDialog("Enter price per share: ");
       pricePerShare = Double.parseDouble(temp);
       
       totalCostshares = numShares * pricePerShare;
       commission = totalCostshares * COMM_RATE;
       total = totalCostshares + commission;
       
       JOptionPane.showMessageDialog(null, String.format("Total cost of" +
       "shares are: $%,.2f", totalCostshares) +
           String.format("\nCommission cost is: $%,.2f", commission) +
           String.format("\nTotal Cost is: $%,.2f", total));
       
   }
}