package com.heytap.health.health.storemodel.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.health.storemodel.DataModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.cx9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.pf5;
import io.reactivex.rxjava3.disposables.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/heytap/health/health/storemodel/viewmodel/LastTimeViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "Lcom/heytap/health/health/storemodel/DataModel;", "dataModel", "", "r", "(Lcom/heytap/health/health/storemodel/DataModel;)V", "o", "Landroidx/lifecycle/MutableLiveData;", "", "j", "Landroidx/lifecycle/MutableLiveData;", TtmlNode.TAG_P, "()Landroidx/lifecycle/MutableLiveData;", "lastDataTime", "k", "Lcom/heytap/health/health/storemodel/DataModel;", "dataMode", "Lcom/oplus/aiunit/vision/cx9;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/cx9;", "getStoreModel", "()Lcom/oplus/aiunit/vision/cx9;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/cx9;)V", "storeModel", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class LastTimeViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Long> lastDataTime = new MutableLiveData<>();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public DataModel dataMode = DataModel.LAST;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public cx9 storeModel = new pf5();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Long time) {
            Intrinsics.checkNotNullParameter(time, "time");
            f2b.o("StoreViewModelV2", "last time is " + time);
            LastTimeViewModel.this.p().postValue(time);
        }
    }

    public final void o() {
        if (this.dataMode == DataModel.NOW) {
            this.lastDataTime.postValue(Long.valueOf(System.currentTimeMillis()));
            return;
        }
        a aVarC = this.storeModel.a().E(new b()).c();
        Intrinsics.checkNotNullExpressionValue(aVarC, "subscribe(...)");
        n(aVarC);
    }

    @NotNull
    public final MutableLiveData<Long> p() {
        return this.lastDataTime;
    }

    public final void r(@NotNull DataModel dataModel) {
        Intrinsics.checkNotNullParameter(dataModel, "dataModel");
        this.dataMode = dataModel;
    }

    public final void s(@NotNull cx9 cx9Var) {
        Intrinsics.checkNotNullParameter(cx9Var, "<set-?>");
        this.storeModel = cx9Var;
    }
}
