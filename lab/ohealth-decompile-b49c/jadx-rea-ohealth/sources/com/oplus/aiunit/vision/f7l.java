package com.oplus.aiunit.vision;

import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class f7l extends ka1 {
    public String b;
    public String c;
    public String d;
    public String e;
    public int f;
    public int g;
    public boolean h;
    public String i;
    public int j;
    public k22 k;
    public WatchFaceHomeCard.Item l;
    public long m;
    public long n;
    public int o;
    public String p;
    public int q;
    public int r;
    public int s;
    public int t;

    public f7l() {
        super(0);
    }

    public void A(String str) {
        this.b = str;
    }

    public void B(int i) {
        this.j = i;
    }

    public void C(String str) {
        this.e = str;
    }

    public void D(int i) {
        this.f = i;
    }

    public void E(long j) {
        this.n = j;
    }

    public void F(String str) {
        this.c = str;
    }

    public void G(String str) {
        this.d = str;
    }

    public k22 b() {
        return this.k;
    }

    public WatchFaceHomeCard.Item c() {
        return this.l;
    }

    public int d() {
        return this.o;
    }

    public String e() {
        return this.i;
    }

    public long f() {
        WatchFaceHomeCard.Item item = this.l;
        return item != null ? item.getMasterId() : this.m;
    }

    public String g() {
        return this.p;
    }

    public int h() {
        return this.g;
    }

    public String i() {
        return this.b;
    }

    public int j() {
        return this.s;
    }

    public int k() {
        return this.t;
    }

    public int l() {
        return this.q;
    }

    public int m() {
        return this.r;
    }

    public int n() {
        return this.j;
    }

    public String o() {
        return this.e;
    }

    public int p() {
        return this.f;
    }

    public long q() {
        WatchFaceHomeCard.Item item = this.l;
        return item != null ? item.getVersionId() : this.n;
    }

    public String r() {
        return this.c;
    }

    public String s() {
        return this.d;
    }

    public boolean t() {
        return this.g == 0;
    }

    public String toString() {
        return "StatusInfoItem{, wfName='" + this.c + "', wfUnique='" + this.d + "', tag='" + this.e + "', version=" + this.f + ", pay=" + this.g + ", isNotSupport=" + this.h + ", mBtnStatusBean=" + this.k + AbstractJsonLexerKt.END_OBJ;
    }

    public void u(k22 k22Var) {
        this.k = k22Var;
    }

    public void v(int i) {
        this.o = i;
    }

    public void w(String str) {
        this.i = str;
    }

    public void x(long j) {
        this.m = j;
    }

    public void y(String str) {
        this.p = str;
    }

    public void z(int i) {
        this.g = i;
    }
}
