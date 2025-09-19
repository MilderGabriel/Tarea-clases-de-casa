import PartesCasa.*;
import Muebles.*;

public class Main {
    public static void main(String[] args) {

        Cama cama = new Cama();
        Cama cama2 = new Cama();
        Ropero ropero = new Ropero();
        Ropero ropero2 = new Ropero();
        MesitaNoche mesitaNoche = new MesitaNoche();
        MesitaNoche mesitaNoche2 = new MesitaNoche();

        Habitacion[] habitaciones = new Habitacion[2];
        habitaciones[0] = new Habitacion(cama, ropero, mesitaNoche);
        habitaciones[1] = new Habitacion(cama2, ropero2, mesitaNoche2);

        Lavamanos lavamanos = new Lavamanos();
        Lavamanos lavamos2 = new Lavamanos();
        Inodoro inodoro = new Inodoro();
        Inodoro inodoro2 = new Inodoro();

        Bano[] banos = new Bano[2];
        banos[0] = new Bano(inodoro, lavamanos);
        banos[1] = new Bano(inodoro2, lavamos2);

        Estufa estufa = new Estufa();

        Cocina cocina = new Cocina(estufa);

        Garaje garaje = new Garaje();

        Sillon sillon = new Sillon();
        Silla[] sillas = new Silla[4];
        sillas[0] = new Silla();
        sillas[1] = new Silla();
        sillas[2] = new Silla();
        sillas[3] = new Silla();

        Sala sala = new Sala(sillon, sillas);

        Jardin jardin = new Jardin();

        Patio patio = new Patio(jardin);


        Casa casa = new Casa(habitaciones, banos, cocina, garaje, sala, patio);

        System.out.println("El numero de habitaciones de la casa es " + habitaciones.length + ", tambien tiene " + banos.length + " baños, una cocina con " + estufa + ", una sala con un " + sillon + " y " + sillas.length + " sillas, garaje y patio con " + jardin);


    }
}