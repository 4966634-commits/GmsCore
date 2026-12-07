package com.heytap.health.sunshine.ui.compose;

import androidx.compose.runtime.MutableState;
import com.heytap.health.interconnection.weather.UltraVioleBean;
import com.oplus.aiunit.vision.SunshineAdviceItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.ui.compose.DayDetailKt$SunshineAdvice$2$1$applyUvData$2", f = "DayDetail.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class DayDetailKt$SunshineAdvice$2$1$applyUvData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ MutableState<List<SunshineAdviceItem>> $adviceItems$delegate;
    final /* synthetic */ UltraVioleBean $data;
    final /* synthetic */ MutableState<Pair<Long, Long>> $sunTimes$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DayDetailKt$SunshineAdvice$2$1$applyUvData$2(UltraVioleBean ultraVioleBean, MutableState<List<SunshineAdviceItem>> mutableState, MutableState<Pair<Long, Long>> mutableState2, Continuation<? super DayDetailKt$SunshineAdvice$2$1$applyUvData$2> continuation) {
        super(2, continuation);
        this.$data = ultraVioleBean;
        this.$adviceItems$delegate = mutableState;
        this.$sunTimes$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DayDetailKt$SunshineAdvice$2$1$applyUvData$2(this.$data, this.$adviceItems$delegate, this.$sunTimes$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List listU0 = DayDetailKt.u0(this.$data);
        if (!listU0.isEmpty()) {
            DayDetailKt.M(this.$adviceItems$delegate, listU0);
        }
        if (this.$data.getSunriseTime() > 0 || this.$data.getSunsetTime() > 0) {
            DayDetailKt.O(this.$sunTimes$delegate, new Pair(Boxing.boxLong(this.$data.getSunriseTime()), Boxing.boxLong(this.$data.getSunsetTime())));
        }
        return Boxing.boxBoolean(!r0.isEmpty());
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((DayDetailKt$SunshineAdvice$2$1$applyUvData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
