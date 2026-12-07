package com.heytap.health.devicelog;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.SavedStateHandle;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.devicelog.LogSyncViewModel;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.heytap.sporthealth.blib.basic.SimpleStateViewModel;
import com.oplus.aiunit.vision.jk7;
import com.oplus.aiunit.vision.tr9;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/devicelog/LogSyncViewModel;", "Lcom/heytap/sporthealth/blib/basic/SimpleStateViewModel;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "onCleared", "()V", "Lcom/oplus/aiunit/vision/tr9;", TtmlNode.TAG_P, "Lkotlin/Lazy;", "f0", "()Lcom/oplus/aiunit/vision/tr9;", "feedback", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class LogSyncViewModel extends SimpleStateViewModel {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy feedback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogSyncViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        this.feedback = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.p1b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LogSyncViewModel.e0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tr9 e0() {
        return jk7.a.b();
    }

    @Override // com.heytap.sporthealth.blib.basic.SimpleStateViewModel, com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super Object> continuation) {
        tr9 tr9VarF0 = f0();
        Object obj = savedStateHandle.get("option");
        Intrinsics.checkNotNull(obj);
        tr9VarF0.g((FeedbackOption) obj);
        return super.I(savedStateHandle, continuation);
    }

    @NotNull
    public final tr9 f0() {
        return (tr9) this.feedback.getValue();
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        f0().onClear();
    }
}
