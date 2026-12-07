package com.heytap.sports.record.details.cards;

import android.view.MenuItem;
import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import com.oplus.aiunit.vision.fw8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.EditExerciseIntensityFragment$initView$2$1$1$1", f = "ExerciseIntensityCard.kt", i = {}, l = {876}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class EditExerciseIntensityFragment$initView$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EditExerciseIntensityFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditExerciseIntensityFragment$initView$2$1$1$1(EditExerciseIntensityFragment editExerciseIntensityFragment, Continuation<? super EditExerciseIntensityFragment$initView$2$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = editExerciseIntensityFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditExerciseIntensityFragment$initView$2$1$1$1(this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        MenuItem menuItem;
        Double value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.getRecordEditState().getIsThirdPartyTaycanRecord()) {
                zBooleanValue = true;
                ExerciseIntensity value2 = this.this$0.getViewModel().N().getValue();
                menuItem = this.this$0.doneMenuItem;
                if (menuItem != null) {
                    if (zBooleanValue) {
                        if (((value2 == null || (value = value2.getValue()) == null) ? 0 : (int) (value.doubleValue() / 100.0d)) == this.this$0.touchIndex) {
                        }
                        menuItem.setEnabled(z);
                    } else {
                        z = false;
                        menuItem.setEnabled(z);
                    }
                }
                return Unit.INSTANCE;
            }
            CoroutineContext coroutineContextB = fw8.a.b("ExcsItstCrd");
            EditExerciseIntensityFragment$initView$2$1$1$1$enable$1 editExerciseIntensityFragment$initView$2$1$1$1$enable$1 = new EditExerciseIntensityFragment$initView$2$1$1$1$enable$1(this.this$0, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineContextB, editExerciseIntensityFragment$initView$2$1$1$1$enable$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        zBooleanValue = ((Boolean) obj).booleanValue();
        ExerciseIntensity value22 = this.this$0.getViewModel().N().getValue();
        menuItem = this.this$0.doneMenuItem;
        if (menuItem != null) {
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EditExerciseIntensityFragment$initView$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
