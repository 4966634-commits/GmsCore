package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public class qwg extends nd1 {
    public qwg(String str, String str2) {
        super(str, str2);
    }

    @Override // com.oplus.aiunit.vision.nd1
    public void b() {
        hnh.l().B(this.a, hnh.l().u(this.a, "").replace(this.b.concat("/"), ""));
    }

    @Override // com.oplus.aiunit.vision.nd1
    public boolean c(boolean z) {
        if (this.c != z) {
            this.c = z;
            String strU = hnh.l().u(this.a, "");
            hnh.l().B(this.a, z ? strU.concat(this.b).concat("/") : strU.replace(this.b.concat("/"), ""));
            return true;
        }
        f2b.c("RedDotInterceptor", "updateShow with same state with tag: " + this.a);
        return false;
    }
}
