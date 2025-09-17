import java.util.Stack;
import java.util.StringTokenizer;
public class Mathr {
    private static int prioridad(String operador) {
        return switch (operador) {
            case "~" -> 4;
            case "^" -> 3;
            case "*", "/" -> 2;
            case "+", "-" -> 1;
            case "(",")" -> 0;
            default -> -1;
        }; // Prioridad inválida
    }
 public static String PostfijoString(String infijo) {
    Stack<String> pila = new Stack<>();
    StringBuilder postfijo = new StringBuilder();
    
    String[] tokens = infijo.split("(?<=[-+*/^()~])|(?=[-+*/^()~])");

    for (String token : tokens) {
        token = token.trim();
        if (token.isEmpty()) continue;

        if (token.equals("(")) {
            pila.push(token);
        } else if (token.equals(")")) {
            while (!pila.isEmpty() && !pila.peek().equals("(")) {
                postfijo.append(pila.pop()).append(" ");
            }
            if (!pila.isEmpty()) {
                pila.pop(); 
            }
        } else if ("+-*/^~".contains(token)) { // El token es un operador
           
            while (!pila.isEmpty() && !"(".equals(pila.peek())) {
                int p1 = prioridad(token);
                int p2 = prioridad(pila.peek());
                // Verificar la asociatividad
                boolean esAsociativoDerecha = token.equals("~") || token.equals("^");

                if ((!esAsociativoDerecha && p1 <= p2) || (esAsociativoDerecha &&  p1< p2)) {
                    postfijo.append(pila.pop()).append(" ");
                } else {
                    break;
                }
            }
            pila.push(token);
        } else { // El token es un operando (un número)
            postfijo.append(token).append(" ");
        }
    }

    while (!pila.isEmpty()) {
        postfijo.append(pila.pop()).append(" ");
    }
        return postfijo.toString().trim();
    }
    public float EvaluarPostfijo(String postfijo){
        StringTokenizer tokenizer = new StringTokenizer(postfijo, " ");
        Stack<Double> pila = new Stack<>();
        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();
            if(!"+-*/^~".contains(token)){
                double numero = Double.parseDouble(token);
                pila.push(numero);
            }
            else if (token.equals("~")) { // operador unario
                double a = pila.pop();
                pila.push(-a); 
            }
            else { // operadores binarios
                double b = pila.pop(); // segundo operando
                double a = pila.pop(); // primer operando
                switch (token) {
                    case "+" -> pila.push(a + b);
                    case "-" -> pila.push(a - b);
                    case "*" -> pila.push(a * b);
                    case "/" -> pila.push(a / b);
                    case "^" -> pila.push(Math.pow(a, b));
                    default -> throw new IllegalArgumentException("Operador desconocido: " + token);
                }
            }
        }

        return pila.pop().floatValue();
    }
    public double Calcular(String infijo){
        String postFijo = PostfijoString(infijo);
        double resultado = EvaluarPostfijo(postFijo);
        return resultado;
    }
    public static void main(String[] args) {
        String infijo= "~~~8*~1";
        String postfijo = PostfijoString(infijo);
        System.out.println(postfijo);
    }
}
