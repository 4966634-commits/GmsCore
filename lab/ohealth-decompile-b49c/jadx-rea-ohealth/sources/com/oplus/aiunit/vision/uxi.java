package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.day.SleepHistoryDayFragment;
import com.heytap.health.sleep.day.viewmodel.SleepDayControlModel;
import com.heytap.health.sleep.day.viewmodel.SleepDayViewModel;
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
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 W2\u00020\u0001:\u000204B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010 \u001a\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001d2\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010!J-\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0%2\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00102\u0006\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010.\u001a\u00020\u00102\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u001dH\u0002¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b.\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010>\u001a\u0004\b?\u0010@R\"\u0010\"\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010\u0015R\"\u0010#\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010B\u001a\u0004\bA\u0010D\"\u0004\bF\u0010\u0015R;\u0010K\u001a&\u0012\f\u0012\n G*\u0004\u0018\u00010,0, G*\u0012\u0012\f\u0012\n G*\u0004\u0018\u00010,0,\u0018\u00010\u001d0%8\u0006¢\u0006\f\n\u0004\b\u0011\u0010H\u001a\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010BR\"\u0010S\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR \u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0\u001d0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010U¨\u0006X"}, d2 = {"Lcom/oplus/aiunit/vision/uxi;", "", "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "fragment", "Lcom/heytap/health/sleep/day/viewmodel/SleepDayViewModel;", "sleepDayViewModel", "Lcom/heytap/health/sleep/day/viewmodel/SleepDayControlModel;", "sleepDayControlModel", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyConfigBean", "Lcom/oplus/aiunit/vision/uxi$b;", "listener", "<init>", "(Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;Lcom/heytap/health/sleep/day/viewmodel/SleepDayViewModel;Lcom/heytap/health/sleep/day/viewmodel/SleepDayControlModel;Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;Lcom/oplus/aiunit/vision/uxi$b;)V", "", "defaultTime", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/Long;)V", "timestamp", "c", "(J)V", "curTime", "", "rangeDay", "j", "(JI)V", "n", "()V", "", "allDataList", "currentItem", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/List;I)V", "borderStartTime", "borderEndTime", "curSelectTime", "", "e", "(JJJ)Ljava/util/List;", "startTime", "endTime", "k", "(JJ)V", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "sleepDayBeanList", "d", "(Ljava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "getFragment", "()Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "b", "Lcom/heytap/health/sleep/day/viewmodel/SleepDayViewModel;", "getSleepDayViewModel", "()Lcom/heytap/health/sleep/day/viewmodel/SleepDayViewModel;", "Lcom/heytap/health/sleep/day/viewmodel/SleepDayControlModel;", "getSleepDayControlModel", "()Lcom/heytap/health/sleep/day/viewmodel/SleepDayControlModel;", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "getFamilyConfigBean", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "Lcom/oplus/aiunit/vision/uxi$b;", "getListener", "()Lcom/oplus/aiunit/vision/uxi$b;", "f", "J", "g", "()J", "setBorderStartTime", "setBorderEndTime", "kotlin.jvm.PlatformType", "Ljava/util/List;", "getDataCacheList", "()Ljava/util/List;", "dataCacheList", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "curSelectDayTime", "I", "getCurrentItemIndex", "()I", "setCurrentItemIndex", "(I)V", "currentItemIndex", "Landroidx/lifecycle/Observer;", "Landroidx/lifecycle/Observer;", "sleepDataListObserver", CmcdData.STREAM_TYPE_LIVE, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class uxi {
    public static final int m = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SleepHistoryDayFragment fragment;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final SleepDayViewModel sleepDayViewModel;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final SleepDayControlModel sleepDayControlModel;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final FamilyMoreDataDetailConfigBean familyConfigBean;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final b listener;

    /* renamed from: f, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: g, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: h, reason: from kotlin metadata */
    public final List<SleepDayBean> dataCacheList;

    /* renamed from: i, reason: from kotlin metadata */
    public long curSelectDayTime;

    /* renamed from: j, reason: from kotlin metadata */
    public int currentItemIndex;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Observer<List<SleepDayBean>> sleepDataListObserver;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/uxi$b;", "", "", "", "allDataList", "", "currentItem", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;I)V", "", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "dataList", "", "needRefreshView", "curData", "d", "(Ljava/util/List;ZLcom/heytap/health/sleep/bean/SleepDayBean;)V", "c", "(Lcom/heytap/health/sleep/bean/SleepDayBean;)V", "timestamp", "b", "(JI)V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(@NotNull List<Long> allDataList, int currentItem);

        void b(long timestamp, int currentItem);

        void c(@NotNull SleepDayBean curData);

        void d(@NotNull List<SleepDayBean> dataList, boolean needRefreshView, @Nullable SleepDayBean curData);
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

    public uxi(@NotNull SleepHistoryDayFragment fragment, @NotNull SleepDayViewModel sleepDayViewModel, @NotNull SleepDayControlModel sleepDayControlModel, @Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean, @NotNull b listener) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(sleepDayViewModel, "sleepDayViewModel");
        Intrinsics.checkNotNullParameter(sleepDayControlModel, "sleepDayControlModel");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.fragment = fragment;
        this.sleepDayViewModel = sleepDayViewModel;
        this.sleepDayControlModel = sleepDayControlModel;
        this.familyConfigBean = familyMoreDataDetailConfigBean;
        this.listener = listener;
        this.dataCacheList = Collections.synchronizedList(new ArrayList());
        this.sleepDataListObserver = new Observer() { // from class: com.oplus.aiunit.vision.txi
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                uxi.l(this.i, (List) obj);
            }
        };
    }

    public static final Unit i(uxi uxiVar, Long l, List list) {
        if (bwa.a(list)) {
            uxiVar.n();
        } else {
            wv8 wv8Var = wv8.a;
            long jF = wv8Var.f(((SleepDataStat) list.get(0)).getDate());
            long jF2 = wv8Var.f(((SleepDataStat) list.get(list.size() - 1)).getDate());
            f2b.o("SleepDataLoadUtils", "fetchLastDataTime firstDataTime:" + jF + " ,lastDataTime:" + jF2);
            long jF3 = wv8Var.f(wv8Var.d(wv8Var.n(System.currentTimeMillis())));
            uxiVar.sleepDayControlModel.u(jF);
            uxiVar.sleepDayControlModel.t(jF3);
            uxiVar.borderStartTime = jF;
            uxiVar.borderEndTime = jF3;
            if (l != null) {
                jF2 = l.longValue();
            }
            uxiVar.m(uxiVar.e(jF, jF3, jF2), uxiVar.currentItemIndex);
        }
        return Unit.INSTANCE;
    }

    public static final void l(uxi uxiVar, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f2b.o("SleepDataLoadUtils", "getSleepDayList size:" + it.size());
        uxiVar.d(it);
    }

    public final void c(long timestamp) {
        int iM = (int) wv8.a.m(this.borderStartTime, timestamp);
        this.currentItemIndex = iM;
        this.listener.b(timestamp, iM);
    }

    public final void d(List<? extends SleepDayBean> sleepDayBeanList) {
        SleepDayBean sleepDayBean;
        List<? extends SleepDayBean> list = sleepDayBeanList;
        int size = list.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                sleepDayBean = null;
                break;
            }
            sleepDayBean = sleepDayBeanList.get(i);
            f2b.o("SleepDataLoadUtils", "callBackDataList curSelectDayTime:" + this.curSelectDayTime + " ,timestamp:" + sleepDayBean.getTimestamp());
            if (this.curSelectDayTime == sleepDayBean.getTimestamp()) {
                z = true;
                break;
            }
            i++;
        }
        this.dataCacheList.clear();
        this.dataCacheList.addAll(list);
        if (z) {
            b bVar = this.listener;
            Intrinsics.checkNotNull(sleepDayBean);
            bVar.c(sleepDayBean);
        }
        b bVar2 = this.listener;
        List<SleepDayBean> dataCacheList = this.dataCacheList;
        Intrinsics.checkNotNullExpressionValue(dataCacheList, "dataCacheList");
        bVar2.d(dataCacheList, z, sleepDayBean);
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
        this.currentItemIndex = (int) wv8Var.m(borderStartTime, curSelectTime);
        f2b.o("SleepDataLoadUtils", "borderStartTime:" + wv8Var.q(borderStartTime, "yyy-MM-dd HH:mm") + " ,borderEndTime:" + wv8Var.q(borderEndTime, "yyy-MM-dd HH:mm") + " ,daysNum:" + jM + " ,currentItemIndex:" + this.currentItemIndex);
        f2b.c("SleepDataLoadUtils", "getAllDataList time");
        return arrayList;
    }

    /* renamed from: f, reason: from getter */
    public final long getBorderEndTime() {
        return this.borderEndTime;
    }

    /* renamed from: g, reason: from getter */
    public final long getBorderStartTime() {
        return this.borderStartTime;
    }

    public final void h(@Nullable final Long defaultTime) {
        this.sleepDayViewModel.A().observe(this.fragment, new c(new Function1() { // from class: com.oplus.aiunit.vision.sxi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return uxi.i(this.i, defaultTime, (List) obj);
            }
        }));
        this.sleepDayViewModel.B().observe(this.fragment, this.sleepDataListObserver);
        if (System.currentTimeMillis() < SlicePageUtil.CHART_DETAILS_SLEEP_START_TIME) {
            n();
        } else {
            this.sleepDayViewModel.D(SlicePageUtil.CHART_DETAILS_START_TIME, wv8.a.n(System.currentTimeMillis()));
        }
    }

    public final void j(long curTime, int rangeDay) {
        f2b.o("SleepDataLoadUtils", "loadData:" + wv8.a.x(curTime, "yyyy-MM-dd HH:mm:ss"));
        this.curSelectDayTime = curTime;
        int size = this.dataCacheList.size();
        for (int i = 0; i < size; i++) {
            SleepDayBean sleepDayBean = this.dataCacheList.get(i);
            if (sleepDayBean.getTimestamp() == curTime) {
                f2b.o("SleepDataLoadUtils", "cache has data");
                b bVar = this.listener;
                Intrinsics.checkNotNull(sleepDayBean);
                bVar.c(sleepDayBean);
                return;
            }
        }
        long j = (rangeDay / 2) * 86400000;
        k(curTime - j, curTime + j);
    }

    public final void k(long startTime, long endTime) {
        long j = this.borderStartTime;
        if (endTime < j) {
            f2b.o("SleepDataLoadUtils", "end of start time");
            return;
        }
        long j2 = this.borderEndTime;
        if (1 <= j2 && j2 < startTime) {
            f2b.o("SleepDataLoadUtils", "end time end");
            return;
        }
        if (startTime < j) {
            startTime = j;
        }
        if (1 <= j2 && j2 < endTime) {
            endTime = j2;
        }
        wv8 wv8Var = wv8.a;
        f2b.o("SleepDataLoadUtils", "loading borderStartTime:" + wv8Var.q(j, "yyy-MM-dd HH:mm") + ", borderEndTime:" + wv8Var.q(this.borderEndTime, "yyy-MM-dd HH:mm") + ", sendStartTimestamp:" + wv8Var.q(startTime, "yyy-MM-dd HH:mm") + ", sendEndTimestamp:" + wv8Var.q(endTime, "yyy-MM-dd HH:mm"));
        this.sleepDayViewModel.F(wv8Var.o(startTime), wv8Var.n(endTime), true, this.familyConfigBean != null);
    }

    public final void m(List<Long> allDataList, int currentItem) {
        f2b.o("SleepDataLoadUtils", "allDataList:" + allDataList.size() + " ,currentItemIndex:" + currentItem);
        this.listener.a(allDataList, currentItem);
    }

    public final void n() {
        f2b.o("SleepDataLoadUtils", "updateChartEmptyData");
        long jB = wv8.a.b(System.currentTimeMillis());
        m(e(jB, jB, jB), this.currentItemIndex);
    }
}
