package com.example.hospimanagmenetapp.data.model;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.hospimanagmenetapp.data.Patient;
import com.example.hospimanagmenetapp.data.PatientDao;
import com.example.hospimanagmenetapp.data.Staff;
import com.example.hospimanagmenetapp.data.StaffDao;
import com.example.hospimanagmenetapp.data.Appointment;
import com.example.hospimanagmenetapp.data.AppointmentDao;
import com.example.hospimanagmenetapp.security.DatabaseEncryptionUtil;

import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SupportFactory;

@Database(
        entities = {
                Patient.class,
                Staff.class,
                Appointment.class
                // add any other entities you use
        },
        version = 1,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    // --- DAO getters ---
    public abstract PatientDao patientDao();
    public abstract StaffDao staffDao();
    public abstract AppointmentDao appointmentDao();
    // add others if you have them

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {

                    // Load SQLCipher native libraries
                    SQLiteDatabase.loadLibs(context);

                    // Obtain passphrase for encryption
                    byte[] passphrase = DatabaseEncryptionUtil.getPassphrase();
                    SupportFactory factory = new SupportFactory(passphrase);

                    // Build encrypted Room database
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "clinic_encrypted.db" // encrypted DB file
                            )
                            .openHelperFactory(factory)    // <-- enables encryption
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
