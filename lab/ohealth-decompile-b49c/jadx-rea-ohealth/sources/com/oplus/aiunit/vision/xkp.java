package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class xkp extends qh1 {
    public int c;
    public String d;
    public String e;

    public xkp(int i, String str, String str2) {
        super(2);
        this.c = i;
        this.d = str;
        this.e = str2;
    }

    public String d() {
        return this.e;
    }

    public int e() {
        return this.c;
    }

    public String f() {
        return this.d;
    }

    public String toString() {
        return "WfCenterItemTitleBean{mOperateType=" + this.c + ", mTitle='" + this.d + "', mOperateName='" + this.e + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
