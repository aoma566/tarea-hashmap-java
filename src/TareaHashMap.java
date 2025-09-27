import java.util.HashMap;

public class TareaHashMap {
    public static void main(String[] args) {
        
        
        HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre", "Anderson Marcillo");
        informacionPersonal.put("edad", "25");
        informacionPersonal.put("ciudad", "ROCAFUERTE");

        System.out.println(" Estado inicial del HashMap ");
        System.out.println(informacionPersonal);

        
        informacionPersonal.put("ciudad", "JUNIN");
        informacionPersonal.put("profesion", "Estudiante");

        System.out.println("\n Despues de modificar ciudad y agregar profesion");
        System.out.println(informacionPersonal);

        
        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.putIfAbsent("telefono", "0959693509");
        }

        System.out.println("\nDespues de verificar/agregar telefono");
        System.out.println(informacionPersonal);

        
        System.out.println("\nAntes de eliminar edad: " + informacionPersonal);
        informacionPersonal.remove("edad");
        System.out.println("Despues de eliminar edad: " + informacionPersonal);


        System.out.println("\nContenido final del HashMap");
        System.out.println(informacionPersonal);
    }
}
