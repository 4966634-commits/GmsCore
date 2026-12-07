package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.RestoreCompletedEvent;
import com.google.android.gms.wearable.WearBackupClient;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzcrm extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zze = 0;
    Object zza;
    int zzb;
    final /* synthetic */ zzcrn zzc;
    final /* synthetic */ String zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcrm(zzcrn zzcrnVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzcrnVar;
        this.zzd = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzb(zzcrn zzcrnVar, String str, WearBackupClient.RestoreCompletedListener restoreCompletedListener) {
        String str2 = zzcro.zza;
        if (Log.isLoggable(str2, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 21);
            sb.append("[");
            sb.append(str);
            sb.append("] callback canceling");
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
            while (it.hasNext()) {
                Log.i(str2, it.next());
            }
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzcrnVar.zzb), null, null, new zzcrj(zzcrnVar, restoreCompletedListener, str, null), 3, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzcrm zzcrmVar = new zzcrm(this.zzc, this.zzd, continuation);
        zzcrmVar.zzf = obj;
        return zzcrmVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcrm) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x014b, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r3, r2, r8) == r0) goto L37;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope;
        Object zza;
        final WearBackupClient.RestoreCompletedListener restoreCompletedListener;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope2 = (ProducerScope) this.zzf;
            final String str = this.zzd;
            String str2 = zzcro.zza;
            if (Log.isLoggable(str2, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 38);
                sb.append("[");
                sb.append(str);
                sb.append("] Register restore completed listener");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            WearBackupClient.RestoreCompletedListener restoreCompletedListener2 = new WearBackupClient.RestoreCompletedListener() { // from class: com.google.android.gms.internal.wear_companion.zzcrl
                @Override // com.google.android.gms.wearable.WearBackupClient.RestoreCompletedListener
                public final /* synthetic */ void onRestoreCompleted(RestoreCompletedEvent restoreCompletedEvent) {
                    if (restoreCompletedEvent != null) {
                        ChannelsKt.trySendBlocking(producerScope2, Boolean.valueOf(Intrinsics.areEqual(restoreCompletedEvent.getNodeId(), str)));
                    }
                }
            };
            nkm<Void> nkmVarRegisterRestoreCompletedListener = this.zzc.zza.registerRestoreCompletedListener(str, restoreCompletedListener2);
            Intrinsics.checkNotNullExpressionValue(nkmVarRegisterRestoreCompletedListener, "registerRestoreCompletedListener(...)");
            this.zzf = producerScope2;
            this.zza = restoreCompletedListener2;
            this.zzb = 1;
            Object objZzb = zzbiy.zzb(nkmVarRegisterRestoreCompletedListener, this);
            if (objZzb != coroutine_suspended) {
                producerScope = producerScope2;
                zza = objZzb;
                restoreCompletedListener = restoreCompletedListener2;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        restoreCompletedListener = (WearBackupClient.RestoreCompletedListener) this.zza;
        producerScope = (ProducerScope) this.zzf;
        ResultKt.throwOnFailure(obj);
        zza = ((Result) obj).getZza();
        final String str3 = this.zzd;
        if (Result.m4803isSuccessimpl(zza)) {
            String str4 = zzcro.zza;
            if (Log.isLoggable(str4, 4)) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 45);
                sb2.append("[");
                sb2.append(str3);
                sb2.append("] Successfully registered completed listener");
                Iterator<String> it2 = StringsKt.chunked(sb2.toString(), 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.i(str4, it2.next());
                }
            }
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
        if (objM4798errorOrNullimpl != null) {
            Exception exc = (Exception) objM4798errorOrNullimpl;
            String str5 = zzcro.zza;
            if (Log.isLoggable(str5, 6)) {
                StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 46);
                sb3.append("[");
                sb3.append(str3);
                sb3.append("] Failed to register RestoreCompletedListener");
                Iterator<String> it3 = StringsKt.chunked(sb3.toString(), 4064 - str5.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str5, it3.next(), exc);
                }
            }
        }
        final zzcrn zzcrnVar = this.zzc;
        Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzcrk
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzcrm.zzb(zzcrnVar, str3, restoreCompletedListener);
            }
        };
        this.zzf = null;
        this.zza = null;
        this.zzb = 2;
    }
}
