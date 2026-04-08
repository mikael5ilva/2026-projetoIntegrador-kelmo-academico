package com.br.usermanager.system;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class BackupScheduler {

    private final BackupService backupService;

    public BackupScheduler(BackupService backupService) {
        this.backupService = backupService;
    }

    // Executa backup todos os dias às 02:00
    @Scheduled(cron = "0 0 2 * * *")
    public void scheduledBackup() {
        backupService.createBackup();
    }
}
