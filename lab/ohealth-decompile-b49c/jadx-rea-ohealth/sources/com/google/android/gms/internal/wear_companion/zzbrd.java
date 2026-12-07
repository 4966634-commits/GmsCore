package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
final class zzbrd extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbrh zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbrd(zzbrh zzbrhVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzbrhVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(zzbrh zzbrhVar, zzbrc zzbrcVar) {
        String[] strArr = zzbri.zzc;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked("awaitClose: unregister google accounts changed listener,path: ".concat(zzy.zza.zza()), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        zzbjj zzbjjVarZza = zzbrhVar.zza();
        String str3 = zzbrhVar.zzh;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nodeId");
            str3 = null;
        }
        String strZza = zzy.zza.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbjjVarZza.zzf(str3, strZza, zzbrcVar);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzbrd zzbrdVar = new zzbrd(this.zzd, continuation);
        zzbrdVar.zze = obj;
        return zzbrdVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbrd) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0148, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r4, r1, r14) == r0) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [kotlinx.coroutines.channels.SendChannel] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objZzk;
        ProducerScope producerScope;
        final zzbrc zzbrcVar;
        ProducerScope producerScope2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope3 = (ProducerScope) this.zze;
            String[] strArr = zzbri.zzc;
            if (Log.isLoggable(strArr[0], 4)) {
                for (String str : StringsKt.chunked("starting accounts changed callback flow", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.i(strArr[0], sb.toString());
                }
            }
            zzbrh zzbrhVar = this.zzd;
            zzbrc zzbrcVar2 = new zzbrc(zzbrhVar, producerScope3);
            String[] strArr2 = zzbri.zzc;
            if (Log.isLoggable(strArr2[0], 4)) {
                for (String str3 : StringsKt.chunked("register google accounts changed listener,path: ".concat(zzy.zza.zza()), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.i(strArr2[0], sb2.toString());
                }
            }
            zzbjj zzbjjVarZza = zzbrhVar.zza();
            String str5 = zzbrhVar.zzh;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nodeId");
                str5 = null;
            }
            String strZza = zzy.zza.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
            zzbjjVarZza.zzc(str5, strZza, zzbrcVar2);
            this.zze = producerScope3;
            this.zza = zzbrcVar2;
            this.zzb = producerScope3;
            this.zzc = 1;
            objZzk = zzbrhVar.zzk(this);
            if (objZzk != coroutine_suspended) {
                producerScope = producerScope3;
                zzbrcVar = zzbrcVar2;
                producerScope2 = producerScope3;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ?? r1 = (SendChannel) this.zzb;
        zzbrcVar = (zzbrc) this.zza;
        producerScope = (ProducerScope) this.zze;
        ResultKt.throwOnFailure(obj);
        objZzk = ((Result) obj).getZza();
        producerScope2 = r1;
        ChannelsKt.trySendBlocking(producerScope2, Result.m4794boximpl(objZzk));
        final zzbrh zzbrhVar2 = this.zzd;
        Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzbrb
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzbrd.zzb(zzbrhVar2, zzbrcVar);
            }
        };
        this.zze = null;
        this.zza = null;
        this.zzb = null;
        this.zzc = 2;
    }
}
