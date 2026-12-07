package com.heytap.sports.recommend.viewmodel;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.oplus.aiunit.vision.esf;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.tlo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.viewmodel.RecommendDataVM$refreshStoredResult$1", f = "RecommendDataVM.kt", i = {}, l = {TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nRecommendDataVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommendDataVM.kt\ncom/heytap/sports/recommend/viewmodel/RecommendDataVM$refreshStoredResult$1\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,506:1\n326#2:507\n*S KotlinDebug\n*F\n+ 1 RecommendDataVM.kt\ncom/heytap/sports/recommend/viewmodel/RecommendDataVM$refreshStoredResult$1\n*L\n423#1:507\n*E\n"})
/* loaded from: classes7.dex */
public final class RecommendDataVM$refreshStoredResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $requestScope;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendDataVM$refreshStoredResult$1(String str, Continuation<? super RecommendDataVM$refreshStoredResult$1> continuation) {
        super(2, continuation);
        this.$requestScope = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecommendDataVM$refreshStoredResult$1(this.$requestScope, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RecommendDataVM recommendDataVM = RecommendDataVM.a;
            String str = this.$requestScope;
            this.label = 1;
            obj = recommendDataVM.A(str, false, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            return Unit.INSTANCE;
        }
        JobKt.ensureActive(get$context());
        euf eufVar = euf.a;
        AnalyzeResult analyzeResultJ = eufVar.j(this.$requestScope);
        if (analyzeResultJ == null) {
            return Unit.INSTANCE;
        }
        boolean zH = eufVar.h();
        if (!esf.a(this.$requestScope, eufVar.f(), RecommendDataVM.presentationScope, zH, eufVar.n().getUpdateTimestamp(), Boxing.boxInt(analyzeResultJ.getDeviceUpdateTime()))) {
            return Unit.INSTANCE;
        }
        RecommendDataVM recommendDataVM2 = RecommendDataVM.a;
        recommendDataVM2.m().setValue(Boxing.boxBoolean(zH));
        recommendDataVM2.n().setValue(analyzeResultJ);
        recommendDataVM2.s().setValue(tlo.a.a);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendDataVM$refreshStoredResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
