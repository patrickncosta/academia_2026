package br.ifmg.academia_2026.service.exception;

public class RegistroNaoEncontrado extends RuntimeException {

    public RegistroNaoEncontrado(String msg) {
        super(msg);
    }
}
