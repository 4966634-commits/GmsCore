package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteFullException;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.ExoPlayer;
import com.heytap.health.base.encrypt.KeystoreError;
import com.heytap.health.base.encrypt.KeystoreNotFoundKeyInfoError;
import com.heytap.health.base.task.ThreadUtils;
import com.oplus.aiunit.vision.pqc;
import java.io.File;
import java.io.IOException;
import java.lang.Thread;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public class wg0 implements Thread.UncaughtExceptionHandler {

    @SuppressLint({"StaticFieldLeak"})
    public static volatile wg0 k;
    public Thread.UncaughtExceptionHandler i;
    public Context j;

    public static /* synthetic */ void a(String str) {
        f2b.o("AppCrashHandler", "toastError exit tip is " + str);
        System.exit(0);
    }

    public static void d() {
        String strT = hnh.m("SP_NAME_LIB_BASE_DEFAULT").t("SP_KEY_LIB_BASE_CRASH_STACK_TRACE");
        if (TextUtils.isEmpty(strT)) {
            return;
        }
        v2b.j("Crash", "AppCrashHandler: " + strT);
    }

    public static wg0 h() {
        if (k == null) {
            synchronized (wg0.class) {
                try {
                    if (k == null) {
                        k = new wg0();
                    }
                } finally {
                }
            }
        }
        return k;
    }

    public static boolean p(Throwable th) {
        if (th == null || !th.getClass().getSimpleName().equalsIgnoreCase("CannotDeliverBroadcastException")) {
            return false;
        }
        f2b.o("AppCrashHandler", "isCannotDeliverBroadcastException | skip CannotDeliverBroadcastException");
        return true;
    }

    public final void b(String str) throws IOException {
        File databasePath = this.j.getDatabasePath(str);
        if (databasePath == null || !databasePath.exists()) {
            return;
        }
        long length = databasePath.length();
        StringBuilder sb = new StringBuilder();
        File parentFile = databasePath.getParentFile();
        Objects.requireNonNull(parentFile);
        sb.append(parentFile.getParent());
        sb.append("/databaseBackup/");
        sb.append(System.currentTimeMillis());
        sb.append("_");
        sb.append(str);
        sb.append(".bak");
        String string = sb.toString();
        boolean zB = hp7.b(databasePath.getPath(), string);
        f2b.o("AppCrashHandler", "backupDb: copyResult=" + zB + ", path = " + databasePath.getPath() + ", copyPath = " + string + ", lenght is " + length + ", delete = " + this.j.deleteDatabase(str));
        pqc.a aVarA = pqc.c().a("type", 0);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("length=");
        sb2.append(length);
        sb2.append(",result=");
        sb2.append(zB);
        aVarA.a(NotificationCompat.CATEGORY_MESSAGE, sb2.toString()).b();
        hnh.m("SP_NAME_LIB_BASE_DEFAULT").B("SP_KEY_LIB_BASE_BACK_UP_DB", str);
    }

    public final void c() {
        hnh.m("health_share_preference").d(true);
        hnh.m("step_card_details").d(true);
        hnh.m("step_card_details_stat").d(true);
        hnh.m("credit_status").d(true);
        hnh.m("sp_name_emergency").d(true);
        hnh.m("card_upload_sp").d(true);
        hnh.m("card_save_sp").d(true);
    }

    public final void e(Throwable th) {
        boolean zR = r(th);
        f2b.o("AppCrashHandler", "deleteDbWhenSqlcipherCompileError() called with: isSqlcipherCompileError = " + zR);
        if (zR) {
            int iP = hnh.m("DATA_PLATFORM_KEY").p("CRASH_COUNT", 0);
            f2b.o("AppCrashHandler", "deleteDbWhenSqlcipherCompileError() count:" + iP);
            if (iP < 5) {
                hnh.m("DATA_PLATFORM_KEY").z("CRASH_COUNT", iP + 1);
                c0f.k("deleteDbWhenSqlcipherCompileError");
                return;
            } else {
                this.j.deleteDatabase("database.db");
                c();
                hnh.m("DATA_PLATFORM_KEY").z("CRASH_COUNT", 0);
                c0f.i(this.j, "deleteDbWhenSqlcipherCompileError");
                return;
            }
        }
        if (th instanceof KeystoreNotFoundKeyInfoError) {
            int iP2 = hnh.m("DATA_PLATFORM_KEY").p("NOT_FOUND_KEY_INFO_CRASH_COUNT", 0);
            f2b.o("AppCrashHandler", "deleteDbWhenKeystoreNotFoundKeyInfoError() count:" + iP2);
            if (iP2 < 5) {
                if (iP2 == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    hnh.m("DATA_PLATFORM_KEY").A("NOT_FOUND_KEY_INFO_FIRST_CRASH_TIME", jCurrentTimeMillis);
                    f2b.o("AppCrashHandler", "deleteDbWhenKeystoreNotFoundKeyInfoError() first crash time:" + jCurrentTimeMillis);
                }
                hnh.m("DATA_PLATFORM_KEY").z("NOT_FOUND_KEY_INFO_CRASH_COUNT", iP2 + 1);
                c0f.k("deleteDbWhenKeystoreNotFoundKeyInfoError");
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = jElapsedRealtime > 300000;
            long jR = hnh.m("DATA_PLATFORM_KEY").r("NOT_FOUND_KEY_INFO_FIRST_CRASH_TIME", 0L);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            boolean z2 = jR > 0 && jCurrentTimeMillis2 - jR > 300000;
            f2b.o("AppCrashHandler", "deleteDbWhenKeystoreNotFoundKeyInfoError() elapsedRealtime:" + jElapsedRealtime + " isUptimeGreaterThan5Minutes:" + z + " firstCrashTime:" + jR + " currentTime:" + jCurrentTimeMillis2 + " isTimeIntervalGreaterThan5Minutes:" + z2);
            if (!z || !z2) {
                f2b.o("AppCrashHandler", "deleteDbWhenKeystoreNotFoundKeyInfoError() time conditions not met, skip delete database");
                c0f.k("deleteDbWhenKeystoreNotFoundKeyInfoError");
                return;
            }
            this.j.deleteDatabase("database.db");
            this.j.deleteDatabase("bak_database.db");
            c();
            hnh.m("DATA_PLATFORM_KEY").z("NOT_FOUND_KEY_INFO_CRASH_COUNT", 0);
            hnh.m("DATA_PLATFORM_KEY").A("NOT_FOUND_KEY_INFO_FIRST_CRASH_TIME", 0L);
            c0f.i(this.j, "deleteDbWhenKeystoreNotFoundKeyInfoError");
        }
    }

    public final void f(Throwable th) throws IOException {
        boolean zR = r(th);
        f2b.o("AppCrashHandler", "deleteTransportDbWhenSqlcipherCompileError() called with: isSqlcipherCompileError = " + zR);
        if (zR) {
            b("contact_sync_encrypted.db");
            c0f.j(this.j, "deleteTransportDbWhenSqlcipherCompileError");
        }
    }

    public final String g(Context context) throws PackageManager.NameNotFoundException {
        StringBuilder sb = new StringBuilder();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 1);
            if (packageInfo != null) {
                String str = packageInfo.versionName;
                if (str == null) {
                    str = AbstractJsonLexerKt.NULL;
                }
                String strValueOf = String.valueOf(packageInfo.versionCode);
                sb.append("versionName:");
                sb.append(str);
                sb.append("\n");
                sb.append("versionCode:");
                sb.append(strValueOf);
                sb.append("\n");
            }
            sb.append("Build.VERSION.RELEASE:");
            sb.append(Build.VERSION.RELEASE);
            sb.append("\n");
            sb.append("Build.VERSION.SDK_INT:");
            sb.append(Build.VERSION.SDK_INT);
            sb.append("\n");
            sb.append("Build.MANUFACTURER:");
            sb.append(Build.MANUFACTURER);
            sb.append("\n");
            sb.append("Build.BRAND:");
            sb.append(Build.BRAND);
            sb.append("\n");
            sb.append("Build.MODEL:");
            sb.append(Build.MODEL);
            sb.append("\n");
            sb.append("Build.CPU_ABI:");
            sb.append(Build.CPU_ABI);
            sb.append("\n");
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return sb.toString();
    }

    public final void i() {
        x(this.j.getString(com.heytap.health.base.R$string.lib_base_datadir_uid_error_tip));
    }

    public final void j() {
        x(this.j.getString(com.heytap.health.base.R$string.lib_base_no_space_tip));
    }

    public final void k() {
        x(this.j.getString(com.heytap.health.base.R$string.lib_base_no_space_tip));
    }

    public final void l() {
        x(this.j.getString(com.heytap.health.base.R$string.lib_base_worker_manager_error_tip));
    }

    public final boolean m(Throwable th) throws PackageManager.NameNotFoundException, IOException {
        if (th == null) {
            v2b.c("AppCrashHandler", "Throwable is null");
            return false;
        }
        f2b.c("AppCrashHandler", "hasHandleException() called with: e = [" + th.getMessage() + "]");
        v2b.c("AppCrashHandler", "Throwable:" + th.getMessage());
        String str = "hasHandleException() - " + System.currentTimeMillis() + " - " + Log.getStackTraceString(th);
        f2b.c("AppCrashHandler", str);
        hnh.m("SP_NAME_LIB_BASE_DEFAULT").B("SP_KEY_LIB_BASE_CRASH_STACK_TRACE", str);
        v2b.c("AppCrashHandler", "device info:" + g(this.j));
        boolean zH = c0f.h(this.j);
        if (zH || c0f.d(this.j)) {
            if (zH) {
                hnh.l().A("olink_crash_t", System.currentTimeMillis());
                hnh.l().B("olink_crash_str", th.getMessage());
                hnh.l().b();
            }
            f(th);
        }
        if (!c0f.g(this.j)) {
            return true;
        }
        e(th);
        return true;
    }

    public final boolean n(Throwable th, String str) {
        if (th == null) {
            return false;
        }
        String message = th.getMessage();
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (String.valueOf(stackTraceElement).contains(str)) {
                return true;
            }
        }
        return message != null && message.contains(str);
    }

    public void o(Context context) {
        this.j = context;
        w();
    }

    public final boolean q() {
        return false;
    }

    public final boolean r(Throwable th) {
        f2b.c("AppCrashHandler", "isSqlcipherCompileError: e=" + th);
        return n(th, "file is not a database: , while compiling") || n(th, "database disk image is malformed") || n(th, "while compiling: SELECT *") || n(th, "database file: , while compiling: SELECT count") || n(th, "out of memory (code 7): , while compiling: SELECT COUNT(*) FROM sqlite_schema") || n(th, "while computing database live data") || (th instanceof KeystoreError);
    }

    public final boolean s(Throwable th) {
        if (!(th instanceof SQLiteDiskIOException) && !(th instanceof SQLiteFullException)) {
            return false;
        }
        long totalSpace = Environment.getDataDirectory().getTotalSpace();
        long freeSpace = Environment.getDataDirectory().getFreeSpace();
        if (totalSpace <= 0) {
            return false;
        }
        double d = freeSpace / totalSpace;
        f2b.o("AppCrashHandler", "isNoSpaceError() called with: e = [" + th + "] data total is " + totalSpace + " ,dataFree is " + freeSpace + " freeRatio is " + d);
        return d < 0.05d;
    }

    public final boolean t(Throwable th) {
        f2b.c("AppCrashHandler", "isSystemIdInfoDaoError: e=" + th);
        if ((th instanceof SQLiteDiskIOException) || (th instanceof IllegalStateException)) {
            return n(th, "androidx.work.impl.model.SystemIdInfoDao_Impl.getWorkSpecIds");
        }
        return false;
    }

    public final boolean u(Throwable th) {
        if (!(th instanceof SQLiteDatabaseLockedException) || !n(th, "androidx.work")) {
            return false;
        }
        f2b.o("AppCrashHandler", "isWorkSqliteException");
        return true;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(@NotNull Thread thread, @NotNull Throwable th) throws PackageManager.NameNotFoundException, IOException {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        f2b.g("AppCrashHandler", "uncaughtException()  called with: t = [" + thread + "], e = [" + th + "] process is " + c0f.a());
        m(th);
        if (q()) {
            i();
            return;
        }
        if (s(th)) {
            j();
            return;
        }
        if (t(th)) {
            k();
            return;
        }
        if (p(th)) {
            return;
        }
        if (v(th)) {
            l();
        } else {
            if (u(th) || (uncaughtExceptionHandler = this.i) == null) {
                return;
            }
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    public final boolean v(Throwable th) {
        if (!(th instanceof IllegalStateException) || !n(th, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store")) {
            return false;
        }
        f2b.o("AppCrashHandler", "isWorkerManagerBadstateError");
        return true;
    }

    public void w() {
        this.i = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        f2b.o("AppCrashHandler", "setDefaultHandler() called with: context = [" + this.j + "] process is " + c0f.a() + " mDefaultHandler is " + this.i);
    }

    public final void x(final String str) {
        f2b.v("AppCrashHandler", "handleDataDirUidError process " + c0f.a() + " tip is " + str);
        iin.d(str);
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.vg0
            @Override // java.lang.Runnable
            public final void run() {
                wg0.a(str);
            }
        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }
}
