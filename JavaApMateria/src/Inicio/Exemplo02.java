
import javax.swing.JOptionPane;


/**
 *
 * @author lucas_26033
 */
public class Exemplo02 {
public static void main (String[] args ){
    int x;
    
    x=Integer.parseInt(JOptionPane.showInputDialog("Digite o número"));
    if(x>=10 && x%4==0){
        x =+2;
        
        JOptionPane.showMessageDialog(null, "O valor de x mais 2=" +x );
        
    } else if(x<10&&4!=0){
      x-=1;
    JOptionPane.showMessageDialog(null,"O valor de x menos 1"+ x );
    
    }else{
    
    JOptionPane.showMessageDialog(null, "O valor de x é=" +x);
        
   }
    
 }

}