class PabellónCirugía {
    private int número;
    private String especialidad;
    private EstadoPabellón estado;

    public PabellónCirugía(int número, String especialidad) {
        this.número = número;
        this.especialidad = especialidad;
        this.estado = EstadoPabellón.DISPONIBLE;
    }

    public int getNúmero() {
        return número;
    }

    public void setOcupado(boolean ocupado) {
        this.estado = ocupado ? EstadoPabellón.OCUPADO : EstadoPabellón.DISPONIBLE;
    }

    @Override
    public String toString() {
        String estadoStr = (estado == EstadoPabellón.OCUPADO) ? "ocupado" : "disponible";
        return número + "," + especialidad + "," + estadoStr;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PabellónCirugía otro = (PabellónCirugía) obj;
        return número == otro.número;
    }
}