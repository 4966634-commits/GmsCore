package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzhzs extends SuspendLambda implements Function2 {
    /* synthetic */ Object zza;
    final /* synthetic */ Ref.ObjectRef zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhzs(Ref.ObjectRef objectRef, Continuation continuation) {
        super(2, continuation);
        this.zzb = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzhzs zzhzsVar = new zzhzs(this.zzb, continuation);
        zzhzsVar.zza = obj;
        return zzhzsVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhzs) create((zzbjb) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r3v11, types: [T, java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws zzjkj {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        zzbjb zzbjbVar = (zzbjb) this.zza;
        if (zzbjbVar == null) {
            String str = zziar.zza;
            if (Log.isLoggable(str, 6)) {
                Iterator<String> it = StringsKt.chunked("Favorites order data item not found", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
            return Unit.INSTANCE;
        }
        if (zzbjbVar.zza().getPath() != null) {
            zzawt zzawtVarZzb = zzawt.zzb(zzbjbVar.zzb());
            Intrinsics.checkNotNullExpressionValue(zzawtVarZzb, "parseFrom(...)");
            Ref.ObjectRef objectRef = this.zzb;
            List listZza = zzawtVarZzb.zza();
            Intrinsics.checkNotNullExpressionValue(listZza, "getFavoriteIdsList(...)");
            objectRef.element = CollectionsKt.toList(listZza);
        } else {
            String str2 = zziar.zza;
            if (Log.isLoggable(str2, 6)) {
                new StringBuilder(zzbjbVar.toString().length() + 24);
                zzbjbVar.toString();
                Iterator<String> it2 = StringsKt.chunked("Null path for dataItem: ".concat(zzbjbVar.toString()), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next());
                }
            }
        }
        return Unit.INSTANCE;
    }
}
