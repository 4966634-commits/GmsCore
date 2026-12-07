package com.google.android.libraries.wear.companion.deviceusagemetrics.listener;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzdbi;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.Collection;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes4.dex */
final class zzd extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzf zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzd(zzf zzfVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(zzf zzfVar, Result result) {
        Object zza = result.getZza();
        if (true == (zza instanceof com.google.android.libraries.wear.common.result.zza)) {
            zza = null;
        }
        Collection collection = (Collection) zza;
        if (collection == null || collection.isEmpty()) {
            String str = zzf.zzi;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("No paired watches found. Cancelling work manager.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzfVar.zzc), null, null, new zzb(zzfVar, null), 3, null);
        } else {
            String str2 = zzf.zzi;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it2 = StringsKt.chunked("Found paired watches: true", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str2, it2.next());
                }
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzfVar.zzc), null, null, new zze(zzfVar, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzd(this.zzb, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzd) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i == 0) {
            zzdbi zzdbiVar = this.zzb.zzf;
            this.zza = 1;
            obj = zzdbiVar.zzb(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj == SuccessOrFailure.SUCCESS) {
            final zzf zzfVar = this.zzb;
            zzfVar.zzh = zzfVar.zzg.getPairedWatches().subscribe(new Function1() { // from class: com.google.android.libraries.wear.companion.deviceusagemetrics.listener.zzc
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj2) {
                    return zzd.zzb(zzfVar, (Result) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }
}
