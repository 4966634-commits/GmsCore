package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.esim.EsimDeviceInfo;
import com.google.android.libraries.wear.companion.esim.model.EsimModel;
import com.google.android.libraries.wear.companion.esim.provisioning.CreateSetupFlowError;
import com.google.android.libraries.wear.companion.esim.provisioning.ProvisioningMethod;
import com.google.android.libraries.wear.companion.watch.version.VersionInfo;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdhi extends SuspendLambda implements Function2 {
    final /* synthetic */ zzdic zza;
    final /* synthetic */ EsimModel.EntryPoint zzb;
    final /* synthetic */ zzbpe zzc;
    final /* synthetic */ ProvisioningMethod zzd;
    final /* synthetic */ EsimModel.CompanionServiceType zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdhi(zzdic zzdicVar, EsimModel.EntryPoint entryPoint, zzbpe zzbpeVar, ProvisioningMethod provisioningMethod, EsimModel.CompanionServiceType companionServiceType, Continuation continuation) {
        super(2, continuation);
        this.zza = zzdicVar;
        this.zzb = entryPoint;
        this.zzc = zzbpeVar;
        this.zzd = provisioningMethod;
        this.zze = companionServiceType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdhi(this.zza, this.zzb, this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdhi) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzivl zzivlVar;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzdic zzdicVar = this.zza;
        List<ProvisioningMethod> currentValue = zzdicVar.getSupportedSetupFlows().getCurrentValue();
        EsimDeviceInfo currentValue2 = zzdicVar.getEsimDeviceInfo().getCurrentValue();
        EsimModel.EntryPoint entryPoint = this.zzb;
        if (entryPoint != null) {
            int i = zzdhg.zzb[entryPoint.ordinal()];
            zzivlVar = i != 1 ? i != 2 ? zzivl.UNKNOWN : zzivl.MOBILE_NETWORK : zzivl.OOBE;
        }
        zzivl zzivlVar2 = zzivlVar;
        if (currentValue2 == null || !EsimDeviceInfo.INSTANCE.zza(currentValue2)) {
            this.zzc.zzb(Result.m4794boximpl(Result.INSTANCE.createFailure(CreateSetupFlowError.NOT_ESIM_WATCH)));
        } else {
            ProvisioningMethod provisioningMethod = this.zzd;
            if (provisioningMethod != ProvisioningMethod.QR_CODE && (currentValue == null || !currentValue.contains(provisioningMethod))) {
                this.zzc.zzb(Result.m4794boximpl(Result.INSTANCE.createFailure(CreateSetupFlowError.UNSUPPORTED)));
            } else if (provisioningMethod != ProvisioningMethod.ODSA || zzdic.zzc(zzdicVar, this.zze)) {
                zzdiw zzdiwVar = zzdicVar.zzr;
                if (zzdiwVar != null) {
                    zzdiwVar.zza().abort("Abort previous eSIM provisioning flow before new flow", false);
                }
                zzdix zzdixVar = zzdicVar.zzc;
                String str = zzdicVar.zzD;
                ValueStream valueStream = null;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nodeId");
                    str = null;
                }
                ValueStream valueStream2 = zzdicVar.zzE;
                if (valueStream2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("watchVersionInfoStream");
                } else {
                    valueStream = valueStream2;
                }
                zzdiw zzdiwVarZza = zzdixVar.zza(provisioningMethod, str, currentValue2, (VersionInfo) valueStream.getCurrentValue(), zzivlVar2);
                zzbpe zzbpeVar = this.zzc;
                zzdicVar.zzr = zzdiwVarZza;
                zzbpeVar.zzb(Result.m4794boximpl(zzdiwVarZza.zza()));
            } else {
                this.zzc.zzb(Result.m4794boximpl(Result.INSTANCE.createFailure(CreateSetupFlowError.UNSUPPORTED)));
            }
        }
        zzdicVar.zzs.set(false);
        return Unit.INSTANCE;
    }
}
