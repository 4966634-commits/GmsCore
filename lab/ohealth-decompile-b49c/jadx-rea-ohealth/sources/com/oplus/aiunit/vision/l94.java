package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.Log;
import androidx.work.Data;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;

/* loaded from: classes2.dex */
public class l94 implements Thread.UncaughtExceptionHandler {
    public Thread.UncaughtExceptionHandler i;
    public aq9 j;
    public com.heytap.log.a k;

    public l94(aq9 aq9Var, com.heytap.log.a aVar) {
        this.j = aq9Var;
        this.k = aVar;
    }

    public int a() {
        return 102;
    }

    public void b(Context context) {
        this.i = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public final String c(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.getClass();
        printWriter.close();
        return stringWriter.toString();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) throws InterruptedException {
        if (this.j == null) {
            return;
        }
        String strC = c(th);
        Log.e("crash_info", strC);
        if (strC.length() > 10240) {
            strC = strC.substring(0, Data.MAX_DATA_BYTES) + "\n... [Exception truncated, original length: " + strC.length() + " chars]";
        }
        this.j.b(new y2b("crash_info", strC, (byte) 5, thread.getName(), null, null), a());
        try {
            Thread.sleep(300L);
            com.heytap.log.a aVar = this.k;
            if (aVar != null) {
                aVar.k(true);
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.i;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
