package com.heytap.health.hrv.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalAchievement;
import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.health.storemodel.viewmodel.LastTimeViewModel;
import com.heytap.health.hrv.model.StressDetailRepository;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.gm8;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R \u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\nR \u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00198F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001bR\u001d\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00070\u00198F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001b¨\u0006!"}, d2 = {"Lcom/heytap/health/hrv/viewmodel/StressStatChartVM;", "Lcom/heytap/health/health/storemodel/viewmodel/LastTimeViewModel;", "<init>", "()V", "", "y", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "n", "Landroidx/lifecycle/MutableLiveData;", "_dayStatList", "o", "_monthStatList", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalAchievement;", TtmlNode.TAG_P, "_achievementList", "", "q", "Ljava/lang/String;", "ssoid", "Lcom/heytap/health/hrv/model/StressDetailRepository;", "r", "Lcom/heytap/health/hrv/model/StressDetailRepository;", "mRepo", "Landroidx/lifecycle/LiveData;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Landroidx/lifecycle/LiveData;", "dayStatList", "B", "monthStatList", "z", "achievementList", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class StressStatChartVM extends LastTimeViewModel {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<PhysicalMentalStat>> _dayStatList = new MutableLiveData<>();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<PhysicalMentalStat>> _monthStatList = new MutableLiveData<>();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<PhysicalMentalAchievement>> _achievementList = new MutableLiveData<>();

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public String ssoid;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final StressDetailRepository mRepo;

    public StressStatChartVM() {
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        this.ssoid = ssoid;
        this.mRepo = new StressDetailRepository();
    }

    @NotNull
    public final LiveData<List<PhysicalMentalStat>> A() {
        return this._dayStatList;
    }

    @NotNull
    public final LiveData<List<PhysicalMentalStat>> B() {
        return this._monthStatList;
    }

    public final void y() {
        long jF = gm8.INSTANCE.f();
        long jCurrentTimeMillis = System.currentTimeMillis();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StressStatChartVM$fetchAllData$1(this, jF, jCurrentTimeMillis, null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StressStatChartVM$fetchAllData$2(this, jF, jCurrentTimeMillis, null), 2, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new StressStatChartVM$fetchAllData$3(this, jF, jCurrentTimeMillis, null), 2, null);
    }

    @NotNull
    public final LiveData<List<PhysicalMentalAchievement>> z() {
        return this._achievementList;
    }
}
