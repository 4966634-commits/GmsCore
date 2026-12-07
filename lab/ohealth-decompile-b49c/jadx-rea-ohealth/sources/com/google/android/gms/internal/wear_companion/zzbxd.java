package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzbxd extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzbxj zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbxd(zzbxj zzbxjVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbxjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzbxd zzbxdVar = new zzbxd(this.zzb, continuation);
        zzbxdVar.zza = obj;
        return zzbxdVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbxd) create((DataItem) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        DataItem dataItem = (DataItem) this.zza;
        if (dataItem == null) {
            String[] strArr = this.zzb.zzh;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("v2 Couldn't find DataItem", (4063 - strArr[1].length()) - strArr[0].length())) {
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
        zzbxj zzbxjVar = this.zzb;
        String[] strArr2 = zzbxjVar.zzh;
        if (Log.isLoggable(strArr2[0], zzbne.zza() ? 3 : 4)) {
            for (String str3 : StringsKt.chunked("v2 Found DataItem", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.d(strArr2[0], sb2.toString());
            }
        }
        zzbxjVar.zzy();
        zzbxjVar.zzL(dataItem);
        return Unit.INSTANCE;
    }
}
