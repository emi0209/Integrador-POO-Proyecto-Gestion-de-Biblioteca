import java.util.Calendar;
import java.text.SimpleDateFormat;

public class Prestamo{
    private Socio socio;
    private Libro libro;
    private Calendar fechaRetiro;
    private Calendar fechaDevolucion;
    
    public Prestamo(Socio p_socio, Libro p_libro, Calendar p_fechaRetiro){
        this.setSocio(p_socio);
        this.setLibro(p_libro);
        this.setFechaRetiro(p_fechaRetiro);
        this.setFechaDevolucion(null);
    }
    
    public Prestamo(Socio p_socio, Libro p_libro, Calendar p_fechaRetiro, Calendar p_fechaDevolucion){
        this(p_socio,p_libro,p_fechaRetiro);
        this.setFechaDevolucion(p_fechaDevolucion);
    }
    
    private void setSocio(Socio p_socio){
        this.socio = p_socio;
    }
    
    private void setLibro(Libro p_libro){
        this.libro = p_libro;
    }
    
    private void setFechaRetiro(Calendar p_fechaRetiro){
        this.fechaRetiro =p_fechaRetiro;
    }
    
    private void setFechaDevolucion(Calendar p_fechaDevolucion){
        this.fechaDevolucion = p_fechaDevolucion;
    }
    
    
    public Socio getSocio(){
        return this.socio;
    }
    
    public Libro getLibro(){
        return this.libro;
    }
    
    public Calendar getFechaRetiro(){
        return this.fechaRetiro;
    }
    
    public Calendar getFechaDevolucion(){
        return this.fechaDevolucion;
    }
    
    public void registrarFechaDevolucion(Calendar p_fecha){
        this.setFechaDevolucion(p_fecha);
    }
    
    public boolean vencido(Calendar p_fecha){
        Calendar fechaVencimiento = (Calendar) this.getFechaRetiro().clone();
        fechaVencimiento.add(Calendar.DATE, this.getSocio().getDiasPrestamo());
        
        return p_fecha.after(fechaVencimiento); 
    }
    
    public String toString(){
        SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy/MM/dd");
        String fRetiro = formatoFecha.format(this.getFechaRetiro().getTime());
        
        String fDevolucion = "No devuelto";
        if (this.getFechaDevolucion() != null) {
            fDevolucion = formatoFecha.format(this.getFechaDevolucion().getTime());
        }
        
        return "Retiro: " + fRetiro + " - Devolución: " + fDevolucion + "\n" +
               "Libro: " + this.getLibro().getTitulo() + "\n" +
               "Socio: " + this.getSocio().getNombre();
    }
}