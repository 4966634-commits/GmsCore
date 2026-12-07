package com.heytap.health.sleep.day.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.jd6;
import com.oplus.aiunit.vision.oe6;
import com.oplus.aiunit.vision.uc6;
import com.oplus.aiunit.vision.wv8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/sleep/day/viewmodel/SleepDayInfluenceViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Landroidx/lifecycle/MutableLiveData;", "", "r", "()Landroidx/lifecycle/MutableLiveData;", "", "startTime", "endTime", "", TtmlNode.TAG_P, "(JJ)V", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/oe6;", "j", "Lcom/oplus/aiunit/vision/oe6;", "repository", "k", "Landroidx/lifecycle/MutableLiveData;", "usageDurationLiveData", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepDayInfluenceViewModel extends BaseViewModel {
    public static final int m = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final oe6 repository = new oe6();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> usageDurationLiveData = new MutableLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer apply(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            List arrayList = (List) commonBackBean.getObj();
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            jd6.c("SleepDayInfluence", "fetchDisturbStatData, size = " + arrayList.size());
            return Integer.valueOf(uc6.s(arrayList));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        public final void a(int i) {
            SleepDayInfluenceViewModel.this.usageDurationLiveData.postValue(Integer.valueOf(i));
        }

        @Override // com.oplus.aiunit.vision.a04
        public /* bridge */ /* synthetic */ void accept(Object obj) {
            a(((Number) obj).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public static final d<T> i = new d<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            jd6.b("SleepDayInfluence", "fetchUsageDuration, " + throwable.getMessage());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public static final e<T> i = new e<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            jd6.c("SleepDayInfluence", "syncCurrentDayData, errorCode = " + commonBackBean.getErrorCode());
        }
    }

    public final void p(long startTime, long endTime) {
        long jMax = Math.max(h55.q(startTime), startTime - 10800000);
        long j = jMax - (jMax % 1800000);
        long jO = wv8.a.o(startTime);
        long j2 = j < jO ? jO : j;
        s(j2, endTime);
        io.reactivex.rxjava3.disposables.a aVarB = this.repository.c(1, j2, endTime).e0(b.i).b(new c(), d.i);
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    @NotNull
    public final MutableLiveData<Integer> r() {
        return this.usageDurationLiveData;
    }

    public final void s(long startTime, long endTime) {
        io.reactivex.rxjava3.disposables.a aVarD = this.repository.c(11, startTime, endTime).d(e.i);
        Intrinsics.checkNotNullExpressionValue(aVarD, "subscribe(...)");
        n(aVarD);
    }
}
