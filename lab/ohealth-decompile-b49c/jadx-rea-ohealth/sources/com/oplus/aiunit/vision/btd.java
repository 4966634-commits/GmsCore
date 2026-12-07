package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class btd extends w51 {
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public int i;

    public btd(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i) {
        super(str);
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = i;
    }

    public int b() {
        return this.i;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.e;
    }

    public String f() {
        return this.b;
    }

    public String g() {
        return this.f;
    }

    public String h() {
        return this.g;
    }

    public String i() {
        return this.h;
    }

    public String toString() {
        return "OutfitsDefaultCreation{, backgroundImgPath='" + this.c + "', backgroundPath='" + this.d + "', mainColor='" + this.e + "', secondColor='" + this.f + "', thirdColor='" + this.g + "', timeFilePath='" + this.h + "', wfUnique='" + this.a + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public btd(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this(str, str2, str3, str4, str5, str6, str7, str8, 0);
    }
}
