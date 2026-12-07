package br.edu.restaurante.exception;

public class PersistenciaException extends RuntimeException {
    private final String detalheTecnico;
    public PersistenciaException(String mensagemUsuario, String detalheTecnico) {
        super(mensagemUsuario);
        this.detalheTecnico = detalheTecnico;
    }
    public String getMensagemUsuario() { return getMessage(); }
}