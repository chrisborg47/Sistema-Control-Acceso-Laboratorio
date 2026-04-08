package laboratorio.entidades;

import java.time.LocalDateTime;

public class Acceso {
    private int idUsuario;
    private LocalDateTime fechaHoraEntrada;
    private LocalDateTime fechaHoraSalida;

    public Acceso(int idUsuario, LocalDateTime fechaHoraEntrada, LocalDateTime fechaHoraSalida) {
        this.idUsuario = idUsuario;
        this.fechaHoraEntrada = fechaHoraEntrada;
        this.fechaHoraSalida = fechaHoraSalida;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public LocalDateTime getFechaHoraEntrada() {
        return fechaHoraEntrada;
    }

    public LocalDateTime getFechaHoraSalida() {
        return fechaHoraSalida;
    }

    public void setFechaHoraSalida(LocalDateTime fechaHoraSalida) {
        this.fechaHoraSalida = fechaHoraSalida;
    }

    public boolean estaAbierto() {
        return fechaHoraSalida == null;
    }

    @Override
    public String toString() {
        return "ID Usuario: " + idUsuario
                + ", Entrada: " + fechaHoraEntrada
                + ", Salida: " + (fechaHoraSalida == null ? "Pendiente" : fechaHoraSalida);
    }
}