package PartesCasa;

import Muebles.Silla;
import Muebles.Sillon;

public class Sala {
    private Sillon sillon;
    private Silla[] sillas;

    public Sala(Sillon sillon, Silla[] sillas) {
        this.sillon = sillon;
        this.sillas = sillas;
    }
}