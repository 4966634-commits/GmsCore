package com.google.android.gms.internal.wear_companion;

import android.net.Uri;
import android.util.Log;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzhuf extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ Ref.ObjectRef zzb;
    final /* synthetic */ zzhul zzc;
    final /* synthetic */ String zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhuf(Ref.ObjectRef objectRef, zzhul zzhulVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzb = objectRef;
        this.zzc = zzhulVar;
        this.zzd = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhuf zzhufVar = new zzhuf(this.zzb, this.zzc, this.zzd, continuation);
        zzhufVar.zza = obj;
        return zzhufVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhuf) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [T, com.google.android.gms.internal.wear_companion.zzhtv] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzbjb zzbjbVar = (zzbjb) this.zza;
        if (zzbjbVar == null) {
            return Unit.INSTANCE;
        }
        String str = this.zzd;
        String str2 = zzhul.zzh;
        if (Log.isLoggable(str2, 4)) {
            Uri uriZza = zzbjbVar.zza();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(uriZza).length());
            sb.append("[");
            sb.append(str);
            sb.append("] DATA_CONFIGS (remote): ");
            sb.append(uriZza);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        this.zzb.element = zzhul.zzj(this.zzc, zzbjbVar);
        return Unit.INSTANCE;
    }
}
