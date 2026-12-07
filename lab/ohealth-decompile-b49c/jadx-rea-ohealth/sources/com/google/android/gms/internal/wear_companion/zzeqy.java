package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.DataMap;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzeqy extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ zzerj zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeqy(zzerj zzerjVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzerjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzeqy zzeqyVar = new zzeqy(this.zzb, continuation);
        zzeqyVar.zza = obj;
        return zzeqyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeqy) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String lastPathSegment;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzbjb zzbjbVar = (zzbjb) this.zza;
        try {
            String str = zzerk.zza;
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("Received a data item via data client", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.d(str, it.next());
                }
            }
            lastPathSegment = zzbjbVar.zza().getLastPathSegment();
        } catch (IllegalArgumentException e) {
            String str2 = zzerk.zza;
            if (Log.isLoggable(str2, 6)) {
                new StringBuilder(e.toString().length() + 46);
                e.toString();
                Iterator<String> it2 = StringsKt.chunked("Something went wrong while parsing data item: ".concat(e.toString()), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next());
                }
            }
        }
        if (lastPathSegment == null) {
            return Unit.INSTANCE;
        }
        zzerj zzerjVar = this.zzb;
        DataMap dataMapFromByteArray = DataMap.fromByteArray(zzbjbVar.zzb());
        Intrinsics.checkNotNullExpressionValue(dataMapFromByteArray, "fromByteArray(...)");
        zzerjVar.zzv(lastPathSegment, dataMapFromByteArray);
        return Unit.INSTANCE;
    }
}
