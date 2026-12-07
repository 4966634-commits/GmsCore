package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.nio.ByteBuffer;
import java.util.Iterator;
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
final class zzcpl extends SuspendLambda implements Function2 {
    final /* synthetic */ zzcpp zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcpl(zzcpp zzcppVar, Continuation continuation) {
        super(2, continuation);
        this.zza = zzcppVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcpl(this.zza, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcpl) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzcpp zzcppVar = this.zza;
        if (zzcppVar.zzi.get()) {
            String str = zzcpp.zzk;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("reader already closed", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
        } else {
            zzbpg zzbpgVar = zzcppVar.zzj;
            zzcox zzcoxVar = zzcppVar.zzb;
            ByteBuffer byteBuffer = zzcppVar.zzg;
            Intrinsics.checkNotNull(byteBuffer);
            byte[] bArrArray = byteBuffer.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            zzbpgVar.zzb(zzcoxVar.zza(bArrArray));
            String str2 = zzcpp.zzk;
            if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
                Integer num = zzcppVar.zzh;
                StringBuilder sb = new StringBuilder(String.valueOf(num).length() + 13);
                sb.append("Parsed ");
                sb.append(num);
                sb.append(" bytes");
                Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.d(str2, it2.next());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
