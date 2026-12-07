package com.heytap.health.settings.watch.screenshot;

import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.mth;
import com.oplus.aiunit.vision.o7a;
import com.oplus.aiunit.vision.z5n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003J\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0010\u0010\u0003R\u001a\u0010\u0016\u001a\u00020\u00118\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/health/settings/watch/screenshot/ScreenShotViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "t", "", TtmlNode.TAG_P, "()Z", "r", CmcdData.STREAMING_FORMAT_SS, "u", "Landroid/widget/FrameLayout;", "frameLayout", "v", "(Landroid/widget/FrameLayout;)V", "onCleared", "", "j", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "o", "()Landroidx/lifecycle/MutableLiveData;", "isSaveSuccess", CmcdData.STREAM_TYPE_LIVE, "Z", "useTestRepository", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ScreenShotViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "ScreenShotViewModel";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> isSaveSuccess = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    public final boolean useTestRepository = ml0.k();

    @NotNull
    public final MutableLiveData<Boolean> o() {
        return this.isSaveSuccess;
    }

    @Override // com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        f2b.o(this.TAG, "activity finish");
        mth.y.t();
    }

    public final boolean p() {
        return this.useTestRepository ? z5n.y.getIsTakingScreenshot() : mth.y.getIsTakingScreenshot();
    }

    public final void r() {
        mth.y.q();
    }

    public final void s() {
        mth.y.t();
    }

    public final void t() {
        if (this.useTestRepository) {
            o7a.A(z5n.y, this.isSaveSuccess, null, 0, 6, null);
        } else {
            o7a.A(mth.y, this.isSaveSuccess, null, 0, 6, null);
        }
    }

    public final void u() {
        if (this.useTestRepository) {
            z5n.y.B(this.isSaveSuccess);
        } else {
            mth.y.B(this.isSaveSuccess);
        }
    }

    public final void v(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        if (this.useTestRepository) {
            z5n.y.Y(frameLayout);
        }
    }
}
