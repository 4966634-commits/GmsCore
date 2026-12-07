package com.google.android.libraries.wear.companion.watch.impl;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzakd;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes4.dex */
public final class zzby implements FlowCollector {
    final /* synthetic */ FlowCollector zza;
    final /* synthetic */ zzcp zzb;

    public zzby(FlowCollector flowCollector, zzcp zzcpVar) {
        this.zza = flowCollector;
        this.zzb = zzcpVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, Continuation continuation) {
        zzbx zzbxVar;
        Boolean boolBoxBoolean;
        if (continuation instanceof zzbx) {
            zzbxVar = (zzbx) continuation;
            int i = zzbxVar.zzb;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbxVar.zzb = i - Integer.MIN_VALUE;
            } else {
                zzbxVar = new zzbx(this, continuation);
            }
        }
        Object obj2 = zzbxVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbxVar.zzb;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FlowCollector flowCollector = this.zza;
            com.google.android.libraries.wear.companion.setup.watchsetupstatus.zza zzaVar = (com.google.android.libraries.wear.companion.setup.watchsetupstatus.zza) obj;
            if (zzaVar == null) {
                String[] strArr = this.zzb.zzP;
                String str = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    for (String str2 : StringsKt.chunked("Can resume setup stream: false, due to no record", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str3 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                        sb.append(str3);
                        sb.append(" ");
                        sb.append(str2);
                        Log.d(strArr[0], sb.toString());
                    }
                }
                boolBoxBoolean = Boxing.boxBoolean(false);
            } else {
                WatchSetupStatus watchSetupStatusZza = zzaVar.zza();
                zzakd zzakdVarZzb = zzaVar.zzb();
                zzakd zzakdVarZzc = zzaVar.zzc();
                boolean z = zzcp.zzaa.contains(watchSetupStatusZza) && zzakdVarZzb == zzakd.STATUS_CRITICAL_PHASE_COMPLETE && zzcp.zzZ.contains(zzakdVarZzc);
                String[] strArr2 = this.zzb.zzP;
                String str4 = strArr2[0];
                if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                    int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                    int iZza = zzakdVarZzb.zza();
                    int iZza2 = zzakdVarZzc.zza();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(z).length() + 35 + String.valueOf(watchSetupStatusZza).length() + 17 + String.valueOf(iZza).length() + 22 + String.valueOf(iZza2).length());
                    sb2.append("Can resume setup stream: ");
                    sb2.append(z);
                    sb2.append(", status: ");
                    sb2.append(watchSetupStatusZza);
                    sb2.append(", lastSentState: ");
                    sb2.append(iZza);
                    sb2.append(", lastReceivedStatus: ");
                    sb2.append(iZza2);
                    for (String str5 : StringsKt.chunked(sb2.toString(), length)) {
                        String str6 = strArr2[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb3.append(str6);
                        sb3.append(" ");
                        sb3.append(str5);
                        Log.d(strArr2[0], sb3.toString());
                    }
                }
                boolBoxBoolean = Boxing.boxBoolean(z);
            }
            zzbxVar.zzb = 1;
            if (flowCollector.emit(boolBoxBoolean, zzbxVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return Unit.INSTANCE;
    }
}
