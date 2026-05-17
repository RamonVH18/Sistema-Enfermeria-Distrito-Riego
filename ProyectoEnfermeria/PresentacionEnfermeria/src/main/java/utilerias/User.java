package utilerias;

/**
 * Clase que almacena el id del enfermero.
 * @author Leonardo Flores Leyva
 */
public class User {
    
    private static Integer id = -1;
    
    public static void setId(Integer id){
        if(id != null) {User.id = id;}
    }
    
    public static Integer getId(){
        return User.id;
    }
}