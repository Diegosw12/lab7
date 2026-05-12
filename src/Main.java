public class Main {
    public static void main(String[] args) {
        ControlSismo sismo = new ControlSismo();
        try {
            sismo.registrarSismo("Nuble", "Chillan", "o");
        } catch (SismoInvalidoException e) {
            System.out.println("Exception capturada: " + e.getMessage());
        }
        try {
            sismo.registrarSismo(12,"Santiago", 15);
        } catch (SismoInvalidoException e){
            System.out.println("Exception capturada: " + e.getMessage());
        }

        try{
            sismo.registrarSismo("Bio bio", 10, 20);
        } catch (SismoInvalidoException e){
            System.out.println("Exception capturada: " + e.getMessage());
        }

    }
}