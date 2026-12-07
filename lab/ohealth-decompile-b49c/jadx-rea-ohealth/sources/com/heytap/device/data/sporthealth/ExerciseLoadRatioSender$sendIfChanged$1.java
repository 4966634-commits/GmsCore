package com.heytap.device.data.sporthealth;

import com.oplus.aiunit.vision.ExerciseLoadRatio;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.nk8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.data.sporthealth.ExerciseLoadRatioSender$sendIfChanged$1", f = "ExerciseLoadRatioSender.kt", i = {0}, l = {57}, m = "invokeSuspend", n = {"todayStartTimestamp"}, s = {"J$0"})
/* loaded from: classes8.dex */
public final class ExerciseLoadRatioSender$sendIfChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $mac;
    long J$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseLoadRatioSender$sendIfChanged$1(String str, Continuation<? super ExerciseLoadRatioSender$sendIfChanged$1> continuation) {
        super(2, continuation);
        this.$mac = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExerciseLoadRatioSender$sendIfChanged$1(this.$mac, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        int iIntValue;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long jR = h55.r(System.currentTimeMillis());
                ExerciseLoadRatioSender exerciseLoadRatioSender = ExerciseLoadRatioSender.a;
                this.J$0 = jR;
                this.label = 1;
                obj = exerciseLoadRatioSender.e(jR, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jR;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = this.J$0;
                ResultKt.throwOnFailure(obj);
            }
            iIntValue = ((Number) obj).intValue();
        } catch (Exception e) {
            f2b.g("ExerciseLoadRatioSender", "sendIfChanged error: " + e);
        }
        if (iIntValue <= 0) {
            f2b.o("ExerciseLoadRatioSender", "sendIfChanged: no valid level, skip");
            return Unit.INSTANCE;
        }
        ExerciseLoadRatio exerciseLoadRatio = (ExerciseLoadRatio) nk8.a(hnh.l().t("exercise_load_ratio_last_sent_level"), ExerciseLoadRatio.class);
        if (exerciseLoadRatio != null && iIntValue == exerciseLoadRatio.getValue() && j == exerciseLoadRatio.getTimestamp()) {
            f2b.o("ExerciseLoadRatioSender", "sendIfChanged: level unchanged (" + iIntValue + "), skip");
            return Unit.INSTANCE;
        }
        f2b.o("ExerciseLoadRatioSender", "sendIfChanged: level changed from " + exerciseLoadRatio + " to " + iIntValue + ", sending");
        ExerciseLoadRatioSender.a.h(this.$mac, iIntValue, j);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ExerciseLoadRatioSender$sendIfChanged$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
