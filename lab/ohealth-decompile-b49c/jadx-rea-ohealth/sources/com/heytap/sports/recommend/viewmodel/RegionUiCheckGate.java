package com.heytap.sports.recommend.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.recommend.service.AiCoachRegionState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JX\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\bH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/recommend/viewmodel/RegionUiCheckGate;", "", "<init>", "()V", "", "requestScope", "Lkotlin/Function0;", "currentScope", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lcom/heytap/sports/recommend/service/AiCoachRegionState;", "checkRegion", "", "applyState", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommendDataVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendDataVM.kt\ncom/heytap/sports/recommend/viewmodel/RegionUiCheckGate\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,506:1\n116#2,8:507\n125#2,2:516\n326#3:515\n*S KotlinDebug\n*F\n+ 1 RecommendDataVM.kt\ncom/heytap/sports/recommend/viewmodel/RegionUiCheckGate\n*L\n492#1:507,8\n492#1:516,2\n495#1:515\n*E\n"})
/* loaded from: classes7.dex */
public final class RegionUiCheckGate {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Mutex mutex = MutexKt.Mutex$default(false, 1, null);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:13:0x003e, B:31:0x00b2, B:36:0x00cd, B:34:0x00c6, B:24:0x0089, B:27:0x0095), top: B:41:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.heytap.sports.recommend.viewmodel.RegionUiCheckGate] */
    /* JADX WARN: Type inference failed for: r8v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v4, types: [kotlinx.coroutines.sync.Mutex] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull String str, @NotNull Function0<String> function0, @NotNull Function1<? super Continuation<? super AiCoachRegionState>, ? extends Object> function1, @NotNull Function1<? super AiCoachRegionState, Unit> function12, @NotNull Continuation<? super Boolean> continuation) {
        RegionUiCheckGate$verify$1 regionUiCheckGate$verify$1;
        String str2;
        int i;
        Mutex mutex;
        Function1<? super AiCoachRegionState, Unit> function13;
        String str3;
        Mutex mutex2;
        Mutex mutex3;
        if (continuation instanceof RegionUiCheckGate$verify$1) {
            regionUiCheckGate$verify$1 = (RegionUiCheckGate$verify$1) continuation;
            int i2 = regionUiCheckGate$verify$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                regionUiCheckGate$verify$1.label = i2 - Integer.MIN_VALUE;
            } else {
                regionUiCheckGate$verify$1 = new RegionUiCheckGate$verify$1(this, continuation);
            }
        }
        Object objInvoke = regionUiCheckGate$verify$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = regionUiCheckGate$verify$1.label;
        boolean z = true;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                Mutex mutex4 = this.mutex;
                regionUiCheckGate$verify$1.L$0 = str;
                regionUiCheckGate$verify$1.L$1 = function0;
                regionUiCheckGate$verify$1.L$2 = function1;
                regionUiCheckGate$verify$1.L$3 = function12;
                regionUiCheckGate$verify$1.L$4 = mutex4;
                regionUiCheckGate$verify$1.I$0 = 0;
                regionUiCheckGate$verify$1.label = 1;
                if (mutex4.lock(null, regionUiCheckGate$verify$1) != coroutine_suspended) {
                    str2 = str;
                    i = 0;
                    mutex = mutex4;
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Mutex mutex5 = (Mutex) regionUiCheckGate$verify$1.L$4;
                function13 = (Function1) regionUiCheckGate$verify$1.L$3;
                function0 = (Function0) regionUiCheckGate$verify$1.L$1;
                str3 = (String) regionUiCheckGate$verify$1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                mutex3 = mutex5;
                AiCoachRegionState aiCoachRegionState = (AiCoachRegionState) objInvoke;
                JobKt.ensureActive(regionUiCheckGate$verify$1.getContext());
                if (!Intrinsics.areEqual(str3, function0.invoke())) {
                    function13.invoke(aiCoachRegionState);
                    mutex2 = mutex3;
                    this = mutex3;
                    if (aiCoachRegionState != AiCoachRegionState.AVAILABLE) {
                    }
                    return Boxing.boxBoolean(z);
                }
                mutex2 = mutex3;
                z = false;
                this = mutex2;
                return Boxing.boxBoolean(z);
            }
            int i4 = regionUiCheckGate$verify$1.I$0;
            Mutex mutex6 = (Mutex) regionUiCheckGate$verify$1.L$4;
            function12 = (Function1) regionUiCheckGate$verify$1.L$3;
            function1 = (Function1) regionUiCheckGate$verify$1.L$2;
            function0 = (Function0) regionUiCheckGate$verify$1.L$1;
            str2 = (String) regionUiCheckGate$verify$1.L$0;
            ResultKt.throwOnFailure(objInvoke);
            i = i4;
            mutex = mutex6;
            mutex2 = mutex;
            if (Intrinsics.areEqual(str2, function0.invoke())) {
                regionUiCheckGate$verify$1.L$0 = str2;
                regionUiCheckGate$verify$1.L$1 = function0;
                regionUiCheckGate$verify$1.L$2 = SpillingKt.nullOutSpilledVariable(function1);
                regionUiCheckGate$verify$1.L$3 = function12;
                regionUiCheckGate$verify$1.L$4 = mutex;
                regionUiCheckGate$verify$1.I$0 = i;
                regionUiCheckGate$verify$1.I$1 = 0;
                regionUiCheckGate$verify$1.label = 2;
                objInvoke = function1.invoke(regionUiCheckGate$verify$1);
                if (objInvoke != coroutine_suspended) {
                    function13 = function12;
                    str3 = str2;
                    mutex3 = mutex;
                    AiCoachRegionState aiCoachRegionState2 = (AiCoachRegionState) objInvoke;
                    JobKt.ensureActive(regionUiCheckGate$verify$1.getContext());
                    if (!Intrinsics.areEqual(str3, function0.invoke())) {
                    }
                }
                return coroutine_suspended;
            }
            z = false;
            this = mutex2;
            return Boxing.boxBoolean(z);
        } finally {
            this.unlock(null);
        }
    }
}
