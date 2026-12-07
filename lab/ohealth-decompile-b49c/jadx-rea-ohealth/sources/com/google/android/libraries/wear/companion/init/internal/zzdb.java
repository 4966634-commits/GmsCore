package com.google.android.libraries.wear.companion.init.internal;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.libraries.wear.companion.oauth.OAuthActivity;

/* loaded from: classes4.dex */
final class zzdb implements com.google.android.libraries.wear.companion.oauth.zzb {
    private final zzbg zza;
    private final zzdb zzb = this;

    public zzdb(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        zzbg zzbgVar = this.zza;
        ((OAuthActivity) obj).zza = new com.google.android.libraries.wear.companion.oauth.zzj((Context) zzbgVar.zzf.zzb(), zzbmt.zzc(), (zzbla) zzbgVar.zzc.zzb());
    }
}
