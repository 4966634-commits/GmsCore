package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageClient;
import com.google.android.gms.wearable.MessageEvent;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes3.dex */
public final class zzhbf implements zzhao {
    private final zzbla zza;
    private final zzbkz zzb;
    private String zzc;
    private final MessageClient.OnMessageReceivedListener zzd;
    private final CoroutineScope zze;
    private Job zzf;
    private final MutableStateFlow zzg;

    public zzhbf(zzbmi mainCoroutineDispatcher, zzbla messageClientSender, zzbkz messageClientReceiver) {
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(messageClientReceiver, "messageClientReceiver");
        this.zza = messageClientSender;
        this.zzb = messageClientReceiver;
        this.zzd = new MessageClient.OnMessageReceivedListener() { // from class: com.google.android.gms.internal.wear_companion.zzhaw
            @Override // com.google.android.gms.wearable.MessageClient.OnMessageReceivedListener, com.google.android.gms.wearable.MessageApi.MessageListener
            public final /* synthetic */ void onMessageReceived(MessageEvent messageEvent) {
                zzhbf.zzi(this.zza, messageEvent);
            }
        };
        this.zze = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.zza());
        this.zzg = StateFlowKt.MutableStateFlow(zzham.zza);
    }

    public static /* synthetic */ void zzi(zzhbf zzhbfVar, MessageEvent it) {
        zzham zzhamVar;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.areEqual(it.getSourceNodeId(), zzhbfVar.zzc)) {
            zzhbg.zzb.zzi(zzhau.zza);
            return;
        }
        try {
            final zzaia zzaiaVarZzb = zzaia.zzb(it.getData());
            Intrinsics.checkNotNullExpressionValue(zzaiaVarZzb, "parseFrom(...)");
            zzhbg.zzb.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhav
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzahz zzahzVarZza = zzaiaVarZzb.zza();
                    StringBuilder sb = new StringBuilder(String.valueOf(zzahzVarZza).length() + 19);
                    sb.append("receiving status: ");
                    sb.append(zzahzVarZza);
                    sb.append(".");
                    return sb.toString();
                }
            });
            MutableStateFlow mutableStateFlow = zzhbfVar.zzg;
            int i = zzhax.zza[zzaiaVarZzb.zza().ordinal()];
            if (i == 1 || i == 2) {
                zzhamVar = zzham.zzb;
            } else if (i == 3) {
                zzhamVar = zzham.zzc;
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                zzhamVar = zzham.zzd;
            }
            mutableStateFlow.setValue(zzhamVar);
        } catch (zzjkj e) {
            zzhbg.zzb.zzd(e, zzhat.zza);
        }
    }

    public static /* synthetic */ String zzj(zzhbf zzhbfVar) {
        String str = zzhbfVar.zzc;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 28);
        sb.append("requesting unlock: nodeId: ");
        sb.append(str);
        sb.append(".");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhao
    public final /* synthetic */ StateFlow zza() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhao
    public final void zzb(final String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        zzhbg.zzb.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhap
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return "started, nodeId: ".concat(String.valueOf(nodeId));
            }
        });
        this.zzc = nodeId;
        this.zzg.setValue(zzham.zza);
        Job job = this.zzf;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zzf = BuildersKt__Builders_commonKt.launch$default(this.zze, null, null, new zzhbe(this, nodeId, null), 3, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhao
    public final void zzc() {
        zzhbg.zzb.zzg(zzhaq.zza);
        Job job = this.zzf;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.zzf = null;
        zzbkz zzbkzVar = this.zzb;
        String strZza = zzahr.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbkzVar.zzb(strZza, this.zzd);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // com.google.android.gms.internal.wear_companion.zzhao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzd(Continuation continuation) {
        zzhay zzhayVar;
        if (continuation instanceof zzhay) {
            zzhayVar = (zzhay) continuation;
            int i = zzhayVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzhayVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzhayVar = new zzhay(this, continuation);
            }
        }
        zzhay zzhayVar2 = zzhayVar;
        Object objZzd = zzhayVar2.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzhayVar2.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzd);
            zzhbg.zzb.zzi(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzhas
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzhbf.zzj(this.zza);
                }
            });
            zzbla zzblaVar = this.zza;
            String str = this.zzc;
            if (str == null) {
                throw new IllegalStateException("not started or just stopped.");
            }
            String strZza = zzahr.zzc.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzaic zzaicVarZza = zzaid.zza();
            zzaicVarZza.zza(true);
            byte[] bArrZzah = ((zzaid) zzaicVarZza.zzR()).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            zzhayVar2.zzc = 1;
            objZzd = zzbla.zzd(zzblaVar, str, strZza, bArrZzah, null, zzhayVar2, 8, null);
            if (objZzd == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzd);
        }
        byte[] bArr = (byte[]) objZzd;
        if (bArr == null) {
            return zzhan.zzc;
        }
        try {
            int i3 = zzhax.zzb[zzaij.zzb(bArr).zza().ordinal()];
            if (i3 == 1) {
                return zzhan.zzc;
            }
            if (i3 == 2) {
                return zzhan.zza;
            }
            if (i3 == 3) {
                return zzhan.zzb;
            }
            throw new NoWhenBranchMatchedException();
        } catch (zzjkj e) {
            zzhbg.zzb.zzd(e, zzhar.zza);
            return zzhan.zzc;
        }
    }

    public final MutableStateFlow zze() {
        return this.zzg;
    }
}
