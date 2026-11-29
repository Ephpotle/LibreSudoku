package com.kaajjo.libresudoku.data.backup

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class BackupNameTest {
    @Test
    fun autoBackupName_UsesNewPrefixAndMatchesRegex() {
        val name = BackupData.nameAuto + ".json"
        assertTrue(name.startsWith("KillerInk-AutoBackup-"))
        assertTrue(BackupData.regexAuto.matches(name))
    }

    @Test
    fun autoBackupRegex_StillMatchesOldPrefix() {
        assertTrue(BackupData.regexAuto.matches("LibreSudoku-AutoBackup-2026-11-01--10-20-30.json"))
    }

    @Test
    fun autoBackupRegex_IgnoresManualBackups() {
        assertFalse(BackupData.regexAuto.matches(BackupData.nameManual + ".json"))
        assertTrue(BackupData.nameManual.startsWith("KillerInk-Backup-"))
    }
}
