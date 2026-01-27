package pe.gob.sunass.inventario_apps.exception;

public class ApiException extends RuntimeException{


    public ApiException(String message){
        super(message);
    }
}
