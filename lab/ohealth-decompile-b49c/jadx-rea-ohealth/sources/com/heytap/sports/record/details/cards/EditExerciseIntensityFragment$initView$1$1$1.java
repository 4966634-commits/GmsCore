package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.res.Resources;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengine.model.exerciseload.ExerciseIntensity;
import com.heytap.databaseengine.model.exerciseload.ModifySource;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.EditExerciseIntensityFragment$initView$1$1$1", f = "ExerciseIntensityCard.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {822, 839, 841}, m = "invokeSuspend", n = {"data", "isAdd", "isNoChanged", "data", "tmp", "isAdd", "isNoChanged", XmlReader.VALUE_ENABLE, "data", "tmp", "isAdd", "isNoChanged", XmlReader.VALUE_ENABLE}, s = {"L$0", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "I$0", "I$1", "I$2"})
/* loaded from: classes7.dex */
public final class EditExerciseIntensityFragment$initView$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ EditExerciseIntensityFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditExerciseIntensityFragment$initView$1$1$1(EditExerciseIntensityFragment editExerciseIntensityFragment, Continuation<? super EditExerciseIntensityFragment$initView$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = editExerciseIntensityFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditExerciseIntensityFragment$initView$1$1$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0106, code lost:
    
        if (r2 == r1) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01de  */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        ExerciseIntensity value;
        int i;
        Object objWithContext;
        int iBooleanValue;
        Double value2;
        Integer algoResult;
        int i2;
        Object objF0;
        ExerciseIntensity exerciseIntensity;
        Object objG0;
        int i3;
        boolean zBooleanValue;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            value = this.this$0.getViewModel().N().getValue();
            i = 0;
            ?? r7 = ((value != null ? value.getAlgoResult() : null) == null || ((algoResult = value.getAlgoResult()) != null && algoResult.intValue() == 1)) ? 0 : 1;
            f2b.o("ExerciseIntensityCard", "edit click change(" + this.this$0.touchIndex + ":" + (value != null ? value.getValue() : null) + ":" + ((boolean) r7) + ")");
            if (this.this$0.touchIndex == -1 || (r7 == 0 && value != null && (value2 = value.getValue()) != null && ((int) (value2.doubleValue() / 100)) == this.this$0.touchIndex)) {
                i = 1;
            }
            if (i != 0) {
                this.this$0.dismissPanel();
                return Unit.INSTANCE;
            }
            if (this.this$0.getRecordEditState().getIsThirdPartyTaycanRecord()) {
                iBooleanValue = 1;
                i2 = r7;
                if (iBooleanValue != 0) {
                    this.this$0.dismissPanel();
                    Context contextRequireContext = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    ExerciseIntensityCardKt.b0(contextRequireContext, R$string.sports_exercise_intensity_edit_no_conn);
                } else if (value != null) {
                    int i5 = i;
                    ExerciseIntensity exerciseIntensityCopy$default = ExerciseIntensity.copy$default(value, null, null, null, 0L, null, 0, Boxing.boxDouble(this.this$0.touchIndex * 100.0d), null, null, null, null, Boxing.boxInt(ModifySource.SOURCE_APP.getValue()), System.currentTimeMillis(), 0, 0, 0, 26559, null);
                    if (i2 != 0) {
                        exerciseIntensityCopy$default.setAlgoResult(Boxing.boxInt(1));
                    }
                    if (this.this$0.getRecordEditState().getIsThirdPartyTaycanRecord()) {
                        SportRecordViewModel viewModel = this.this$0.getViewModel();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(value);
                        this.L$1 = exerciseIntensityCopy$default;
                        this.I$0 = i2;
                        this.I$1 = i5;
                        this.I$2 = iBooleanValue;
                        this.label = 2;
                        objG0 = viewModel.g0(exerciseIntensityCopy$default, this);
                        if (objG0 != coroutine_suspended) {
                            exerciseIntensity = exerciseIntensityCopy$default;
                            zBooleanValue = ((Boolean) objG0).booleanValue();
                            if (zBooleanValue) {
                            }
                        }
                    } else {
                        SportRecordViewModel viewModel2 = this.this$0.getViewModel();
                        this.L$0 = SpillingKt.nullOutSpilledVariable(value);
                        this.L$1 = exerciseIntensityCopy$default;
                        this.I$0 = i2;
                        this.I$1 = i5;
                        this.I$2 = iBooleanValue;
                        this.label = 3;
                        objF0 = viewModel2.f0(exerciseIntensityCopy$default, this);
                        if (objF0 != coroutine_suspended) {
                            exerciseIntensity = exerciseIntensityCopy$default;
                            zBooleanValue = ((Boolean) objF0).booleanValue();
                            if (zBooleanValue) {
                            }
                        }
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            CoroutineContext coroutineContextB = fw8.a.b("ExcsItstCrd");
            EditExerciseIntensityFragment$initView$1$1$1$enable$1 editExerciseIntensityFragment$initView$1$1$1$enable$1 = new EditExerciseIntensityFragment$initView$1$1$1$enable$1(value, null);
            this.L$0 = value;
            this.I$0 = r7;
            this.I$1 = i;
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineContextB, editExerciseIntensityFragment$initView$1$1$1$enable$1, this);
            i3 = r7;
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    exerciseIntensity = (ExerciseIntensity) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    objG0 = obj;
                    zBooleanValue = ((Boolean) objG0).booleanValue();
                    if (zBooleanValue) {
                    }
                    return Unit.INSTANCE;
                }
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                exerciseIntensity = (ExerciseIntensity) this.L$1;
                ResultKt.throwOnFailure(obj);
                objF0 = obj;
                zBooleanValue = ((Boolean) objF0).booleanValue();
                if (zBooleanValue) {
                    f2b.o("ExerciseIntensityCard", "updateExerciseIntensity success.");
                    this.this$0.dismissPanel();
                    this.this$0.getViewModel().N().setValue(exerciseIntensity);
                }
                return Unit.INSTANCE;
            }
            int i6 = this.I$1;
            int i7 = this.I$0;
            value = (ExerciseIntensity) this.L$0;
            ResultKt.throwOnFailure(obj);
            i = i6;
            objWithContext = obj;
            i3 = i7;
        }
        iBooleanValue = ((Boolean) objWithContext).booleanValue();
        i2 = i3;
        if (iBooleanValue != 0) {
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((EditExerciseIntensityFragment$initView$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
