package com.heytap.health.heartrate.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.hnh;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/heartrate/viewmodel/HeartRateChartStyleViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "o", "Landroidx/lifecycle/LiveData;", "", "r", "()Landroidx/lifecycle/LiveData;", TtmlNode.TAG_P, "()Z", "Landroidx/lifecycle/MutableLiveData;", "j", "Landroidx/lifecycle/MutableLiveData;", "mChartStyleLiveData", "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HeartRateChartStyleViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> mChartStyleLiveData = new MutableLiveData<>(Boolean.valueOf(hnh.m("health_heart_rate_share_preference").h("heart_rate_chart_type", false)));

    public final void o() {
        boolean z = !p();
        hnh.m("health_heart_rate_share_preference").D("heart_rate_chart_type", z);
        this.mChartStyleLiveData.postValue(Boolean.valueOf(z));
    }

    public final boolean p() {
        Boolean value = this.mChartStyleLiveData.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return true;
    }

    @NotNull
    public final LiveData<Boolean> r() {
        return this.mChartStyleLiveData;
    }
}
