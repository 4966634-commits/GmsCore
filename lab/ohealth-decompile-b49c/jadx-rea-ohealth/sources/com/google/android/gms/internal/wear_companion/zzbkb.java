package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzbkb extends SuspendLambda implements Function2 {
    final /* synthetic */ InputStream zza;
    final /* synthetic */ int zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbkb(InputStream inputStream, int i, Continuation continuation) {
        super(2, continuation);
        this.zza = inputStream;
        this.zzb = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbkb(this.zza, this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbkb) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        int i = this.zzb;
        InputStream inputStream = this.zza;
        try {
            byte[] bArr = new byte[i];
            new DataInputStream(inputStream).readFully(bArr);
            String str = zzbkc.zzd;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 12);
                sb.append("Read ");
                sb.append(i);
                sb.append(" bytes.");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            CloseableKt.closeFinally(inputStream, null);
            return bArr;
        } finally {
        }
    }
}
