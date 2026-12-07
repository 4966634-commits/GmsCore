package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.xt7;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel$updateResultOrNot$2", f = "SHSettingBaseViewModel.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SHSettingBaseViewModel$updateResultOrNot$2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    final /* synthetic */ Function1<Continuation<? super D>, Object> $data;
    final /* synthetic */ Integer $resultCode;
    Object L$0;
    int label;
    final /* synthetic */ SHSettingBaseViewModel<D> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SHSettingBaseViewModel$updateResultOrNot$2(SHSettingBaseViewModel<D> sHSettingBaseViewModel, Integer num, Function1<? super Continuation<? super D>, ? extends Object> function1, Continuation<? super SHSettingBaseViewModel$updateResultOrNot$2> continuation) {
        super(1, continuation);
        this.this$0 = sHSettingBaseViewModel;
        this.$resultCode = num;
        this.$data = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SHSettingBaseViewModel$updateResultOrNot$2(this.this$0, this.$resultCode, this.$data, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SHSettingBaseViewModel sHSettingBaseViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o(this.this$0.getTAG(), "updateResultOrNot --> " + this.$resultCode);
            Integer num = this.$resultCode;
            if (num == null || num.intValue() != 0) {
                SHSettingViewModel sHSettingViewModelP0 = this.this$0.p0();
                Integer num2 = this.$resultCode;
                Intrinsics.checkNotNull(num2);
                xt7.l(sHSettingViewModelP0.t(num2.intValue()));
                return Boxing.boxBoolean(false);
            }
            SHSettingBaseViewModel sHSettingBaseViewModel2 = this.this$0;
            Function1<Continuation<? super D>, Object> function1 = this.$data;
            this.L$0 = sHSettingBaseViewModel2;
            this.label = 1;
            Object objInvoke = function1.invoke(this);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objInvoke;
            sHSettingBaseViewModel = sHSettingBaseViewModel2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sHSettingBaseViewModel = (SHSettingBaseViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        sHSettingBaseViewModel.V(obj);
        return Boxing.boxBoolean(true);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((SHSettingBaseViewModel$updateResultOrNot$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
