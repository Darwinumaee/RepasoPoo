package PersonaTeclado;

public class Persona {
    private final static char SEXO_DEF = 'H';
    public static final int INFRAPESO = -1;
    public static final int PESO_IDEAL = 0;
    public static final int SOBREPESO = 1;

    private String CURP;
    
    private String nombre;
    private int edad;
    private char sexo;
    private double peso;
    private double altura;
    
    public Persona() {
        this("", 0, SEXO_DEF, 0, 0);
    }

    public Persona(String nombre, int edad, char sexo) {
        this(nombre, edad, sexo, 0 , 0);
    }

    public Persona(String nombre, int edad, char sexo, double peso, double altura){
        this.nombre = nombre;
        this.edad = edad;
        this.peso = peso;
        this.altura = altura;
        generarCurp();
        this.sexo = sexo;
        comprobarSexo();
    }

    private void comprobarSexo(){
        if (sexo != 'H' && sexo != 'M'){
            this.sexo = SEXO_DEF;
        }
    }

    private void generarCurp(){
        final int divisor = 18;

        int numCurp = ((int) Math.floor(Math.random()*(100000000 - 10000000)+10000000));
        int res = numCurp - (numCurp / divisor * divisor);

        char letraCurp = generarLetraCurp(res);

        CURP = Integer.toString(numCurp) + letraCurp;
    }

    private char generarLetraCurp(int res){
        char letras[] = {
            'A', 'B', 'C', 'D', 'E', 'F',
            'G', 'H', 'I', 'J', 'K', 'L',
            'M', 'N', 'O', 'P', 'Q', 'R',
            'S', 'T', 'U', 'V', 'W', 'X',
            'Y', 'Z'
        };
        return letras[res];
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    @Override
    public String toString() {
        String sexo;
        if (this.sexo == 'H'){
            sexo = "Hombre";
        } else {
            sexo = "Mujer";
        }
        return "Información de la Persona: \n" 
        + "CURP: " + CURP + "\n" 
        + "Nombre: " + nombre + "\n"
        + "Edad: " + edad  + " años\n"
        + "Sexo: " + sexo + "\n" 
        + "Peso: " + peso + " kg\n"
        + "Altura: " + altura + " metros\n";
    }
    
    
}
