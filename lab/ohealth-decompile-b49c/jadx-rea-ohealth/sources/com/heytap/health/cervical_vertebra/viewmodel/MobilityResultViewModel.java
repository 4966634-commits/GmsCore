package com.heytap.health.cervical_vertebra.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.cervicalspine.CervicalSpineAction;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kbc;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/cervical_vertebra/viewmodel/MobilityResultViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "startTime", "r", "(J)J", "", TtmlNode.TAG_P, "(J)V", "", "j", "Ljava/lang/String;", "TAG", "Lcom/oplus/aiunit/vision/kbc;", "k", "Lcom/oplus/aiunit/vision/kbc;", "repository", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/databaseengine/model/cervicalspine/CervicalSpineAction;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/MutableLiveData;", CmcdData.STREAMING_FORMAT_SS, "()Landroidx/lifecycle/MutableLiveData;", "evaluateData", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class MobilityResultViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "MobilityEvaluateViewModel";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final kbc repository = new kbc();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<CervicalSpineAction> evaluateData = new MutableLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(CommonBackBean commonBackBean) {
            Intrinsics.checkNotNullParameter(commonBackBean, "commonBackBean");
            if (commonBackBean.getObj() == null) {
                MobilityResultViewModel.this.s().postValue(null);
                return;
            }
            Object obj = commonBackBean.getObj();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<com.heytap.databaseengine.model.cervicalspine.CervicalSpineAction>");
            List list = (List) obj;
            if (!list.isEmpty()) {
                MobilityResultViewModel.this.s().postValue(CollectionsKt.last(list));
            } else {
                f2b.g(MobilityResultViewModel.this.TAG, "fetchDayLastData data null");
                MobilityResultViewModel.this.s().postValue(null);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            MobilityResultViewModel.this.s().postValue(null);
            f2b.h(MobilityResultViewModel.this.TAG, "fetchDayLastData failed: ", throwable);
        }
    }

    private final long r(long startTime) {
        return LocalDateTime.of(LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate(), LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final void p(long startTime) {
        io.reactivex.rxjava3.disposables.a aVarB = this.repository.b(startTime, r(startTime)).b(new a(), new b());
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    @NotNull
    public final MutableLiveData<CervicalSpineAction> s() {
        return this.evaluateData;
    }
}
