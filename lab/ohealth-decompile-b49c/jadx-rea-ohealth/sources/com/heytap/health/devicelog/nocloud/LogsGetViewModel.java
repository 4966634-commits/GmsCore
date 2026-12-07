package com.heytap.health.devicelog.nocloud;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.device_settings.impl.R$drawable;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicelog.feedback.Feedback;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.heytap.health.devicelog.nocloud.LogsGetViewModel;
import com.heytap.sporthealth.blib.basic.BasicStateViewModel;
import com.heytap.sporthealth.blib.helper.DisconnectException;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jk7;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.tr9;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/heytap/health/devicelog/nocloud/LogsGetViewModel;", "Lcom/heytap/sporthealth/blib/basic/BasicStateViewModel;", "", "", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logName", "", "g0", "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/tr9;", TtmlNode.TAG_P, "Lkotlin/Lazy;", "e0", "()Lcom/oplus/aiunit/vision/tr9;", "feedback", "Landroidx/lifecycle/MutableLiveData;", "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "q", "Landroidx/lifecycle/MutableLiveData;", "f0", "()Landroidx/lifecycle/MutableLiveData;", "userEditOption", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class LogsGetViewModel extends BasicStateViewModel<List<? extends String>> {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy feedback;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<FeedbackOption> userEditOption;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogsGetViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        this.feedback = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.e3b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LogsGetViewModel.d0();
            }
        });
        this.userEditOption = new MutableLiveData<>(new FeedbackOption(null, null, null, 0L, null, null, null, null, null, true, null, null, 3583, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final tr9 d0() {
        return jk7.a.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super List<? extends String>> continuation) {
        LogsGetViewModel$loadData$1 logsGetViewModel$loadData$1;
        if (continuation instanceof LogsGetViewModel$loadData$1) {
            logsGetViewModel$loadData$1 = (LogsGetViewModel$loadData$1) continuation;
            int i = logsGetViewModel$loadData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                logsGetViewModel$loadData$1.label = i - Integer.MIN_VALUE;
            } else {
                logsGetViewModel$loadData$1 = new LogsGetViewModel$loadData$1(this, continuation);
            }
        }
        Object objA = logsGetViewModel$loadData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = logsGetViewModel$loadData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!lo4.managerApi.isCurrentConnected()) {
                throw new DisconnectException(null, 1, null);
            }
            tr9 tr9VarE0 = e0();
            logsGetViewModel$loadData$1.L$0 = SpillingKt.nullOutSpilledVariable(savedStateHandle);
            logsGetViewModel$loadData$1.label = 1;
            objA = tr9VarE0.a(logsGetViewModel$loadData$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        List list = (List) ((Pair) objA).component2();
        if (list.isEmpty()) {
            f2b.o(Feedback.INSTANCE.a(), "requestLogs fileList: empty");
            O(R$drawable.device_setting_no_log, R$string.device_settings_no_log);
        }
        f2b.c(Feedback.INSTANCE.a(), "requestLogs fileList: " + list);
        return list;
    }

    @NotNull
    public final tr9 e0() {
        return (tr9) this.feedback.getValue();
    }

    @NotNull
    public final MutableLiveData<FeedbackOption> f0() {
        return this.userEditOption;
    }

    public final void g0(@NotNull String logName) {
        Intrinsics.checkNotNullParameter(logName, "logName");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LogsGetViewModel$toGetLog$1(logName, this, null), 3, null);
    }
}
