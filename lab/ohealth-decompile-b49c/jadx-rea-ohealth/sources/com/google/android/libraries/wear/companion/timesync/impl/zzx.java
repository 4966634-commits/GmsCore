package com.google.android.libraries.wear.companion.timesync.impl;

import android.util.Log;
import com.google.android.clockwork.api.common.settings.zzbz;
import com.google.android.clockwork.api.common.settings.zzcl;
import com.google.android.clockwork.api.common.settings.zzcm;
import com.google.android.gms.internal.wear_companion.zzbla;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.gms.internal.wear_companion.zzdrl;
import com.google.android.gms.internal.wear_companion.zzhwi;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes4.dex */
public final class zzx implements zzhwi {
    public static final zzu zza = new zzu(null);
    private static final String zzf;
    private final CoroutineDispatcher zzb;
    private final CoroutineDispatcher zzc;
    private final zzbla zzd;
    private final zzb zze;
    private final zzdrl zzg;

    static {
        String strZzb = zzbne.zzb("TimeSyncMessageClient");
        zzbni.zzb(strZzb);
        zzf = strZzb;
    }

    public zzx(CoroutineDispatcher mainDispatcher, CoroutineDispatcher backgroundDispatcher, zzbla messageClientSender, zzb timeRequestTimeoutJobsHandler, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(timeRequestTimeoutJobsHandler, "timeRequestTimeoutJobsHandler");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zzb = mainDispatcher;
        this.zzc = backgroundDispatcher;
        this.zzd = messageClientSender;
        this.zze = timeRequestTimeoutJobsHandler;
        this.zzg = featureFlags;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzf(String str, int i) {
        String str2 = zzf;
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 59 + String.valueOf(i).length());
            sb.append("sending request to start time update for node id ");
            sb.append(str);
            sb.append(", attempt ");
            sb.append(i);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        zzcl zzclVarZzb = zzcm.zzb();
        zzclVarZzb.zzc(zzbz.zza);
        zzbla zzblaVar = this.zzd;
        byte[] bArrZza = zzclVarZzb.zza().zza();
        Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
        zzbla.zzb(zzblaVar, str, "/settings/rpc", bArrZza, null, 8, null);
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 59);
            sb2.append("rescheduling timeout job for node id ");
            sb2.append(str);
            sb2.append(" in 30000 ms from now.");
            Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        this.zze.zzb(str, BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzc), null, null, new zzw(this, str, i, null), 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg(String str, int i) {
        if (i < 3) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zzb), null, null, new zzv(this, str, i, null), 3, null);
            return;
        }
        String str2 = zzf;
        if (Log.isLoggable(str2, 5)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36);
            sb.append("MAX_ATTEMPTS 3 reached for node id ");
            sb.append(str);
            sb.append(".");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.w(str2, it.next());
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhwi
    public final void zza(String nodeId, zzcl timeSettingsBuilder) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(timeSettingsBuilder, "timeSettingsBuilder");
        String str = zzf;
        if (Log.isLoggable(str, 4)) {
            Iterator<String> it = StringsKt.chunked("sending companion time", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        timeSettingsBuilder.zzc(zzbz.zzc);
        timeSettingsBuilder.zzb(System.currentTimeMillis());
        zzbla zzblaVar = this.zzd;
        byte[] bArrZza = timeSettingsBuilder.zza().zza();
        Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
        zzbla.zzb(zzblaVar, nodeId, "/settings/rpc", bArrZza, null, 8, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhwi
    public final void zzb(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        zzf(nodeId, 1);
    }
}
