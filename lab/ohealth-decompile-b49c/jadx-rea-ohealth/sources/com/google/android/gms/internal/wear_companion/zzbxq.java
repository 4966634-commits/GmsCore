package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/* loaded from: classes3.dex */
final class zzbxq extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzbxr zzb;
    final /* synthetic */ long zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbxq(zzbxr zzbxrVar, long j, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzbxrVar;
        this.zzc = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzbxq zzbxqVar = new zzbxq(this.zzb, this.zzc, continuation);
        zzbxqVar.zzd = obj;
        return zzbxqVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbxq) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00b1 -> B:19:0x00b4). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zza == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.zzd;
            if (CoroutineScopeKt.isActive(coroutineScope)) {
            }
            return Unit.INSTANCE;
        }
        coroutineScope = (CoroutineScope) this.zzd;
        ResultKt.throwOnFailure(obj);
        zzbxr zzbxrVar = this.zzb;
        String str = zzbxrVar.zzc;
        zzbxw zzbxwVar = zzbxrVar.zzf;
        if (zzbxwVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("version");
            zzbxwVar = null;
        }
        zzbxrVar.zze(str, zzbxwVar);
        if (CoroutineScopeKt.isActive(coroutineScope)) {
            zzbxr zzbxrVar2 = this.zzb;
            if (zzbxrVar2.zzg.getAndIncrement() < 3) {
                String[] strArr = zzbxrVar2.zzd;
                long j = this.zzc;
                if (Log.isLoggable(strArr[0], 4)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 37);
                    sb.append("Polling request scheduled, interval: ");
                    sb.append(j);
                    for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                        String str3 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                        sb2.append(str3);
                        sb2.append(" ");
                        sb2.append(str2);
                        Log.i(strArr[0], sb2.toString());
                    }
                }
                this.zzd = coroutineScope;
                this.zza = 1;
                if (DelayKt.delay(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zzbxr zzbxrVar3 = this.zzb;
                String str4 = zzbxrVar3.zzc;
                zzbxw zzbxwVar2 = zzbxrVar3.zzf;
                if (zzbxwVar2 == null) {
                }
                zzbxrVar3.zze(str4, zzbxwVar2);
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                }
            }
        }
        return Unit.INSTANCE;
    }
}
