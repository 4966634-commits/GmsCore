package com.heytap.health.insight.singledimen;

import com.heytap.health.health.insight.ModuleType;
import com.oplus.aiunit.vision.r51;
import com.oplus.aiunit.vision.sb1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Pair;", "Lcom/heytap/health/health/insight/ModuleType;", "", "Lcom/oplus/aiunit/vision/r51;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lkotlin/Pair;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.insight.singledimen.DimenDataFetcher$doRealCompute$2$1$jobs$1$1", f = "DimenDataFetcher.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DimenDataFetcher$doRealCompute$2$1$jobs$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends ModuleType, ? extends List<? extends r51>>>, Object> {
    final /* synthetic */ sb1 $it;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DimenDataFetcher$doRealCompute$2$1$jobs$1$1(sb1 sb1Var, Continuation<? super DimenDataFetcher$doRealCompute$2$1$jobs$1$1> continuation) {
        super(2, continuation);
        this.$it = sb1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DimenDataFetcher$doRealCompute$2$1$jobs$1$1(this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ModuleType moduleType;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ModuleType moduleTypeA = this.$it.a();
            sb1 sb1Var = this.$it;
            this.L$0 = moduleTypeA;
            this.label = 1;
            Object objB = sb1Var.b(this);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objB;
            moduleType = moduleTypeA;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            moduleType = (ModuleType) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return TuplesKt.to(moduleType, obj);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<? extends ModuleType, ? extends List<? extends r51>>> continuation) {
        return ((DimenDataFetcher$doRealCompute$2$1$jobs$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
