package com.heytap.health.sunshine.viewmodel;

import com.heytap.health.sunshine.model.SunshineRepository;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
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
@DebugMetadata(c = "com.heytap.health.sunshine.viewmodel.SunshineStatChartVM$saveVitaminDIntakeRecord$1", f = "SunshineStatChartVM.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SunshineStatChartVM$saveVitaminDIntakeRecord$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $intakeIU;
    final /* synthetic */ long $timestampMillis;
    int label;
    final /* synthetic */ SunshineStatChartVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SunshineStatChartVM$saveVitaminDIntakeRecord$1(SunshineStatChartVM sunshineStatChartVM, int i, long j, Continuation<? super SunshineStatChartVM$saveVitaminDIntakeRecord$1> continuation) {
        super(2, continuation);
        this.this$0 = sunshineStatChartVM;
        this.$intakeIU = i;
        this.$timestampMillis = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SunshineStatChartVM$saveVitaminDIntakeRecord$1(this.this$0, this.$intakeIU, this.$timestampMillis, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SunshineRepository sunshineRepository = this.this$0.mRepository;
                int i2 = this.$intakeIU;
                long j = this.$timestampMillis;
                this.label = 1;
                obj = sunshineRepository.i(i2, j, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                hnh.m("sunshine_share_preference").z("vitamin_d_intake", this.$intakeIU);
                SunshineStatChartVM.x(this.this$0, null, null, 3, null);
            }
        } catch (Exception e) {
            f2b.g("SunshineStatChartVM", "saveVitaminDIntakeRecord error: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SunshineStatChartVM$saveVitaminDIntakeRecord$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
