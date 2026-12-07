package com.heytap.health.cardiovascular.viewmodel;

import android.annotation.SuppressLint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.AssessmentRecord;
import com.heytap.health.cardiovascular.model.CardiovascularRepository;
import com.heytap.health.cardiovascular.viewmodel.CardiovascularCardViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/cardiovascular/viewmodel/CardiovascularCardViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", TtmlNode.TAG_P, "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/databaseengine/model/AssessmentRecord;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/lifecycle/MutableLiveData;", "r", "()Landroidx/lifecycle/MutableLiveData;", "cardiovascularLiveData", "Lcom/heytap/health/cardiovascular/model/CardiovascularRepository;", "j", "Lkotlin/Lazy;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/heytap/health/cardiovascular/model/CardiovascularRepository;", "repository", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CardiovascularCardViewModel extends ViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<AssessmentRecord> cardiovascularLiveData = new MutableLiveData<>();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy repository = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jy2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CardiovascularCardViewModel.t();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final CardiovascularRepository s() {
        return (CardiovascularRepository) this.repository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CardiovascularRepository t() {
        return new CardiovascularRepository();
    }

    @SuppressLint({"CheckResult"})
    public final void p() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new CardiovascularCardViewModel$fetchCardiovascularCardData$1(this, null), 3, null);
    }

    @NotNull
    public final MutableLiveData<AssessmentRecord> r() {
        return this.cardiovascularLiveData;
    }
}
