package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothDevice;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.discoveryfilter.DiscoveryFilter;
import com.google.android.libraries.wear.companion.proxy.service.WearProxyService;
import com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerDiscoverySetupStep;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzgvf extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    Object zza;
    int zzb;
    final /* synthetic */ zzgvg zzc;
    final /* synthetic */ DiscoveryFilter zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgvf(zzgvg zzgvgVar, DiscoveryFilter discoveryFilter, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzgvgVar;
        this.zzd = discoveryFilter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzgvf(this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgvf) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ef  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzc zzcVar;
        com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzc zzcVar2;
        Object objM4798errorOrNullimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzgvg zzgvgVar = this.zzc;
            SingleValueStream singleValueStreamZzb = zzgvgVar.zzd.zzb(this.zzd, zzgvgVar.zzf.zzF(), zzgvgVar.zzf.getConnectionUserType().getZzb());
            this.zzb = 1;
            obj = singleValueStreamZzb.await(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            zzcVar2 = (com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzc) this.zza;
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                this.zzc.zzp.zzb(new CompanionDeviceManagerDiscoverySetupStep.Status.Failed(CompanionDeviceManagerDiscoverySetupStep.Error.ERROR_PHONE_SWITCHING_UNSUPPORTED));
                return Unit.INSTANCE;
            }
            zzgvg zzgvgVar2 = this.zzc;
            zzgvgVar2.zzf.zza(true);
            zzgvg.zze(zzgvgVar2, ((com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzb) zzcVar2).zzd());
            zzcVar = zzcVar2;
            zzgvg zzgvgVar3 = this.zzc;
            com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzb zzbVar = (com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzb) zzcVar;
            zzgvgVar3.zzf.zzaj(zzbVar.zze());
            zzgvgVar3.zzp.zzb(new CompanionDeviceManagerDiscoverySetupStep.Status.Success(zzbVar.zza(), zzbVar.zzb(), zzbVar.zzc()));
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(WearProxyService.zza.zzb(zzgvgVar3.zzc, true));
            if (objM4798errorOrNullimpl != null) {
                zzgvg.zzr.zzf((Exception) objM4798errorOrNullimpl, zzgvd.zza);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        zzcVar = (com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzc) obj;
        if (!(zzcVar instanceof com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzb)) {
            if (!(zzcVar instanceof com.google.android.libraries.wear.companion.companiondevicemanager.internal.zza)) {
                throw new NoWhenBranchMatchedException();
            }
            zzgvg zzgvgVar4 = this.zzc;
            zzgvgVar4.zzp.zzb(new CompanionDeviceManagerDiscoverySetupStep.Status.Failed(zzgvg.zzh(zzgvgVar4, (com.google.android.libraries.wear.companion.companiondevicemanager.internal.zza) zzcVar)));
            return Unit.INSTANCE;
        }
        zzgvg.zzr.zze(zzgve.zza);
        zzgvg zzgvgVar5 = this.zzc;
        zzgzz zzgzzVar = zzgvgVar5.zzf;
        com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzb zzbVar2 = (com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzb) zzcVar;
        BluetoothDevice remoteDevice = zzgvgVar5.zze.getRemoteDevice(zzbVar2.zza());
        Intrinsics.checkNotNullExpressionValue(remoteDevice, "getRemoteDevice(...)");
        zzgzzVar.zzap(zzbzd.zza(remoteDevice));
        if (zzbVar2.zzc() instanceof com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzh) {
            this.zza = zzcVar;
            this.zzb = 2;
            Object objZzd = zzgvg.zzd(zzgvgVar5, this);
            if (objZzd != coroutine_suspended) {
                zzcVar2 = zzcVar;
                obj = objZzd;
                if (((Boolean) obj).booleanValue()) {
                }
            }
            return coroutine_suspended;
        }
        zzgvg zzgvgVar32 = this.zzc;
        com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzb zzbVar3 = (com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzb) zzcVar;
        zzgvgVar32.zzf.zzaj(zzbVar3.zze());
        zzgvgVar32.zzp.zzb(new CompanionDeviceManagerDiscoverySetupStep.Status.Success(zzbVar3.zza(), zzbVar3.zzb(), zzbVar3.zzc()));
        objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(WearProxyService.zza.zzb(zzgvgVar32.zzc, true));
        if (objM4798errorOrNullimpl != null) {
        }
        return Unit.INSTANCE;
    }
}
