package com.heytap.health.devicelog.all;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.device_settings.impl.R$drawable;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicelog.all.LogsViewModel;
import com.heytap.health.devicelog.feedback.Feedback;
import com.heytap.sporthealth.blib.basic.BasicStateViewModel;
import com.heytap.sporthealth.blib.helper.DisconnectException;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jk7;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.tr9;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR1\u0010\u0016\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0003 \u0011*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/heytap/health/devicelog/all/LogsViewModel;", "Lcom/heytap/sporthealth/blib/basic/BasicStateViewModel;", "", "", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logName", "", "h0", "(Ljava/lang/String;)V", "onCleared", "()V", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", TtmlNode.TAG_P, "Landroidx/lifecycle/MutableLiveData;", "g0", "()Landroidx/lifecycle/MutableLiveData;", "selectedData", "Lcom/oplus/aiunit/vision/tr9;", "q", "Lkotlin/Lazy;", "f0", "()Lcom/oplus/aiunit/vision/tr9;", "feedback", "", "r", "Z", "singleSelect", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class LogsViewModel extends BasicStateViewModel<List<? extends String>> {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<List<String>> selectedData;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy feedback;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean singleSelect;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogsViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        Object obj = stateHandle.get(DeviceLogsActivity.INSTANCE.a());
        Intrinsics.checkNotNull(obj);
        this.selectedData = new MutableLiveData<>(ArraysKt.toList((Object[]) obj));
        this.feedback = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.f3b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LogsViewModel.e0();
            }
        });
    }

    public static final tr9 e0() {
        return jk7.a.b();
    }

    public static final List i0(LogsViewModel logsViewModel, String str, List list) {
        if (logsViewModel.singleSelect) {
            return list.contains(str) ? list : CollectionsKt.listOf(str);
        }
        Intrinsics.checkNotNull(list);
        Set mutableSet = CollectionsKt.toMutableSet(list);
        if (!mutableSet.remove(str)) {
            mutableSet.add(str);
        }
        return CollectionsKt.toList(mutableSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super List<? extends String>> continuation) {
        LogsViewModel$loadData$1 logsViewModel$loadData$1;
        List list;
        if (continuation instanceof LogsViewModel$loadData$1) {
            logsViewModel$loadData$1 = (LogsViewModel$loadData$1) continuation;
            int i = logsViewModel$loadData$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                logsViewModel$loadData$1.label = i - Integer.MIN_VALUE;
            } else {
                logsViewModel$loadData$1 = new LogsViewModel$loadData$1(this, continuation);
            }
        }
        Object objA = logsViewModel$loadData$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = logsViewModel$loadData$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!lo4.managerApi.isCurrentConnected()) {
                throw new DisconnectException(null, 1, null);
            }
            tr9 tr9VarF0 = f0();
            logsViewModel$loadData$1.L$0 = SpillingKt.nullOutSpilledVariable(savedStateHandle);
            logsViewModel$loadData$1.label = 1;
            objA = tr9VarF0.a(logsViewModel$loadData$1);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) logsViewModel$loadData$1.L$1;
            ResultKt.throwOnFailure(objA);
            f2b.c(Feedback.INSTANCE.a(), "requestLogs fileList: " + list);
            return list;
        }
        savedStateHandle = (SavedStateHandle) logsViewModel$loadData$1.L$0;
        ResultKt.throwOnFailure(objA);
        Pair pair = (Pair) objA;
        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
        List list2 = (List) pair.component2();
        this.singleSelect = zBooleanValue;
        if (list2.isEmpty()) {
            f2b.o(Feedback.INSTANCE.a(), "requestLogs fileList: empty");
            O(R$drawable.device_setting_no_log, R$string.device_settings_no_log);
        }
        MainCoroutineDispatcher main = Dispatchers.getMain();
        LogsViewModel$loadData$2 logsViewModel$loadData$2 = new LogsViewModel$loadData$2(this, list2, null);
        logsViewModel$loadData$1.L$0 = SpillingKt.nullOutSpilledVariable(savedStateHandle);
        logsViewModel$loadData$1.L$1 = list2;
        logsViewModel$loadData$1.Z$0 = zBooleanValue;
        logsViewModel$loadData$1.label = 2;
        if (BuildersKt.withContext(main, logsViewModel$loadData$2, logsViewModel$loadData$1) != coroutine_suspended) {
            list = list2;
            f2b.c(Feedback.INSTANCE.a(), "requestLogs fileList: " + list);
            return list;
        }
        return coroutine_suspended;
    }

    @NotNull
    public final tr9 f0() {
        return (tr9) this.feedback.getValue();
    }

    @NotNull
    public final MutableLiveData<List<String>> g0() {
        return this.selectedData;
    }

    public final void h0(@NotNull final String logName) {
        Intrinsics.checkNotNullParameter(logName, "logName");
        Y(this.selectedData, new Function1() { // from class: com.oplus.aiunit.vision.g3b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LogsViewModel.i0(this.i, logName, (List) obj);
            }
        });
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        f0().onClear();
    }
}
