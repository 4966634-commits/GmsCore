package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.JsonObject;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes12.dex */
public class n6a {
    public static final n6a d = new n6a();
    public l6a[] a = null;
    public long b = 20000;
    public long c;

    public static n6a f() {
        return d;
    }

    public final JsonObject a() {
        JsonObject jsonObject = new JsonObject();
        try {
            for (l6a l6aVar : this.a) {
                if (Thread.currentThread().isInterrupted()) {
                    break;
                }
                l6aVar.c(jsonObject);
            }
        } catch (Exception e) {
            x1b.b(e.toString());
        }
        return jsonObject;
    }

    public final void b(Context context) {
        for (l6a l6aVar : this.a) {
            try {
                l6aVar.a(context);
            } catch (Exception e) {
                x1b.b(e.toString());
            }
        }
    }

    public synchronized JsonObject c(Context context) {
        JsonObject jsonObjectA;
        try {
            if (this.a == null || System.currentTimeMillis() - this.c > this.b) {
                StringBuilder sb = new StringBuilder();
                sb.append("mInfos is null ? ");
                sb.append(this.a == null);
                x1b.a(sb.toString());
                d(context);
                JsonObject jsonObjectA2 = a();
                b(context);
                jsonObjectA = jsonObjectA2;
            } else {
                x1b.a("getCached infos");
                jsonObjectA = a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return jsonObjectA;
    }

    public final void d(Context context) {
        this.c = System.currentTimeMillis();
        l6a[] l6aVarArr = {new cim(), new lp5(), new tqc(), new vy6(), new wo8(), new qrd()};
        this.a = l6aVarArr;
        try {
            for (l6a l6aVar : l6aVarArr) {
                if (Thread.currentThread().isInterrupted()) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                l6aVar.b(context);
                x1b.a("gather " + l6aVar.getClass().getSimpleName() + " cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        } catch (Exception e) {
            x1b.b(e.toString());
        }
    }

    public String e(Context context) throws UnsupportedEncodingException {
        String strEncode;
        JsonObject jsonObjectC = c(context);
        x1b.a("raw allInfos size: " + jsonObjectC.toString().getBytes().length);
        x1b.a("==Raw allInfos== " + jsonObjectC.toString());
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            strEncode = URLEncoder.encode(jsonObjectC.toString(), "UTF-8");
            x1b.a("URLEncoded allInfos size: " + strEncode.getBytes().length);
        } catch (Exception e) {
            x1b.b(e.toString());
            strEncode = null;
        }
        x1b.a("Encode time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        return strEncode;
    }
}
