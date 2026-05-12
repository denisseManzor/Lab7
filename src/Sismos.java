import java.util.ArrayList;

public class Sismos {
    private ArrayList<Sismo> listaSismos;

    public Sismos() {
        listaSismos = new ArrayList<>();
    }

    public void agregarSismo(Object region, Object epicentro, Object magnitud)
            throws SismoInvalidoException {

        if (!(region instanceof String)) {
            throw new SismoInvalidoException("La region debe ser String");
        }

        if (!(epicentro instanceof String)) {
            throw new SismoInvalidoException("El epicentro debe ser String");
        }

        if (!(magnitud instanceof Float)) {
            throw new SismoInvalidoException("La magnitud debe ser Float");
        }

        Sismo s = new Sismo((String) region, (String) epicentro, (Float) magnitud);
        listaSismos.add(s);
    }

    public void mostrarSismos() {
        for (Sismo s : listaSismos) {
            System.out.println(s);
        }
    }
}
