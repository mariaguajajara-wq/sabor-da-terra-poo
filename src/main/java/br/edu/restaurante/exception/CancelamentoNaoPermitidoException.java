package br.edu.restaurante.exception;
public class CancelamentoNaoPermitidoException extends RegraNegocioException {
    public CancelamentoNaoPermitidoException(String msg) { super(msg); }
}