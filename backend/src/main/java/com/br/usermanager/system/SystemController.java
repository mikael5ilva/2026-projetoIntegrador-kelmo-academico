package com.br.usermanager.system;

import org.springframework.web.bind.annotation.*;

// ✅ IMPORT OBRIGATÓRIO (ESTAVA FALTANDO)
import com.br.usermanager.system.BackupService;

import java.io.File;

@RestController
@RequestMapping("/system")
public class SystemController {

    private final BackupService backupService;

    public SystemController(BackupService backupService) {
        this.backupService = backupService;
    }

    @PostMapping("/backup")
    public String backup() {
        File file = backupService.createBackup();
        return "Backup criado: " + file.getName();
    }

    @PostMapping("/restore")
    public String restore(@RequestParam String file) {
        backupService.restoreBackup(file);
        return "Restore executado com sucesso: " + file;
    }
}
