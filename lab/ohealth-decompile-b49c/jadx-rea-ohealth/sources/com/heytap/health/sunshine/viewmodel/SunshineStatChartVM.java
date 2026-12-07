package com.heytap.health.sunshine.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.sunshine.SunshineStat;
import com.heytap.health.health.storemodel.viewmodel.LastTimeViewModel;
import com.heytap.health.sunshine.constant.SunshineConstant;
import com.heytap.health.sunshine.model.SunshineRepository;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.z45;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/heytap/health/sunshine/viewmodel/SunshineStatChartVM;", "Lcom/heytap/health/health/storemodel/viewmodel/LastTimeViewModel;", "<init>", "()V", "", "ssoid", "", "C", "(Ljava/lang/String;)V", "trigger", "traceId", "w", "(Ljava/lang/String;Ljava/lang/String;)V", "", "intakeIU", "", "timestampMillis", "B", "(IJ)V", "y", "z", "Lcom/heytap/health/sunshine/model/SunshineRepository;", "n", "Lcom/heytap/health/sunshine/model/SunshineRepository;", "mRepository", "o", "Ljava/lang/String;", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/heytap/databaseengine/model/sunshine/SunshineStat;", TtmlNode.TAG_P, "Landroidx/lifecycle/MutableLiveData;", "_dayStatList", "q", "_monthStatList", "Landroidx/lifecycle/LiveData;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Landroidx/lifecycle/LiveData;", "dayStatList", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SunshineStatChartVM extends LastTimeViewModel {
    public static final int s = 8;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final SunshineRepository mRepository;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public String ssoid;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<SunshineStat>> _dayStatList;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<SunshineStat>> _monthStatList;

    public SunshineStatChartVM() {
        SunshineRepository sunshineRepository = new SunshineRepository();
        this.mRepository = sunshineRepository;
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        this.ssoid = ssoid;
        s(sunshineRepository);
        this._dayStatList = new MutableLiveData<>();
        this._monthStatList = new MutableLiveData<>();
    }

    public static /* synthetic */ void x(SunshineStatChartVM sunshineStatChartVM, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "unknown";
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        sunshineStatChartVM.w(str, str2);
    }

    @NotNull
    public final LiveData<List<SunshineStat>> A() {
        return this._dayStatList;
    }

    public final void B(int intakeIU, long timestampMillis) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new SunshineStatChartVM$saveVitaminDIntakeRecord$1(this, intakeIU, timestampMillis, null), 2, null);
    }

    public final void C(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        this.ssoid = ssoid;
        this.mRepository.j(ssoid);
    }

    public final void w(@NotNull String trigger, @Nullable String traceId) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        String ssoid = bm.a().getSsoid();
        if (!Intrinsics.areEqual(ssoid, this.ssoid)) {
            Intrinsics.checkNotNull(ssoid);
            C(ssoid);
        }
        f2b.o("SunshineStatChartVM", "fetchAllData trigger=" + trigger + ", traceId=" + traceId);
        y();
        z();
    }

    public final void y() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new SunshineStatChartVM$fetchDayData$1(this, z45.n(SunshineConstant.a.a()), System.currentTimeMillis(), null), 2, null);
    }

    public final void z() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new SunshineStatChartVM$fetchMonthData$1(this, z45.n(SunshineConstant.a.a()), System.currentTimeMillis(), null), 2, null);
    }
}
