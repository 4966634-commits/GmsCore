package com.oplus.aiunit.vision;

/* loaded from: classes3.dex */
public final class lur {
    public final boolean a;

    public lur(gur gurVar) {
        jse.t(gurVar, "BuildInfo must be non-null");
        this.a = !gurVar.zza();
    }

    public final boolean a(String str) {
        jse.t(str, "flagName must not be null");
        if (this.a) {
            return tur.a.get().containsValue(str);
        }
        return true;
    }
}
