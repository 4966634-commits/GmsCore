package com.heytap.sports.home;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.livedata.OLiveData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/heytap/sports/home/SportViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Lcom/heytap/health/base/livedata/OLiveData;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/base/livedata/OLiveData;", "n", "()Lcom/heytap/health/base/livedata/OLiveData;", "startRunningMoving", "j", "o", "startWalkMoving", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportViewModel extends ViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Integer> startRunningMoving = new OLiveData<>();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final OLiveData<Integer> startWalkMoving = new OLiveData<>();

    @NotNull
    public final OLiveData<Integer> n() {
        return this.startRunningMoving;
    }

    @NotNull
    public final OLiveData<Integer> o() {
        return this.startWalkMoving;
    }
}
