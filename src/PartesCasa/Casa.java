package PartesCasa;

public class Casa {
    private Habitacion[] habitaciones;
    private Bano[] banos;
    private Cocina cocina;
    private Garaje garaje;
    private Sala sala;
    private Patio patio;

    public Casa(Habitacion[] habitaciones, Bano[] banos, Cocina cocina, Garaje garaje, Sala sala, Patio patio) {
        this.habitaciones = habitaciones;
        this.banos = banos;
        this.cocina = cocina;
        this.garaje = garaje;
        this.sala = sala;
        this.patio = patio;
    }

    public Habitacion[] getHabitaciones() {
        return habitaciones;
    }

    public Bano[] getBanos() {
        return banos;
    }

    public Cocina getCocina() {
        return cocina;
    }

    public Garaje getGaraje() {
        return garaje;
    }

    public Sala getSala() {
        return sala;
    }

    public Patio getPatio() {
        return patio;
    }
}