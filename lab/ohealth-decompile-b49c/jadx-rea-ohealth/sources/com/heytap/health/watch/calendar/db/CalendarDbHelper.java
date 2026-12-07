package com.heytap.health.watch.calendar.db;

import android.content.Context;
import android.database.SQLException;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import net.zetetic.database.DatabaseErrorHandler;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import net.zetetic.database.sqlcipher.SQLiteDatabaseHook;
import net.zetetic.database.sqlcipher.SQLiteOpenHelper;

/* loaded from: classes2.dex */
public class CalendarDbHelper extends SQLiteOpenHelper {
    public static final String i = String.format("CREATE TABLE IF NOT EXISTS %s (%s INTEGER PRIMARY KEY,%s INTEGER NOT NULL,%s TEXT ,%s TEXT ,%s TEXT ,%s INTEGER ,%s INTEGER ,%s TEXT ,%s INTEGER ,%s INTEGER ,%s INTEGER ,%s INTEGER ,%s TEXT ,%s TEXT ,%s INTEGER ,%s INTEGER ,%s INTEGER ,%s LONG ,%s INTEGER ,%s TEXT ,%s TEXT ,%s TEXT ,%s TEXT ,%s TEXT ,%s TEXT ,%s TEXT ,%s INTEGER ,%s TEXT ,%s INTEGER ,%s TEXT ,%s INTEGER ,%s LONG );", "calendar_health", "_id", "event_id", DBHealthReviewPlan.TITLE, "eventLocation", "description", "dtstart", "dtend", "eventTimezone", "allDay", "hasAlarm", HttpHeaders.METHOD, "minutes", "repeat_type", "duration", "calendar_id", "state", Vo2MaxRecord.MeasurementMethod.OTHER, "operate_time", "status", "reminder_time", "rdate", "exrule", "exdate", "original_id", "originalInstanceTime", "originalAllDay", "eventStatus", "phone_event_id", "watch_event_id", "calendar_name", "calendar_color", "event_update_time");

    public CalendarDbHelper(Context context, String str) {
        super(context, "calendar_schedule_en.db", str, (SQLiteDatabase.CursorFactory) null, 3, 0, (DatabaseErrorHandler) null, (SQLiteDatabaseHook) null, false);
    }

    public final void h(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE calendar_health ADD COLUMN reminder_time TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE calendar_health ADD COLUMN rdate TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE calendar_health ADD COLUMN exrule TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE calendar_health ADD COLUMN exdate TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE calendar_health ADD COLUMN original_id TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE calendar_health ADD COLUMN originalInstanceTime TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE calendar_health ADD COLUMN originalAllDay TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE calendar_health ADD COLUMN eventStatus INTEGER");
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL(i);
    }

    @Override // net.zetetic.database.sqlcipher.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) throws SQLException {
        if (sQLiteDatabase != null) {
            if (i2 == 1) {
                if (i3 == 2) {
                    h(sQLiteDatabase);
                    return;
                } else {
                    if (i3 == 3) {
                        h(sQLiteDatabase);
                        v(sQLiteDatabase);
                        return;
                    }
                    return;
                }
            }
            if (i2 != 2) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS calendar_health;");
                onCreate(sQLiteDatabase);
            } else if (i3 == 3) {
                v(sQLiteDatabase);
            }
        }
    }

    public final void v(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.execSQL("ALTER TABLE calendar_health ADD COLUMN phone_event_id TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE calendar_health ADD COLUMN watch_event_id INTEGER");
        sQLiteDatabase.execSQL("ALTER TABLE calendar_health ADD COLUMN calendar_name TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE calendar_health ADD COLUMN calendar_color INTEGER");
        sQLiteDatabase.execSQL("ALTER TABLE calendar_health ADD COLUMN event_update_time LONG");
    }
}
