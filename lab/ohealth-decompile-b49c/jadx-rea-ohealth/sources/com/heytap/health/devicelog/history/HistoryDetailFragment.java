package com.heytap.health.devicelog.history;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicelog.DeviceLogSyncActivity;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.heytap.health.devicelog.history.HistoryDetailFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.UIState;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.zci;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/devicelog/history/HistoryDetailFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/devicelog/history/HistoryDetailViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHistoryDetail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HistoryDetail.kt\ncom/heytap/health/devicelog/history/HistoryDetailFragment\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n29#2:100\n1869#3,2:101\n*S KotlinDebug\n*F\n+ 1 HistoryDetail.kt\ncom/heytap/health/devicelog/history/HistoryDetailFragment\n*L\n80#1:100\n77#1:101,2\n*E\n"})
/* loaded from: classes10.dex */
public final class HistoryDetailFragment extends BasicPreferenceFragment<HistoryDetailViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    public static final Unit W0(final HistoryDetailFragment historyDetailFragment, final FeedbackOption feedbackOption, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.N6(historyDetailFragment, category, 0, false, new Function1() { // from class: com.oplus.aiunit.vision.xd9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryDetailFragment.X0(this.i, feedbackOption, (ViewGroup) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit X0(final HistoryDetailFragment historyDetailFragment, final FeedbackOption feedbackOption, ViewGroup layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        historyDetailFragment.textView(layout, new Function1() { // from class: com.oplus.aiunit.vision.de9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryDetailFragment.c1(this.i, (TextView) obj);
            }
        });
        historyDetailFragment.textView(layout, new Function1() { // from class: com.oplus.aiunit.vision.ee9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryDetailFragment.e1(feedbackOption, historyDetailFragment, (TextView) obj);
            }
        });
        final List<String> medias = feedbackOption.getMedias();
        if (medias != null) {
            ViewDsl.B8(historyDetailFragment, layout, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.rd9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HistoryDetailFragment.Z0(medias, historyDetailFragment, (COUICheckedLinearLayout) obj);
                }
            }, 3, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit Z0(List list, final HistoryDetailFragment historyDetailFragment, COUICheckedLinearLayout row) {
        Intrinsics.checkNotNullParameter(row, "$this$row");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final String str = (String) it.next();
            historyDetailFragment.icon(row, new Function1() { // from class: com.oplus.aiunit.vision.ud9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HistoryDetailFragment.a1(str, historyDetailFragment, (ImageView) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Unit a1(String str, HistoryDetailFragment historyDetailFragment, ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setScaleType(ImageView.ScaleType.CENTER_CROP);
        Bitmap bitmapG = ln1.g(Uri.parse(str));
        if (bitmapG != null) {
            icon.setImageBitmap(bitmapG);
        } else {
            icon.setVisibility(8);
        }
        historyDetailFragment.linearParam(icon, w0h.b(96.0f), w0h.b(96.0f), new Function1() { // from class: com.oplus.aiunit.vision.vd9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryDetailFragment.b1((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit b1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.rightMargin = w0h.b(4.0f);
        linearParam.topMargin = w0h.b(10.0f);
        linearParam.bottomMargin = w0h.b(10.0f);
        return Unit.INSTANCE;
    }

    public static final Unit c1(HistoryDetailFragment historyDetailFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(textView.getContext().getString(R$string.device_settings_history_log_detail));
        ViewDsl.F4(historyDetailFragment, textView, null, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit e1(FeedbackOption feedbackOption, HistoryDetailFragment historyDetailFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(feedbackOption.getBugDetail());
        ViewDsl.M4(historyDetailFragment, textView, null, 1, null);
        ViewDsl.I1(historyDetailFragment, textView, -1, 0, new Function1() { // from class: com.oplus.aiunit.vision.td9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryDetailFragment.f1((LinearLayout.LayoutParams) obj);
            }
        }, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit f1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(6.0f);
        return Unit.INSTANCE;
    }

    public static final Unit i1(final HistoryDetailFragment historyDetailFragment, final FeedbackOption feedbackOption, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.w6(historyDetailFragment, category, false, false, new Function1() { // from class: com.oplus.aiunit.vision.yd9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryDetailFragment.j1(this.i, feedbackOption, (HCOUIPreference) obj);
            }
        }, 3, null);
        PrefDsl.w6(historyDetailFragment, category, false, false, new Function1() { // from class: com.oplus.aiunit.vision.zd9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryDetailFragment.n1(this.i, feedbackOption, (HCOUIPreference) obj);
            }
        }, 3, null);
        PrefDsl.w6(historyDetailFragment, category, false, false, new Function1() { // from class: com.oplus.aiunit.vision.ae9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryDetailFragment.o1(this.i, feedbackOption, (HCOUIPreference) obj);
            }
        }, 3, null);
        PrefDsl.w6(historyDetailFragment, category, false, false, new Function1() { // from class: com.oplus.aiunit.vision.be9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryDetailFragment.q1(this.i, feedbackOption, (HCOUIPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit j1(final HistoryDetailFragment historyDetailFragment, final FeedbackOption feedbackOption, HCOUIPreference text) {
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setTitle(historyDetailFragment.getString(R$string.device_settings_history_log_state));
        if (TextUtils.isEmpty(feedbackOption.getFid())) {
            text.j(historyDetailFragment.getString(R$string.device_settings_feedback_result_fail));
            FragmentActivity fragmentActivityRequireActivity = historyDetailFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            text.k(historyDetailFragment.errorColor(fragmentActivityRequireActivity));
            historyDetailFragment.m7(text, new Function1() { // from class: com.oplus.aiunit.vision.sd9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return HistoryDetailFragment.k1(this.i, feedbackOption, (Preference) obj);
                }
            });
        } else {
            text.j(historyDetailFragment.getString(R$string.device_settings_history_log_state_done));
            FragmentActivity fragmentActivityRequireActivity2 = historyDetailFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            text.k(historyDetailFragment.themeColor(fragmentActivityRequireActivity2));
        }
        return Unit.INSTANCE;
    }

    public static final Unit k1(HistoryDetailFragment historyDetailFragment, FeedbackOption feedbackOption, Preference preference) {
        Intrinsics.checkNotNullParameter(preference, "<unused var>");
        DeviceLogSyncActivity.Companion companion = DeviceLogSyncActivity.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = historyDetailFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        companion.a(fragmentActivityRequireActivity, feedbackOption);
        historyDetailFragment.requireActivity().finish();
        return Unit.INSTANCE;
    }

    public static final Unit n1(HistoryDetailFragment historyDetailFragment, FeedbackOption feedbackOption, HCOUIPreference text) {
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setTitle(historyDetailFragment.getString(R$string.device_settings_history_log_time));
        Long recentTime = feedbackOption.getRecentTime();
        text.j(i55.r(Long.valueOf(recentTime != null ? recentTime.longValue() : feedbackOption.getFeedbackTime())));
        return Unit.INSTANCE;
    }

    public static final Unit o1(HistoryDetailFragment historyDetailFragment, FeedbackOption feedbackOption, HCOUIPreference text) {
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setTitle(historyDetailFragment.getString(R$string.device_settings_history_log_type));
        text.setVisible(!TextUtils.isEmpty(feedbackOption.getLogType()));
        String logType = feedbackOption.getLogType();
        if (logType == null) {
            logType = "";
        }
        text.j(logType);
        return Unit.INSTANCE;
    }

    public static final Unit q1(final HistoryDetailFragment historyDetailFragment, final FeedbackOption feedbackOption, HCOUIPreference text) {
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setTitle(historyDetailFragment.getString(R$string.device_settings_history_log_id));
        text.j(feedbackOption.getFid());
        text.setVisible(!TextUtils.isEmpty(feedbackOption.getFid()));
        historyDetailFragment.m7(text, new Function1() { // from class: com.oplus.aiunit.vision.ce9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryDetailFragment.r1(this.i, feedbackOption, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit r1(HistoryDetailFragment historyDetailFragment, FeedbackOption feedbackOption, Preference preference) {
        Intrinsics.checkNotNullParameter(preference, "<unused var>");
        zci.d().i(historyDetailFragment.getActivity(), feedbackOption.getFid(), feedbackOption.getFid());
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        final FeedbackOption feedbackOptionC;
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        UIState<FeedbackOption> value = q0().F().getValue();
        if (value == null || (feedbackOptionC = value.c()) == null) {
            return;
        }
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.qd9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryDetailFragment.i1(this.i, feedbackOptionC, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.wd9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HistoryDetailFragment.W0(this.i, feedbackOptionC, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
