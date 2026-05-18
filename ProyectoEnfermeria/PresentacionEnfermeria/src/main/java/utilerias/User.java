package utilerias;

/**
 * @author Rodrigo Tovar Vidal
 * @author Leonardo Flores Leyva
 * @author Ramón Valencia Hernández
 * @author Isaac Eduardo Guerrero Ayón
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