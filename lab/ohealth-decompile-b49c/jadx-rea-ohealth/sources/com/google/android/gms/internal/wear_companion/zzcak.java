package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.Asset;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcak extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzfd zzb;
    final /* synthetic */ zzcas zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcak(zzfd zzfdVar, zzcas zzcasVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfdVar;
        this.zzc = zzcasVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcak(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcak) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        zzcak zzcakVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            zzcakVar = this;
        } else {
            zzfd zzfdVar = this.zzb;
            if (!zzfdVar.zzb()) {
                String[] strArr = zzcas.zzy;
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str : StringsKt.chunked("Response lacking of screen recording asset, ignoring.", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.w(strArr[0], sb.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            zzcas zzcasVar = this.zzc;
            File fileZzx = zzcas.zzx(zzcasVar);
            String strZzv = zzcas.zzv(zzcasVar);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strZzv).length() + 21);
            sb2.append("screen-recording-");
            sb2.append(strZzv);
            sb2.append(".mp4");
            File file = new File(fileZzx, sb2.toString());
            Asset assetZzc = zzfdVar.zzc();
            Intrinsics.checkNotNullExpressionValue(assetZzc, "getScreenRecordingAsset(...)");
            this.zza = 1;
            zzcakVar = this;
            obj = zzcasVar.zzK(file, assetZzc, false, false, zzcakVar);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        File file2 = (File) obj;
        if (file2 != null) {
            zzcakVar.zzc.zzr.zzb(file2);
            return Unit.INSTANCE;
        }
        String[] strArr2 = zzcas.zzy;
        if (Log.isLoggable(strArr2[0], 5)) {
            for (String str3 : StringsKt.chunked("Extract screen recording failed.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.w(strArr2[0], sb3.toString());
            }
        }
        return Unit.INSTANCE;
    }
}
