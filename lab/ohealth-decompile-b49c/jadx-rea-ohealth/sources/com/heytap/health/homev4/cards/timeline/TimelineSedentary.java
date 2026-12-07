package com.heytap.health.homev4.cards.timeline;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.Sedentary;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.home.impl.R$drawable;
import com.heytap.health.home.impl.R$string;
import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.ce5;
import com.oplus.aiunit.vision.ejm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hhn;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.w45;
import com.oplus.aiunit.vision.xhn;
import com.oplus.aiunit.vision.xvh;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u000fJA\u0010\u0019\u001a\u00020\u00182\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/homev4/cards/timeline/TimelineSedentary;", "Lcom/heytap/health/homev4/cards/timeline/c;", "<init>", "()V", "", "startTime", "endTime", "", "continuousTime", "Lcom/oplus/aiunit/vision/hhn;", "e", "(JJI)Lcom/oplus/aiunit/vision/hhn;", "", "Lcom/heytap/databaseengine/model/Sedentary;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/ugn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "detailList", "startMin", "endMin", "targetMin", "", "nodes", "", "c", "(Ljava/util/List;IIILjava/util/List;)V", "minute", "", "d", "(I)Ljava/lang/String;", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimelineSedentary.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineSedentary.kt\ncom/heytap/health/homev4/cards/timeline/TimelineSedentary\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,179:1\n774#2:180\n865#2,2:181\n*S KotlinDebug\n*F\n+ 1 TimelineSedentary.kt\ncom/heytap/health/homev4/cards/timeline/TimelineSedentary\n*L\n28#1:180\n28#1:181,2\n*E\n"})
/* loaded from: classes10.dex */
public final class TimelineSedentary extends c {
    private final hhn e(long startTime, long endTime, int continuousTime) {
        ce5 ce5Var = new ce5(NodeType.CONTINUOUS_STEP, startTime, endTime);
        ce5Var.v(R$drawable.home_timeline_sedentary);
        ce5Var.u(R$drawable.home_timeline_sedentary_bg);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(w0h.j(R$string.home_timeline_sedentary_state_time), Arrays.copyOf(new Object[]{d(continuousTime)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        ce5Var.t(str);
        return ce5Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Continuation<? super List<Sedentary>> continuation) {
        TimelineSedentary$queryDayDetail$1 timelineSedentary$queryDayDetail$1;
        if (continuation instanceof TimelineSedentary$queryDayDetail$1) {
            timelineSedentary$queryDayDetail$1 = (TimelineSedentary$queryDayDetail$1) continuation;
            int i = timelineSedentary$queryDayDetail$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineSedentary$queryDayDetail$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineSedentary$queryDayDetail$1 = new TimelineSedentary$queryDayDetail$1(this, continuation);
            }
        }
        Object objC = timelineSedentary$queryDayDetail$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineSedentary$queryDayDetail$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            f2b.o("TimelineSedentary", "queryDayDetail start");
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jD = w45.a.d(jCurrentTimeMillis);
            DataReadOption dataReadOption = new DataReadOption();
            dataReadOption.setSsoid(bm.a().getSsoid());
            dataReadOption.setStartTime(jD);
            dataReadOption.setEndTime(jCurrentTimeMillis);
            dataReadOption.setDataTable(1069);
            dataReadOption.setReadSportMode(-2);
            dataReadOption.setIsParse(2);
            ocd<CommonBackBean> sportHealthData = SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption);
            Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
            timelineSedentary$queryDayDetail$1.L$0 = SpillingKt.nullOutSpilledVariable(dataReadOption);
            timelineSedentary$queryDayDetail$1.J$0 = jCurrentTimeMillis;
            timelineSedentary$queryDayDetail$1.J$1 = jD;
            timelineSedentary$queryDayDetail$1.label = 1;
            objC = qeh.c(sportHealthData, timelineSedentary$queryDayDetail$1);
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
        f2b.o("TimelineSedentary", "queryDayDetail end");
        List<Object> listB = xhn.b((CommonBackBean) objC);
        Intrinsics.checkNotNull(listB, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.Sedentary>");
        return listB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.heytap.health.homev4.cards.timeline.TimelineSedentary] */
    @Override // com.heytap.health.homev4.cards.timeline.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@NotNull Continuation<? super TimelineData> continuation) {
        TimelineSedentary$fetchData$1 timelineSedentary$fetchData$1;
        ArrayList arrayList;
        List list;
        if (continuation instanceof TimelineSedentary$fetchData$1) {
            timelineSedentary$fetchData$1 = (TimelineSedentary$fetchData$1) continuation;
            int i = timelineSedentary$fetchData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timelineSedentary$fetchData$1.label = i - Integer.MIN_VALUE;
            } else {
                timelineSedentary$fetchData$1 = new TimelineSedentary$fetchData$1(this, continuation);
            }
        }
        Object obj = timelineSedentary$fetchData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = timelineSedentary$fetchData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            timelineSedentary$fetchData$1.L$0 = arrayList2;
            timelineSedentary$fetchData$1.L$1 = arrayList3;
            timelineSedentary$fetchData$1.label = 1;
            Object objF = f(timelineSedentary$fetchData$1);
            if (objF == coroutine_suspended) {
                return coroutine_suspended;
            }
            arrayList = arrayList2;
            obj = objF;
            list = arrayList3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) timelineSedentary$fetchData$1.L$1;
            ?? r02 = (List) timelineSedentary$fetchData$1.L$0;
            ResultKt.throwOnFailure(obj);
            arrayList = r02;
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : (List) obj) {
            if (((Sedentary) obj2).getValue() == 1) {
                arrayList4.add(obj2);
            }
        }
        f2b.o("TimelineSedentary", "dayDetailList.size=" + arrayList4.size());
        SedentaryConfig sedentaryConfigD = ejm.a.d();
        c(arrayList4, sedentaryConfigD.getStartMinute(), sedentaryConfigD.getEndMinute(), sedentaryConfigD.getKeepTimeLeast(), arrayList);
        if (!arrayList.isEmpty()) {
            list.add(new xvh());
        }
        return new TimelineData(arrayList, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(@NotNull List<Sedentary> detailList, int startMin, int endMin, int targetMin, @NotNull List<hhn> nodes) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(detailList, "detailList");
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        Sedentary sedentary = (Sedentary) CollectionsKt.firstOrNull((List) detailList);
        Sedentary sedentary2 = (Sedentary) CollectionsKt.firstOrNull((List) detailList);
        int lastIndex = CollectionsKt.getLastIndex(detailList);
        if (lastIndex < 0) {
            return;
        }
        int i3 = 0;
        int i4 = 0;
        while (true) {
            Sedentary sedentary3 = detailList.get(i3);
            if (i3 > 0) {
                if (sedentary3.getStartTimestamp() - (sedentary2 != null ? sedentary2.getStartTimestamp() : 0L) <= 60000) {
                    int i5 = i4 + 1;
                    if (i5 < startMin || i3 != CollectionsKt.getLastIndex(detailList) || System.currentTimeMillis() - sedentary3.getEndTimestamp() < 60000 * endMin || i5 <= targetMin) {
                        i2 = i5;
                    } else {
                        i2 = i5;
                        nodes.add(e(sedentary != null ? sedentary.getStartTimestamp() : 0L, sedentary3.getEndTimestamp() - 1, i2));
                    }
                    i4 = i2;
                } else {
                    if (sedentary2 != null) {
                        i = 60000;
                        if (sedentary3.getStartTimestamp() - sedentary2.getStartTimestamp() > endMin * 60000) {
                            if (i4 > targetMin) {
                                nodes.add(e(sedentary != null ? sedentary.getStartTimestamp() : 0L, sedentary2.getEndTimestamp() - 1, i4));
                            }
                        }
                        sedentary = sedentary3;
                        i4 = 1;
                    } else {
                        i = 60000;
                    }
                    if (i4 >= startMin) {
                        i4++;
                        if (i3 == CollectionsKt.getLastIndex(detailList) && System.currentTimeMillis() - sedentary3.getEndTimestamp() >= endMin * i) {
                            nodes.add(e(sedentary != null ? sedentary.getStartTimestamp() : 0L, sedentary3.getEndTimestamp() - 1, i4));
                        }
                    } else {
                        sedentary = sedentary3;
                        i4 = 1;
                    }
                }
            }
            if (i3 == lastIndex) {
                return;
            }
            i3++;
            sedentary2 = sedentary3;
        }
    }

    public final String d(int minute) {
        if (minute < 60) {
            return w0h.m(com.heytap.health.health_base.R$string.health_base_minute, String.valueOf(minute));
        }
        int i = minute / 60;
        int i2 = minute % 60;
        return i2 <= 0 ? w0h.m(com.heytap.health.health_base.R$string.health_base_time_hour, String.valueOf(i)) : w0h.n(com.heytap.health.health_base.R$string.health_base_hour_minute, String.valueOf(i), String.valueOf(i2));
    }
}
