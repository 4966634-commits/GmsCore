package com.heytap.sports.fatmax;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseViewModel;
import com.oplus.aiunit.vision.fw8;
import java.time.LocalDate;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR(\u0010\u0015\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R+\u0010\u001b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00120\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/heytap/sports/fatmax/FatMaxTrendSharedViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "u", "", "startTime", "endTime", "", "Ljava/time/LocalDate;", "t", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/sports/fatmax/FatMaxRepository;", "j", "Lcom/heytap/sports/fatmax/FatMaxRepository;", "repository", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "k", "Landroidx/lifecycle/MutableLiveData;", "_recordMinMaxMillis", "Landroidx/lifecycle/LiveData;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/LiveData;", CmcdData.STREAMING_FORMAT_SS, "()Landroidx/lifecycle/LiveData;", "recordMinMaxMillis", "r", "()Ljava/lang/Long;", "earliestRecordMillis", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FatMaxTrendSharedViewModel extends BaseViewModel {
    public static final int n = 8;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final FatMaxRepository repository = new FatMaxRepository();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Pair<Long, Long>> _recordMinMaxMillis;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final LiveData<Pair<Long, Long>> recordMinMaxMillis;

    public FatMaxTrendSharedViewModel() {
        MutableLiveData<Pair<Long, Long>> mutableLiveData = new MutableLiveData<>(null);
        this._recordMinMaxMillis = mutableLiveData;
        this.recordMinMaxMillis = mutableLiveData;
    }

    @Nullable
    public final Long r() {
        Pair<Long, Long> value = this._recordMinMaxMillis.getValue();
        if (value != null) {
            return value.getFirst();
        }
        return null;
    }

    @NotNull
    public final LiveData<Pair<Long, Long>> s() {
        return this.recordMinMaxMillis;
    }

    @Nullable
    public final Object t(long j, long j2, @NotNull Continuation<? super Set<LocalDate>> continuation) {
        return this.repository.i(j, j2, continuation);
    }

    public final void u() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), fw8.a.b("FatMaxTrend"), null, new FatMaxTrendSharedViewModel$loadRecordBounds$1(this, null), 2, null);
    }
}
