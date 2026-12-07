package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzdhv extends SuspendLambda implements Function2 {
    /* synthetic */ boolean zza;
    final /* synthetic */ zzdic zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzdhv(zzdic zzdicVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzdicVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzdhv zzdhvVar = new zzdhv(this.zzb, continuation);
        zzdhvVar.zza = ((Boolean) obj).booleanValue();
        return zzdhvVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((zzdhv) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        boolean z = this.zza;
        String[] strArr = zzdic.zzM;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 19);
            sb.append("Esim availability: ");
            sb.append(z);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        this.zzb.zzB.zzb(Boxing.boxBoolean(z));
        return Unit.INSTANCE;
    }
}
