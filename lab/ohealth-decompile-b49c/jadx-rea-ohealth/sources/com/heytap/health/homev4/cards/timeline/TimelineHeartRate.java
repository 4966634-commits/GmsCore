package com.heytap.health.homev4.cards.timeline;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.HeartRateWarning;
import com.heytap.databaseengine.model.atrialfibril.AtrialFibrilWarn;
import com.heytap.databaseengine.option.DataReadOption;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.w45;
import com.oplus.aiunit.vision.xhn;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082@¢\u0006\u0004\b\t\u0010\u0006J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u0082@¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/TimelineHeartRate;", "Lcom/heytap/health/homev4/cards/timeline/c;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ugn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/databaseengine/model/HeartRateWarning;", "e", "Lcom/heytap/databaseengine/model/atrialfibril/AtrialFibrilWarn;", "d", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TimelineHeartRate extends c {
    @Override // com.heytap.health.homev4.cards.timeline.c
    @Nullable
    public Object a(@NotNull Continuation<? super TimelineData> continuation) {
        return CoroutineScopeKt.coroutineScope(new TimelineHeartRate$fetchData$2(this, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Continuation<? super List<? extends AtrialFibrilWarn>> continuation) {
        TimelineHeartRate$fetchAtrialFibrilWarn$1 timelineHeartRate$fetchAtrialFibrilWarn$1;
        if (continuation instanceof TimelineHeartRate$fetchAtrialFibrilWarn$1) {
            timelineHeartRate$fetchAtrialFibrilWarn$1 = (TimelineHeartRate$fetchAtrialFibrilWarn$1) continuation;
            int i = timelineHeartRate$fetchAtrialFibrilWarn$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineHeartRate$fetchAtrialFibrilWarn$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineHeartRate$fetchAtrialFibrilWarn$1 = new TimelineHeartRate$fetchAtrialFibrilWarn$1(this, continuation);
            }
        }
        Object objC = timelineHeartRate$fetchAtrialFibrilWarn$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineHeartRate$fetchAtrialFibrilWarn$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            long jCurrentTimeMillis = System.currentTimeMillis();
            w45 w45Var = w45.a;
            long jD = w45Var.d(jCurrentTimeMillis);
            long jC = w45Var.c(jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setStartTime(jD);
            dataReadOption.setEndTime(jC);
            dataReadOption.setSortOrder(1);
            dataReadOption.setDataTable(1034);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            timelineHeartRate$fetchAtrialFibrilWarn$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            timelineHeartRate$fetchAtrialFibrilWarn$1.J$0 = jCurrentTimeMillis;
            timelineHeartRate$fetchAtrialFibrilWarn$1.J$1 = jD;
            timelineHeartRate$fetchAtrialFibrilWarn$1.J$2 = jC;
            timelineHeartRate$fetchAtrialFibrilWarn$1.label = 1;
            objC = qeh.c(sportHealthData, timelineHeartRate$fetchAtrialFibrilWarn$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        List<Object> listB = xhn.b((CommonBackBean) objC);
        Intrinsics.checkNotNull(listB, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.atrialfibril.AtrialFibrilWarn>");
        return listB;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Continuation<? super List<? extends HeartRateWarning>> continuation) {
        TimelineHeartRate$fetchHeartRateWarning$1 timelineHeartRate$fetchHeartRateWarning$1;
        if (continuation instanceof TimelineHeartRate$fetchHeartRateWarning$1) {
            timelineHeartRate$fetchHeartRateWarning$1 = (TimelineHeartRate$fetchHeartRateWarning$1) continuation;
            int i = timelineHeartRate$fetchHeartRateWarning$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineHeartRate$fetchHeartRateWarning$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineHeartRate$fetchHeartRateWarning$1 = new TimelineHeartRate$fetchHeartRateWarning$1(this, continuation);
            }
        }
        Object objC = timelineHeartRate$fetchHeartRateWarning$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineHeartRate$fetchHeartRateWarning$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            long jCurrentTimeMillis = System.currentTimeMillis();
            w45 w45Var = w45.a;
            long jD = w45Var.d(jCurrentTimeMillis);
            long jC = w45Var.c(jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setStartTime(jD);
            dataReadOption.setEndTime(jC);
            dataReadOption.setDataTable(1019);
            dataReadOption.setSortOrder(1);
            dataReadOption.setIsParse(2);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            timelineHeartRate$fetchHeartRateWarning$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            timelineHeartRate$fetchHeartRateWarning$1.J$0 = jCurrentTimeMillis;
            timelineHeartRate$fetchHeartRateWarning$1.J$1 = jD;
            timelineHeartRate$fetchHeartRateWarning$1.J$2 = jC;
            timelineHeartRate$fetchHeartRateWarning$1.label = 1;
            objC = qeh.c(sportHealthData, timelineHeartRate$fetchHeartRateWarning$1);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Intrinsics.checkNotNullExpressionValue(objC, "awaitOnce(...)");
        List<Object> listB = xhn.b((CommonBackBean) objC);
        Intrinsics.checkNotNull(listB, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.HeartRateWarning>");
        return listB;
    }
}
