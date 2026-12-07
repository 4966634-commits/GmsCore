package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.oplus.log.Logger;
import com.oplus.log.Settings;
import com.oplus.log.uploader.UploadManager;
import com.oplus.nearx.track.internal.utils.ProcessUtil;
import java.io.File;

/* loaded from: classes12.dex */
public class mm8 {
    public static boolean g;
    public static mm8 h;
    public Context c;
    public String f;
    public Logger a = null;
    public final String b = "log_record";
    public boolean d = false;
    public boolean e = false;

    public class a implements Settings.IOpenIdProvider {
        public final /* synthetic */ StdId a;

        public a(StdId stdId) {
            this.a = stdId;
        }
    }

    public class b implements Settings.IImeiProvider {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }
    }

    public class c implements UploadManager.UploaderListener {
        public c() {
        }
    }

    public class d implements UploadManager.UploadCheckerListener {
        public d() {
        }
    }

    static {
        try {
            Class.forName(Logger.class.getName());
            g = true;
        } catch (Throwable unused) {
            g = false;
        }
    }

    public static mm8 b() {
        if (h == null) {
            synchronized (mm8.class) {
                try {
                    if (h == null) {
                        h = new mm8();
                    }
                } finally {
                }
            }
        }
        return h;
    }

    public void a() {
        Logger logger;
        if (g && this.e && (logger = this.a) != null) {
            logger.checkUpload("log_record", "", new d());
        }
    }

    public void c(Context context) {
        if (!g || this.d) {
            return;
        }
        this.c = context.getApplicationContext();
        String clientId = pf8.apkBuildInfo.getClientId();
        StdId stdIdC = pf8.apkBuildInfo.c();
        String absolutePath = (("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) && context.getExternalCacheDir() != null) ? context.getExternalCacheDir().getAbsolutePath() : context.getCacheDir().getAbsolutePath();
        StringBuilder sb = new StringBuilder();
        sb.append(absolutePath);
        String str = File.separator;
        sb.append(str);
        sb.append("Statistics");
        sb.append(str);
        sb.append("track_log");
        String string = sb.toString();
        upn.b().a("HLog", "logPath：" + string, null, new Object[0]);
        this.f = context.getPackageName() + ".track";
        Logger.Builder openIdProvider = Logger.newBuilder().withHttpDelegate(new ae0.a()).logFilePath(string).mmapCacheDir(string).fileLogLevel(2).consoleLogLevel(-1).fileExpireDays(7).setTracePkg(this.f).setImeiProvider(new b(clientId)).setOpenIdProvider(new a(stdIdC));
        try {
            String strC = ProcessUtil.d.c();
            if (!TextUtils.isEmpty(strC)) {
                openIdProvider.setProcessName(strC);
            }
        } catch (Throwable unused) {
            upn.b().a("HLog", "HLog don't support setProcessName", null, new Object[0]);
        }
        Logger loggerCreate = openIdProvider.create(context);
        this.a = loggerCreate;
        loggerCreate.setUploaderListener(new c());
        this.d = true;
    }

    public boolean d() {
        return g;
    }

    public void e(String str, String str2) {
        Logger logger;
        if (g && this.e && (logger = this.a) != null) {
            logger.getSimpleLog().d(str, str2);
        }
    }

    public void f(boolean z) {
        this.e = z;
    }
}
