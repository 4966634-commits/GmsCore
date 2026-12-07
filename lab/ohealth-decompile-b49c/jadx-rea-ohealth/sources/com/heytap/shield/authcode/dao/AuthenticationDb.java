package com.heytap.shield.authcode.dao;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.oplus.aiunit.vision.vu0;
import com.oplus.aiunit.vision.xu0;

@Database(entities = {xu0.class}, exportSchema = false, version = 1)
/* loaded from: classes8.dex */
public abstract class AuthenticationDb extends RoomDatabase {
    public static volatile AuthenticationDb g;

    public static AuthenticationDb g(Context context) {
        if (g == null) {
            synchronized (AuthenticationDb.class) {
                try {
                    if (g == null) {
                        g = (AuthenticationDb) Room.databaseBuilder(context.getApplicationContext(), AuthenticationDb.class, "authentication.db").allowMainThreadQueries().build();
                    }
                } finally {
                }
            }
        }
        return g;
    }

    public abstract vu0 f();
}
