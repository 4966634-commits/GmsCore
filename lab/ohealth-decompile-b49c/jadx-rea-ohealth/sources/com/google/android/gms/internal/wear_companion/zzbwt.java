package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.companion.batching.BatchingManagerApi;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes3.dex */
final class zzbwt extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    int zze;
    final /* synthetic */ Iterable zzf;
    final /* synthetic */ BatchingManagerApi zzg;
    private /* synthetic */ Object zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbwt(Iterable iterable, BatchingManagerApi batchingManagerApi, Continuation continuation) {
        super(2, continuation);
        this.zzf = iterable;
        this.zzg = batchingManagerApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzbwt zzbwtVar = new zzbwt(this.zzf, this.zzg, continuation);
        zzbwtVar.zzh = obj;
        return zzbwtVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbwt) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0100, code lost:
    
        r11 = com.google.android.libraries.wear.common.result.SuccessOrFailure.FAILURE;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0106 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x00ad -> B:20:0x00ae). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Map linkedHashMap;
        Iterator it;
        CancellationException cancellationException;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zze != 0) {
            Object key = this.zzd;
            linkedHashMap = (Map) this.zzc;
            Map.Entry entry = (Map.Entry) this.zzb;
            it = (Iterator) this.zza;
            Map map = (Map) this.zzh;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (CancellationException e) {
                cancellationException = e;
                str = zzbwu.zzb;
                if (Log.isLoggable(str, 5)) {
                }
                linkedHashMap.put(key, successOrFailure);
                linkedHashMap = map;
                if (it.hasNext()) {
                }
            }
            SuccessOrFailure successOrFailure = (SuccessOrFailure) obj;
            linkedHashMap.put(key, successOrFailure);
            linkedHashMap = map;
            if (it.hasNext()) {
                entry = (Map.Entry) it.next();
                key = entry.getKey();
                try {
                } catch (CancellationException e2) {
                    cancellationException = e2;
                    map = linkedHashMap;
                    str = zzbwu.zzb;
                    if (Log.isLoggable(str, 5)) {
                        successOrFailure = SuccessOrFailure.FAILURE;
                    } else {
                        Object key2 = entry.getKey();
                        new StringBuilder(String.valueOf(key2).length() + 20);
                        Objects.toString(key2);
                        Iterator<String> it2 = StringsKt.chunked("Flush cancelled for ".concat(String.valueOf(key2)), 4064 - str.length()).iterator();
                        while (it2.hasNext()) {
                            Log.w(str, it2.next(), cancellationException);
                        }
                        successOrFailure = SuccessOrFailure.FAILURE;
                    }
                    linkedHashMap.put(key, successOrFailure);
                    linkedHashMap = map;
                    if (it.hasNext()) {
                    }
                }
                Deferred deferred = (Deferred) entry.getValue();
                this.zzh = linkedHashMap;
                this.zza = it;
                this.zzb = entry;
                this.zzc = linkedHashMap;
                this.zzd = key;
                this.zze = 1;
                obj = deferred.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                map = linkedHashMap;
                SuccessOrFailure successOrFailure2 = (SuccessOrFailure) obj;
                linkedHashMap.put(key, successOrFailure2);
                linkedHashMap = map;
                if (it.hasNext()) {
                    return linkedHashMap;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.zzh;
            Iterable iterable = this.zzf;
            BatchingManagerApi batchingManagerApi = this.zzg;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterable, 10)), 16));
            for (Object obj2 : iterable) {
                linkedHashMap2.put(obj2, BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new zzbws(batchingManagerApi, (String) obj2, null), 3, null));
            }
            linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap2.size()));
            it = linkedHashMap2.entrySet().iterator();
            if (it.hasNext()) {
            }
        }
    }
}
