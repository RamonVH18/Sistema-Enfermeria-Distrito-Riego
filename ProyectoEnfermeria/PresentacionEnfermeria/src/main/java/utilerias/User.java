package utilerias;

/**
 * Clase que almacena el id del enfermero.
 * @author Leonardo Flores Leyva
 */
public class User {
    
    private static Integer id = -1;
    private static String nombre = "Enfermero";
    
    public static void setId(Integer id){
        if(id != null) {User.id = id;}
    }
    
    public static void setNombre(String nombre){
        User.nombre = nombre;
    }
    
    public static Integer getId(){
        return User.id;
    }
    
    public static String getNombre(){
        return User.nombre;
    }
}