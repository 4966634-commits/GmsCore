package com.google.android.gms.internal.location;

import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
public final class c implements twa.b {
    public final /* synthetic */ zzcw a;

    public c(zzcw zzcwVar) {
        this.a = zzcwVar;
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final /* bridge */ /* synthetic */ void notifyListener(Object obj) {
        this.a.zza.zzb();
    }

    @Override // com.oplus.aiunit.vision.twa.b
    public final void onNotifyListenerFailed() {
    }
}
