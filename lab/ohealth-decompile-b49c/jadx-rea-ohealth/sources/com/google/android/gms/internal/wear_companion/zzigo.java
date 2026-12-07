package com.google.android.gms.internal.wear_companion;

import android.graphics.drawable.BitmapDrawable;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes3.dex */
final class zzigo extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zziic zzc;
    final /* synthetic */ zzaqh zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzigo(zziic zziicVar, zzaqh zzaqhVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zziicVar;
        this.zzd = zzaqhVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzigo(this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzigo) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00e0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TimeoutCancellationException e;
        String[] strArr;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzb != 0) {
            strArr = (String[]) this.zza;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (TimeoutCancellationException e2) {
                e = e2;
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str : StringsKt.chunked("time out", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.w(strArr[0], sb.toString(), e);
                    }
                }
                return null;
            }
        } else {
            ResultKt.throwOnFailure(obj);
            zziic zziicVar = this.zzc;
            zzaqh zzaqhVar = this.zzd;
            String str3 = zziic.zzT;
            String str4 = zziicVar.zzf;
            String strZzb = zzaqhVar.zzb();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 5 + String.valueOf(strZzb).length() + 34);
            sb2.append("[");
            sb2.append(str4);
            sb2.append("] n:");
            sb2.append(strZzb);
            sb2.append(" Loading watchface preview bitmap:");
            String[] strArrZza = zzbni.zza(str3, sb2.toString());
            if (Log.isLoggable(strArrZza[0], 4)) {
                for (String str5 : StringsKt.chunked(TtmlNode.START, (4063 - strArrZza[1].length()) - strArrZza[0].length())) {
                    String str6 = strArrZza[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.i(strArrZza[0], sb3.toString());
                }
            }
            try {
                long j = zziic.zzU;
                zzign zzignVar = new zzign(zzaqhVar, zziicVar, strArrZza, null);
                this.zza = strArrZza;
                this.zzb = 1;
                obj = TimeoutKt.m6362withTimeoutKLykuaI(j, zzignVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                strArr = strArrZza;
            } catch (TimeoutCancellationException e3) {
                e = e3;
                strArr = strArrZza;
                if (Log.isLoggable(strArr[0], 5)) {
                }
                return null;
            }
        }
        return (BitmapDrawable) obj;
    }
}
