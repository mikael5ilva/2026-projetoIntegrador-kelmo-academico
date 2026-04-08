package com.br.usermanager.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Logger de auditoria para eventos de segurança e negócios.
 * Atende aos requisitos da disciplina (login, falha, CRUD, bloqueio, etc.)
 */
public class AuditLogger {

    private static final Logger AUDIT_LOGGER =
            LoggerFactory.getLogger("AUDIT");

    public static void log(String mensagem) {
        AUDIT_LOGGER.info(mensagem);
    }
}
