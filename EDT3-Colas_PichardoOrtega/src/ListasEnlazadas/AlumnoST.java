package ListasEnlazadas;

public class AlumnoST {
    private String numCtrl;
    private String nombre;
    private String apellidos;
    private int carrera;
    private int semestre;

    public AlumnoST(String numCtrl, String nombre, String apellidos, int carrera, int semestre) {
        this.numCtrl = numCtrl;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.carrera = carrera;
        this.semestre = semestre;
    }

    public String getNumCtrl() {return numCtrl;}
    public void setNumCtrl(String numCtrl) {this.numCtrl = numCtrl;}
    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public String getApellidos() {return apellidos;}
    public void setApellidos(String apellidos) {this.apellidos = apellidos;}
    public int getCarrera() {return carrera;}
    public void setCarrera(int carrera) {this.carrera = carrera;}
    public int getSemestre() {return semestre;}
    public void setSemestre(int semestre) {this.semestre = semestre;}
}