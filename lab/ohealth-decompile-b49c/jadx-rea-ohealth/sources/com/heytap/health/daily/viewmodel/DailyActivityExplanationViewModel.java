package com.heytap.health.daily.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.es4;
import com.oplus.aiunit.vision.kua;
import com.oplus.aiunit.vision.pz8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/daily/viewmodel/DailyActivityExplanationViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "ssoid", "", "r", "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/es4;", "j", "Lcom/oplus/aiunit/vision/es4;", "repository", "Landroidx/lifecycle/MutableLiveData;", "", "k", "Landroidx/lifecycle/MutableLiveData;", "_showLightExercise", "Landroidx/lifecycle/LiveData;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/LiveData;", TtmlNode.TAG_P, "()Landroidx/lifecycle/LiveData;", "showLightExercise", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "requestStarted", "daily_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DailyActivityExplanationViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final es4 repository = new es4();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> _showLightExercise;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Boolean> showLightExercise;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean requestStarted;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean hasHistory) {
            Intrinsics.checkNotNullParameter(hasHistory, "hasHistory");
            DailyActivityExplanationViewModel.this._showLightExercise.postValue(Boolean.valueOf(kua.c(hasHistory.booleanValue())));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            DailyActivityExplanationViewModel.this._showLightExercise.postValue(Boolean.valueOf(kua.d()));
        }
    }

    public DailyActivityExplanationViewModel() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._showLightExercise = mutableLiveData;
        this.showLightExercise = mutableLiveData;
    }

    @NotNull
    public final LiveData<Boolean> p() {
        return this.showLightExercise;
    }

    public final void r(@Nullable String ssoid) {
        if (this.requestStarted) {
            return;
        }
        this.requestStarted = true;
        this._showLightExercise.setValue(Boolean.valueOf(kua.d()));
        if (ssoid != null && ssoid.length() != 0) {
            this.repository.A(ssoid);
        }
        io.reactivex.rxjava3.disposables.a aVarB = this.repository.z(ssoid).D0(pz8.a()).b(new a(), new b());
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }
}
