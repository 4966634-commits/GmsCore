package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzeuk extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzf = 0;
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbjj zzd;
    final /* synthetic */ zzbjd zze;
    private /* synthetic */ Object zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeuk(zzbjj zzbjjVar, zzbjd zzbjdVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzbjjVar;
        this.zze = zzbjdVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzeuk zzeukVar = new zzeuk(this.zzd, this.zze, continuation);
        zzeukVar.zzg = obj;
        return zzeukVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeuk) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00f2, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r2, r3, r14) != r0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00df  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope;
        Object zza;
        ConcurrentHashMap concurrentHashMap;
        final zzbir zzbirVar;
        ConcurrentHashMap concurrentHashMap2;
        zzeuh zzeuhVar;
        ConcurrentHashMap concurrentHashMap3;
        ProducerScope producerScope2;
        Map map;
        ProducerScope producerScope3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope4 = (ProducerScope) this.zzg;
            ConcurrentHashMap concurrentHashMap4 = new ConcurrentHashMap();
            zzeuj zzeujVar = new zzeuj(concurrentHashMap4, producerScope4);
            nkm nkmVarZzc = this.zzd.zzc("*", "dynamic_ringer/status", zzeujVar);
            this.zzg = producerScope4;
            this.zza = concurrentHashMap4;
            this.zzb = zzeujVar;
            this.zzc = 1;
            Object objZzb = zzbiy.zzb(nkmVarZzc, this);
            if (objZzb != coroutine_suspended) {
                producerScope = producerScope4;
                zza = objZzb;
                concurrentHashMap = concurrentHashMap4;
                zzbirVar = zzeujVar;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            zzbirVar = (zzbir) this.zzb;
            ConcurrentHashMap concurrentHashMap5 = (ConcurrentHashMap) this.zza;
            ProducerScope producerScope5 = (ProducerScope) this.zzg;
            ResultKt.throwOnFailure(obj);
            zza = ((Result) obj).getZza();
            concurrentHashMap = concurrentHashMap5;
            producerScope = producerScope5;
        } else {
            if (i == 2) {
                zzbirVar = (zzbir) this.zzb;
                concurrentHashMap2 = (ConcurrentHashMap) this.zza;
                producerScope = (ProducerScope) this.zzg;
                ResultKt.throwOnFailure(obj);
                zzeuhVar = new zzeuh(concurrentHashMap2, null);
                this.zzg = producerScope;
                this.zza = concurrentHashMap2;
                this.zzb = zzbirVar;
                this.zzc = 3;
                if (((zzbja) obj).zzd(zzeuhVar, this) != coroutine_suspended) {
                    concurrentHashMap3 = concurrentHashMap2;
                    producerScope2 = producerScope;
                    map = MapsKt.toMap(concurrentHashMap3);
                    this.zzg = producerScope2;
                    this.zza = zzbirVar;
                    this.zzb = null;
                    this.zzc = 4;
                    if (producerScope2.send(map, this) != coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            }
            if (i == 3) {
                zzbirVar = (zzbir) this.zzb;
                concurrentHashMap3 = (ConcurrentHashMap) this.zza;
                producerScope2 = (ProducerScope) this.zzg;
                ResultKt.throwOnFailure(obj);
                map = MapsKt.toMap(concurrentHashMap3);
                this.zzg = producerScope2;
                this.zza = zzbirVar;
                this.zzb = null;
                this.zzc = 4;
                if (producerScope2.send(map, this) != coroutine_suspended) {
                    producerScope3 = producerScope2;
                    final zzbjj zzbjjVar = this.zzd;
                    Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzeui
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Object invoke() {
                            zzbjjVar.zzf("*", "dynamic_ringer/status", zzbirVar);
                            return Unit.INSTANCE;
                        }
                    };
                    this.zzg = null;
                    this.zza = null;
                    this.zzc = 5;
                }
                return coroutine_suspended;
            }
            if (i != 4) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            zzbirVar = (zzbir) this.zza;
            producerScope3 = (ProducerScope) this.zzg;
            ResultKt.throwOnFailure(obj);
            final zzbjj zzbjjVar2 = this.zzd;
            Function0 function02 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzeui
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    zzbjjVar2.zzf("*", "dynamic_ringer/status", zzbirVar);
                    return Unit.INSTANCE;
                }
            };
            this.zzg = null;
            this.zza = null;
            this.zzc = 5;
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
        if (objM4798errorOrNullimpl != null) {
            producerScope.close(new IllegalStateException("Failed to register data event listener", (Exception) objM4798errorOrNullimpl));
        }
        zzbjd zzbjdVar = this.zze;
        this.zzg = producerScope;
        this.zza = concurrentHashMap;
        this.zzb = zzbirVar;
        this.zzc = 2;
        obj = zzbjdVar.zze("/dynamic_ringer/status", this);
        if (obj != coroutine_suspended) {
            concurrentHashMap2 = concurrentHashMap;
            zzeuhVar = new zzeuh(concurrentHashMap2, null);
            this.zzg = producerScope;
            this.zza = concurrentHashMap2;
            this.zzb = zzbirVar;
            this.zzc = 3;
            if (((zzbja) obj).zzd(zzeuhVar, this) != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }
}
