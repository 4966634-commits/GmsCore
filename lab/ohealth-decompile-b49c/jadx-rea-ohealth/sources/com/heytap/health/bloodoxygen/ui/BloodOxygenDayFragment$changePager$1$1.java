package com.heytap.health.bloodoxygen.ui;

import android.widget.TextView;
import com.oplus.aiunit.vision.qy0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.bloodoxygen.ui.BloodOxygenDayFragment$changePager$1$1", f = "BloodOxygenDayFragment.kt", i = {}, l = {357}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class BloodOxygenDayFragment$changePager$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isNext;
    int label;
    final /* synthetic */ BloodOxygenDayFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BloodOxygenDayFragment$changePager$1$1(BloodOxygenDayFragment bloodOxygenDayFragment, boolean z, Continuation<? super BloodOxygenDayFragment$changePager$1$1> continuation) {
        super(2, continuation);
        this.this$0 = bloodOxygenDayFragment;
        this.$isNext = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(boolean z, BloodOxygenDayFragment bloodOxygenDayFragment) {
        qy0 qy0VarA = qy0.INSTANCE.a();
        boolean z2 = !z;
        TextView textView = bloodOxygenDayFragment.dateText;
        qy0VarA.i(z2, String.valueOf(textView != null ? textView.getText() : null));
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BloodOxygenDayFragment$changePager$1$1(this.this$0, this.$isNext, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        final BloodOxygenDayFragment bloodOxygenDayFragment = this.this$0;
        final boolean z = this.$isNext;
        bloodOxygenDayFragment.j1(new Function0() { // from class: com.heytap.health.bloodoxygen.ui.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BloodOxygenDayFragment$changePager$1$1.invokeSuspend$lambda$0(z, bloodOxygenDayFragment);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BloodOxygenDayFragment$changePager$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
