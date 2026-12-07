package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.MessageOptions;
import com.google.android.libraries.wear.companion.setup.steps.watchorientation.WatchOrientationSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzhrh extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzd = 0;
    int zza;
    final /* synthetic */ zzhri zzb;
    final /* synthetic */ WatchOrientationSetupStep.OrientationSetting zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhrh(zzhri zzhriVar, WatchOrientationSetupStep.OrientationSetting orientationSetting, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhriVar;
        this.zzc = orientationSetting;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhrh(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhrh) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzhrh zzhrhVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            zzhrhVar = this;
        } else {
            zzhri.zzl.zzi(zzhrg.zza);
            zzhri zzhriVar = this.zzb;
            zzhriVar.zzh.zzb(WatchOrientationSetupStep.Status.InProgress.INSTANCE);
            WatchOrientationSetupStep.OrientationSetting orientationSetting = this.zzc;
            zzajg builder = zzajk.zza();
            Intrinsics.checkNotNullParameter(builder, "builder");
            zzhre zzhreVar = zzhri.zza;
            zzajj value = zzhreVar.zza(orientationSetting.getCrown());
            Intrinsics.checkNotNullParameter(value, "value");
            builder.zzb(value);
            zzajj value2 = zzhreVar.zza(orientationSetting.getWrist());
            Intrinsics.checkNotNullParameter(value2, "value");
            builder.zza(value2);
            zzjjo zzjjoVarZzR = builder.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zzbla zzblaVar = zzhriVar.zzc;
            String peerId = zzhriVar.zzd.zzaq().getPeerId();
            String strZza = zzalm.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            byte[] bArrZzah = ((zzajk) zzjjoVarZzR).zzah();
            Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
            MessageOptions messageOptions = new MessageOptions(1);
            this.zza = 1;
            zzhrhVar = this;
            obj = zzblaVar.zzc(peerId, strZza, bArrZzah, messageOptions, zzhrhVar);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        byte[] bArr = (byte[]) obj;
        zzajn zzajnVarZza = bArr != null ? zzajn.zza(bArr) : null;
        if (zzajnVarZza != null) {
            zzhrhVar.zzb.zzi.zzb(zzhrhVar.zzc);
        }
        zzhri zzhriVar2 = zzhrhVar.zzb;
        zzhriVar2.zzh.zzb(zzajnVarZza != null ? WatchOrientationSetupStep.Status.Success.INSTANCE : WatchOrientationSetupStep.Status.Failed.INSTANCE);
        synchronized (zzhriVar2.zze) {
            zzhriVar2.zzg.set(true);
        }
        return Unit.INSTANCE;
    }
}
