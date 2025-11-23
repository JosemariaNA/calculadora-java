package clases;

public class Main {
    
    public static void main(String[] args){
        
        Interfaz v = new  Interfaz();
        
        v.setVisible(true);
        v.setTitle("Calculadora");
        v.setResizable(false);
        v.setLocationRelativeTo(null);
        
        System.out.println("Ejecutando...");
    }
}
