
/**
 * Write a description of class Main here.
 * 
 * @author LNGR
 * @version 
 */
public class Main
{
    public static void main(String[] args) {
        Catalogo catalogo = new Catalogo();
    
        Pelicula p1 = new Pelicula("Gol","Danny Cannon",1998,"Deportes",118);
        Pelicula p2 = new Pelicula("John Wick 1","Chad Stahelski",2014,"Accion",101);
        Pelicula p3 = new Pelicula("Batman Begins","Christopher Nolan",2005,"Accion",140);
        
        catalogo.agregarPelicula(p1);
        catalogo.agregarPelicula(p2);
        catalogo.agregarPelicula(p3);
        
        System.out.println("Catalogo completo");
        System.out.println(catalogo.getPeliculas());
        
        System.out.println("Busqueda");
        System.out.println(catalogo.buscarPeliculaPorTitulo("Gol"));
    }
}