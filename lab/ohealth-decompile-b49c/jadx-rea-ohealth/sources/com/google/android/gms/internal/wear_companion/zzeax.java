package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.CapabilityClient;
import com.google.android.gms.wearable.CapabilityInfo;
import com.google.android.gms.wearable.Node;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.ProducerScope;

/* loaded from: classes3.dex */
final class zzeax extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzf = 0;
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ CapabilityClient zzd;
    final /* synthetic */ String zze;
    private /* synthetic */ Object zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeax(CapabilityClient capabilityClient, String str, Continuation continuation) {
        super(2, continuation);
        this.zzd = capabilityClient;
        this.zze = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzeax zzeaxVar = new zzeax(this.zzd, this.zze, continuation);
        zzeaxVar.zzg = obj;
        return zzeaxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeax) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0096, code lost:
    
        if (r4.send(r5, r9) != r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00dd, code lost:
    
        if (r4.send(r10, r9) != r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f6, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r2, r3, r9) == r0) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CapabilityClient.OnCapabilityChangedListener onCapabilityChangedListener;
        ProducerScope producerScope;
        Object objCreateFailure;
        CapabilityClient.OnCapabilityChangedListener onCapabilityChangedListener2;
        Object obj2;
        Object objM4798errorOrNullimpl;
        final CapabilityClient.OnCapabilityChangedListener onCapabilityChangedListener3;
        ProducerScope producerScope2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope3 = (ProducerScope) this.zzg;
            onCapabilityChangedListener = new CapabilityClient.OnCapabilityChangedListener() { // from class: com.google.android.gms.internal.wear_companion.zzeaw
                @Override // com.google.android.gms.wearable.CapabilityClient.OnCapabilityChangedListener, com.google.android.gms.wearable.CapabilityApi.CapabilityListener
                public final /* synthetic */ void onCapabilityChanged(CapabilityInfo capabilityInfo) {
                    if (!zzdue.zza.zza(producerScope3.mo6364trySendJP2dKIU(capabilityInfo.getNodes()))) {
                        throw new IllegalStateException("Conflated channels are guaranteed to have capacity.");
                    }
                }
            };
            CapabilityClient capabilityClient = this.zzd;
            String str = this.zze;
            capabilityClient.addListener(onCapabilityChangedListener, str);
            nkm<CapabilityInfo> capability = capabilityClient.getCapability(str, 1);
            Intrinsics.checkNotNullExpressionValue(capability, "getCapability(...)");
            this.zzg = producerScope3;
            this.zza = onCapabilityChangedListener;
            this.zzc = 1;
            Object objZzc = zzbiy.zzc(capability, this);
            if (objZzc != coroutine_suspended) {
                producerScope = producerScope3;
                objCreateFailure = objZzc;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            onCapabilityChangedListener = (CapabilityClient.OnCapabilityChangedListener) this.zza;
            producerScope = (ProducerScope) this.zzg;
            ResultKt.throwOnFailure(obj);
            objCreateFailure = ((Result) obj).getZza();
        } else if (i == 2) {
            obj2 = this.zzb;
            onCapabilityChangedListener2 = (CapabilityClient.OnCapabilityChangedListener) this.zza;
            producerScope = (ProducerScope) this.zzg;
            ResultKt.throwOnFailure(obj);
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(obj2);
            if (objM4798errorOrNullimpl != null) {
                Exception exc = (Exception) objM4798errorOrNullimpl;
                String str2 = zzebb.zzc;
                if (Log.isLoggable(str2, 6)) {
                    Iterator<String> it = StringsKt.chunked("Failed to get initial capability.", 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str2, it.next(), exc);
                    }
                }
                Set setEmptySet = SetsKt.emptySet();
                this.zzg = producerScope;
                this.zza = onCapabilityChangedListener2;
                this.zzb = obj2;
                this.zzc = 3;
            }
            onCapabilityChangedListener3 = onCapabilityChangedListener2;
            producerScope2 = producerScope;
            final CapabilityClient capabilityClient2 = this.zzd;
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzeav
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    capabilityClient2.removeListener(onCapabilityChangedListener3);
                    return Unit.INSTANCE;
                }
            };
            this.zzg = null;
            this.zza = null;
            this.zzb = null;
            this.zzc = 4;
        } else {
            if (i != 3) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            onCapabilityChangedListener3 = (CapabilityClient.OnCapabilityChangedListener) this.zza;
            producerScope2 = (ProducerScope) this.zzg;
            ResultKt.throwOnFailure(obj);
            final CapabilityClient capabilityClient22 = this.zzd;
            Function0 function02 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzeav
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    capabilityClient22.removeListener(onCapabilityChangedListener3);
                    return Unit.INSTANCE;
                }
            };
            this.zzg = null;
            this.zza = null;
            this.zzb = null;
            this.zzc = 4;
        }
        if (objCreateFailure == null) {
            objCreateFailure = Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required."));
        }
        if (Result.m4803isSuccessimpl(objCreateFailure)) {
            Set<Node> nodes = ((CapabilityInfo) objCreateFailure).getNodes();
            this.zzg = producerScope;
            this.zza = onCapabilityChangedListener;
            this.zzb = objCreateFailure;
            this.zzc = 2;
        }
        onCapabilityChangedListener2 = onCapabilityChangedListener;
        obj2 = objCreateFailure;
        objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(obj2);
        if (objM4798errorOrNullimpl != null) {
        }
        onCapabilityChangedListener3 = onCapabilityChangedListener2;
        producerScope2 = producerScope;
        final CapabilityClient capabilityClient222 = this.zzd;
        Function0 function022 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzeav
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                capabilityClient222.removeListener(onCapabilityChangedListener3);
                return Unit.INSTANCE;
            }
        };
        this.zzg = null;
        this.zza = null;
        this.zzb = null;
        this.zzc = 4;
    }
}
