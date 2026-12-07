package com.oplus.aiunit.vision;

import android.view.View;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class vkp extends qh1 {
    public final int c;
    public final String d;
    public int e;
    public String f;
    public int g;
    public boolean h;
    public sra i;
    public View.OnClickListener j;
    public int k;

    public vkp(int i, String str) {
        super(5);
        this.k = 2;
        this.c = i;
        this.d = str;
    }

    public int d() {
        return this.c;
    }

    public int e() {
        return this.k;
    }

    public int f() {
        return this.e;
    }

    public String g() {
        return this.d;
    }

    public sra h() {
        return this.i;
    }

    public View.OnClickListener i() {
        return this.j;
    }

    public int j() {
        return this.g;
    }

    public String k() {
        return this.f;
    }

    public boolean l() {
        return this.c == 2;
    }

    public boolean m() {
        return this.h;
    }

    public void n(int i) {
        this.k = i;
    }

    public void o(int i) {
        this.e = i;
    }

    public void p(sra sraVar) {
        this.i = sraVar;
    }

    public void q(int i) {
        this.g = i;
    }

    public void r(String str) {
        this.f = str;
    }

    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.j = onClickListener;
    }

    public String toString() {
        return "WfCenterItemFeatureBean{contentType=" + this.c + ", key='" + this.d + "', title='" + this.f + "', tipsCount=" + this.g + ", groupRole=" + this.k + AbstractJsonLexerKt.END_OBJ;
    }
}
