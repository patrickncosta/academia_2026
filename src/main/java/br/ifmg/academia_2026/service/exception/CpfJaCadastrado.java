package br.ifmg.academia_2026.service.exception;

public class CpfJaCadastrado extends RuntimeException {

    public CpfJaCadastrado(String msg) {
        super(msg);
    }
}
