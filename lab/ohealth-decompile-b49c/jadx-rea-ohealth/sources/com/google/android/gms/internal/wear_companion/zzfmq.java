package com.google.android.gms.internal.wear_companion;

import android.database.ContentObserver;
import android.net.Uri;
import androidx.activity.ComponentActivity;

/* loaded from: classes3.dex */
public final class zzfmq extends ContentObserver {
    final /* synthetic */ zzfmr zza;
    final /* synthetic */ ComponentActivity zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfmq(zzfmr zzfmrVar, ComponentActivity componentActivity) {
        super(null);
        this.zza = zzfmrVar;
        this.zzb = componentActivity;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        if (this.zza.zzf()) {
            this.zzb.finishActivity(1);
        }
    }
}
