package com.heytap.sports.cast.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j2k;
import io.reactivex.rxjava3.disposables.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/heytap/sports/cast/model/SportCastViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "o", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "j", "Lcom/heytap/health/base/livedata/OLiveData;", TtmlNode.TAG_P, "()Lcom/heytap/health/base/livedata/OLiveData;", "latestRecord", "Lcom/oplus/aiunit/vision/j2k;", "k", "Lcom/oplus/aiunit/vision/j2k;", "sportCastRepository", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastViewModel extends BaseViewModel {
    public static final int m = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<TrackMetadataStat> latestRecord = new OLiveData<>();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final j2k sportCastRepository = new j2k();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(List<? extends TrackMetadataStat> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            TrackMetadataStat trackMetadataStat = (TrackMetadataStat) CollectionsKt.firstOrNull((List) list);
            f2b.o("SportCastViewModel", "getHistoryLastRecords result: clientDataId=" + (trackMetadataStat != null ? trackMetadataStat.getClientDataId() : null));
            SportCastViewModel.this.p().postValue(trackMetadataStat);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            f2b.g("SportCastViewModel", "getHistoryLastRecords error: " + error.getMessage());
            SportCastViewModel.this.p().postValue(null);
        }
    }

    public final void o() {
        a aVarB = this.sportCastRepository.a().b(new b(), new c());
        Intrinsics.checkNotNullExpressionValue(aVarB, "subscribe(...)");
        n(aVarB);
    }

    @NotNull
    public final OLiveData<TrackMetadataStat> p() {
        return this.latestRecord;
    }
}
