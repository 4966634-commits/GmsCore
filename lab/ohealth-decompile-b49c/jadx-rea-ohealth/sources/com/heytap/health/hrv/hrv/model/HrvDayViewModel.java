package com.heytap.health.hrv.hrv.model;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.health.hrv.hrv.model.HrvDayViewModel;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import com.oplus.aiunit.vision.SleepHeartRateDayBean;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ej9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.hj9;
import com.oplus.aiunit.vision.wv8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R#\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR#\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u00190\u00188\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e¨\u0006&"}, d2 = {"Lcom/heytap/health/hrv/hrv/model/HrvDayViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Lcom/heytap/health/hrv/hrv/util/HrvDataType;", "hrvDataType", "", "v", "(Lcom/heytap/health/hrv/hrv/util/HrvDataType;)V", "", "startTime", "endTime", CmcdData.STREAMING_FORMAT_SS, "(JJLcom/heytap/health/hrv/hrv/util/HrvDataType;)V", "Lcom/oplus/aiunit/vision/ej9;", "j", "Lcom/oplus/aiunit/vision/ej9;", "repository", "Lcom/oplus/aiunit/vision/hj9;", "k", "Lkotlin/Lazy;", "w", "()Lcom/oplus/aiunit/vision/hj9;", "transform", "Lcom/heytap/health/base/livedata/OLiveData;", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/base/livedata/OLiveData;", "u", "()Lcom/heytap/health/base/livedata/OLiveData;", "hrvDayStatListObservable", "Lcom/oplus/aiunit/vision/gj9;", CmcdData.OBJECT_TYPE_MANIFEST, "t", "dataListObservable", "n", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HrvDayViewModel extends BaseViewModel {
    public static final int o = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ej9 repository = new ej9(null, 1, null);

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy transform = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.oj9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return HrvDayViewModel.x();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<List<PhysicalMentalStat>> hrvDayStatListObservable = new OLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<List<SleepHeartRateDayBean>> dataListObservable = new OLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<PhysicalMentalStat> apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.o("HrvDayViewModel", "getHrvStatList error:" + it.getMessage());
            return new ArrayList();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<PhysicalMentalStat> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            HrvDayViewModel.this.u().postValue(it);
        }
    }

    public static final hj9 x() {
        return new hj9();
    }

    public final void s(long startTime, long endTime, @NotNull HrvDataType hrvDataType) {
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        wv8 wv8Var = wv8.a;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new HrvDayViewModel$fetchHrvDayList$1(hrvDataType, this, startTime, endTime, wv8Var.b(startTime), wv8Var.a(endTime), null), 3, null);
    }

    @NotNull
    public final OLiveData<List<SleepHeartRateDayBean>> t() {
        return this.dataListObservable;
    }

    @NotNull
    public final OLiveData<List<PhysicalMentalStat>> u() {
        return this.hrvDayStatListObservable;
    }

    @SuppressLint({"CheckResult"})
    public final void v(@NotNull HrvDataType hrvDataType) {
        Intrinsics.checkNotNullParameter(hrvDataType, "hrvDataType");
        this.repository.c(SlicePageUtil.CHART_DETAILS_START_TIME, System.currentTimeMillis(), 4, hrvDataType).n0(b.i).d(new c());
    }

    public final hj9 w() {
        return (hj9) this.transform.getValue();
    }
}
