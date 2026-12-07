package com.heytap.health.hrv.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.health.storemodel.viewmodel.LastTimeViewModel;
import com.heytap.health.hrv.bean.StressDayBean;
import com.heytap.health.hrv.model.StressDetailRepository;
import com.oplus.aiunit.vision.bm;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\u001e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00190\u001e8F¢\u0006\u0006\u001a\u0004\b\"\u0010 ¨\u0006$"}, d2 = {"Lcom/heytap/health/hrv/viewmodel/StressDataChartVM;", "Lcom/heytap/health/health/storemodel/viewmodel/LastTimeViewModel;", "<init>", "()V", "", "ssoid", "", "C", "(Ljava/lang/String;)V", "", "startTime", "endTime", "y", "(JJ)V", "x", "z", "Lcom/heytap/health/hrv/model/StressDetailRepository;", "n", "Lcom/heytap/health/hrv/model/StressDetailRepository;", "mRepository", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "o", "Landroidx/lifecycle/MutableLiveData;", "_todayStat", "Lcom/heytap/health/hrv/bean/StressDayBean;", TtmlNode.TAG_P, "_chartData", "q", "Ljava/lang/String;", "Landroidx/lifecycle/LiveData;", "B", "()Landroidx/lifecycle/LiveData;", "todayStat", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "chartData", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStressDataChartVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressDataChartVM.kt\ncom/heytap/health/hrv/viewmodel/StressDataChartVM\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,174:1\n1869#2,2:175\n*S KotlinDebug\n*F\n+ 1 StressDataChartVM.kt\ncom/heytap/health/hrv/viewmodel/StressDataChartVM\n*L\n126#1:175,2\n*E\n"})
/* loaded from: classes10.dex */
public final class StressDataChartVM extends LastTimeViewModel {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final StressDetailRepository mRepository = new StressDetailRepository();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<PhysicalMentalStat> _todayStat = new MutableLiveData<>();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<StressDayBean> _chartData = new MutableLiveData<>();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public String ssoid;

    public StressDataChartVM() {
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        this.ssoid = ssoid;
        s(new StressDetailRepository());
    }

    @NotNull
    public final LiveData<StressDayBean> A() {
        return this._chartData;
    }

    @NotNull
    public final LiveData<PhysicalMentalStat> B() {
        return this._todayStat;
    }

    public final void C(@NotNull String ssoid) {
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        this.ssoid = ssoid;
    }

    public final void x(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StressDataChartVM$fetchDayDetailData$1(this, startTime, endTime, null), 2, null);
    }

    public final void y(long startTime, long endTime) {
        x(startTime, endTime);
        z(startTime, endTime);
    }

    public final void z(long startTime, long endTime) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StressDataChartVM$fetchStatData$1(this, startTime, endTime, null), 2, null);
    }
}
