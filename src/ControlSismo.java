import java.util.ArrayList;

public class ControlSismo {

    private ArrayList<Sismo> sismos;

    public ControlSismo(){
        sismos = new ArrayList<>();
    }

    public void registrarSismo(Object region, Object epicentro, Object magnitud)throws SismoInvalidoException{
        if(!(region instanceof String)){
            throw new SismoInvalidoException("ERROR: La region no ha sido ingresada como un String");
        }
        if(!(epicentro instanceof String)){
            throw new SismoInvalidoException("ERROR: El epicentro no ha sido ingresado como un String");
        }
        if(!(magnitud instanceof Float)){
            throw new SismoInvalidoException("ERROR: La magnitud no ha sido ingresada como un float");
        }

        Sismo nuevoSismo = new Sismo ((String)region,(String) epicentro,(float) magnitud);
        sismos.add(nuevoSismo);
        System.out.println("Sismo registrado");
    }
}
