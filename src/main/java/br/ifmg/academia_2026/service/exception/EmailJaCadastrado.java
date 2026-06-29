package br.ifmg.academia_2026.service.exception;

public class EmailJaCadastrado extends RuntimeException {

    public EmailJaCadastrado(String msg) {
        super(msg);
    }
}
