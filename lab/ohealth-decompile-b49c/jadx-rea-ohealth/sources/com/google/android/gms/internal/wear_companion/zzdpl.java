package com.google.android.gms.internal.wear_companion;

import android.graphics.Point;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzdpl extends SuspendLambda implements Function2 {
    final /* synthetic */ zzdpn zza;
    final /* synthetic */ Ref.ObjectRef zzb;
    final /* synthetic */ Point zzc;
    final /* synthetic */ SurfaceHolder zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdpl(zzdpn zzdpnVar, Ref.ObjectRef objectRef, Point point, SurfaceHolder surfaceHolder, Continuation continuation) {
        super(2, continuation);
        this.zza = zzdpnVar;
        this.zzb = objectRef;
        this.zzc = point;
        this.zzd = surfaceHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdpl(this.zza, this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdpl) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.google.android.gms.internal.wear_companion.zzdoy] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzdpn zzdpnVar = this.zza;
        SurfaceHolder surfaceHolder = this.zzd;
        Point point = this.zzc;
        synchronized (zzdpnVar.zzf) {
            try {
                Camera cameraZzf = zzdpnVar.zzf();
                if (cameraZzf != null) {
                    cameraZzf.stopPreview();
                }
                Camera.CameraInfo cameraInfoZzt = zzdpnVar.zzt();
                if (cameraInfoZzt == null) {
                    return Unit.INSTANCE;
                }
                if (!zzdpnVar.zzy(point, cameraInfoZzt)) {
                    return Unit.INSTANCE;
                }
                if (!zzdpnVar.zzA(surfaceHolder)) {
                    return Unit.INSTANCE;
                }
                Unit unit = Unit.INSTANCE;
                this.zzb.element = new zzdoy(zzdpn.zzk(this.zza));
                return Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
