package com.reuniones.reuniones.async;

public class InfoBusca {

    private long idAsistente;
    private long idReunion;

    public InfoBusca(long idAsistente, long idReunion) {
        this.idAsistente = idAsistente;
        this.idReunion = idReunion;
    }

    public long getIdAsistente() {
        return idAsistente;
    }

    public void setIdAsistente(long idAsistente) {
        this.idAsistente = idAsistente;
    }

    public long getIdReunion() {
        return idReunion;
    }

    public void setIdReunion(long idReunion) {
        this.idReunion = idReunion;
    }

}
