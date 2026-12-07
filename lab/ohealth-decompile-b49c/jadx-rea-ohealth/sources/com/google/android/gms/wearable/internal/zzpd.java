package com.google.android.gms.wearable.internal;

import com.oplus.aiunit.vision.ea1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
final class zzpd extends zzor {
    public zzpd(ea1 ea1Var) {
        super(ea1Var);
    }

    @Override // com.google.android.gms.wearable.internal.zza, com.google.android.gms.wearable.internal.zzkd
    public final void zzp(zzjb zzjbVar) {
        ArrayList arrayList = new ArrayList();
        List list = zzjbVar.zzb;
        if (list != null) {
            arrayList.addAll(list);
        }
        zzR(new zzlp(zznn.zza(zzjbVar.zza), arrayList));
    }
}
