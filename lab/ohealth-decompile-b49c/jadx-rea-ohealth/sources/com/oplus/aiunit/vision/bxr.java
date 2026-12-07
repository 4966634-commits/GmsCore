package com.oplus.aiunit.vision;

import com.google.android.gms.internal.wear_companion.zzbji;
import com.google.android.gms.internal.wear_companion.zzinw;
import com.google.android.gms.internal.wear_companion.zziog;
import com.google.android.gms.internal.wear_companion.zzjsm;
import com.google.android.gms.internal.wear_companion.zzjss;

/* loaded from: classes4.dex */
public final class bxr implements zzjsm {
    public final zzjss a;
    public final zzjss b;
    public final zzjss c;

    public bxr(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        this.a = zzjssVar;
        this.b = zzjssVar2;
        this.c = zzjssVar3;
    }

    public static bxr b(zzjss zzjssVar, zzjss zzjssVar2, zzjss zzjssVar3) {
        return new bxr(zzjssVar, zzjssVar2, zzjssVar3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final com.google.android.libraries.wear.protogen.manager.local.a zzb() {
        return new com.google.android.libraries.wear.protogen.manager.local.a(((zzinw) this.a).zzb(), ((zziog) this.b).zzb(), (zzbji) this.c.zzb());
    }
}
