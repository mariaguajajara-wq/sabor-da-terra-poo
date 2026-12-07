package br.edu.restaurante.exception;
public class ItemIndisponivelException extends RegraNegocioException {
    public ItemIndisponivelException(String msg) { super(msg); }
}