package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzifz extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zziic zzb;
    final /* synthetic */ int zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzifz(zziic zziicVar, int i, Continuation continuation) {
        super(2, continuation);
        this.zzb = zziicVar;
        this.zzc = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzifz(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzifz) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0126, code lost:
    
        if (r0 == r7) goto L36;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZze;
        Object objZzm;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zziic zziicVar = this.zzb;
            int i2 = this.zzc;
            zziiv zziivVarZzb = zziicVar.zzb();
            String str = zziicVar.zzf;
            this.zza = 1;
            objZze = zziivVarZzb.zze(str, i2, this);
            if (objZze != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            objZzm = obj;
            zziic zziicVar2 = this.zzb;
            int i3 = this.zzc;
            SuccessOrFailure successOrFailure = (SuccessOrFailure) objZzm;
            String[] strArr = zziicVar2.zzs;
            if (Log.isLoggable(strArr[0], 4)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 29 + String.valueOf(successOrFailure).length());
                sb.append("f:");
                sb.append(i3);
                sb.append(" cleanupPhotosForFavorite: ");
                sb.append(successOrFailure);
                for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                    String str3 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb2.append(str3);
                    sb2.append(" ");
                    sb2.append(str2);
                    Log.i(strArr[0], sb2.toString());
                }
            }
            return Unit.INSTANCE;
        }
        objZze = obj;
        if (((List) objZze).isEmpty()) {
            zziic zziicVar3 = this.zzb;
            int i4 = this.zzc;
            String[] strArr2 = zziicVar3.zzs;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str4 : StringsKt.chunked(zzifi.zza((byte) 58, i4, "f:", " cleanupPhotosForFavorite: no watchface photos to delete"), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str5 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                    sb3.append(str5);
                    sb3.append(" ");
                    sb3.append(str4);
                    Log.i(strArr2[0], sb3.toString());
                }
            }
            return Unit.INSTANCE;
        }
        zziic zziicVar4 = this.zzb;
        int i5 = this.zzc;
        String[] strArr3 = zziicVar4.zzs;
        if (Log.isLoggable(strArr3[0], 4)) {
            for (String str6 : StringsKt.chunked(zzifi.zza((byte) 44, i5, "f:", " cleanupPhotosForFavorite: deleting photos"), (4063 - strArr3[1].length()) - strArr3[0].length())) {
                String str7 = strArr3[1];
                StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                sb4.append(str7);
                sb4.append(" ");
                sb4.append(str6);
                Log.i(strArr3[0], sb4.toString());
            }
        }
        zziiv zziivVarZzb2 = zziicVar4.zzb();
        String str8 = zziicVar4.zzf;
        Integer numBoxInt = Boxing.boxInt(i5);
        this.zza = 2;
        objZzm = zziiv.zzm(zziivVarZzb2, str8, numBoxInt, null, this, 4, null);
    }
}
