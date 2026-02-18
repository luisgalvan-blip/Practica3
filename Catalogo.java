
/**
 * Write a description of class Catalogo here.
 * 
 * @author LNGR
 * @version 
 */
import java.util.ArrayList;

public class Catalogo
{
    private ArrayList<Pelicula> peliculas;
    
    public Catalogo(){
        peliculas= new ArrayList<>();   
    }
    
    public void agregarPelicula(Pelicula pelicula){
        peliculas.add(pelicula);
    }
    
    public String getPeliculas(){
        if(peliculas.isEmpty()){
            return "El catalogo esta vacio";
        }
        String resultado= "";
        for(Pelicula p : peliculas){
            resultado += p.toString() + "\n";
        }
        return resultado;
    }
    
    public String buscarPeliculaPorTitulo(String titulo){
        for(Pelicula p: peliculas){
            if(p.getTitulo().equalsIgnoreCase(titulo)){
                return p.toString();
            }
        }
        return "Pelicula no encontrada";
    }
    
    public String toString(){
        return getPeliculas();
    }
}