package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.heytap.health.band.cities.CityBean;
import java.io.File;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/an4;", "", "<init>", "()V", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", "e", "", "c", "()Z", "d", "b", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class an4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/an4$a;", "", "<init>", "()V", "", CityBean.FLAG, "", "b", "(Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "c", "", "TAG", "Ljava/lang/String;", "SOURCE_NAME", "BAK_NAME", "SP_MANE_DB_SAFE", "SP_KEY_BACKUP_DATA_FLAG", "SP_KEY_BACKUP_TIME", "SP_KEY_RECOVERY_FLAG", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.an4$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean a() {
            return hnh.m("SP_MANE_DB_SAFE").h("SP_KEY_RECOVERY_FLAG", false);
        }

        @JvmStatic
        public final void b(boolean flag) {
            hnh.m("SP_MANE_DB_SAFE").D("SP_KEY_BACKUP_DATA_FLAG", flag);
        }

        @JvmStatic
        public final void c(boolean flag) {
            hnh.m("SP_MANE_DB_SAFE").D("SP_KEY_RECOVERY_FLAG", flag);
        }

        public Companion() {
        }
    }

    public final void a(@NotNull SupportSQLiteDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        if (b()) {
            return;
        }
        d();
        f2b.o("DBSafe", "database backup start");
        try {
            File databasePath = jf8.a().getDatabasePath("database.db");
            if (databasePath != null && databasePath.exists()) {
                db.query("PRAGMA wal_checkpoint(FULL)");
                int length = (int) databasePath.length();
                String parent = databasePath.getParent();
                if (parent != null) {
                    String str = parent + "/bak_database.db";
                    FilesKt.copyTo(databasePath, new File(str), true, length);
                    f2b.o("DBSafe", "database backup copy success, target path is " + str);
                    return;
                }
                return;
            }
            f2b.g("DBSafe", "sourceDbFile is null or not exist");
        } catch (Exception e) {
            f2b.g("DBSafe", "database backup failed, exception is " + e);
        }
    }

    public final boolean b() {
        if (!hnh.m("SP_MANE_DB_SAFE").h("SP_KEY_BACKUP_DATA_FLAG", true)) {
            f2b.o("DBSafe", "no new data insert database");
            return true;
        }
        if (System.currentTimeMillis() - hnh.m("SP_MANE_DB_SAFE").q("SP_KEY_BACKUP_TIME") >= 86400000) {
            return false;
        }
        f2b.o("DBSafe", "backup time interval should over one day");
        return true;
    }

    public final boolean c() {
        File databasePath;
        f2b.o("DBSafe", "database recovery start");
        try {
            databasePath = jf8.a().getDatabasePath("bak_database.db");
        } catch (Exception e) {
            f2b.g("DBSafe", "database recovery failed, exception is " + e);
        }
        if (databasePath != null && databasePath.exists()) {
            int length = (int) databasePath.length();
            String parent = databasePath.getParent();
            if (parent != null) {
                String str = parent + "/database.db";
                FilesKt.copyTo(databasePath, new File(str), true, length);
                databasePath.delete();
                new File(parent + "/database.db-wal").delete();
                new File(parent + "/database.db-shm").delete();
                f2b.o("DBSafe", "database recovery copy success, target path is " + str);
            }
            return true;
        }
        f2b.g("DBSafe", "bakPath is null or not exist");
        return false;
    }

    public final void d() {
        f2b.o("DBSafe", "refresh flag");
        INSTANCE.b(false);
        hnh.m("SP_MANE_DB_SAFE").A("SP_KEY_BACKUP_TIME", System.currentTimeMillis());
    }

    public final void e() {
        f2b.o("DBSafe", "remove backup data file");
        File databasePath = jf8.a().getDatabasePath("bak_database.db");
        if (databasePath == null || !databasePath.exists()) {
            f2b.o("DBSafe", "backDbFile is null or not exist");
            return;
        }
        try {
            databasePath.delete();
        } catch (Exception e) {
            f2b.g("DBSafe", e.toString());
        }
    }
}
