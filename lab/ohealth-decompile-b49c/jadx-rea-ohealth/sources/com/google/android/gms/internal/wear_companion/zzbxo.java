package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.time.Instant;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbxo implements zzbxx {
    public static final zzbxm zza = new zzbxm(null);
    private static final String[] zzc = zzbni.zza(zzbxz.zza(), "[StatsMessageSender]");
    private static final String zzd = zzef.zzb.zza();
    private final zzbla zzb;
    private final zzbhg zze;

    public zzbxo(zzbhg clock, zzbla messageClientSender) {
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        this.zze = clock;
        this.zzb = messageClientSender;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbxx
    public final void zza(String nodeId, zzbxw version) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(version, "version");
        String[] strArr = zzc;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String strZza = version.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2 + String.valueOf(strZza).length() + 26);
            sb.append("(");
            sb.append(nodeId);
            sb.append(")");
            sb.append(strZza);
            sb.append(" Battery refresh requested");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        int i = zzbxn.zza[version.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            zzbla zzblaVar = this.zzb;
            String REFRESH_BATTERY_STATS_PATH_V2 = zzd;
            Intrinsics.checkNotNullExpressionValue(REFRESH_BATTERY_STATS_PATH_V2, "REFRESH_BATTERY_STATS_PATH_V2");
            zzbla.zzb(zzblaVar, nodeId, REFRESH_BATTERY_STATS_PATH_V2, null, null, 12, null);
            return;
        }
        long epochMilli = Instant.now().toEpochMilli();
        zzdp zzdpVarZzb = zzdq.zzb();
        zzdpVarZzb.zzc(epochMilli);
        zzbla zzblaVar2 = this.zzb;
        byte[] bArrZza = zzdpVarZzb.zza().zza();
        Intrinsics.checkNotNullExpressionValue(bArrZza, "toByteArray(...)");
        zzbla.zzb(zzblaVar2, nodeId, "/battery/refresh", bArrZza, null, 8, null);
    }
}
