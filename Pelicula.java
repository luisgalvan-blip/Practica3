
/**
 * Write a description of class Pelicula here.
 * 
 * @author LNGR 
 * @version 
 */
public class Pelicula
{
   private String titulo;
   private String director;
   private int añoEstreno;
   private String genero;
   private int duracion;
   
   public Pelicula(String titulo, String director, int añoEstreno, String genero, int duracion){
       this.titulo = titulo;
       this.director = director;
       this.añoEstreno = añoEstreno;
       this.genero = genero;
       this.duracion = duracion;
   }
   public String getInformacion(){
       return "Titulo: " + titulo +
               "\nDirector: " + director +
               "\nAñoEstreno: " + añoEstreno +
               "\nGenero: " + genero +
               "\nDuracion: " + duracion + " minutos";
   }
   public boolean esClasica(){
       int añoActual=2026;
       return (añoActual - añoEstreno) > 25;
   }
   public String toString(){
       return getInformacion() +
               "\nEs clásica?: " +  (esClasica() ? "Si" : "No") +
               "\n";
   }
   public String getTitulo(){
       return titulo;
   }
}