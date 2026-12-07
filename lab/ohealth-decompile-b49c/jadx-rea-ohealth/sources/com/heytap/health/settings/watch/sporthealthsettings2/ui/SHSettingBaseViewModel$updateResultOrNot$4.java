package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.lifecycle.SavedStateHandle;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [D] */
@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", "D"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel$updateResultOrNot$4", f = "SHSettingBaseViewModel.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SHSettingBaseViewModel$updateResultOrNot$4<D> extends SuspendLambda implements Function1<Continuation<? super D>, Object> {
    int label;
    final /* synthetic */ SHSettingBaseViewModel<D> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHSettingBaseViewModel$updateResultOrNot$4(SHSettingBaseViewModel<D> sHSettingBaseViewModel, Continuation<? super SHSettingBaseViewModel$updateResultOrNot$4> continuation) {
        super(1, continuation);
        this.this$0 = sHSettingBaseViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new SHSettingBaseViewModel$updateResultOrNot$4(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SHSettingBaseViewModel<D> sHSettingBaseViewModel = this.this$0;
            SavedStateHandle stateHandle = sHSettingBaseViewModel.getStateHandle();
            this.label = 1;
            obj = sHSettingBaseViewModel.I(stateHandle, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Intrinsics.checkNotNull(obj);
        return obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super D> continuation) {
        return ((SHSettingBaseViewModel$updateResultOrNot$4) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
