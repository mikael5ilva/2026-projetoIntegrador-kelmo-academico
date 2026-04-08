package com.br.usermanager.system;

import com.br.usermanager.logging.AuditLogger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class BackupService {

    @Value("${BACKUP_DIR}")
    private String backupDir;

    public File createBackup() {
        try {
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));

            File backupFile = new File(
                    backupDir + "/backup-" + timestamp + ".sql"
            );

            ProcessBuilder pb = new ProcessBuilder(
                    "pg_dump",
                    "-h", "db",
                    "-U", "appuser",
                    "-f", backupFile.getAbsolutePath(),
                    "appdb"
            );

            pb.environment().put("PGPASSWORD", "apppass");

            Process process = pb.start();
            int exitCode = process.waitFor();

            if (exitCode != 0) {
                throw new IllegalStateException("Erro ao executar pg_dump");
            }

            AuditLogger.log("Backup criado com sucesso: " + backupFile.getName());
            return backupFile;

        } catch (Exception e) {
            AuditLogger.log("Erro ao executar backup: " + e.getMessage());
            throw new RuntimeException("Falha ao criar backup", e);
        }
    }

    public void restoreBackup(String fileName) {
        try {
            File backupFile = new File(backupDir + "/" + fileName);

            if (!backupFile.exists()) {
                throw new IllegalArgumentException("Arquivo de backup não encontrado");
            }

            ProcessBuilder pb = new ProcessBuilder(
                    "psql",
                    "-h", "db",
                    "-U", "appuser",
                    "-d", "appdb",
                    "-f", backupFile.getAbsolutePath()
            );

            pb.environment().put("PGPASSWORD", "apppass");

            Process process = pb.start();
            int exitCode = process.waitFor();

            if (exitCode != 0) {
                throw new IllegalStateException("Erro ao restaurar backup");
            }

            AuditLogger.log("Restore executado com sucesso: " + fileName);

        } catch (Exception e) {
            AuditLogger.log("Erro ao restaurar restore: " + e.getMessage());
            throw new RuntimeException("Falha ao restaurar backup", e);
        }
    }
}
