package com.google.android.libraries.wear.companion.esim.provisioning.odsa;

import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzdgx;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes4.dex */
final class zzo extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    int zzd;
    final /* synthetic */ zzt zze;
    final /* synthetic */ Function1 zzf;
    final /* synthetic */ zzq zzg;
    private /* synthetic */ Object zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzo(zzt zztVar, Function1 function1, zzq zzqVar, Continuation continuation) {
        super(2, continuation);
        this.zze = zztVar;
        this.zzf = function1;
        this.zzg = zzqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzo zzoVar = new zzo(this.zze, this.zzf, this.zzg, continuation);
        zzoVar.zzh = obj;
        return zzoVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzo) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x013d, code lost:
    
        if (r13 != r0) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x013d -> B:6:0x001d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0194 -> B:9:0x003e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        zzt zztVarZza;
        CoroutineScope coroutineScope2;
        zzt zztVar;
        Integer num;
        int i;
        long jLongValue;
        Integer numBoxInt;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.zzd;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.zzh;
            zztVarZza = this.zze;
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
            }
        } else if (i2 != 1) {
            i = this.zzc;
            num = (Integer) this.zzb;
            zztVar = (zzt) this.zza;
            coroutineScope2 = (CoroutineScope) this.zzh;
            ResultKt.throwOnFailure(obj);
            zzt zztVar2 = zztVar;
            Integer num2 = num;
            zzt zztVar3 = zztVar2;
            zzx zzxVar = (zzx) obj;
            if (zzxVar instanceof zzv) {
                coroutineScope = coroutineScope2;
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    zztVarZza = zztVar3;
                    if (!CoroutineScopeKt.isActive(coroutineScope)) {
                        this.zzg.zzc.set(false);
                        return Unit.INSTANCE;
                    }
                    if (zztVarZza instanceof zzs) {
                        numBoxInt = null;
                    } else {
                        if (!(zztVarZza instanceof zzr)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        numBoxInt = Boxing.boxInt(((zzr) zztVarZza).zza().size());
                    }
                    Integer num3 = numBoxInt;
                    zztVar3 = zztVarZza;
                    i = 0;
                    num2 = num3;
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                        if (num2 != null && i >= num2.intValue()) {
                            return Unit.INSTANCE;
                        }
                        if (zztVar3 instanceof zzs) {
                            jLongValue = ((zzs) zztVar3).zza();
                        } else {
                            if (!(zztVar3 instanceof zzr)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            jLongValue = ((Number) ((zzr) zztVar3).zza().get(i)).longValue();
                        }
                        if (jLongValue < 0) {
                            String strZzb = zzdgx.zzb();
                            if (Log.isLoggable(strZzb, 6)) {
                                Iterator<String> it = StringsKt.chunked("Poll interval cannot be negative", 4064 - strZzb.length()).iterator();
                                while (it.hasNext()) {
                                    Log.e(strZzb, it.next());
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        String strZzb2 = zzdgx.zzb();
                        if (Log.isLoggable(strZzb2, 4)) {
                            StringBuilder sb = new StringBuilder(String.valueOf(jLongValue).length() + 19);
                            sb.append("Polling in ");
                            sb.append(jLongValue);
                            sb.append(" seconds");
                            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - strZzb2.length()).iterator();
                            while (it2.hasNext()) {
                                Log.i(strZzb2, it2.next());
                            }
                        }
                        long millis = TimeUnit.SECONDS.toMillis(jLongValue);
                        this.zzh = coroutineScope;
                        this.zza = zztVar3;
                        this.zzb = num2;
                        this.zzc = i;
                        this.zzd = 1;
                        if (DelayKt.delay(millis, this) != coroutine_suspended) {
                            Integer num4 = num2;
                            zztVar = zztVar3;
                            num = num4;
                            coroutineScope2 = coroutineScope;
                            i++;
                            this.zzh = coroutineScope2;
                            this.zza = zztVar;
                            this.zzb = num;
                            this.zzc = i;
                            this.zzd = 2;
                            obj = this.zzf.invoke(this);
                        }
                        return coroutine_suspended;
                    }
                }
            } else {
                if (zzxVar instanceof zzu) {
                    String strZzb3 = zzdgx.zzb();
                    if (Log.isLoggable(strZzb3, 4)) {
                        Iterator<String> it3 = StringsKt.chunked("Stop polling", 4064 - strZzb3.length()).iterator();
                        while (it3.hasNext()) {
                            Log.i(strZzb3, it3.next());
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (!(zzxVar instanceof zzw)) {
                    throw new NoWhenBranchMatchedException();
                }
                zztVarZza = ((zzw) zzxVar).zza();
                coroutineScope = coroutineScope2;
                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                }
            }
        } else {
            i = this.zzc;
            num = (Integer) this.zzb;
            zztVar = (zzt) this.zza;
            coroutineScope2 = (CoroutineScope) this.zzh;
            ResultKt.throwOnFailure(obj);
            i++;
            this.zzh = coroutineScope2;
            this.zza = zztVar;
            this.zzb = num;
            this.zzc = i;
            this.zzd = 2;
            obj = this.zzf.invoke(this);
        }
    }
}
