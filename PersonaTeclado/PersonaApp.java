package PersonaTeclado;

import javax.swing.JOptionPane;

public class PersonaApp {
    
    public static void main(String[] args) {
        
        String nombre = JOptionPane.showInputDialog("Introduce el nombre: ");

        String texto = JOptionPane.showInputDialog("Introduce la edad: ");
        int edad = Integer.parseInt(texto);

        texto = JOptionPane.showInputDialog("Introduce el sexo: ");
        char sexo = texto.charAt(0);

        texto = JOptionPane.showInputDialog("Introduce el peso: ");
        double peso = Double.parseDouble(texto);

        texto = JOptionPane.showInputDialog("Introduce la altura: ");
        double altura = Double.parseDouble(texto);

        Persona persona1 = new Persona();
        Persona persona2 = new Persona(nombre, edad, sexo);
        Persona persona3 = new Persona(nombre, edad, sexo, peso, altura);

        persona1.setNombre("Alondra");
        persona1.setEdad(30);
        persona1.setSexo('M');
        persona1.setPeso(60);
        persona1.setAltura(1.56);
        System.out.println("Datos de la persona 1");
        System.out.println(persona1.toString());
        System.out.println("--------------- \n");

        persona2.setPeso(90.5);
        persona2.setAltura(1.68);
        System.out.println("Datos de la persona 2");
        System.out.println(persona2.toString());
        System.out.println("--------------- \n");

        System.out.println("Datos de la persona 3");
        System.out.println(persona3.toString());
        System.out.println("--------------- \n");
    }
}
