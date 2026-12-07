package com.google.android.gms.internal.wear_companion;

import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.IOException;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zziad extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbjc zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zziad(zzbjc zzbjcVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbjcVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zziad(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zziad) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            String str = zziar.zza;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Getting preview asset for drawable", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            zzbjc zzbjcVar = this.zzb;
            this.zza = 1;
            obj = zzbjcVar.zzb(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        byte[] bArr = (byte[]) obj;
        if (bArr == null) {
            return null;
        }
        String str2 = zziar.zza;
        if (Log.isLoggable(str2, 4)) {
            Iterator<String> it2 = StringsKt.chunked("Retrieved flavor preview drawable", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.i(str2, it2.next());
            }
        }
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
    }
}
