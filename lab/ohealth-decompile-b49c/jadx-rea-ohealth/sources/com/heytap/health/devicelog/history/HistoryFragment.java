package com.heytap.health.devicelog.history;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Environment;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.heytap.health.devicelog.history.HistoryFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIJumpPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.kki;
import com.oplus.aiunit.vision.zci;
import com.platform.account.webview.constant.Constants;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0004R\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/devicelog/history/HistoryFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/devicelog/history/HistoryViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", Constants.JS_ACTION_ON_RESUME, "", "q", "Z", "getShouldReflash", "()Z", "setShouldReflash", "(Z)V", "shouldReflash", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHistoryUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryUI.kt\ncom/heytap/health/devicelog/history/HistoryFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/WidgetExtKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n1#2:73\n780#3,2:74\n1068#4:76\n1869#4,2:77\n*S KotlinDebug\n*F\n+ 1 HistoryUI.kt\ncom/heytap/health/devicelog/history/HistoryFragment\n*L\n55#1:74,2\n28#1:76\n28#1:77,2\n*E\n"})
/* loaded from: classes10.dex */
public final class HistoryFragment extends BasicPreferenceFragment<HistoryViewModel> {

    /* renamed from: q, reason: from kotlin metadata */
    public boolean shouldReflash;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 HistoryUI.kt\ncom/heytap/health/devicelog/history/HistoryFragment\n*L\n1#1,328:1\n28#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((FeedbackOption) t2).getFeedbackTime()), Long.valueOf(((FeedbackOption) t).getFeedbackTime()));
        }
    }

    public static final Unit L0(final HistoryFragment historyFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        for (final FeedbackOption feedbackOption : CollectionsKt.sortedWith(historyFragment.q0().X(), new a())) {
            PrefDsl.F5(historyFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.ge9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HistoryFragment.M0(feedbackOption, historyFragment, (HCOUIJumpPreference) obj);
                }
            }, 1, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit M0(final FeedbackOption feedbackOption, final HistoryFragment historyFragment, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(i55.r(Long.valueOf(feedbackOption.getFeedbackTime())));
        historyFragment.r0(historyFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.he9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryFragment.P0(feedbackOption, (List) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.ie9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HistoryFragment.Q0(jump, ((Boolean) obj).booleanValue());
            }
        });
        if (TextUtils.isEmpty(feedbackOption.getFid())) {
            jump.l(1);
        }
        historyFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.je9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryFragment.R0(feedbackOption, historyFragment, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Boolean P0(FeedbackOption feedbackOption, List changeBy) {
        Object next;
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        Iterator it = changeBy.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((FeedbackOption) next).getFeedbackTime() == feedbackOption.getFeedbackTime()) {
                break;
            }
        }
        return Boolean.valueOf(next != null);
    }

    public static final void Q0(HCOUIJumpPreference hCOUIJumpPreference, boolean z) {
        hCOUIJumpPreference.setVisible(z);
    }

    public static final Unit R0(final FeedbackOption feedbackOption, final HistoryFragment historyFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (TextUtils.isEmpty(feedbackOption.getBugDetail())) {
            FragmentActivity fragmentActivityRequireActivity = historyFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            kki.z(fragmentActivityRequireActivity, null, null, R$string.device_settings_feedback_share, R$string.settings_customize_sport_delete, 0, new Function2() { // from class: com.oplus.aiunit.vision.ke9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return HistoryFragment.S0(this.i, feedbackOption, (DialogInterface) obj, ((Integer) obj2).intValue());
                }
            }, 19, null);
        } else {
            historyFragment.shouldReflash = TextUtils.isEmpty(feedbackOption.getFid());
            FragmentActivity fragmentActivityRequireActivity2 = historyFragment.requireActivity();
            Intent intent = new Intent(historyFragment.requireActivity(), (Class<?>) HistoryDetailActivity.class);
            intent.putExtra("data", feedbackOption);
            fragmentActivityRequireActivity2.startActivity(intent);
        }
        return Unit.INSTANCE;
    }

    public static final Unit S0(HistoryFragment historyFragment, FeedbackOption feedbackOption, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (i == 0) {
            historyFragment.q0().d0(feedbackOption.getFeedbackTime());
        } else if (i == 1) {
            String fid = feedbackOption.getFid();
            zci.d().l(historyFragment.requireActivity(), Environment.getExternalStorageDirectory().getPath() + "/" + fid, fid);
        }
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.shouldReflash) {
            q0().K();
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.fe9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryFragment.L0(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
