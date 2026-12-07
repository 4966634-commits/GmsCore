package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.encrypt.AesGcmAndroidKeyStore;
import com.heytap.health.base.encrypt.KeystoreError;
import java.io.File;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import net.zetetic.database.sqlcipher.SQLiteConnection;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/vm4;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)Ljava/lang/String;", "Lnet/zetetic/database/sqlcipher/SQLiteConnection;", "database", "", "dbKey", "", "c", "(Lnet/zetetic/database/sqlcipher/SQLiteConnection;Landroid/content/Context;[Ljava/lang/String;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Z", "d", "(Landroid/content/Context;Lnet/zetetic/database/sqlcipher/SQLiteConnection;[Ljava/lang/String;)V", "Lcom/heytap/health/base/encrypt/AesGcmAndroidKeyStore;", "Lcom/heytap/health/base/encrypt/AesGcmAndroidKeyStore;", "keyStore", "Ljava/lang/String;", "newDbKey", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDBKey.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBKey.kt\ncom/heytap/health/base/database/DBKey\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,101:1\n106#2:102\n78#2,22:103\n*S KotlinDebug\n*F\n+ 1 DBKey.kt\ncom/heytap/health/base/database/DBKey\n*L\n63#1:102\n63#1:103,22\n*E\n"})
/* loaded from: classes8.dex */
public final class vm4 {

    @NotNull
    public static final vm4 a = new vm4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AesGcmAndroidKeyStore keyStore = AesGcmAndroidKeyStore.INSTANCE.a();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final String newDbKey;

    static {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        newDbKey = StringsKt.replace$default(string, "-", "", false, 4, (Object) null) + "db";
    }

    public final boolean a(Context context) {
        File databasePath = context.getDatabasePath("database.db");
        File databasePath2 = context.getDatabasePath("bak_database.db");
        if (databasePath == null || !databasePath.exists()) {
            return databasePath2 == null || !databasePath2.exists();
        }
        return false;
    }

    @NotNull
    public final String b(@NotNull Context context) throws Throwable {
        String strB;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "";
        try {
            if (a(context)) {
                f2b.o("DB", "No db files, new");
                str = newDbKey;
                String strC = keyStore.c("db", str, null);
                if (strC != null) {
                    if (strC.length() == 0) {
                    }
                }
                f2b.o("DB", "new save to keystore fail");
                pqc.c().a("DATA_PLATFORM_KEY", "new save to keystore fail").b();
                strB = uy6.a(context, tg0.i);
                Intrinsics.checkNotNullExpressionValue(strB, "decrypt(...)");
                str = strB;
            } else {
                f2b.o("DB", "has db file, get key from keystore");
                strB = keyStore.b("db", null);
                if (strB != null) {
                    str = strB;
                }
            }
        } catch (Exception e) {
            f2b.g("DB", "initDb, init e:" + e.getMessage());
        }
        if (str.length() > 8) {
            String strSubstring = str.substring(str.length() - 8);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            f2b.o("DB", "initDb dbm is " + d7b.a(strSubstring));
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public final synchronized void c(@NotNull SQLiteConnection database, @NotNull Context context, @NotNull String[] dbKey) {
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbKey, "dbKey");
        f2b.o("DB", "postM start");
        try {
            database.executeForString("SELECT count(*) FROM sqlite_master;", null, null);
            f2b.o("DB", "postM cursor open success");
        } catch (Exception e) {
            f2b.g("DB", "postM open fail, try origin key, e:" + e.getMessage());
            d(context, database, dbKey);
        }
    }

    public final void d(Context context, SQLiteConnection database, String[] dbKey) {
        try {
            database.execute("PRAGMA key = '" + uy6.a(context, tg0.i) + "';", null, null);
            database.executeForString("SELECT count(*) FROM sqlite_master;", null, null);
            f2b.o("DB", "tryUseOrigin open success");
        } catch (Exception e) {
            f2b.g("DB", "tryUseOrigin, e:" + e.getMessage());
            pqc.c().a("DATA_PLATFORM_KEY", "data_platform postM e:" + e).b();
            if (dbKey[0].length() != 0) {
                return;
            }
            f2b.o("DB", "tryUseOrigin, origin k is not right, dbm is empty");
            throw new KeystoreError("tryUseOrigin, origin k is not right, dbm is empty");
        }
    }
}
