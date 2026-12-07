package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.File;
import java.io.IOException;

/* loaded from: classes2.dex */
public class x0p {
    public final String a;

    public x0p(u51 u51Var) {
        this.a = u51Var.n().R();
    }

    public File a() throws IOException {
        File file = new File(this.a + "/id.png");
        if (!file.exists()) {
            File file2 = new File(this.a);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            lp7.i(this.a);
        }
        return file;
    }

    public String b() {
        return this.a;
    }

    public void c(y0p y0pVar) throws Throwable {
        hnp.a("WatchIdHelper", "[saveWatchID] watchIdInfo " + y0pVar);
        Context contextA = jf8.a();
        String strReplace = y0pVar.a().replace("file:///android_asset/", "");
        String absolutePath = a().getAbsolutePath();
        lp7.b(contextA, strReplace, absolutePath);
        y0pVar.e(absolutePath);
    }
}
