package com.heytap.health.devicelog;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicelog.FeedBackViewModel;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.heytap.sporthealth.blib.basic.BasicStateViewModel;
import com.heytap.sporthealth.blib.basic.SimpleStateViewModel;
import com.heytap.sporthealth.blib.helper.DisconnectException;
import com.oplus.aiunit.vision.jk7;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.tr9;
import com.oplus.aiunit.vision.up4;
import com.oplus.aiunit.vision.w0h;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\n¢\u0006\u0004\b\"\u0010\u000eJ\u001b\u0010$\u001a\u00020\f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\u0015¢\u0006\u0004\b$\u0010\u0018J\u0015\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020\n¢\u0006\u0004\b&\u0010\u000eJ\r\u0010'\u001a\u00020\f¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\f2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00020\fH\u0014¢\u0006\u0004\b.\u0010(R\"\u00104\u001a\u0010\u0012\f\u0012\n 1*\u0004\u0018\u000100000/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0017\u00109\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001d\u0010?\u001a\b\u0012\u0004\u0012\u0002000:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001b\u0010E\u001a\u00020@8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D¨\u0006F"}, d2 = {"Lcom/heytap/health/devicelog/FeedBackViewModel;", "Lcom/heytap/sporthealth/blib/basic/SimpleStateViewModel;", "Lcom/oplus/aiunit/vision/up4$a;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "detail", "", "w0", "(Ljava/lang/String;)V", "contact", "B0", "", "collectLog", "y0", "(Z)V", "", "logName", "D0", "(Ljava/util/List;)V", "", "recentTime", "J0", "(J)V", "", "reproduceRate", "L0", "(I)V", "logType", "H0", "newMedias", "F0", "path", "t0", "v0", "()V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "onCleared", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "kotlin.jvm.PlatformType", TtmlNode.TAG_P, "Landroidx/lifecycle/MutableLiveData;", "_editOption", "q", "Z", "r0", "()Z", "suggestion", "Landroidx/lifecycle/LiveData;", "r", "Landroidx/lifecycle/LiveData;", "s0", "()Landroidx/lifecycle/LiveData;", "userEditOption", "Lcom/oplus/aiunit/vision/tr9;", CmcdData.STREAMING_FORMAT_SS, "Lkotlin/Lazy;", "q0", "()Lcom/oplus/aiunit/vision/tr9;", "feedback", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class FeedBackViewModel extends SimpleStateViewModel implements up4.a {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<FeedbackOption> _editOption;

    /* renamed from: q, reason: from kotlin metadata */
    public final boolean suggestion;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final LiveData<FeedbackOption> userEditOption;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy feedback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedBackViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        FeedbackOption feedbackOption = (FeedbackOption) stateHandle.get("option");
        MutableLiveData<FeedbackOption> mutableLiveData = new MutableLiveData<>(feedbackOption == null ? new FeedbackOption(null, null, null, 0L, null, null, null, null, null, false, null, null, 4095, null) : feedbackOption);
        this._editOption = mutableLiveData;
        Boolean bool = (Boolean) stateHandle.get("suggestion");
        this.suggestion = bool != null ? bool.booleanValue() : false;
        this.userEditOption = mutableLiveData;
        this.feedback = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nj7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FeedBackViewModel.p0(this.i);
            }
        });
    }

    public static final FeedbackOption A0(FeedbackOption feedbackOption) {
        return FeedbackOption.copy$default(feedbackOption, null, null, null, 0L, null, null, null, null, null, true, null, null, 3583, null);
    }

    public static final FeedbackOption C0(String str, FeedbackOption feedbackOption) {
        return FeedbackOption.copy$default(feedbackOption, null, str, null, 0L, null, null, null, null, null, false, null, null, 4093, null);
    }

    public static final FeedbackOption E0(List list, FeedbackOption feedbackOption) {
        return FeedbackOption.copy$default(feedbackOption, null, null, null, 0L, null, list, null, null, null, false, null, null, 4063, null);
    }

    public static final FeedbackOption G0(List list, FeedbackOption feedbackOption) {
        Set linkedHashSet;
        List<String> medias = feedbackOption.getMedias();
        if (medias == null || (linkedHashSet = CollectionsKt.toMutableSet(medias)) == null) {
            linkedHashSet = new LinkedHashSet();
        }
        linkedHashSet.addAll(list);
        Unit unit = Unit.INSTANCE;
        return FeedbackOption.copy$default(feedbackOption, null, null, null, 0L, null, null, CollectionsKt.toList(linkedHashSet), null, null, false, null, null, 4031, null);
    }

    public static final FeedbackOption I0(String str, FeedbackOption feedbackOption) {
        return FeedbackOption.copy$default(feedbackOption, null, null, null, 0L, null, null, null, null, null, false, str, null, 3071, null);
    }

    public static final FeedbackOption K0(long j, FeedbackOption feedbackOption) {
        return FeedbackOption.copy$default(feedbackOption, null, null, Long.valueOf(j), 0L, null, null, null, null, null, false, null, null, 4091, null);
    }

    public static final FeedbackOption M0(int i, FeedbackOption feedbackOption) {
        return FeedbackOption.copy$default(feedbackOption, null, null, null, 0L, Integer.valueOf(i), null, null, null, null, false, null, null, 4079, null);
    }

    public static final tr9 p0(FeedBackViewModel feedBackViewModel) {
        tr9 tr9VarB = jk7.a.b();
        if (tr9VarB.getForceConnected()) {
            lo4.devicePrimary.nodeApi.h(feedBackViewModel);
        }
        return tr9VarB;
    }

    public static final FeedbackOption u0(String str, FeedbackOption feedbackOption) {
        List<String> medias = feedbackOption.getMedias();
        Intrinsics.checkNotNull(medias);
        List mutableList = CollectionsKt.toMutableList((Collection) medias);
        mutableList.remove(str);
        Unit unit = Unit.INSTANCE;
        return FeedbackOption.copy$default(feedbackOption, null, null, null, 0L, null, null, CollectionsKt.toList(mutableList), null, null, false, null, null, 4031, null);
    }

    public static final FeedbackOption x0(String str, FeedbackOption feedbackOption) {
        return FeedbackOption.copy$default(feedbackOption, str, null, null, 0L, null, null, null, null, null, false, null, null, 4094, null);
    }

    public static final FeedbackOption z0(FeedbackOption feedbackOption) {
        return FeedbackOption.copy$default(feedbackOption, null, null, null, 0L, null, CollectionsKt.emptyList(), null, null, null, false, null, null, 3551, null);
    }

    public final void B0(@NotNull final String contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Y(this._editOption, new Function1() { // from class: com.oplus.aiunit.vision.xj7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeedBackViewModel.C0(contact, (FeedbackOption) obj);
            }
        });
    }

    public final void D0(@NotNull final List<String> logName) {
        Intrinsics.checkNotNullParameter(logName, "logName");
        Y(this._editOption, new Function1() { // from class: com.oplus.aiunit.vision.tj7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeedBackViewModel.E0(logName, (FeedbackOption) obj);
            }
        });
    }

    public final void F0(@NotNull final List<String> newMedias) {
        Intrinsics.checkNotNullParameter(newMedias, "newMedias");
        Y(this._editOption, new Function1() { // from class: com.oplus.aiunit.vision.uj7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeedBackViewModel.G0(newMedias, (FeedbackOption) obj);
            }
        });
    }

    public final void H0(@NotNull final String logType) {
        Intrinsics.checkNotNullParameter(logType, "logType");
        Y(this._editOption, new Function1() { // from class: com.oplus.aiunit.vision.vj7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeedBackViewModel.I0(logType, (FeedbackOption) obj);
            }
        });
    }

    @Override // com.heytap.sporthealth.blib.basic.SimpleStateViewModel, com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super Object> continuation) {
        if (!this.suggestion) {
            FeedbackOption value = this._editOption.getValue();
            if (TextUtils.isEmpty(value != null ? value.getBugDetail() : null)) {
                w0(w0h.j(R$string.device_settings_feedback_defalut));
            }
            if (q0().getForceConnected() && !lo4.managerApi.isCurrentConnected()) {
                throw new DisconnectException(null, 1, null);
            }
        }
        return super.I(savedStateHandle, continuation);
    }

    public final void J0(final long recentTime) {
        Y(this._editOption, new Function1() { // from class: com.oplus.aiunit.vision.wj7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeedBackViewModel.K0(recentTime, (FeedbackOption) obj);
            }
        });
    }

    public final void L0(final int reproduceRate) {
        Y(this._editOption, new Function1() { // from class: com.oplus.aiunit.vision.oj7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeedBackViewModel.M0(reproduceRate, (FeedbackOption) obj);
            }
        });
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        q0().onClear();
        lo4.devicePrimary.nodeApi.e(this);
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.isMainModule()) {
            return;
        }
        P(DevicePageType.LITTLE_SMART_MODULE);
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        P(DevicePageType.DEVICE_CONNECT_ERROR);
    }

    @NotNull
    public final tr9 q0() {
        return (tr9) this.feedback.getValue();
    }

    /* renamed from: r0, reason: from getter */
    public final boolean getSuggestion() {
        return this.suggestion;
    }

    @NotNull
    public final LiveData<FeedbackOption> s0() {
        return this.userEditOption;
    }

    public final void t0(@NotNull final String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Y(this._editOption, new Function1() { // from class: com.oplus.aiunit.vision.pj7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeedBackViewModel.u0(path, (FeedbackOption) obj);
            }
        });
    }

    public final void v0() {
        BasicStateViewModel.A(this, null, new FeedBackViewModel$submit$1(this, null), 1, null);
    }

    public final void w0(@Nullable final String detail) {
        Y(this._editOption, new Function1() { // from class: com.oplus.aiunit.vision.qj7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FeedBackViewModel.x0(detail, (FeedbackOption) obj);
            }
        });
    }

    public final void y0(boolean collectLog) {
        if (collectLog) {
            Y(this._editOption, new Function1() { // from class: com.oplus.aiunit.vision.sj7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FeedBackViewModel.A0((FeedbackOption) obj);
                }
            });
        } else {
            Y(this._editOption, new Function1() { // from class: com.oplus.aiunit.vision.rj7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FeedBackViewModel.z0((FeedbackOption) obj);
                }
            });
        }
    }
}
