package PartesCasa;

import Muebles.Cama;
import Muebles.MesitaNoche;
import Muebles.Ropero;

public class Habitacion {
    private Cama cama;
    private Ropero ropero;
    private MesitaNoche mesitaNoche;

    public Habitacion(Cama cama, Ropero ropero, MesitaNoche mesitaNoche) {
        this.cama = cama;
        this.ropero = ropero;
        this.mesitaNoche = mesitaNoche;
    }
}