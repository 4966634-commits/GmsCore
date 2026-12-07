package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public class nm {
    public int a;
    public String b;
    public String c;
    public String d;
    public String e;

    public nm(int i, String str, String str2, String str3, String str4) {
        this.a = i;
        this.b = str;
        this.e = str2;
        this.c = str3;
        this.d = str4;
    }

    @NonNull
    public String toString() {
        return "AccountTicketInfo{errorCode=" + this.a + ", ticket='" + this.b + "', appId='" + this.c + "', appKey='" + this.d + "', userCountry='" + this.e + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
