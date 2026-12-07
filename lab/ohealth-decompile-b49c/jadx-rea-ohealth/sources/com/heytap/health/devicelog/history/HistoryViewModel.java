package com.heytap.health.devicelog.history;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.SavedStateHandle;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.device_settings.impl.R$drawable;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.heytap.health.devicelog.history.HistoryViewModel;
import com.heytap.sporthealth.blib.basic.BasicStateViewModel;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.bnh;
import com.oplus.aiunit.vision.gw9;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.lo4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R+\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/devicelog/history/HistoryViewModel;", "Lcom/heytap/sporthealth/blib/basic/BasicStateViewModel;", "", "Lcom/heytap/health/devicelog/feedback/FeedbackOption;", "Lcom/oplus/aiunit/vision/gw9;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "j", "()Ljava/lang/String;", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "feedbackTime", "", "d0", "(J)V", "<set-?>", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/bnh;", "f0", "g0", "(Ljava/lang/String;)V", "feedBackHistory", "q", "Ljava/util/List;", "history", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHistoryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryViewModel.kt\ncom/heytap/health/devicelog/history/HistoryViewModel\n+ 2 Expand.kt\ncom/heytap/sporthealth/blib/helper/ExpandKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n51#2,10:47\n774#3:57\n865#3,2:58\n*S KotlinDebug\n*F\n+ 1 HistoryViewModel.kt\ncom/heytap/health/devicelog/history/HistoryViewModel\n*L\n21#1:47,10\n29#1:57\n29#1:58,2\n*E\n"})
/* loaded from: classes10.dex */
public final class HistoryViewModel extends BasicStateViewModel<List<? extends FeedbackOption>> implements gw9 {
    public static final /* synthetic */ KProperty<Object>[] r = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(HistoryViewModel.class, "feedBackHistory", "getFeedBackHistory()Ljava/lang/String;", 0))};
    public static final int s = 8;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final bnh feedBackHistory;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public List<FeedbackOption> history;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        this.feedBackHistory = new bnh();
    }

    public static final List e0(List list, List update) {
        Intrinsics.checkNotNullParameter(update, "$this$update");
        return list;
    }

    private final String f0() {
        return this.feedBackHistory.getValue(this, r[0]);
    }

    private final void g0(String str) {
        this.feedBackHistory.setValue(this, r[0], str);
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super List<? extends FeedbackOption>> continuation) {
        String strF0 = f0();
        List<FeedbackOption> list = null;
        try {
            if (strF0.length() != 0) {
                list = (List) new Gson().fromJson(strF0, new TypeToken<List<? extends FeedbackOption>>() { // from class: com.heytap.health.devicelog.history.HistoryViewModel$loadData$$inlined$toListObj$1
                }.getType());
            }
        } catch (JsonSyntaxException e) {
            iha.c("toListObj error " + e.getMessage() + " > " + strF0);
        }
        this.history = list;
        List<FeedbackOption> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            O(R$drawable.device_setting_log_no_history, R$string.device_settings_log_no_history);
        }
        return this.history;
    }

    public final void d0(long feedbackTime) {
        List<FeedbackOption> list = this.history;
        Intrinsics.checkNotNull(list);
        final ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (feedbackTime != ((FeedbackOption) obj).getFeedbackTime()) {
                arrayList.add(obj);
            }
        }
        g0(ExpandKt.b(arrayList));
        if (arrayList.isEmpty()) {
            M(R$drawable.device_setting_log_no_history, R$string.device_settings_log_no_history);
        } else {
            Z(new Function1() { // from class: com.oplus.aiunit.vision.pe9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return HistoryViewModel.e0(arrayList, (List) obj2);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.gw9
    @NotNull
    public String j() {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        return (currentConnectId != null ? currentConnectId.hashCode() : 0) + "_Feedback";
    }
}
