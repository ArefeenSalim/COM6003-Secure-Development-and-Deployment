package com.example.hospimanagmenetapp.security;


import net.sqlcipher.database.SQLiteDatabase;

public final class DatabaseEncryptionUtil {

    private DatabaseEncryptionUtil() {
        // Utility class
    }

    /**
     * Returns the passphrase used to encrypt the SQLCipher database.
     *
     * NOTE (for your report):
     * In a real healthcare app, this key would NOT be hardcoded.
     * It would be generated and stored with Android Keystore.
     * Here it is acceptable as a demo for COM6003, as long as you explain that.
     */
    public static byte[] getPassphrase() {
        String demoKey = "COM6003_DEMO_ENCRYPTION_KEY_2025";
        return SQLiteDatabase.getBytes(demoKey.toCharArray());
    }
}
