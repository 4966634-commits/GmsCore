package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class zv {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public zv(String str, String str2, String str3, String str4, String str5) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public boolean a() {
        return TextUtils.equals("ft", this.e);
    }

    public boolean b() {
        return TextUtils.equals(NotificationCompat.CATEGORY_MESSAGE, this.e);
    }

    public String toString() {
        return this.c + " -> " + this.a + AbstractJsonLexerKt.COLON + this.b + " (awakenable=" + this.d + " type=" + this.e + ')';
    }
}
