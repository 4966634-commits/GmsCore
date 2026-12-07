package com.heytap.health.device.tab.watchface;

import com.heytap.health.device.tab.watchface.a;
import com.oplus.aiunit.vision.zji;
import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class c {
    public String a = "";
    public int b;
    public float c;
    public String d;
    public zji e;
    public a.C0341a f;

    public a.C0341a a() {
        return this.f;
    }

    public String b() {
        return this.a;
    }

    public int c() {
        return this.b;
    }

    public float d() {
        return this.c;
    }

    public zji e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.b == cVar.b && Objects.equals(this.a, cVar.a) && Objects.equals(this.d, cVar.d) && Objects.equals(this.e, cVar.e) && Objects.equals(this.f, cVar.f)) {
                return true;
            }
        }
        return false;
    }

    public void f(a.C0341a c0341a) {
        this.f = c0341a;
    }

    public void g(String str) {
        this.d = str;
    }

    public void h(String str) {
        this.a = str;
    }

    public int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), this.d, this.e, this.f);
    }

    public void i(int i) {
        this.b = i;
    }

    public void j(float f) {
        this.c = f;
    }

    public void k(zji zjiVar) {
        this.e = zjiVar;
    }

    public String toString() {
        return "WatchFaceWarrper{ortherUrl='" + this.a + "', radius=" + this.b + ", deviceModel='" + this.d + "', mSimpleWatchFaceBean=" + this.e + ", mBandSimpleWatchFaceBeans=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
