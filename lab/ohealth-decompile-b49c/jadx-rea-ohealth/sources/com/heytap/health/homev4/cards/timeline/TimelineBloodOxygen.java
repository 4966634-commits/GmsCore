package com.heytap.health.homev4.cards.timeline;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.Spo2Warning;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.home.impl.R$drawable;
import com.heytap.health.home.impl.R$string;
import com.heytap.health.homev4.cards.timeline.TimelineBloodOxygen;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ce5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jt1;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.w45;
import com.oplus.aiunit.vision.xhn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082@¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/TimelineBloodOxygen;", "Lcom/heytap/health/homev4/cards/timeline/c;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ugn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/databaseengine/model/Spo2Warning;", "e", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TimelineBloodOxygen extends c {
    public static final Unit d() {
        u1.c().a("/bloodoxygen/BloodOxygenHistoryActivity").navigation();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.health.homev4.cards.timeline.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super TimelineData> continuation) {
        TimelineBloodOxygen$fetchData$1 timelineBloodOxygen$fetchData$1;
        List list;
        List list2;
        if (continuation instanceof TimelineBloodOxygen$fetchData$1) {
            timelineBloodOxygen$fetchData$1 = (TimelineBloodOxygen$fetchData$1) continuation;
            int i = timelineBloodOxygen$fetchData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineBloodOxygen$fetchData$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineBloodOxygen$fetchData$1 = new TimelineBloodOxygen$fetchData$1(this, continuation);
            }
        }
        Object obj = timelineBloodOxygen$fetchData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineBloodOxygen$fetchData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            timelineBloodOxygen$fetchData$1.L$0 = arrayList;
            timelineBloodOxygen$fetchData$1.L$1 = arrayList2;
            timelineBloodOxygen$fetchData$1.label = 1;
            Object objE = e(timelineBloodOxygen$fetchData$1);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            obj = objE;
            list2 = arrayList2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) timelineBloodOxygen$fetchData$1.L$1;
            list = (List) timelineBloodOxygen$fetchData$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Function0<Unit> function0 = new Function0() { // from class: com.oplus.aiunit.vision.ign
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimelineBloodOxygen.d();
            }
        };
        boolean z = false;
        for (Spo2Warning spo2Warning : (List) obj) {
            ce5 ce5Var = new ce5(NodeType.BLOOD_OXYGEN, spo2Warning.getStartTimestamp(), 0L, 4, null);
            ce5Var.v(R$drawable.home_timeline_blood_oxygen);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(w0h.j(R$string.home_blood_oxygen_low_value), Arrays.copyOf(new Object[]{spo2Warning.getLowestValue() + "%", spo2Warning.getHighestValue() + "%"}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ce5Var.t(str);
            ce5Var.w(function0);
            list.add(ce5Var);
            z = true;
        }
        if (z) {
            list2.add(new jt1(function0));
        }
        f2b.c("TimelineOxygen", "oxygen nodes result > " + list);
        f2b.c("TimelineOxygen", "oxygen tags result > " + list2);
        return new TimelineData(list, list2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Continuation<? super List<? extends Spo2Warning>> continuation) {
        TimelineBloodOxygen$fetchSpo2Warning$1 timelineBloodOxygen$fetchSpo2Warning$1;
        if (continuation instanceof TimelineBloodOxygen$fetchSpo2Warning$1) {
            timelineBloodOxygen$fetchSpo2Warning$1 = (TimelineBloodOxygen$fetchSpo2Warning$1) continuation;
            int i = timelineBloodOxygen$fetchSpo2Warning$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineBloodOxygen$fetchSpo2Warning$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineBloodOxygen$fetchSpo2Warning$1 = new TimelineBloodOxygen$fetchSpo2Warning$1(this, continuation);
            }
        }
        Object objC = timelineBloodOxygen$fetchSpo2Warning$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineBloodOxygen$fetchSpo2Warning$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            long jCurrentTimeMillis = System.currentTimeMillis();
            w45 w45Var = w45.a;
            long jD = w45Var.d(jCurrentTimeMillis);
            long jC = w45Var.c(jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setDataTable(1050);
            dataReadOption.setStartTime(jD);
            dataReadOption.setEndTime(jC);
            dataReadOption.setSortOrder(1);
            dataReadOption.setIsParse(2);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            timelineBloodOxygen$fetchSpo2Warning$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            timelineBloodOxygen$fetchSpo2Warning$1.J$0 = jCurrentTimeMillis;
            timelineBloodOxygen$fetchSpo2Warning$1.J$1 = jD;
            timelineBloodOxygen$fetchSpo2Warning$1.J$2 = jC;
            timelineBloodOxygen$fetchSpo2Warning$1.label = 1;
            objC = qeh.c(sportHealthData, timelineBloodOxygen$fetchSpo2Warning$1);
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
        Intrinsics.checkNotNull(listB, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.Spo2Warning>");
        return listB;
    }
}
