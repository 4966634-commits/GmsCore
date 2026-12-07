package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class u65 {
    public static u65 c;
    public final h75 a;
    public vy4 b;

    public u65(Context context, String str) {
        this.a = h75.b(str);
        this.b = new jee(context);
    }

    public static u65 d(Context context, String str) {
        if (c == null) {
            c = new u65(context, str);
        }
        return c;
    }

    public int a(long j, int i, int i2, int i3) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("appId", Long.valueOf(j));
        contentValues.put("dataType", Integer.valueOf(i));
        contentValues.put("uploadType", Integer.valueOf(i2));
        contentValues.put("insertSize", Integer.valueOf(i3));
        return this.b.a(this.a.c(), contentValues);
    }

    public void b(int i) {
        try {
            this.b.b(this.a.a(), new JSONObject().put("value", i));
        } catch (JSONException e) {
            upn.b().c("DbAdapter", e.toString(), null, new Object[0]);
        }
    }

    public int c() {
        String[] strArrC = this.b.c(this.a.a(), 1);
        if (strArrC == null || strArrC.length <= 0) {
            return 0;
        }
        return Integer.parseInt(strArrC[0]);
    }

    public void e(long j, int i, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("appId", Long.valueOf(j));
        contentValues.put("dataType", Integer.valueOf(i));
        contentValues.put("uploadType", Integer.valueOf(i2));
        this.b.a(this.a.d(), contentValues);
    }
}
