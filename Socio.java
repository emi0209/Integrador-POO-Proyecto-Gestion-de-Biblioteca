import java.util.*;
/**
 * Write a description of class Socio here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public abstract class Socio{
    private ArrayList<Prestamo> prestamos;
    private int dniSocio;
    private String nombre;
    private int diasPrestamo;
    
    public Socio(int p_dniSocio, String p_nombre, int p_diasPrestamo){
        setDniSocio(p_dniSocio);
        setNombre(p_nombre);
        setDiasPrestamo(p_diasPrestamo);
        this.setPrestamos(new ArrayList<Prestamo>());
    }
    
    private void setDniSocio(int p_dniSocio){
        this.dniSocio = p_dniSocio;
    }
    
    private void setNombre(String p_nombre){
        this.nombre = p_nombre;
    }
    
    protected void setDiasPrestamo(int p_diasPrestamo) {
        this.diasPrestamo = p_diasPrestamo;
    }
    
    private void setPrestamos(ArrayList<Prestamo> p_prestamos){
        this.prestamos = p_prestamos;
    }
    
    public int getDniSocio(){
        return this.dniSocio;
    }
    
    public String getNombre(){
        return this.nombre;
    }
    
    public int getDiasPrestamo(){
        return this.diasPrestamo;
    }
    
    public ArrayList<Prestamo> getPrestamos(){
        return this.prestamos;
    }
    
    public boolean agregarPrestamo(Prestamo p_prestamo) {
        return this.getPrestamos().add(p_prestamo);
    }
    
    public boolean quitarPrestamo(Prestamo p_prestamo) {
        return this.getPrestamos().remove(p_prestamo);
    }
    
    public int cantLibrosPrestados(){
        int cantidad = 0;
        
        for(Prestamo unPrestamo : this.getPrestamos()){
            if(unPrestamo.getFechaDevolucion() == null){
                cantidad++;
            }
        }
        
        return cantidad;
    }
    
    @Override
    public String toString() {
        return "D.N.I.: " + this.getDniSocio() + " || " + this.getNombre() + 
               " (" + this.soyDeLaClase() + ") || Libros Prestados: " + this.cantLibrosPrestados();
    }
    
    public boolean puedePedir() {
        Calendar hoy = Calendar.getInstance();
        for (Prestamo unPrestamo : this.getPrestamos()) {
            if (unPrestamo.getFechaDevolucion() == null && unPrestamo.vencido(hoy)) {
                return false;
            }
        }
        return true;
    }
    
    public abstract String soyDeLaClase();
    
    
}