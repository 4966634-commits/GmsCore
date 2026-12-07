package com.google.android.gms.internal.wear_companion;

import android.graphics.Point;
import android.util.Log;
import android.view.SurfaceHolder;
import com.google.android.libraries.wear.companion.esim.provisioning.qrcode.steps.QrScannerSetupStep;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes3.dex */
final class zzdpx extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzdpz zzb;
    final /* synthetic */ Point zzc;
    final /* synthetic */ SurfaceHolder zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdpx(zzdpz zzdpzVar, Point point, SurfaceHolder surfaceHolder, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdpzVar;
        this.zzc = point;
        this.zzd = surfaceHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdpx zzdpxVar = new zzdpx(this.zzb, this.zzc, this.zzd, continuation);
        zzdpxVar.zze = obj;
        return zzdpxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdpx) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0071, code lost:
    
        if (r9.collect(r3, r8) == r0) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0075  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        zzdoz zzdozVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope2 = (CoroutineScope) this.zze;
            zzdpa zzdpaVar = this.zzb.zzc;
            this.zze = coroutineScope2;
            this.zza = 1;
            if (zzdpaVar.zzc(this) != coroutine_suspended) {
                coroutineScope = coroutineScope2;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            coroutineScope = (CoroutineScope) this.zze;
            ResultKt.throwOnFailure(obj);
            zzdozVar = (zzdoz) obj;
            if (zzdozVar instanceof zzdoy) {
                String[] strArr = zzdpz.zzp;
                if (Log.isLoggable(strArr[0], 6)) {
                    for (String str : StringsKt.chunked("Camera initialization failed.", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.e(strArr[0], sb.toString());
                    }
                }
                zzdpz zzdpzVar = this.zzb;
                zzdpzVar.zzi(QrScannerSetupStep.Status.CAMERA_FAILURE);
                synchronized (zzdpzVar.zzj) {
                    zzdpzVar.zze.zze(false);
                    Unit unit = Unit.INSTANCE;
                }
            } else {
                zzdpz zzdpzVar2 = this.zzb;
                zzdpzVar2.zzi(QrScannerSetupStep.Status.SCANNING);
                Flow flowZza = ((zzdoy) zzdozVar).zza();
                zzdpw zzdpwVar = new zzdpw(coroutineScope, zzdpzVar2);
                this.zze = null;
                this.zza = 3;
            }
            return Unit.INSTANCE;
        }
        coroutineScope = (CoroutineScope) this.zze;
        ResultKt.throwOnFailure(obj);
        zzdpz zzdpzVar3 = this.zzb;
        Point point = this.zzc;
        SurfaceHolder surfaceHolder = this.zzd;
        zzdpa zzdpaVar2 = zzdpzVar3.zzc;
        this.zze = coroutineScope;
        this.zza = 2;
        obj = zzdpaVar2.zza(point, surfaceHolder, this);
        if (obj != coroutine_suspended) {
            zzdozVar = (zzdoz) obj;
            if (zzdozVar instanceof zzdoy) {
            }
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
