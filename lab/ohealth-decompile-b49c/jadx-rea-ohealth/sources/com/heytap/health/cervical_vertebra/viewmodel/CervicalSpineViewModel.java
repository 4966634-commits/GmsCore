package com.heytap.health.cervical_vertebra.viewmodel;

import android.annotation.SuppressLint;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.cervical_vertebra.R$string;
import com.heytap.health.cervical_vertebra.bean.CervicalSpine;
import com.oplus.aiunit.vision.d43;
import com.oplus.aiunit.vision.l33;
import com.oplus.aiunit.vision.nk8;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u0019\u0010\u0012\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0004R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\t¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/cervical_vertebra/viewmodel/CervicalSpineViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "Lcom/oplus/aiunit/vision/d43$b;", "<init>", "()V", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/heytap/health/cervical_vertebra/bean/CervicalSpine;", "o", "()Landroidx/lifecycle/MutableLiveData;", "", "progress", "", "onProgress", "(F)V", "onComplete", "", "throwable", "onError", "(Ljava/lang/Throwable;)V", "", "r", "()Z", CmcdData.STREAMING_FORMAT_SS, "j", "Landroidx/lifecycle/MutableLiveData;", "mCervicalSpineListLiveData", "k", TtmlNode.TAG_P, "mCervicalDownloadProgress", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CervicalSpineViewModel extends BaseViewModel implements d43.b {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<CervicalSpine>> mCervicalSpineListLiveData = new MutableLiveData<>();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Float> mCervicalDownloadProgress = new MutableLiveData<>();

    @SuppressLint({"CheckResult"})
    @NotNull
    public final MutableLiveData<List<CervicalSpine>> o() {
        d43 d43Var = d43.a;
        d43Var.g(this);
        s();
        d43Var.f();
        return this.mCervicalSpineListLiveData;
    }

    @Override // com.oplus.aiunit.vision.d43.b
    public void onComplete() {
        this.mCervicalDownloadProgress.postValue(Float.valueOf(100.0f));
        s();
    }

    @Override // com.oplus.aiunit.vision.d43.b
    public void onError(@Nullable Throwable throwable) {
        l33.INSTANCE.b("cervical spine list error: " + Log.getStackTraceString(throwable));
    }

    @Override // com.oplus.aiunit.vision.d43.b
    public void onProgress(float progress) {
        l33.INSTANCE.b("cervical spine list progress: " + progress);
        this.mCervicalDownloadProgress.postValue(Float.valueOf(progress));
    }

    @NotNull
    public final MutableLiveData<Float> p() {
        return this.mCervicalDownloadProgress;
    }

    public final boolean r() {
        return new File(d43.a.e(), "cervical_spine_config.json").exists();
    }

    public final void s() {
        File file = new File(d43.a.e(), "cervical_spine_config.json");
        if (file.exists()) {
            l33.Companion companion = l33.INSTANCE;
            companion.b("cervical spine list file path: " + file.getAbsolutePath());
            String text = FilesKt.readText(file, Charsets.UTF_8);
            companion.b("cervical spine list json str: " + text);
            List<CervicalSpine> listD = nk8.d(text, CervicalSpine.class);
            if (listD == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (CervicalSpine cervicalSpine : listD) {
                int type = cervicalSpine.getType();
                if (type == 1) {
                    cervicalSpine.setTitle(R$string.cervical_spine_simple);
                    cervicalSpine.setDesc(R$string.cervical_spine_simple_desc);
                    arrayList.add(cervicalSpine);
                } else if (type == 2) {
                    cervicalSpine.setTitle(R$string.cervical_spine_advanced_1);
                    cervicalSpine.setDesc(R$string.cervical_spine_advanced_1_desc);
                    arrayList.add(cervicalSpine);
                } else if (type == 3) {
                    cervicalSpine.setTitle(R$string.cervical_spine_advanced_2);
                    cervicalSpine.setDesc(R$string.cervical_spine_advanced_2_desc);
                    arrayList.add(cervicalSpine);
                }
            }
            this.mCervicalSpineListLiveData.postValue(arrayList);
        }
    }
}
