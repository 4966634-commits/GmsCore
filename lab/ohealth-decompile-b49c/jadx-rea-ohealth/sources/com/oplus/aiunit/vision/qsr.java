package com.oplus.aiunit.vision;

import java.util.Map;

/* loaded from: classes3.dex */
public final class qsr implements qos {
    public final /* synthetic */ String a;
    public final /* synthetic */ com.google.android.gms.measurement.internal.d b;

    public qsr(com.google.android.gms.measurement.internal.d dVar, String str) {
        this.a = str;
        this.b = dVar;
    }

    @Override // com.oplus.aiunit.vision.qos
    public final String zza(String str) {
        Map map = (Map) this.b.d.get(this.a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
