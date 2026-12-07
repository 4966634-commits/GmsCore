package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.io.IOException;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcpm extends SuspendLambda implements Function2 {
    final /* synthetic */ zzcpp zza;
    final /* synthetic */ IOException zzb;
    final /* synthetic */ Ref.IntRef zzc;
    final /* synthetic */ Ref.IntRef zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcpm(zzcpp zzcppVar, IOException iOException, Ref.IntRef intRef, Ref.IntRef intRef2, Continuation continuation) {
        super(2, continuation);
        this.zza = zzcppVar;
        this.zzb = iOException;
        this.zzc = intRef;
        this.zzd = intRef2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcpm(this.zza, this.zzb, this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcpm) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzcpp zzcppVar = this.zza;
        if (!zzcppVar.zzi.get()) {
            IOException iOException = this.zzb;
            Ref.IntRef intRef = this.zzc;
            Ref.IntRef intRef2 = this.zzd;
            String str = zzcpp.zzk;
            if (Log.isLoggable(str, 6)) {
                int i = intRef.element;
                int i2 = intRef2.element;
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 34 + String.valueOf(i2).length());
                sb.append("exception, so far: reads ");
                sb.append(i);
                sb.append(", length ");
                sb.append(i2);
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next(), iOException);
                }
            }
            zzcppVar.zzl.zza(zzcot.zza);
        }
        return Unit.INSTANCE;
    }
}
