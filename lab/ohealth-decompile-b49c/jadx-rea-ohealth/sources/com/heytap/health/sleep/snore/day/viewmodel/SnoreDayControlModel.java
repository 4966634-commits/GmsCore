package com.heytap.health.sleep.snore.day.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.tij;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0017\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001e¨\u0006#"}, d2 = {"Lcom/heytap/health/sleep/snore/day/viewmodel/SnoreDayControlModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Lcom/oplus/aiunit/vision/tij;", "curSnoreDayBean", "", "startTimestamp", "endTimestamp", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/tij;JJ)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", TtmlNode.TAG_P, "()Z", "setFirstDay", "(Z)V", "isFirstDay", "j", "r", "setLastDay", "isLastDay", "k", "Lcom/oplus/aiunit/vision/tij;", "Lcom/heytap/health/base/livedata/OLiveData;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/base/livedata/OLiveData;", "n", "()Lcom/heytap/health/base/livedata/OLiveData;", "refreshViewOLive", CmcdData.OBJECT_TYPE_MANIFEST, "o", "showRequestLoadingOLive", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoreDayControlModel extends ViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isFirstDay;

    /* renamed from: j, reason: from kotlin metadata */
    public boolean isLastDay;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public tij curSnoreDayBean;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<tij> refreshViewOLive = new OLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Boolean> showRequestLoadingOLive = new OLiveData<>();

    @NotNull
    public final OLiveData<tij> n() {
        return this.refreshViewOLive;
    }

    @NotNull
    public final OLiveData<Boolean> o() {
        return this.showRequestLoadingOLive;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getIsFirstDay() {
        return this.isFirstDay;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getIsLastDay() {
        return this.isLastDay;
    }

    public final void s(@NotNull tij curSnoreDayBean, long startTimestamp, long endTimestamp) {
        Intrinsics.checkNotNullParameter(curSnoreDayBean, "curSnoreDayBean");
        this.curSnoreDayBean = curSnoreDayBean;
        boolean z = true;
        this.isFirstDay = curSnoreDayBean.getCurDayStartTime() <= startTimestamp || startTimestamp == 0;
        if (curSnoreDayBean.getCurDayEndTime() < endTimestamp && endTimestamp != 0) {
            z = false;
        }
        this.isLastDay = z;
        f2b.c("SleepDayControlModel", "setCurSleepDayBean startTimestamp:" + i55.a(startTimestamp, "yyyy-MM-dd HH:mm:ss") + "/endTimestamp:" + i55.a(endTimestamp, "yyyy-MM-dd HH:mm:ss") + "/sleepStart:" + i55.a(curSnoreDayBean.getCurDayStartTime(), "yyyy-MM-dd HH:mm:ss") + "/sleepEnd:" + i55.a(curSnoreDayBean.getCurDayEndTime() - 1000, "yyyy-MM-dd HH:mm:ss") + "/" + this.isFirstDay + "/" + this.isLastDay);
        this.refreshViewOLive.postValue(curSnoreDayBean);
    }
}
