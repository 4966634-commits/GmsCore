package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzhza extends SuspendLambda implements Function2 {
    int zza;
    final /* synthetic */ zzhzg zzb;
    final /* synthetic */ ProducerScope zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhza(zzhzg zzhzgVar, ProducerScope producerScope, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzhzgVar;
        this.zzc = producerScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzhza(this.zzb, this.zzc, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhza) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00c3, code lost:
    
        if (r1.send(r11, r10) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zza;
        ResultKt.throwOnFailure(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return Unit.INSTANCE;
        }
        zzhzg zzhzgVar = this.zzb;
        this.zza = 1;
        if (zzhzgVar.zzm(this) != coroutine_suspended) {
        }
        return coroutine_suspended;
        zzhzg zzhzgVar2 = this.zzb;
        String[] strArr = zzhzgVar2.zzf;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            int size = zzhzgVar2.zzg.size();
            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 19);
            sb.append("Fetched ");
            sb.append(size);
            sb.append(" providers.");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.d(strArr[0], sb2.toString());
            }
        }
        ProducerScope producerScope = this.zzc;
        List list = CollectionsKt.toList(zzhzgVar2.zzg.values());
        this.zza = 2;
    }
}
