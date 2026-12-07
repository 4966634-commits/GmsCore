package com.google.android.gms.internal.wear_companion;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
import com.google.android.libraries.wear.companion.esim.service.EsimProfileHandlingService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcst extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzf = 0;
    int zza;
    final /* synthetic */ zzcsw zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ Ref.ObjectRef zzd;
    final /* synthetic */ zzbpe zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcst(zzcsw zzcswVar, zzbpe zzbpeVar, String str, Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzcswVar;
        this.zze = zzbpeVar;
        this.zzc = str;
        this.zzd = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcst(this.zzb, this.zze, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcst) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        byte[] bArr;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzcsw zzcswVar = this.zzb;
            this.zza = 1;
            if (zzcswVar.zzy(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        zzbpe zzbpeVar = this.zze;
        String str = this.zzc;
        Ref.ObjectRef objectRef = this.zzd;
        T t = objectRef.element;
        byte[] bArr2 = (byte[]) t;
        boolean z = (bArr2 != null && bArr2.length > 6 && bArr2[0] == 6 && bArr2[6] == 1) || !((bArr = (byte[]) t) == null || bArr.length == 0 || bArr[0] != 5);
        CdmAssociationManager.WatchPairingStatus watchPairingStatusZzb = zzcrz.zzb((byte[]) t);
        byte[] bArr3 = (byte[]) objectRef.element;
        zzbpeVar.zzb(new com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzb(str, z, watchPairingStatusZzb, (bArr3 == null || bArr3[0] < 8) ? com.google.android.libraries.wear.companion.companiondevicemanager.internal.zze.zza : zzcrz.zzc(bArr3[8]), zzcrz.zze((byte[]) objectRef.element)));
        if (Build.VERSION.SDK_INT >= 33) {
            EsimProfileHandlingService.zza.zza(this.zzb.zzh);
        } else {
            Handler handler = new Handler(Looper.getMainLooper());
            final zzcsw zzcswVar2 = this.zzb;
            Boxing.boxBoolean(handler.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.wear_companion.zzcss
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    EsimProfileHandlingService.zza.zza(zzcswVar2.zzh);
                }
            }, 10000L));
        }
        return Unit.INSTANCE;
    }
}
