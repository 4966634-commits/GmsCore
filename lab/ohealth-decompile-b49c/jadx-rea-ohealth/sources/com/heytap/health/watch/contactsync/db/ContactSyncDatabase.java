package com.heytap.health.watch.contactsync.db;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.heytap.health.watch.contactsync.db.ContactSyncDatabase;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.a24;
import com.oplus.aiunit.vision.a75;
import com.oplus.aiunit.vision.azh;
import com.oplus.aiunit.vision.bn4;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.io1;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.oka;
import com.oplus.aiunit.vision.pp2;
import com.oplus.aiunit.vision.q44;
import com.oplus.aiunit.vision.w65;
import com.oplus.aiunit.vision.x65;
import java.io.File;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;

@Database(entities = {a75.class, x65.class, w65.class, bn4.class}, exportSchema = false, version = 1)
@SuppressLint({"CheckResult"})
/* loaded from: classes2.dex */
public abstract class ContactSyncDatabase extends RoomDatabase {
    public static volatile ContactSyncDatabase h;
    public static final String[] g = {"contact_sync.db", "contact_sync.db-shm", "contact_sync.db-wal", "contact_sync_new.db", "contact_sync_new.db-shm", "contact_sync_new.db-wal"};
    public static final Object i = new Object();

    static {
        ocd.d0(1).D0(mqh.d()).e0(new g98() { // from class: com.oplus.aiunit.vision.i34
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return ContactSyncDatabase.e((Integer) obj);
            }
        }).b(new a04() { // from class: com.oplus.aiunit.vision.j34
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                q44.d("ContactsDB", "delete done, create crypt db", new Object[0]);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.k34
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                q44.c("ContactsDB", "static initializer: delete old=" + ((Throwable) obj).toString(), new Object[0]);
            }
        });
    }

    public static /* synthetic */ Boolean e(Integer num) {
        for (String str : g) {
            File databasePath = jf8.a().getDatabasePath(str);
            if (databasePath.exists() && databasePath.delete()) {
                q44.d("ContactsDB", "static initializer: delete old=" + str, new Object[0]);
            }
        }
        return Boolean.TRUE;
    }

    public static ContactSyncDatabase j(Context context) {
        if (h == null) {
            synchronized (i) {
                try {
                    if (h == null) {
                        Context contextA = jf8.a();
                        m();
                        h = (ContactSyncDatabase) Room.databaseBuilder(contextA, ContactSyncDatabase.class, "contact_sync_new_new.db").openHelperFactory(new SupportOpenHelperFactory(k())).build();
                    }
                } finally {
                }
            }
        }
        return h;
    }

    public static byte[] k() {
        try {
            String strC = oka.b().c();
            Charset charset = StandardCharsets.UTF_8;
            byte[] bytes = strC.getBytes(charset);
            return (bytes == null || bytes.length <= 0) ? "contact_room_db_key".getBytes(charset) : bytes;
        } catch (Exception e) {
            q44.b("ContactsDB", "getOrCreateKey: ", e);
            return "contact_room_db_key".getBytes(StandardCharsets.UTF_8);
        }
    }

    public static void m() {
        try {
            System.loadLibrary("sqlcipher");
        } catch (UnsatisfiedLinkError e) {
            q44.b("ContactsDB", "loadLibrary sqlcipher failed", e);
        }
    }

    public abstract io1 g();

    public abstract pp2 h();

    public abstract a24 i();

    public abstract azh l();
}
