package br.edu.restaurante.exception;

public abstract class RegraNegocioException extends Exception {
    private final String mensagemUsuario;
    protected RegraNegocioException(String mensagemUsuario) {
        super(mensagemUsuario);
        this.mensagemUsuario = mensagemUsuario;
    }
    public String getMensagemUsuario() { return mensagemUsuario; }
}