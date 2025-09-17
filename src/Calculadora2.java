import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.Arrays;
import javax.swing.*;

public class Calculadora2{

    Mathr math= new Mathr();
    int boardWith = 340;
    int boardHeight = 485;
    String infix = "";
    
    JFrame frame = new JFrame("Calculator");
    JPanel displayJPanel = new JPanel();
    JTextField displayText = new JTextField();

    JPanel buttonsPanel = new JPanel(new GridLayout(5,4,6,6));

    Color negro_fondo = new Color(0,0,0);
    Color negro_btm = new Color(20,20,20);
    Color azil_ig = new Color(47,77,241);
    Color verde_op = new Color(47,158,47);
    Color blanco_txt = new Color(255,255,255);
    Font font = new Font("Arial", Font.PLAIN, 30);

    String[] buttonValues = {
        "C","(",")","/",
        "7","8","9","+",
        "4","5","6","-",
        "1","2","3","*",
        "+/-","0",".","="
    };
    String[] buttonOp = {
        "+","-","/","*"
    };
    String [] buttonExt = {
        "="
    };


    public Calculadora2() {
        
        frame.setLayout(new BorderLayout());
        frame.setSize(boardWith, boardHeight);
        frame.setBackground(blanco_txt);
        
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        CrearDisplayPanel();
        CrearDisplayLabel();
        CrearPanelButtons();
        frame.setVisible(true);
    }

    private void CrearDisplayPanel(){
        this.displayJPanel.setLayout(new BorderLayout());
        this.displayJPanel.setBackground(negro_fondo);
        this.frame.add(this.displayJPanel, BorderLayout.NORTH);
    }
    private void CrearDisplayLabel(){
        this.displayText.setHorizontalAlignment(JTextField.RIGHT);
        this.displayText.setBackground(negro_fondo);
        this.displayText.setFont(font);
        this.displayText.setBorder(null);
        this.displayJPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 120, 0));
        this.displayText.setForeground(this.blanco_txt);
        this.displayText.setOpaque(true);
        this.displayText.setText("0");
        this.displayJPanel.add(displayText, BorderLayout.CENTER);
    }


    private void CrearPanelButtons(){
        for (int index = 0; index < buttonValues.length; index++) {
            String value = buttonValues[index];
            RoundedButton button = new RoundedButton(value);
            button.setText(value);
            button.setFont(this.font);

            if (Arrays.asList(buttonExt).contains(value)) {
                button.setBackground(azil_ig);
                button.setForeground(negro_fondo);
            }
            else if (Arrays.asList(buttonOp).contains(value)) {
                button.setBackground(verde_op);
                button.setForeground(negro_fondo);
    
            }
            else {
                button.setBackground(negro_btm);
                button.setForeground(blanco_txt);
            }
            button.addActionListener(e -> {
                
                if (button.getText().equals("+/-")) {
                    this.displayText.setText(infix+"-");
                    infix += "~";
                    
                }
                else if(button.getText().equals("C")){
                    infix ="";
                    this.displayText.setText(infix);
                }
                else if (button.getText().equals("=")) {
                    infix = this.displayText.getText();
                    double resultado = math.Calcular(infix);
                    String resultadoString = String.format("%.2f",resultado);
                    this.displayText.setText(resultadoString);
                }
                else{
                    infix +=button.getText();
                    this.displayText.setText(infix);

                }
                    });
            buttonsPanel.add(button);
        }
        this.buttonsPanel.setBorder(BorderFactory.createEmptyBorder(3, 2, 2, 2));
        this.frame.add(buttonsPanel, BorderLayout.CENTER);
        this.buttonsPanel.setBackground(negro_fondo);
    }


}
