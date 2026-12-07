package com.heytap.health.sleep.month.viewmodel;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.sleep.month.viewmodel.SleepMonthViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.kwi;
import com.oplus.aiunit.vision.ufj;
import com.oplus.aiunit.vision.v7j;
import com.oplus.aiunit.vision.w7j;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR(\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010*\u001a\b\u0012\u0004\u0012\u00020&0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\"\"\u0004\b)\u0010$¨\u0006-"}, d2 = {"Lcom/heytap/health/sleep/month/viewmodel/SleepMonthViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", "startTime", "endTime", "", "sortOrder", "", "ssoid", "", CmcdData.STREAMING_FORMAT_SS, "(JJILjava/lang/String;)V", "chartLowestVisibleTime", "chartHighestVisibleTime", "", "Lcom/heytap/databaseengine/model/SleepDataStat;", "sleepDataStatList", TtmlNode.TAG_P, "(JJLjava/util/List;)V", "Lcom/oplus/aiunit/vision/v7j;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/v7j;", "sleepMonthDataRepository", "Lcom/oplus/aiunit/vision/w7j;", "j", "Lcom/oplus/aiunit/vision/w7j;", "transform", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/oplus/aiunit/vision/kwi;", "k", "Lcom/heytap/health/base/livedata/OLiveData;", "t", "()Lcom/heytap/health/base/livedata/OLiveData;", "setChartObservable", "(Lcom/heytap/health/base/livedata/OLiveData;)V", "chartObservable", "Lcom/oplus/aiunit/vision/ufj;", CmcdData.STREAM_TYPE_LIVE, "u", "setSleepAverageDataObservable", "sleepAverageDataObservable", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepMonthViewModel extends ViewModel {
    public static final int n = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public v7j sleepMonthDataRepository = new v7j(null, 1, null);

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public w7j transform = new w7j();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public OLiveData<kwi> chartObservable = new OLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public OLiveData<ufj> sleepAverageDataObservable = new OLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final kwi apply(List<SleepDataStat> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.c("SleepMonthViewModel", "map:" + it.size());
            return SleepMonthViewModel.this.transform.a(it);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T, R> implements g98 {
        public static final c<T, R> i = new c<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final kwi apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.o("SleepMonthViewModel", "fetchSleepHistoryStatData error:" + it.getMessage());
            return new kwi(new ArrayList(), true, 0L, 0L);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(kwi it) {
            Intrinsics.checkNotNullParameter(it, "it");
            SleepMonthViewModel.this.t().postValue(it);
        }
    }

    public static final void r(SleepMonthViewModel sleepMonthViewModel, long j, long j2, List list) {
        sleepMonthViewModel.sleepAverageDataObservable.postValue(sleepMonthViewModel.transform.c(j, j2, list));
    }

    public final void p(final long chartLowestVisibleTime, final long chartHighestVisibleTime, @NotNull final List<? extends SleepDataStat> sleepDataStatList) {
        Intrinsics.checkNotNullParameter(sleepDataStatList, "sleepDataStatList");
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.x7j
            @Override // java.lang.Runnable
            public final void run() {
                SleepMonthViewModel.r(this.i, chartLowestVisibleTime, chartHighestVisibleTime, sleepDataStatList);
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public final void s(long startTime, long endTime, int sortOrder, @Nullable String ssoid) {
        if (ssoid != null) {
            this.sleepMonthDataRepository.b(ssoid);
        }
        this.sleepMonthDataRepository.a(4, startTime, endTime, sortOrder).e0(new b()).n0(c.i).d(new d());
    }

    @NotNull
    public final OLiveData<kwi> t() {
        return this.chartObservable;
    }

    @NotNull
    public final OLiveData<ufj> u() {
        return this.sleepAverageDataObservable;
    }
}
