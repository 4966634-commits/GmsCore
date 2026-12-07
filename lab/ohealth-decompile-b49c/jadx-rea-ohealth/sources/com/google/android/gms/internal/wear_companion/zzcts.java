package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.ChannelClient;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi;
import com.google.android.libraries.wear.companion.init.configuration.CdmConfiguration;
import com.oplus.aiunit.vision.nkm;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes3.dex */
public final class zzcts implements zzcte {
    private static final zzcti zza = new zzcti(null);
    private static final String[] zzg = zzbni.zza(zzctd.zza(), "[PermissionSyncer]");
    private final ChannelClient zzb;
    private final CdmConfiguration zzc;
    private final zzgzz zzd;
    private final CoroutineDispatcher zze;
    private final Mutex zzf;
    private final com.google.android.libraries.wear.companion.setup.status.impl.zzg zzh;

    public zzcts(ChannelClient channelClient, CdmConfiguration cdmConfiguration, zzgzz setupState, com.google.android.libraries.wear.companion.setup.status.impl.zzg setupStatusModel, CoroutineDispatcher backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(channelClient, "channelClient");
        Intrinsics.checkNotNullParameter(cdmConfiguration, "cdmConfiguration");
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(setupStatusModel, "setupStatusModel");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.zzb = channelClient;
        this.zzc = cdmConfiguration;
        this.zzd = setupState;
        this.zzh = setupStatusModel;
        this.zze = backgroundDispatcher;
        this.zzf = MutexKt.Mutex$default(false, 1, null);
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x01fe: MOVE (r2 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:82:0x01fe */
    public final java.lang.Object zzh(java.lang.String r26, int r27, kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instructions count: 2492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.wear_companion.zzcts.zzh(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(CdmPermissionSyncApi cdmPermissionSyncApi, int i, Continuation continuation) throws IllegalStateException {
        zzctm zzctmVar;
        if (continuation instanceof zzctm) {
            zzctmVar = (zzctm) continuation;
            int i2 = zzctmVar.zze;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzctmVar.zze = i2 - Integer.MIN_VALUE;
            } else {
                zzctmVar = new zzctm(this, continuation);
            }
        }
        Object result = zzctmVar.zzc;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzctmVar.zze;
        if (i3 == 0) {
            ResultKt.throwOnFailure(result);
            zzctmVar.zza = cdmPermissionSyncApi;
            zzctmVar.zzb = i;
            zzctmVar.zze = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(zzctmVar), 1);
            cancellableContinuationImpl.initCancellability();
            cdmPermissionSyncApi.startSystemDataTransfer(i, new zzctn(cancellableContinuationImpl));
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(zzctmVar);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(result);
        }
        return ((Result) result).getZza();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzj(nkm nkmVar, Continuation continuation) {
        zzctj zzctjVar;
        Object objZzc;
        if (continuation instanceof zzctj) {
            zzctjVar = (zzctj) continuation;
            int i = zzctjVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzctjVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzctjVar = new zzctj(this, continuation);
            }
        }
        Object obj = zzctjVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzctjVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzctjVar.zzc = 1;
            objZzc = zzbiy.zzc(nkmVar, zzctjVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzc);
        if (objM4798errorOrNullimpl == null) {
            if (objZzc == null) {
                String[] strArr = zzg;
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str : StringsKt.chunked("Got null while resolving task", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.w(strArr[0], sb.toString());
                    }
                }
            }
            return objZzc;
        }
        Exception exc = (Exception) objM4798errorOrNullimpl;
        String[] strArr2 = zzg;
        if (Log.isLoggable(strArr2[0], 5)) {
            for (String str3 : StringsKt.chunked("Failed to resolve the task", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.w(strArr2[0], sb2.toString(), exc);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcte
    public final void zza(int i) {
        String peerId;
        zzhxk zzhxkVarZzd = this.zzd.zzd();
        if (zzhxkVarZzd == null || (peerId = zzhxkVarZzd.getPeerId()) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze), null, null, new zzctq(this, peerId, i, null), 3, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcte
    public final void zzb(String nodeId, int i) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze), null, null, new zzctr(nodeId, this, i, null), 3, null);
    }
}
