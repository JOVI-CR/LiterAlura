package br.com.alura.challenge.service;

public interface IConverteDados {

    <T> T obterDados(String json, Class<T> classe);
}
