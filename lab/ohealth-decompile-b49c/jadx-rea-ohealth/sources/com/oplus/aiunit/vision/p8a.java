package com.oplus.aiunit.vision;

import com.google.android.gms.internal.wear_companion.zzfjs;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class p8a {
    public final ArrayList<String> a = new ArrayList<>();

    public p8a a(Object obj) {
        this.a.add(String.valueOf(obj));
        return this;
    }

    public p8a b(String str, Object obj) {
        this.a.add(str + zzfjs.zzaO + obj);
        return this;
    }

    public String toString() {
        return this.a.toString();
    }
}
