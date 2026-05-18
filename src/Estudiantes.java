public class Estudiantes {

    private String nombre;
    private String curso;
    private double[] matematicas;
    private double[] lenguaje;
    private double[] ciencias;
    private double[] historia;

    public Estudiantes(String nombre, String curso, double[] matematicas, double[] lenguaje, double[] ciencias, double[] historia) {

        this.nombre = nombre;
        this.curso = curso;
        this.matematicas = matematicas;
        this.lenguaje = lenguaje;
        this.ciencias = ciencias;
        this.historia = historia;
    }

    public Estudiantes(String nombre, String curso) {
        this.nombre = nombre;
        this.curso = curso;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public double[] getMatematicas() {
        return matematicas;
    }

    public void setMatematicas(double[] matematicas) {
        this.matematicas = matematicas;
    }

    public double[] getLenguaje() {
        return lenguaje;
    }

    public void setLenguaje(double[] lenguaje) {
        this.lenguaje = lenguaje;
    }

    public double[] getCiencias() {
        return ciencias;
    }

    public void setCiencias(double[] ciencias) {
        this.ciencias = ciencias;
    }

    public double[] getHistoria() {
        return historia;
    }

    public void setHistoria(double[] historia) {
        this.historia = historia;
    }

}
