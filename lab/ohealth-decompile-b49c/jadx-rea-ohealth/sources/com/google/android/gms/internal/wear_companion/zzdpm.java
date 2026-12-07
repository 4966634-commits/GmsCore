package com.google.android.gms.internal.wear_companion;

import android.hardware.Camera;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DebugKt;

/* loaded from: classes3.dex */
final class zzdpm extends SuspendLambda implements Function2 {
    final /* synthetic */ zzdpn zza;
    final /* synthetic */ boolean zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdpm(zzdpn zzdpnVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.zza = zzdpnVar;
        this.zzb = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzdpm(this.zza, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzdpm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzdpn zzdpnVar = this.zza;
        synchronized (zzdpnVar.zzf) {
            try {
                Camera cameraZzf = zzdpnVar.zzf();
                if (cameraZzf != null) {
                    Camera.Parameters parameters = cameraZzf.getParameters();
                    parameters.setFlashMode(this.zzb ? "torch" : DebugKt.DEBUG_PROPERTY_VALUE_OFF);
                    cameraZzf.setParameters(parameters);
                } else {
                    String[] strArr = zzdpn.zzm;
                    String str = strArr[0];
                    if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                        for (String str2 : StringsKt.chunked("Toggle flash called on a null camera", (4063 - strArr[1].length()) - strArr[0].length())) {
                            String str3 = strArr[1];
                            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                            sb.append(str3);
                            sb.append(" ");
                            sb.append(str2);
                            Log.d(strArr[0], sb.toString());
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.INSTANCE;
    }
}
