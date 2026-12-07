package com.google.android.libraries.wear.companion.init.internal;

import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.libraries.wear.companion.locale.impl.LocaleChangedReceiver;

/* loaded from: classes4.dex */
final class zzcr implements com.google.android.libraries.wear.companion.locale.impl.zzc {
    private final zzbg zza;
    private final zzcr zzb = this;

    public zzcr(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        LocaleChangedReceiver localeChangedReceiver = (LocaleChangedReceiver) obj;
        localeChangedReceiver.zzb = this.zza.zzt();
        localeChangedReceiver.zzc = zzbmu.zzd(zzbmt.zzc());
    }
}
