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
final class zzigj extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zziic zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ zzhyr zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzigj(zziic zziicVar, int i, zzhyr zzhyrVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zziicVar;
        this.zzd = i;
        this.zze = zzhyrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzigj(this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzigj) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00e2  */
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
                }
                return null;
            }
        } else {
            ResultKt.throwOnFailure(obj);
            zziic zziicVar = this.zzc;
            zzbnf zzbnfVar = zzbng.zza;
            String str = zziicVar.zzs[0];
            int i = this.zzd;
            String str2 = zziicVar.zzf;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 5 + String.valueOf(i).length() + 24);
            sb.append("[");
            sb.append(str2);
            sb.append("] f:");
            sb.append(i);
            sb.append(" Loading preview bitmap:");
            String[] strArrZza = zzbnfVar.zza(str, sb.toString());
            if (Log.isLoggable(strArrZza[0], 4)) {
                for (String str3 : StringsKt.chunked(TtmlNode.START, (4063 - strArrZza[1].length()) - strArrZza[0].length())) {
                    String str4 = strArrZza[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.i(strArrZza[0], sb2.toString());
                }
            }
            try {
                long j = zziic.zzU;
                zzigi zzigiVar = new zzigi(this.zze, zziicVar, strArrZza, null);
                this.zza = strArrZza;
                this.zzb = 1;
                obj = TimeoutKt.m6362withTimeoutKLykuaI(j, zzigiVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                strArr = strArrZza;
            } catch (TimeoutCancellationException e3) {
                e = e3;
                strArr = strArrZza;
                if (Log.isLoggable(strArr[0], 5)) {
                    for (String str5 : StringsKt.chunked("time out", (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str6 = strArr[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                        sb3.append(str6);
                        sb3.append(" ");
                        sb3.append(str5);
                        Log.w(strArr[0], sb3.toString(), e);
                    }
                }
                return null;
            }
        }
        return (BitmapDrawable) obj;
    }
}
