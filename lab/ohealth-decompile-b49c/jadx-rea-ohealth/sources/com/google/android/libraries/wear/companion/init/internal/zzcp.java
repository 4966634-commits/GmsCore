package com.google.android.libraries.wear.companion.init.internal;

import android.content.Context;
import com.google.android.gms.internal.wear_companion.zzbji;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.gms.internal.wear_companion.zzbmt;
import com.google.android.gms.internal.wear_companion.zzbmu;
import com.google.android.gms.internal.wear_companion.zzdru;
import com.google.android.gms.internal.wear_companion.zzdrw;
import com.google.android.gms.internal.wear_companion.zzdry;
import com.google.android.libraries.wear.companion.incomingcall.service.IncomingCallService;
import com.google.android.libraries.wear.companion.watch.WatchApi;
import com.google.android.libraries.wear.protogen.manager.a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
final class zzcp implements com.google.android.libraries.wear.companion.incomingcall.service.zzc {
    private final zzbg zza;
    private final zzcp zzb = this;

    public zzcp(zzbg zzbgVar) {
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzdss
    public final /* synthetic */ void zza(Object obj) {
        IncomingCallService incomingCallService = (IncomingCallService) obj;
        zzbg zzbgVar = this.zza;
        Context context = (Context) zzbgVar.zzf.zzb();
        zzdru client = new zzdru(new zzdrw(zzbgVar.zzs(), (zzbji) zzbgVar.zzJ.zzb()), new zzdry(zzbgVar.zzs(), (zzbla) zzbgVar.zzc.zzb(), (WatchApi) zzbgVar.zzbt.zzb()), zzbgVar.zzn());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(client, "client");
        incomingCallService.zza = new com.google.android.libraries.wear.companion.incomingcall.service.zzf(client, context);
        incomingCallService.zzb = zzbmu.zzd(zzbmt.zzc());
        incomingCallService.zzc = (a) zzbgVar.zzS.zzb();
    }
}
