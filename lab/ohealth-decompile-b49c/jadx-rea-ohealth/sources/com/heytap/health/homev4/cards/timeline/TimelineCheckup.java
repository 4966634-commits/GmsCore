package com.heytap.health.homev4.cards.timeline;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.health.cardiovascular.CardiovascularService;
import com.heytap.health.home.impl.R$drawable;
import com.heytap.health.home.impl.R$string;
import com.heytap.health.homev4.cards.timeline.TimelineCheckup;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ce5;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.t53;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.w45;
import com.oplus.aiunit.vision.xhn;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082@¢\u0006\u0004\b\t\u0010\u0006R\u001b\u0010\u000e\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/TimelineCheckup;", "Lcom/heytap/health/homev4/cards/timeline/c;", "<init>", "()V", "Lcom/oplus/aiunit/vision/ugn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/databaseengine/model/AssessmentRecord;", "j", "Lcom/heytap/health/health/cardiovascular/CardiovascularService;", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/health/cardiovascular/CardiovascularService;", "cardiovascularService", "b", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class TimelineCheckup extends c {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy cardiovascularService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.sgn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TimelineCheckup.f();
        }
    });

    public static final CardiovascularService f() {
        Object objNavigation = u1.c().a("/cardiovascular/CardiovascularService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.health.cardiovascular.CardiovascularService");
        return (CardiovascularService) objNavigation;
    }

    public static final Unit g() {
        u1.c().a("/cardiovascular/CardiovascularRecordsActivity").navigation();
        return Unit.INSTANCE;
    }

    public static final Unit h(TimelineCheckup timelineCheckup, AssessmentRecord assessmentRecord) {
        timelineCheckup.i().k0(assessmentRecord);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // com.heytap.health.homev4.cards.timeline.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super TimelineData> continuation) {
        TimelineCheckup$fetchData$1 timelineCheckup$fetchData$1;
        List list;
        List list2;
        if (continuation instanceof TimelineCheckup$fetchData$1) {
            timelineCheckup$fetchData$1 = (TimelineCheckup$fetchData$1) continuation;
            int i = timelineCheckup$fetchData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineCheckup$fetchData$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineCheckup$fetchData$1 = new TimelineCheckup$fetchData$1(this, continuation);
            }
        }
        Object obj = timelineCheckup$fetchData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineCheckup$fetchData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            timelineCheckup$fetchData$1.L$0 = arrayList;
            timelineCheckup$fetchData$1.L$1 = arrayList2;
            timelineCheckup$fetchData$1.label = 1;
            Object objJ = j(timelineCheckup$fetchData$1);
            if (objJ == coroutine_suspended) {
                return coroutine_suspended;
            }
            list = arrayList;
            obj = objJ;
            list2 = arrayList2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) timelineCheckup$fetchData$1.L$1;
            list = (List) timelineCheckup$fetchData$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.qgn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimelineCheckup.g();
            }
        };
        boolean z = false;
        for (final AssessmentRecord assessmentRecord : (List) obj) {
            Integer version = assessmentRecord.getVersion();
            if ((version != null ? version.intValue() : 0) >= 2) {
                ce5 ce5Var = new ce5(NodeType.CHECKUP, assessmentRecord.getEndTimestamp(), 0L, 4, null);
                ce5Var.v(R$drawable.home_timeline_checkup);
                if (i().H3(assessmentRecord)) {
                    ce5Var.t(w0h.j(R$string.home_tl_checkup_abnormal));
                    z = true;
                } else {
                    ce5Var.t(w0h.j(R$string.home_tl_checkup_no_abnormal));
                }
                ce5Var.w(new Function0() { // from class: com.oplus.aiunit.vision.rgn
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimelineCheckup.h(this.i, assessmentRecord);
                    }
                });
                list.add(ce5Var);
            }
        }
        if (z) {
            list2.add(new t53(function0));
        }
        f2b.c("TimelineCheckup", "checkup nodes result > " + list);
        f2b.c("TimelineCheckup", "checkup tags result > " + list2);
        return new TimelineData(list, list2);
    }

    public final CardiovascularService i() {
        return (CardiovascularService) this.cardiovascularService.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Continuation<? super List<? extends AssessmentRecord>> continuation) {
        TimelineCheckup$queryCardiovascularData$1 timelineCheckup$queryCardiovascularData$1;
        if (continuation instanceof TimelineCheckup$queryCardiovascularData$1) {
            timelineCheckup$queryCardiovascularData$1 = (TimelineCheckup$queryCardiovascularData$1) continuation;
            int i = timelineCheckup$queryCardiovascularData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineCheckup$queryCardiovascularData$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineCheckup$queryCardiovascularData$1 = new TimelineCheckup$queryCardiovascularData$1(this, continuation);
            }
        }
        Object objC = timelineCheckup$queryCardiovascularData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineCheckup$queryCardiovascularData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jD = w45.a.d(jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setStartTime(jD);
            dataReadOption.setEndTime(jCurrentTimeMillis);
            dataReadOption.setDataTable(1051);
            dataReadOption.setSortOrder(1);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            timelineCheckup$queryCardiovascularData$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            timelineCheckup$queryCardiovascularData$1.J$0 = jCurrentTimeMillis;
            timelineCheckup$queryCardiovascularData$1.J$1 = jD;
            timelineCheckup$queryCardiovascularData$1.label = 1;
            objC = qeh.c(sportHealthData, timelineCheckup$queryCardiovascularData$1);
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
        Intrinsics.checkNotNull(listB, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.AssessmentRecord>");
        return listB;
    }
}
