package com.br.usermanager.security;

public class PasswordPolicy {

    public static void validate(String password) {

        if (password.length() < 10) {
            throw new IllegalArgumentException(
                "Senha deve ter no mínimo 10 caracteres"
            );
        }

        if (!password.matches(".*[A-Z].*")) {
            throw new IllegalArgumentException(
                "Senha deve conter pelo menos uma letra maiúscula"
            );
        }

        if (!password.matches(".*[0-9].*")) {
            throw new IllegalArgumentException(
                "Senha deve conter pelo menos um número"
            );
        }

        if (!password.matches(".*[!@#$%^&*()_+=\\-].*")) {
            throw new IllegalArgumentException(
                "Senha deve conter pelo menos um caractere especial"
            );
        }
    }
}
