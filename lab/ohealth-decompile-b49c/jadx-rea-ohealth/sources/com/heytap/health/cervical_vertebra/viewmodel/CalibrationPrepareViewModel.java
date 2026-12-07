package com.heytap.health.cervical_vertebra.viewmodel;

import android.annotation.SuppressLint;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.cervical_vertebra.bean.CalibrationVoice;
import com.oplus.aiunit.vision.d43;
import com.oplus.aiunit.vision.l33;
import com.oplus.aiunit.vision.nk8;
import java.io.File;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\t\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0004J\u0019\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0004R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/cervical_vertebra/viewmodel/CalibrationPrepareViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "Lcom/oplus/aiunit/vision/d43$b;", "<init>", "()V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/health/cervical_vertebra/bean/CalibrationVoice;", "o", "()Landroidx/lifecycle/MutableLiveData;", "", "progress", "", "onProgress", "(F)V", "onComplete", "", "throwable", "onError", "(Ljava/lang/Throwable;)V", "onCleared", TtmlNode.TAG_P, "j", "Landroidx/lifecycle/MutableLiveData;", "mCalibrationVoiceLiveData", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CalibrationPrepareViewModel extends BaseViewModel implements d43.b {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<CalibrationVoice> mCalibrationVoiceLiveData = new MutableLiveData<>();

    @SuppressLint({"CheckResult"})
    @NotNull
    public final MutableLiveData<CalibrationVoice> o() {
        d43 d43Var = d43.a;
        d43Var.g(this);
        p();
        d43Var.f();
        return this.mCalibrationVoiceLiveData;
    }

    @Override // com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        d43.a.h(this);
        super.onCleared();
    }

    @Override // com.oplus.aiunit.vision.d43.b
    public void onComplete() {
        p();
    }

    @Override // com.oplus.aiunit.vision.d43.b
    public void onError(@Nullable Throwable throwable) {
    }

    @Override // com.oplus.aiunit.vision.d43.b
    public void onProgress(float progress) {
    }

    public final void p() {
        File file = new File(d43.a.e(), "calibration_config.json");
        if (file.exists()) {
            l33.Companion companion = l33.INSTANCE;
            companion.b("onComplete file path: " + file.getAbsolutePath());
            String text = FilesKt.readText(file, Charsets.UTF_8);
            companion.b("onComplete json str: " + text);
            CalibrationVoice calibrationVoice = (CalibrationVoice) nk8.a(text, CalibrationVoice.class);
            if (calibrationVoice != null) {
                this.mCalibrationVoiceLiveData.postValue(calibrationVoice);
            }
        }
    }
}
