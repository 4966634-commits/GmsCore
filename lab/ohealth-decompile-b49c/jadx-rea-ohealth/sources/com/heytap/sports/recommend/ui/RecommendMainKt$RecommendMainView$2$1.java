package com.heytap.sports.recommend.ui;

import androidx.compose.runtime.MutableState;
import com.heytap.sports.recommend.viewmodel.RecommendDataVM;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.ui.RecommendMainKt$RecommendMainView$2$1", f = "RecommendMain.kt", i = {0, 1}, l = {82, 84}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "$this$LaunchedEffect"}, s = {"L$0", "L$0"})
/* loaded from: classes7.dex */
public final class RecommendMainKt$RecommendMainView$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $regionVerified$delegate;
    final /* synthetic */ MutableState<Boolean> $resumed$delegate;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendMainKt$RecommendMainView$2$1(MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Continuation<? super RecommendMainKt$RecommendMainView$2$1> continuation) {
        super(2, continuation);
        this.$regionVerified$delegate = mutableState;
        this.$resumed$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendMainKt$RecommendMainView$2$1 recommendMainKt$RecommendMainView$2$1 = new RecommendMainKt$RecommendMainView$2$1(this.$regionVerified$delegate, this.$resumed$delegate, continuation);
        recommendMainKt$RecommendMainView$2$1.L$0 = obj;
        return recommendMainKt$RecommendMainView$2$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<Boolean> mutableState;
        MutableState<Boolean> mutableState2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RecommendMainKt.w(this.$regionVerified$delegate, false);
            if (RecommendMainKt.i(this.$resumed$delegate)) {
                mutableState = this.$regionVerified$delegate;
                RecommendDataVM recommendDataVM = RecommendDataVM.a;
                this.L$0 = coroutineScope;
                this.L$1 = mutableState;
                this.label = 1;
                obj = recommendDataVM.u(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState2 = (MutableState) this.L$1;
            ResultKt.throwOnFailure(obj);
            RecommendMainKt.w(mutableState2, ((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }
        mutableState = (MutableState) this.L$1;
        ResultKt.throwOnFailure(obj);
        RecommendMainKt.w(mutableState, ((Boolean) obj).booleanValue());
        if (!RecommendMainKt.v(this.$regionVerified$delegate) && CoroutineScopeKt.isActive(coroutineScope)) {
            MutableState<Boolean> mutableState3 = this.$regionVerified$delegate;
            RecommendDataVM recommendDataVM2 = RecommendDataVM.a;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = mutableState3;
            this.label = 2;
            Object objU = recommendDataVM2.u(this);
            if (objU != coroutine_suspended) {
                obj = objU;
                mutableState2 = mutableState3;
                RecommendMainKt.w(mutableState2, ((Boolean) obj).booleanValue());
            }
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendMainKt$RecommendMainView$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
