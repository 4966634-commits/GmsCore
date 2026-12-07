package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.hrv.hrv.HrvDayFragment;
import com.heytap.health.hrv.hrv.model.HrvDayControlModel;
import com.heytap.health.hrv.hrv.model.HrvDayViewModel;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u000204B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010 \u001a\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001d2\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010!J-\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0%2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010.\u001a\u00020\u00102\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0%H\u0002¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010>\u001a\u0004\b?\u0010@R\"\u0010\"\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010\u0015R\"\u0010#\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010B\u001a\u0004\bF\u0010D\"\u0004\bG\u0010\u0015R8\u0010K\u001a&\u0012\f\u0012\n H*\u0004\u0018\u00010,0, H*\u0012\u0012\f\u0012\n H*\u0004\u0018\u00010,0,\u0018\u00010\u001d0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010BR\"\u0010R\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR \u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0%0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010T¨\u0006V"}, d2 = {"Lcom/oplus/aiunit/vision/dj9;", "", "Lcom/heytap/health/hrv/hrv/HrvDayFragment;", "fragment", "Lcom/heytap/health/hrv/hrv/model/HrvDayViewModel;", "dayViewModel", "Lcom/heytap/health/hrv/hrv/model/HrvDayControlModel;", "hrvDayControlModel", "Lcom/oplus/aiunit/vision/dj9$b;", "listener", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "<init>", "(Lcom/heytap/health/hrv/hrv/HrvDayFragment;Lcom/heytap/health/hrv/hrv/model/HrvDayViewModel;Lcom/heytap/health/hrv/hrv/model/HrvDayControlModel;Lcom/oplus/aiunit/vision/dj9$b;Lcom/heytap/health/hrv/hrv/util/HrvDataType;)V", "", "defaultTime", "", "g", "(Ljava/lang/Long;Lcom/heytap/health/hrv/hrv/util/HrvDataType;)V", "timestamp", "c", "(J)V", "curTime", "", "rangeDay", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JI)V", CmcdData.STREAM_TYPE_LIVE, "()V", "", "allDataList", "currentItem", "k", "(Ljava/util/List;I)V", "borderStartTime", "borderEndTime", "curSelectTime", "", "e", "(JJJ)Ljava/util/List;", "startTime", "endTime", "j", "(JJ)V", "Lcom/oplus/aiunit/vision/gj9;", "sleepHRDayBeanList", "d", "(Ljava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/hrv/hrv/HrvDayFragment;", "getFragment", "()Lcom/heytap/health/hrv/hrv/HrvDayFragment;", "b", "Lcom/heytap/health/hrv/hrv/model/HrvDayViewModel;", "getDayViewModel", "()Lcom/heytap/health/hrv/hrv/model/HrvDayViewModel;", "Lcom/heytap/health/hrv/hrv/model/HrvDayControlModel;", "getHrvDayControlModel", "()Lcom/heytap/health/hrv/hrv/model/HrvDayControlModel;", "Lcom/oplus/aiunit/vision/dj9$b;", "getListener", "()Lcom/oplus/aiunit/vision/dj9$b;", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "getHrvDataType", "()Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "f", "J", "getBorderStartTime", "()J", "setBorderStartTime", "getBorderEndTime", "setBorderEndTime", "kotlin.jvm.PlatformType", CmcdData.STREAMING_FORMAT_HLS, "Ljava/util/List;", "dataCacheList", "curSelectDayTime", "I", "getCurrentItemIndex", "()I", "setCurrentItemIndex", "(I)V", "currentItemIndex", "Landroidx/lifecycle/Observer;", "Landroidx/lifecycle/Observer;", "hrvDataListObserver", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class dj9 {
    public static final int m = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final HrvDayFragment fragment;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final HrvDayViewModel dayViewModel;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final HrvDayControlModel hrvDayControlModel;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final b listener;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final HrvDataType hrvDataType;

    /* renamed from: f, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: g, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: h, reason: from kotlin metadata */
    public final List<SleepHeartRateDayBean> dataCacheList;

    /* renamed from: i, reason: from kotlin metadata */
    public long curSelectDayTime;

    /* renamed from: j, reason: from kotlin metadata */
    public int currentItemIndex;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Observer<List<SleepHeartRateDayBean>> hrvDataListObserver;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/dj9$b;", "", "", "", "allDataList", "", "currentItem", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;I)V", "", "Lcom/oplus/aiunit/vision/gj9;", "dataList", "", "needRefreshView", "curData", "c", "(Ljava/util/List;ZLcom/oplus/aiunit/vision/gj9;)V", "d", "(Lcom/oplus/aiunit/vision/gj9;)V", "timestamp", "b", "(JI)V", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@NotNull List<Long> allDataList, int currentItem);

        void b(long timestamp, int currentItem);

        void c(@NotNull List<SleepHeartRateDayBean> dataList, boolean needRefreshView, @Nullable SleepHeartRateDayBean curData);

        void d(@NotNull SleepHeartRateDayBean curData);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public dj9(@NotNull HrvDayFragment fragment, @NotNull HrvDayViewModel dayViewModel, @NotNull HrvDayControlModel hrvDayControlModel, @NotNull b listener, @NotNull HrvDataType hrvDataType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(dayViewModel, "dayViewModel");
        Intrinsics.checkNotNullParameter(hrvDayControlModel, "hrvDayControlModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        this.fragment = fragment;
        this.dayViewModel = dayViewModel;
        this.hrvDayControlModel = hrvDayControlModel;
        this.listener = listener;
        this.hrvDataType = hrvDataType;
        this.dataCacheList = Collections.synchronizedList(new ArrayList());
        this.hrvDataListObserver = new Observer() { // from class: com.oplus.aiunit.vision.bj9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                dj9.f(this.i, (List) obj);
            }
        };
    }

    public static final void f(dj9 dj9Var, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("HrvDataLoadUtils", "getHrvDayList size:" + it.size());
        dj9Var.d(it);
    }

    public static final Unit h(dj9 dj9Var, Long l, List list) {
        if (bwa.a(list)) {
            dj9Var.l();
        } else {
            wv8 wv8Var = wv8.a;
            long jF = wv8Var.f(((PhysicalMentalStat) list.get(0)).getDate());
            long jF2 = wv8Var.f(((PhysicalMentalStat) list.get(list.size() - 1)).getDate());
            f2b.o("HrvDataLoadUtils", "fetchLastDataTime firstDataTime:" + jF + " ,lastDataTime:" + jF2);
            long jB = wv8Var.b(System.currentTimeMillis());
            dj9Var.hrvDayControlModel.u(jF);
            dj9Var.hrvDayControlModel.t(jB);
            dj9Var.borderStartTime = jF;
            dj9Var.borderEndTime = jB;
            if (l != null) {
                jF2 = l.longValue();
            }
            dj9Var.k(dj9Var.e(jF, jB, jF2), dj9Var.currentItemIndex);
        }
        return Unit.INSTANCE;
    }

    public final void c(long timestamp) {
        int iM = (int) wv8.a.m(this.borderStartTime, timestamp);
        this.currentItemIndex = iM;
        this.listener.b(timestamp, iM);
    }

    public final void d(List<SleepHeartRateDayBean> sleepHRDayBeanList) {
        SleepHeartRateDayBean sleepHeartRateDayBean;
        List<SleepHeartRateDayBean> list = sleepHRDayBeanList;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                sleepHeartRateDayBean = null;
                break;
            }
            sleepHeartRateDayBean = sleepHRDayBeanList.get(i);
            f2b.o("HrvDataLoadUtils", "callBackDataList curSelectDayTime:" + this.curSelectDayTime + " ,timestamp:" + sleepHeartRateDayBean.getCurDayMinTimestamp());
            if (this.curSelectDayTime == sleepHeartRateDayBean.getCurDayMinTimestamp()) {
                z = true;
                break;
            }
            i++;
        }
        this.dataCacheList.clear();
        this.dataCacheList.addAll(list);
        if (z) {
            b bVar = this.listener;
            Intrinsics.checkNotNull(sleepHeartRateDayBean);
            bVar.d(sleepHeartRateDayBean);
        }
        b bVar2 = this.listener;
        List<SleepHeartRateDayBean> dataCacheList = this.dataCacheList;
        Intrinsics.checkNotNullExpressionValue(dataCacheList, "dataCacheList");
        bVar2.c(dataCacheList, z, sleepHeartRateDayBean);
    }

    public final List<Long> e(long borderStartTime, long borderEndTime, long curSelectTime) {
        this.borderStartTime = borderStartTime;
        this.borderEndTime = borderEndTime;
        long jM = wv8.a.m(borderStartTime, borderEndTime);
        ArrayList arrayList = new ArrayList();
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(borderStartTime), zoneIdSystemDefault);
        long j = 0;
        if (0 <= jM) {
            while (true) {
                arrayList.add(Long.valueOf(LocalDateTime.of(localDateTimeOfInstant.toLocalDate().plusDays(j), LocalTime.MIN).atZone(zoneIdSystemDefault).toInstant().toEpochMilli()));
                if (j == jM) {
                    break;
                }
                j++;
            }
        }
        wv8 wv8Var = wv8.a;
        int iM = (int) wv8Var.m(borderStartTime, curSelectTime);
        this.currentItemIndex = iM;
        if (iM >= arrayList.size()) {
            this.currentItemIndex = arrayList.size() - 1;
        }
        f2b.o("HrvDataLoadUtils", "borderStartTime:" + wv8Var.q(borderStartTime, "yyy-MM-dd HH:mm") + " ,borderEndTime:" + wv8Var.q(borderEndTime, "yyy-MM-dd HH:mm") + " ,daysNum:" + jM + " ,currentItemIndex:" + this.currentItemIndex);
        f2b.c("HrvDataLoadUtils", "getAllDataList time");
        return arrayList;
    }

    public final void g(@Nullable final Long defaultTime, @NotNull HrvDataType hrvDataType) {
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        this.dayViewModel.u().observe(this.fragment, new c(new Function1() { // from class: com.oplus.aiunit.vision.cj9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return dj9.h(this.i, defaultTime, (List) obj);
            }
        }));
        this.dayViewModel.t().observe(this.fragment, this.hrvDataListObserver);
        if (System.currentTimeMillis() < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            l();
        } else {
            this.dayViewModel.v(hrvDataType);
        }
    }

    public final void i(long curTime, int rangeDay) {
        this.curSelectDayTime = curTime;
        int size = this.dataCacheList.size();
        for (int i = 0; i < size; i++) {
            SleepHeartRateDayBean sleepHeartRateDayBean = this.dataCacheList.get(i);
            if (sleepHeartRateDayBean.getCurDayMinTimestamp() == curTime) {
                f2b.o("HrvDataLoadUtils", "cache has data");
                b bVar = this.listener;
                Intrinsics.checkNotNull(sleepHeartRateDayBean);
                bVar.d(sleepHeartRateDayBean);
                return;
            }
        }
        long j = (rangeDay / 2) * 86400000;
        j(curTime - j, curTime + j);
    }

    public final void j(long startTime, long endTime) {
        long j = this.borderStartTime;
        if (endTime < j) {
            f2b.o("HrvDataLoadUtils", "end of start time");
            return;
        }
        long j2 = this.borderEndTime;
        if (1 <= j2 && j2 < startTime) {
            f2b.o("HrvDataLoadUtils", "end time end");
            return;
        }
        if (startTime < j) {
            startTime = j;
        }
        if (1 <= j2 && j2 < endTime) {
            endTime = j2;
        }
        wv8 wv8Var = wv8.a;
        f2b.o("HrvDataLoadUtils", "loading borderStartTime:" + wv8Var.q(j, "yyy-MM-dd HH:mm") + ", borderEndTime:" + wv8Var.q(this.borderEndTime, "yyy-MM-dd HH:mm") + ", sendStartTimestamp:" + wv8Var.q(startTime, "yyy-MM-dd HH:mm") + ", sendEndTimestamp:" + wv8Var.q(endTime, "yyy-MM-dd HH:mm"));
        this.dayViewModel.s(wv8Var.o(startTime), wv8Var.n(endTime), this.hrvDataType);
    }

    public final void k(List<Long> allDataList, int currentItem) {
        f2b.o("HrvDataLoadUtils", "allDataList:" + allDataList.size() + " ,currentItemIndex:" + currentItem);
        this.listener.a(allDataList, currentItem);
    }

    public final void l() {
        f2b.o("HrvDataLoadUtils", "updateChartEmptyData");
        long jB = wv8.a.b(System.currentTimeMillis());
        k(e(jB, jB, jB), this.currentItemIndex);
    }
}
