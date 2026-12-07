package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes3.dex */
final class zzbyo extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    int zze;
    final /* synthetic */ zzbyw zzf;
    final /* synthetic */ zzbgz zzg;
    final /* synthetic */ long zzh;
    private /* synthetic */ Object zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbyo(zzbyw zzbywVar, zzbgz zzbgzVar, long j, Continuation continuation) {
        super(2, continuation);
        this.zzf = zzbywVar;
        this.zzg = zzbgzVar;
        this.zzh = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e6, code lost:
    
        if (r13 != r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object zzb(zzbyw zzbywVar, Ref.IntRef intRef, zzbgz zzbgzVar, long j, StateFlow stateFlow, Continuation continuation) {
        zzbyj zzbyjVar;
        StateFlow stateFlow2;
        if (continuation instanceof zzbyj) {
            zzbyjVar = (zzbyj) continuation;
            int i = zzbyjVar.zze;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzbyjVar.zze = i - Integer.MIN_VALUE;
            } else {
                zzbyjVar = new zzbyj(continuation);
            }
        }
        Object objM6363withTimeoutOrNullKLykuaI = zzbyjVar.zzd;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzbyjVar.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            int i3 = intRef.element;
            intRef.element = i3 + 1;
            zzbyjVar.zza = zzbywVar;
            zzbyjVar.zzf = zzbgzVar;
            zzbyjVar.zzb = stateFlow;
            zzbyjVar.zzc = j;
            zzbyjVar.zze = 1;
            if (zzbywVar.zzk(i3, zzbyjVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            j = zzbyjVar.zzc;
            stateFlow = (StateFlow) zzbyjVar.zzb;
            zzbgzVar = zzbyjVar.zzf;
            zzbywVar = (zzbyw) zzbyjVar.zza;
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
                return ((zzbyc) objM6363withTimeoutOrNullKLykuaI).zza() == 12 ? SuccessOrFailure.SUCCESS : SuccessOrFailure.FAILURE;
            }
            stateFlow2 = (StateFlow) zzbyjVar.zza;
            ResultKt.throwOnFailure(objM6363withTimeoutOrNullKLykuaI);
            if (((zzbyc) objM6363withTimeoutOrNullKLykuaI) != null) {
                return SuccessOrFailure.FAILURE;
            }
            zzbym zzbymVar = new zzbym(null);
            zzbyjVar.zza = null;
            zzbyjVar.zze = 3;
            objM6363withTimeoutOrNullKLykuaI = FlowKt.first(stateFlow2, zzbymVar, zzbyjVar);
        }
        if (!zzbywVar.zzb.zza(zzbgzVar)) {
            String str = zzbyw.zzh;
            if (Log.isLoggable(str, 6)) {
                new StringBuilder(String.valueOf(zzbgzVar).length() + 27);
                Objects.toString(zzbgzVar);
                Iterator<String> it = StringsKt.chunked("create bond fast-fail for: ".concat(String.valueOf(zzbgzVar)), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.e(str, it.next());
                }
            }
            return SuccessOrFailure.FAILURE;
        }
        zzbyl zzbylVar = new zzbyl(stateFlow, null);
        zzbyjVar.zza = stateFlow;
        zzbyjVar.zzf = null;
        zzbyjVar.zzb = null;
        zzbyjVar.zze = 2;
        objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzbylVar, zzbyjVar);
        if (objM6363withTimeoutOrNullKLykuaI != coroutine_suspended) {
            stateFlow2 = stateFlow;
            if (((zzbyc) objM6363withTimeoutOrNullKLykuaI) != null) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzbyo zzbyoVar = new zzbyo(this.zzf, this.zzg, this.zzh, continuation);
        zzbyoVar.zzi = obj;
        return zzbyoVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbyo) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0166  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x015d -> B:38:0x0160). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        StateFlow stateFlowStateIn;
        Object objZzb;
        Ref.IntRef intRef;
        CoroutineScope coroutineScope;
        Ref.BooleanRef booleanRef;
        SuccessOrFailure successOrFailure;
        CoroutineScope coroutineScope2;
        Ref.BooleanRef booleanRef2;
        Object objBoxBoolean;
        Ref.IntRef intRef2;
        zzbyo zzbyoVar = this;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = zzbyoVar.zze;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope3 = (CoroutineScope) zzbyoVar.zzi;
            Ref.IntRef intRef3 = new Ref.IntRef();
            Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
            zzbyw zzbywVar = zzbyoVar.zzf;
            zzbgz zzbgzVar = zzbyoVar.zzg;
            String strZzb = zzbgzVar.zzb();
            Intrinsics.checkNotNullExpressionValue(strZzb, "getAddress(...)");
            zzbyd zzbydVar = zzbyw.zza;
            stateFlowStateIn = FlowKt.stateIn(FlowKt.onEach(FlowKt.callbackFlow(new zzbyr(zzbywVar, strZzb, null)), new zzbyn(null)), coroutineScope3, SharingStarted.INSTANCE.getEagerly(), new zzbyc(10, 10));
            BuildersKt__Builders_commonKt.launch$default(coroutineScope3, null, null, new zzbyi(zzbywVar, booleanRef3, null), 3, null);
            long j = zzbyoVar.zzh;
            zzbyoVar.zzi = coroutineScope3;
            zzbyoVar.zza = intRef3;
            zzbyoVar.zzb = booleanRef3;
            zzbyoVar.zzc = stateFlowStateIn;
            zzbyoVar.zze = 1;
            objZzb = zzb(zzbywVar, intRef3, zzbgzVar, j, stateFlowStateIn, zzbyoVar);
            if (objZzb != coroutine_suspended) {
                intRef = intRef3;
                coroutineScope = coroutineScope3;
                booleanRef = booleanRef3;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            StateFlow stateFlow = (StateFlow) zzbyoVar.zzc;
            booleanRef = (Ref.BooleanRef) zzbyoVar.zzb;
            intRef = (Ref.IntRef) zzbyoVar.zza;
            coroutineScope = (CoroutineScope) zzbyoVar.zzi;
            ResultKt.throwOnFailure(obj);
            stateFlowStateIn = stateFlow;
            objZzb = obj;
        } else {
            if (i != 2) {
                StateFlow stateFlow2 = (StateFlow) zzbyoVar.zzc;
                booleanRef = (Ref.BooleanRef) zzbyoVar.zzb;
                intRef = (Ref.IntRef) zzbyoVar.zza;
                coroutineScope = (CoroutineScope) zzbyoVar.zzi;
                ResultKt.throwOnFailure(obj);
                stateFlowStateIn = stateFlow2;
                Object objZzb2 = obj;
                successOrFailure = (SuccessOrFailure) objZzb2;
                zzbyoVar = this;
                if (!successOrFailure.isSuccess()) {
                    zzbyoVar.zzi = coroutineScope;
                    zzbyoVar.zza = intRef;
                    zzbyoVar.zzb = booleanRef;
                    zzbyoVar.zzc = stateFlowStateIn;
                    zzbyoVar.zzd = successOrFailure;
                    zzbyoVar.zze = 2;
                    boolean z = false;
                    if (((zzbyc) stateFlowStateIn.getValue()).zza() == 10 && ((zzbyc) stateFlowStateIn.getValue()).zzb() == 11 && !booleanRef.element && intRef.element < 3) {
                        z = true;
                    }
                    objBoxBoolean = Boxing.boxBoolean(z);
                    if (objBoxBoolean != coroutine_suspended) {
                        booleanRef2 = booleanRef;
                        intRef2 = intRef;
                        coroutineScope2 = coroutineScope;
                        if (((Boolean) objBoxBoolean).booleanValue()) {
                            coroutineScope = coroutineScope2;
                        } else {
                            String str = zzbyw.zzh;
                            if (Log.isLoggable(str, 4)) {
                                Iterator<String> it = StringsKt.chunked("Retrying bond", 4064 - str.length()).iterator();
                                while (it.hasNext()) {
                                    Log.i(str, it.next());
                                }
                            }
                            zzbyw zzbywVar2 = zzbyoVar.zzf;
                            zzbgz zzbgzVar2 = zzbyoVar.zzg;
                            long j2 = zzbyoVar.zzh;
                            zzbyoVar.zzi = coroutineScope2;
                            zzbyoVar.zza = intRef2;
                            zzbyoVar.zzb = booleanRef2;
                            zzbyoVar.zzc = stateFlowStateIn;
                            zzbyoVar.zzd = null;
                            zzbyoVar.zze = 3;
                            objZzb2 = zzb(zzbywVar2, intRef2, zzbgzVar2, j2, stateFlowStateIn, zzbyoVar);
                            if (objZzb2 != coroutine_suspended) {
                                intRef = intRef2;
                                booleanRef = booleanRef2;
                                coroutineScope = coroutineScope2;
                                successOrFailure = (SuccessOrFailure) objZzb2;
                                zzbyoVar = this;
                                if (!successOrFailure.isSuccess()) {
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                JobKt__JobKt.cancelChildren$default(coroutineScope.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
                return successOrFailure;
            }
            successOrFailure = (SuccessOrFailure) zzbyoVar.zzd;
            StateFlow stateFlow3 = (StateFlow) zzbyoVar.zzc;
            Ref.BooleanRef booleanRef4 = (Ref.BooleanRef) zzbyoVar.zzb;
            Ref.IntRef intRef4 = (Ref.IntRef) zzbyoVar.zza;
            CoroutineScope coroutineScope4 = (CoroutineScope) zzbyoVar.zzi;
            ResultKt.throwOnFailure(obj);
            stateFlowStateIn = stateFlow3;
            booleanRef2 = booleanRef4;
            intRef2 = intRef4;
            coroutineScope2 = coroutineScope4;
            objBoxBoolean = obj;
            if (((Boolean) objBoxBoolean).booleanValue()) {
            }
        }
        successOrFailure = (SuccessOrFailure) objZzb;
        if (!successOrFailure.isSuccess()) {
        }
        JobKt__JobKt.cancelChildren$default(coroutineScope.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        return successOrFailure;
    }
}
