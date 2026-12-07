package com.heytap.health.menstrual_period.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.menstrual_period.viewmodel.CycleCalendarViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/menstrual_period/viewmodel/CycleCalendarViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Landroidx/lifecycle/MutableLiveData;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", TtmlNode.TAG_P, "()Landroidx/lifecycle/MutableLiveData;", "editModeLiveData", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CycleCalendarViewModel extends ViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy editModeLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yi4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleCalendarViewModel.o();
        }
    });

    public static final MutableLiveData o() {
        return new MutableLiveData(Boolean.FALSE);
    }

    @NotNull
    public final MutableLiveData<Boolean> p() {
        return (MutableLiveData) this.editModeLiveData.getValue();
    }
}
