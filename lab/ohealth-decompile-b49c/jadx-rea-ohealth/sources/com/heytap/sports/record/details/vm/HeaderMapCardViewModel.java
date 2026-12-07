package com.heytap.sports.record.details.vm;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.base.livedata.OLiveData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jr8;
import com.oplus.aiunit.vision.kqi;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\"\u0010$\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\b¨\u0006%"}, d2 = {"Lcom/heytap/sports/record/details/vm/HeaderMapCardViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "sportMode", "", "r", "(I)V", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "bestFastedPace", "", "dataReadType", "o", "(Lcom/heytap/health/base/livedata/OLiveData;Ljava/lang/String;)V", "Landroidx/lifecycle/LiveData;", "Lcom/oplus/aiunit/vision/kqi;", TtmlNode.TAG_P, "()Landroidx/lifecycle/LiveData;", "data", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/kqi;)V", "Lcom/oplus/aiunit/vision/jr8;", "j", "Lcom/oplus/aiunit/vision/jr8;", "headerMapCardRepository", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "mSkifieldLiveData", CmcdData.STREAM_TYPE_LIVE, "I", "getMSportMode", "()I", "setMSportMode", "mSportMode", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeaderMapCardViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeaderMapCardViewModel.kt\ncom/heytap/sports/record/details/vm/HeaderMapCardViewModel\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n46#2,4:40\n1#3:44\n*S KotlinDebug\n*F\n+ 1 HeaderMapCardViewModel.kt\ncom/heytap/sports/record/details/vm/HeaderMapCardViewModel\n*L\n24#1:40,4\n*E\n"})
/* loaded from: classes7.dex */
public final class HeaderMapCardViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final jr8 headerMapCardRepository = new jr8();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<kqi> mSkifieldLiveData = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    public int mSportMode = 2;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoroutineExceptionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1\n+ 2 HeaderMapCardViewModel.kt\ncom/heytap/sports/record/details/vm/HeaderMapCardViewModel\n*L\n1#1,48:1\n25#2,2:49\n*E\n"})
    public static final class a extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
        public a(CoroutineExceptionHandler.Companion companion) {
            super(companion);
        }

        @Override // kotlinx.coroutines.CoroutineExceptionHandler
        public void handleException(CoroutineContext context, Throwable exception) {
            f2b.f("Caught " + exception);
        }
    }

    public final void o(@NotNull OLiveData<TrackMetadataStat> bestFastedPace, @NotNull String dataReadType) {
        Intrinsics.checkNotNullParameter(bestFastedPace, "bestFastedPace");
        Intrinsics.checkNotNullParameter(dataReadType, "dataReadType");
        this.headerMapCardRepository.a(bestFastedPace, dataReadType);
    }

    @NotNull
    public final LiveData<kqi> p() {
        return this.mSkifieldLiveData;
    }

    public final void r(int sportMode) {
        this.mSportMode = sportMode;
        new a(CoroutineExceptionHandler.INSTANCE);
    }

    public final void s(@Nullable kqi data) {
        if (data != null) {
            this.mSkifieldLiveData.postValue(data);
        }
    }
}
