package com.heytap.health.sleep.snore.week.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.npj;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/sleep/snore/week/viewmodel/SnoreRangeControlModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Lcom/oplus/aiunit/vision/npj;", "snoreRangeControlBean", "", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/npj;)V", "Lcom/heytap/health/base/livedata/OLiveData;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/base/livedata/OLiveData;", "n", "()Lcom/heytap/health/base/livedata/OLiveData;", "refreshViewOLive", "", "j", "o", "showRequestLoadingOLive", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoreRangeControlModel extends ViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<npj> refreshViewOLive = new OLiveData<>();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Boolean> showRequestLoadingOLive = new OLiveData<>();

    @NotNull
    public final OLiveData<npj> n() {
        return this.refreshViewOLive;
    }

    @NotNull
    public final OLiveData<Boolean> o() {
        return this.showRequestLoadingOLive;
    }

    public final void p(@NotNull npj snoreRangeControlBean) {
        Intrinsics.checkNotNullParameter(snoreRangeControlBean, "snoreRangeControlBean");
        this.refreshViewOLive.postValue(snoreRangeControlBean);
    }
}
