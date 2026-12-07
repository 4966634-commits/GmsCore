package com.heytap.health.doctor;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.card.COUICardInstructionPreference;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.picker.COUITimeLimitPicker;
import com.coui.appcompat.preference.COUICheckBoxPreference;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.preference.COUIInputPreference;
import com.coui.appcompat.preference.COUIListPreference;
import com.coui.appcompat.preference.COUIMarkPreference;
import com.coui.appcompat.preference.COUIMarkWithDividerPreference;
import com.coui.appcompat.preference.COUIMenuPreference;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment;
import com.coui.appcompat.preference.COUISwitchWithDividerPreference;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device_settings.impl.R$drawable;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.doctor.ConnectDoctorActivity;
import com.heytap.health.doctor.ConnectDoctorFragment;
import com.heytap.health.doctor.widget.Scan;
import com.heytap.health.owconnect.diagnosis.Events$OWStep;
import com.heytap.health.owconnect.diagnosis.Events$WConnectEvent;
import com.heytap.health.ui.R$color;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.helper.DialogCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIJumpPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.HCOUISwitchPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.e9d;
import com.oplus.aiunit.vision.f9d;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.ww1;
import com.support.preference.R$style;
import java.util.Calendar;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u001b\u0010\r\u001a\u00020\u0006*\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u0006*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u0006*\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0006*\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/heytap/health/doctor/ConnectDoctorFragment;", "Lcom/coui/appcompat/preference/COUIPreferenceWithAppbarFragment;", "Lcom/heytap/sporthealth/blib/helper/PrefDsl;", "<init>", "()V", "Landroid/widget/TextView;", "", "a6", "(Landroid/widget/TextView;)V", "n3", "Landroid/widget/LinearLayout;", "Lcom/heytap/health/owconnect/diagnosis/Events$OWStep;", "focus", "t5", "(Landroid/widget/LinearLayout;Lcom/heytap/health/owconnect/diagnosis/Events$OWStep;)V", "Landroidx/preference/PreferenceScreen;", "E3", "(Landroidx/preference/PreferenceScreen;)V", "W4", "U6", "", "k0", "()Ljava/lang/String;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/heytap/health/doctor/OWClinicViewModel;", "o", "Lkotlin/Lazy;", "s5", "()Lcom/heytap/health/doctor/OWClinicViewModel;", "vm", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectDoctorActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectDoctorActivity.kt\ncom/heytap/health/doctor/ConnectDoctorFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/WidgetExtKt\n+ 5 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/WidgetExtKt$goTo$2\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,424:1\n172#2,9:425\n256#3,2:434\n256#3,2:436\n256#3,2:442\n256#3,2:444\n256#3,2:446\n256#3,2:448\n256#3,2:450\n256#3,2:452\n157#3,8:454\n256#3,2:463\n256#3,2:465\n256#3,2:467\n256#3,2:469\n256#3,2:471\n256#3,2:473\n256#3,2:475\n256#3,2:477\n779#4,2:438\n781#4:441\n779#5:440\n1#6:462\n*S KotlinDebug\n*F\n+ 1 ConnectDoctorActivity.kt\ncom/heytap/health/doctor/ConnectDoctorFragment\n*L\n81#1:425,9\n112#1:434,2\n116#1:436,2\n206#1:442,2\n209#1:444,2\n201#1:446,2\n222#1:448,2\n225#1:450,2\n217#1:452,2\n188#1:454,8\n249#1:463,2\n259#1:465,2\n269#1:467,2\n302#1:469,2\n313#1:471,2\n341#1:473,2\n351#1:475,2\n361#1:477,2\n132#1:438,2\n132#1:441\n132#1:440\n*E\n"})
/* loaded from: classes10.dex */
public final class ConnectDoctorFragment extends COUIPreferenceWithAppbarFragment implements PrefDsl {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy vm;

    public ConnectDoctorFragment() {
        final Function0 function0 = null;
        this.vm = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(OWClinicViewModel.class), new Function0<ViewModelStore>() { // from class: com.heytap.health.doctor.ConnectDoctorFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelStore invoke() {
                ViewModelStore store = this.requireActivity().getStore();
                Intrinsics.checkNotNullExpressionValue(store, "requireActivity().viewModelStore");
                return store;
            }
        }, new Function0<CreationExtras>() { // from class: com.heytap.health.doctor.ConnectDoctorFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = function0;
                if (function02 != null && (creationExtras = (CreationExtras) function02.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.heytap.health.doctor.ConnectDoctorFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    public static final Unit A3(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(48.0f);
        return Unit.INSTANCE;
    }

    public static final Events$WConnectEvent A5(ConnectDoctorFragment connectDoctorFragment, Events$OWStep events$OWStep, Events$WConnectEvent it) {
        Events$WConnectEvent events$WConnectEventPrevious;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!f9d.c(it)) {
            return it;
        }
        List<Events$WConnectEvent> eventsList = connectDoctorFragment.s5().m().a().getEventsList();
        Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
        ListIterator<Events$WConnectEvent> listIterator = eventsList.listIterator(eventsList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                events$WConnectEventPrevious = null;
                break;
            }
            events$WConnectEventPrevious = listIterator.previous();
            if (events$WConnectEventPrevious.getStep() == events$OWStep) {
                break;
            }
        }
        return events$WConnectEventPrevious;
    }

    public static final Boolean B3(Events$WConnectEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(f9d.e(it));
    }

    public static final Unit B6(final ConnectDoctorFragment connectDoctorFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        layoutDsl.setClickable(false);
        layoutDsl.setEnabled(false);
        ViewDsl.o3(connectDoctorFragment, layoutDsl, w0h.b(32.0f), 0, 2, null);
        layoutDsl.setPadding(layoutDsl.getPaddingLeft(), layoutDsl.getPaddingTop(), layoutDsl.getPaddingRight(), w0h.b(132.0f));
        connectDoctorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.sw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.C6(this.i, (TextView) obj);
            }
        });
        connectDoctorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.ht3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.G6(this.i, (TextView) obj);
            }
        });
        connectDoctorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.it3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.K6(this.i, (TextView) obj);
            }
        });
        for (final Pair<Integer, String> pair : connectDoctorFragment.s5().t()) {
            connectDoctorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.jt3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ConnectDoctorFragment.T6(pair, (TextView) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Unit C3(View view, ConnectDoctorFragment connectDoctorFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        view.setVisibility(bool.booleanValue() ? 0 : 8);
        if (!bool.booleanValue() && connectDoctorFragment.getListView() != null) {
            connectDoctorFragment.getListView().smoothScrollToPosition(0);
        }
        return Unit.INSTANCE;
    }

    public static final Unit C4(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        return Unit.INSTANCE;
    }

    public static final Unit C6(ConnectDoctorFragment connectDoctorFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setTextAppearance(R$style.COUIPreferenceTitleStyle);
        textView.setTextSize(14.0f);
        textView.setText(connectDoctorFragment.getString(R$string.device_settings_doctor_basic_msg));
        textView.setGravity(16);
        ViewDsl.I1(connectDoctorFragment, textView, 0, w0h.b(36.0f), new Function1() { // from class: com.oplus.aiunit.vision.yt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.E6((LinearLayout.LayoutParams) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit E5(COUICompProgressIndicator cOUICompProgressIndicator, Events$WConnectEvent events$WConnectEvent) {
        cOUICompProgressIndicator.setVisibility(events$WConnectEvent == null ? 0 : 8);
        return Unit.INSTANCE;
    }

    public static final Unit E6(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(16.0f);
        return Unit.INSTANCE;
    }

    public static final Unit F3(final ConnectDoctorFragment connectDoctorFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.w6(connectDoctorFragment, category, false, false, new Function1() { // from class: com.oplus.aiunit.vision.qt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.M3(this.i, (HCOUIPreference) obj);
            }
        }, 3, null);
        PrefDsl.W5(connectDoctorFragment, category, R$layout.lib_ui_layout_preference, false, false, new Function1() { // from class: com.oplus.aiunit.vision.st3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.O3(this.i, (LinearLayout) obj);
            }
        }, 6, null);
        return Unit.INSTANCE;
    }

    public static final Unit G6(ConnectDoctorFragment connectDoctorFragment, final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setTextAppearance(R$style.COUIPreferenceSummaryStyle);
        textView.setTextSize(14.0f);
        textView.setVisibility(8);
        Transformations.map(connectDoctorFragment.s5().m().b(), new Function1() { // from class: com.oplus.aiunit.vision.wt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.I6((Events$WConnectEvent) obj);
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.xt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.J6(textView, (Long) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    public static final Unit H5(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        return Unit.INSTANCE;
    }

    public static final Long I6(Events$WConnectEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Pair<Long, Long> pair = ww1.a.a().get(lo4.managerApi.getActiveNodeId());
        if (pair != null) {
            return pair.getFirst();
        }
        return null;
    }

    public static final Unit J6(TextView textView, Long l) {
        if (l != null && l.longValue() > 0) {
            textView.setVisibility(0);
            int i = R$string.device_settings_doctor_connect_time;
            String strR = i55.r(l);
            Intrinsics.checkNotNullExpressionValue(strR, "showDateTime(...)");
            textView.setText(w0h.m(i, strR));
        } else if (e9d.L(e9d.a, null, 1, null)) {
            textView.setVisibility(0);
            int i2 = R$string.device_settings_doctor_connect_time;
            String strR2 = i55.r(Long.valueOf(System.currentTimeMillis()));
            Intrinsics.checkNotNullExpressionValue(strR2, "showDateTime(...)");
            textView.setText(w0h.m(i2, strR2));
        }
        return Unit.INSTANCE;
    }

    public static final Unit K4(ConnectDoctorFragment connectDoctorFragment, final ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setImageResource(R$drawable.device_setting_doctor_ok);
        Transformations.map(connectDoctorFragment.s5().m().b(), new Function1() { // from class: com.oplus.aiunit.vision.kv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.L4((Events$WConnectEvent) obj);
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.lv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.N4(icon, (Boolean) obj);
            }
        }));
        connectDoctorFragment.linearParam(icon, w0h.b(20.0f), w0h.b(20.0f), new Function1() { // from class: com.oplus.aiunit.vision.mv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.O4((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit K6(ConnectDoctorFragment connectDoctorFragment, final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setTextAppearance(R$style.COUIPreferenceSummaryStyle);
        textView.setTextSize(14.0f);
        textView.setVisibility(8);
        Transformations.map(connectDoctorFragment.s5().m().b(), new Function1() { // from class: com.oplus.aiunit.vision.ut3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.M6((Events$WConnectEvent) obj);
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.vt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.S6(textView, (Long) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    public static final Boolean L4(Events$WConnectEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (f9d.c(it)) {
            return null;
        }
        return Boolean.valueOf(f9d.g(it));
    }

    public static final Unit L5(final ConnectDoctorFragment connectDoctorFragment, final Events$OWStep events$OWStep, final ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setImageResource(R$drawable.device_setting_doctor_ok);
        Transformations.map(connectDoctorFragment.s5().m().b(), new Function1() { // from class: com.oplus.aiunit.vision.iw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.O5(this.i, events$OWStep, (Events$WConnectEvent) obj);
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.jw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.R5(icon, (Events$WConnectEvent) obj);
            }
        }));
        connectDoctorFragment.linearParam(icon, w0h.b(20.0f), w0h.b(20.0f), new Function1() { // from class: com.oplus.aiunit.vision.kw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.S5((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit M3(ConnectDoctorFragment connectDoctorFragment, HCOUIPreference text) {
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setTitle(connectDoctorFragment.getString(R$string.device_settings_doctor_check_items));
        return Unit.INSTANCE;
    }

    public static final Long M6(Events$WConnectEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Pair<Long, Long> pair = ww1.a.a().get(lo4.managerApi.getActiveNodeId());
        if (pair != null) {
            return pair.getFirst();
        }
        return null;
    }

    public static final Unit N4(ImageView imageView, Boolean bool) {
        imageView.setVisibility(Intrinsics.areEqual(bool, Boolean.TRUE) ? 0 : 8);
        return Unit.INSTANCE;
    }

    public static final Unit O3(final ConnectDoctorFragment connectDoctorFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        layoutDsl.setOrientation(1);
        layoutDsl.setClickable(false);
        layoutDsl.setEnabled(false);
        ViewDsl.B8(connectDoctorFragment, layoutDsl, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.su3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.P3(this.i, (COUICheckedLinearLayout) obj);
            }
        }, 3, null);
        ViewDsl.B8(connectDoctorFragment, layoutDsl, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.tu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.i4(this.i, (COUICheckedLinearLayout) obj);
            }
        }, 3, null);
        ViewDsl.B8(connectDoctorFragment, layoutDsl, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.uu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.l4(this.i, (COUICheckedLinearLayout) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit O4(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        return Unit.INSTANCE;
    }

    public static final Events$WConnectEvent O5(ConnectDoctorFragment connectDoctorFragment, Events$OWStep events$OWStep, Events$WConnectEvent it) {
        Events$WConnectEvent events$WConnectEventPrevious;
        Intrinsics.checkNotNullParameter(it, "it");
        List<Events$WConnectEvent> eventsList = connectDoctorFragment.s5().m().a().getEventsList();
        Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
        ListIterator<Events$WConnectEvent> listIterator = eventsList.listIterator(eventsList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                events$WConnectEventPrevious = null;
                break;
            }
            events$WConnectEventPrevious = listIterator.previous();
            if (events$WConnectEventPrevious.getStep() == events$OWStep) {
                break;
            }
        }
        return events$WConnectEventPrevious;
    }

    public static final Unit P3(final ConnectDoctorFragment connectDoctorFragment, COUICheckedLinearLayout row) {
        Intrinsics.checkNotNullParameter(row, "$this$row");
        connectDoctorFragment.textView(row, new Function1() { // from class: com.oplus.aiunit.vision.bv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.Q3(this.i, (TextView) obj);
            }
        });
        connectDoctorFragment.icon(row, new Function1() { // from class: com.oplus.aiunit.vision.cv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.Y3(this.i, (ImageView) obj);
            }
        });
        connectDoctorFragment.icon(row, new Function1() { // from class: com.oplus.aiunit.vision.dv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.c4(this.i, (ImageView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit P4(ConnectDoctorFragment connectDoctorFragment, final ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setImageResource(R$drawable.device_setting_doctor_error);
        Transformations.map(connectDoctorFragment.s5().m().b(), new Function1() { // from class: com.oplus.aiunit.vision.dw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.Q4((Events$WConnectEvent) obj);
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.ew3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.R4(icon, (Boolean) obj);
            }
        }));
        connectDoctorFragment.linearParam(icon, w0h.b(20.0f), w0h.b(20.0f), new Function1() { // from class: com.oplus.aiunit.vision.gw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.T4((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit Q3(ConnectDoctorFragment connectDoctorFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        connectDoctorFragment.a6(textView);
        textView.setText(connectDoctorFragment.getString(R$string.device_settings_doctor_check_hfp));
        connectDoctorFragment.linearParam(textView, -1, w0h.b(48.0f), new Function1() { // from class: com.oplus.aiunit.vision.nv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.V3((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Boolean Q4(Events$WConnectEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (f9d.c(it)) {
            return null;
        }
        return Boolean.valueOf(f9d.e(it));
    }

    public static final Unit R4(ImageView imageView, Boolean bool) {
        imageView.setVisibility(Intrinsics.areEqual(bool, Boolean.TRUE) ? 0 : 8);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit R5(ImageView imageView, Events$WConnectEvent events$WConnectEvent) {
        boolean z;
        if (events$WConnectEvent != null) {
            z = events$WConnectEvent.getConnect();
        }
        imageView.setVisibility(z ? 0 : 8);
        return Unit.INSTANCE;
    }

    public static final Unit S5(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        return Unit.INSTANCE;
    }

    public static final Unit S6(TextView textView, Long l) {
        if (l != null && l.longValue() > 0) {
            textView.setVisibility(0);
            int i = R$string.device_settings_doctor_connect_time;
            String strR = i55.r(l);
            Intrinsics.checkNotNullExpressionValue(strR, "showDateTime(...)");
            textView.setText(w0h.m(i, strR));
        } else if (e9d.L(e9d.a, null, 1, null)) {
            textView.setVisibility(0);
            int i2 = R$string.device_settings_doctor_connect_time;
            String strR2 = i55.r(Long.valueOf(System.currentTimeMillis()));
            Intrinsics.checkNotNullExpressionValue(strR2, "showDateTime(...)");
            textView.setText(w0h.m(i2, strR2));
        }
        return Unit.INSTANCE;
    }

    public static final Unit T4(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        return Unit.INSTANCE;
    }

    public static final Unit T5(final ConnectDoctorFragment connectDoctorFragment, final Events$OWStep events$OWStep, final ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setImageResource(R$drawable.device_setting_doctor_error);
        Transformations.map(connectDoctorFragment.s5().m().b(), new Function1() { // from class: com.oplus.aiunit.vision.ow3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.V5(this.i, events$OWStep, (Events$WConnectEvent) obj);
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.pw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.X5(icon, (Events$WConnectEvent) obj);
            }
        }));
        connectDoctorFragment.linearParam(icon, w0h.b(20.0f), w0h.b(20.0f), new Function1() { // from class: com.oplus.aiunit.vision.rw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.Y5((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit T6(Pair pair, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setTextAppearance(R$style.COUIPreferenceSummaryStyle);
        textView.setTextSize(14.0f);
        textView.setText(w0h.m(((Number) pair.getFirst()).intValue(), (String) pair.getSecond()));
        return Unit.INSTANCE;
    }

    public static final Unit V3(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static final Events$WConnectEvent V5(ConnectDoctorFragment connectDoctorFragment, Events$OWStep events$OWStep, Events$WConnectEvent it) {
        Events$WConnectEvent events$WConnectEventPrevious;
        Intrinsics.checkNotNullParameter(it, "it");
        List<Events$WConnectEvent> eventsList = connectDoctorFragment.s5().m().a().getEventsList();
        Intrinsics.checkNotNullExpressionValue(eventsList, "getEventsList(...)");
        ListIterator<Events$WConnectEvent> listIterator = eventsList.listIterator(eventsList.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                events$WConnectEventPrevious = null;
                break;
            }
            events$WConnectEventPrevious = listIterator.previous();
            if (events$WConnectEventPrevious.getStep() == events$OWStep) {
                break;
            }
        }
        Events$WConnectEvent events$WConnectEvent = events$WConnectEventPrevious;
        if (events$WConnectEvent != null) {
            return events$WConnectEvent;
        }
        if (f9d.c(it)) {
            return null;
        }
        return it;
    }

    public static final Unit V6(final ConnectDoctorFragment connectDoctorFragment, final HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setVisible(false);
        connectDoctorFragment.mapChangeNoNull(connectDoctorFragment.s5().v(), new Function1() { // from class: com.oplus.aiunit.vision.du3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.X6((Pair) obj);
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.eu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.Y6(category, (Boolean) obj);
            }
        }));
        PrefDsl.w6(connectDoctorFragment, category, false, false, new Function1() { // from class: com.oplus.aiunit.vision.fu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.e7(this.i, (HCOUIPreference) obj);
            }
        }, 3, null);
        PrefDsl.W5(connectDoctorFragment, category, com.heytap.health.device_settings.impl.R$layout.settings_doctor_layout_preference, false, false, new Function1() { // from class: com.oplus.aiunit.vision.gu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.i7(this.i, (LinearLayout) obj);
            }
        }, 6, null);
        return Unit.INSTANCE;
    }

    public static final Unit X5(ImageView imageView, Events$WConnectEvent events$WConnectEvent) {
        imageView.setVisibility(events$WConnectEvent != null && !events$WConnectEvent.getConnect() ? 0 : 8);
        return Unit.INSTANCE;
    }

    public static final Boolean X6(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.getSecond() != null);
    }

    public static final Unit Y3(ConnectDoctorFragment connectDoctorFragment, final ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setImageResource(R$drawable.device_setting_doctor_ok);
        Transformations.map(connectDoctorFragment.s5().m().b(), new Function1() { // from class: com.oplus.aiunit.vision.vv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ConnectDoctorFragment.Z3((Events$WConnectEvent) obj));
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.wv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.a4(icon, (Boolean) obj);
            }
        }));
        connectDoctorFragment.linearParam(icon, w0h.b(20.0f), w0h.b(20.0f), new Function1() { // from class: com.oplus.aiunit.vision.xv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.b4((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit Y5(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        return Unit.INSTANCE;
    }

    public static final Unit Y6(HCOUIPreferenceCategory hCOUIPreferenceCategory, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        hCOUIPreferenceCategory.setVisible(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final boolean Z3(Events$WConnectEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return e9d.L(e9d.a, null, 1, null);
    }

    public static final Unit Z4(final ConnectDoctorFragment connectDoctorFragment, final HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setVisible(false);
        connectDoctorFragment.mapChangeNoNull(connectDoctorFragment.s5().v(), new Function1() { // from class: com.oplus.aiunit.vision.ju3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.a5((Pair) obj);
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.ku3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.f5(category, (Boolean) obj);
            }
        }));
        PrefDsl.w6(connectDoctorFragment, category, false, false, new Function1() { // from class: com.oplus.aiunit.vision.lu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.g5(this.i, (HCOUIPreference) obj);
            }
        }, 3, null);
        PrefDsl.W5(connectDoctorFragment, category, R$layout.lib_ui_layout_preference, false, false, new Function1() { // from class: com.oplus.aiunit.vision.mu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.h5(this.i, (LinearLayout) obj);
            }
        }, 6, null);
        return Unit.INSTANCE;
    }

    public static final Unit a4(ImageView imageView, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        imageView.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    public static final Boolean a5(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.getFirst() != null);
    }

    public static final Unit b4(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        return Unit.INSTANCE;
    }

    public static final Unit c4(ConnectDoctorFragment connectDoctorFragment, final ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setImageResource(R$drawable.device_setting_doctor_error);
        Transformations.map(connectDoctorFragment.s5().m().b(), new Function1() { // from class: com.oplus.aiunit.vision.ov3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ConnectDoctorFragment.d4((Events$WConnectEvent) obj));
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.pv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.g4(icon, (Boolean) obj);
            }
        }));
        connectDoctorFragment.linearParam(icon, w0h.b(20.0f), w0h.b(20.0f), new Function1() { // from class: com.oplus.aiunit.vision.qv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.h4((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final boolean d4(Events$WConnectEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return e9d.N(e9d.a, null, 1, null);
    }

    public static final Unit e6(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        return Unit.INSTANCE;
    }

    public static final Unit e7(ConnectDoctorFragment connectDoctorFragment, HCOUIPreference text) {
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setTitle(connectDoctorFragment.getString(R$string.device_settings_doctor_report_suggest));
        return Unit.INSTANCE;
    }

    public static final Unit f5(HCOUIPreferenceCategory hCOUIPreferenceCategory, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        hCOUIPreferenceCategory.setVisible(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final Unit g4(ImageView imageView, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        imageView.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    public static final Unit g5(ConnectDoctorFragment connectDoctorFragment, HCOUIPreference text) {
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setTitle(connectDoctorFragment.getString(R$string.device_settings_doctor_report_result));
        return Unit.INSTANCE;
    }

    public static final boolean g6(Events$WConnectEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return f9d.g(it);
    }

    public static final Unit h4(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        return Unit.INSTANCE;
    }

    public static final Unit h5(final ConnectDoctorFragment connectDoctorFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        layoutDsl.setEnabled(false);
        layoutDsl.setOrientation(1);
        connectDoctorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.ou3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.m5(this.i, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit i4(final ConnectDoctorFragment connectDoctorFragment, COUICheckedLinearLayout row) {
        Intrinsics.checkNotNullParameter(row, "$this$row");
        connectDoctorFragment.textView(row, new Function1() { // from class: com.oplus.aiunit.vision.ev3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.j4(this.i, (TextView) obj);
            }
        });
        connectDoctorFragment.t5(row, Events$OWStep.KSC);
        return Unit.INSTANCE;
    }

    public static final Unit i6(final ConnectDoctorFragment connectDoctorFragment, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.jv3
                @Override // java.lang.Runnable
                public final void run() {
                    ConnectDoctorFragment.k6(this.i);
                }
            }, 1000L);
        }
        return Unit.INSTANCE;
    }

    public static final Unit i7(final ConnectDoctorFragment connectDoctorFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        layoutDsl.setEnabled(false);
        connectDoctorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.pu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.j7(this.i, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit j4(ConnectDoctorFragment connectDoctorFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        connectDoctorFragment.a6(textView);
        textView.setText(connectDoctorFragment.getString(R$string.device_settings_doctor_check_ksc));
        connectDoctorFragment.linearParam(textView, -1, w0h.b(48.0f), new Function1() { // from class: com.oplus.aiunit.vision.hw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.k4((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit j7(ConnectDoctorFragment connectDoctorFragment, final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        connectDoctorFragment.a6(textView);
        connectDoctorFragment.mapChangeNoNull(connectDoctorFragment.s5().v(), new Function1() { // from class: com.oplus.aiunit.vision.zu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.k7((Pair) obj);
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.av3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.n7(textView, (String) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    public static final Unit k4(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static final void k6(ConnectDoctorFragment connectDoctorFragment) {
        FragmentActivity fragmentActivityRequireActivity = connectDoctorFragment.requireActivity();
        Intent intent = new Intent(connectDoctorFragment.requireActivity(), (Class<?>) ConnectSuccessActivity.class);
        Unit unit = Unit.INSTANCE;
        fragmentActivityRequireActivity.startActivity(intent);
        connectDoctorFragment.requireActivity().finish();
    }

    public static final String k7(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (String) it.getSecond();
    }

    public static final Unit l4(final ConnectDoctorFragment connectDoctorFragment, COUICheckedLinearLayout row) {
        Intrinsics.checkNotNullParameter(row, "$this$row");
        connectDoctorFragment.textView(row, new Function1() { // from class: com.oplus.aiunit.vision.fv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.m4(this.i, (TextView) obj);
            }
        });
        ViewDsl.l7(connectDoctorFragment, row, 0, new Function1() { // from class: com.oplus.aiunit.vision.gv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.w4(this.i, (COUICompProgressIndicator) obj);
            }
        }, 1, null);
        connectDoctorFragment.icon(row, new Function1() { // from class: com.oplus.aiunit.vision.hv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.K4(this.i, (ImageView) obj);
            }
        });
        connectDoctorFragment.icon(row, new Function1() { // from class: com.oplus.aiunit.vision.iv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.P4(this.i, (ImageView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit m4(ConnectDoctorFragment connectDoctorFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        connectDoctorFragment.a6(textView);
        textView.setText(connectDoctorFragment.getString(R$string.device_settings_doctor_check_business_service));
        connectDoctorFragment.linearParam(textView, -1, w0h.b(48.0f), new Function1() { // from class: com.oplus.aiunit.vision.cw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.r4((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit m5(ConnectDoctorFragment connectDoctorFragment, final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        connectDoctorFragment.a6(textView);
        connectDoctorFragment.mapChangeNoNull(connectDoctorFragment.s5().v(), new Function1() { // from class: com.oplus.aiunit.vision.vu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.p5((Pair) obj);
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.wu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.q5(textView, (String) obj);
            }
        }));
        return Unit.INSTANCE;
    }

    public static final Unit n6(final ConnectDoctorFragment connectDoctorFragment, PreferenceScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "$this$screen");
        int i = R$layout.lib_ui_layout_linearlayout_preference;
        PrefDsl.W5(connectDoctorFragment, screen, i, false, false, new Function1() { // from class: com.oplus.aiunit.vision.nu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.q6(this.i, (LinearLayout) obj);
            }
        }, 6, null);
        connectDoctorFragment.U6(screen);
        connectDoctorFragment.W4(screen);
        connectDoctorFragment.E3(screen);
        PrefDsl.W5(connectDoctorFragment, screen, i, false, false, new Function1() { // from class: com.oplus.aiunit.vision.yu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.B6(this.i, (LinearLayout) obj);
            }
        }, 6, null);
        return Unit.INSTANCE;
    }

    public static final Unit n7(TextView textView, String str) {
        textView.setText(str);
        return Unit.INSTANCE;
    }

    public static final String p5(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (String) it.getFirst();
    }

    public static final Unit q3(final ConnectDoctorFragment connectDoctorFragment, FrameLayout bottomButton) {
        Intrinsics.checkNotNullParameter(bottomButton, "$this$bottomButton");
        ViewDsl.E0(connectDoctorFragment, bottomButton, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.nt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.s3(this.i, (COUICheckedLinearLayout) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit q5(TextView textView, String str) {
        textView.setText(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit q6(final ConnectDoctorFragment connectDoctorFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        layoutDsl.setEnabled(false);
        layoutDsl.setClickable(false);
        ViewDsl.o3(connectDoctorFragment, layoutDsl, w0h.b(32.0f), 0, 2, null);
        layoutDsl.setGravity(1);
        Context context = layoutDsl.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final Scan scan = new Scan(context, null, 2, 0 == true ? 1 : 0);
        layoutDsl.addView(scan, w0h.b(120.0f), w0h.b(120.0f));
        connectDoctorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.lt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.r6(this.i, scan, (TextView) obj);
            }
        });
        connectDoctorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.mt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.y6(this.i, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit r4(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static final Unit r6(final ConnectDoctorFragment connectDoctorFragment, final Scan scan, final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setTextAppearance(R$style.COUIPreferenceTitleStyle);
        textView.setTextSize(24.0f);
        connectDoctorFragment.observerOne(connectDoctorFragment.s5().m().b(), new Function1() { // from class: com.oplus.aiunit.vision.zt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ConnectDoctorFragment.t6((Events$WConnectEvent) obj));
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.au3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.v6(textView, scan, connectDoctorFragment, (Boolean) obj);
            }
        }));
        textView.setTextAlignment(4);
        ViewDsl.I1(connectDoctorFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.bu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.x6((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit s3(final ConnectDoctorFragment connectDoctorFragment, COUICheckedLinearLayout column) {
        Intrinsics.checkNotNullParameter(column, "$this$column");
        ViewDsl.o3(connectDoctorFragment, column, w0h.b(32.0f), 0, 2, null);
        Context context = column.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iThemeBgColor = connectDoctorFragment.themeBgColor(context);
        Context context2 = column.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ViewDsl.C5(connectDoctorFragment, column, null, new int[]{0, iThemeBgColor, connectDoctorFragment.themeBgColor(context2)}, new Function1() { // from class: com.oplus.aiunit.vision.hu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.t3((GradientDrawable) obj);
            }
        }, 1, null);
        connectDoctorFragment.button(column, new Function1() { // from class: com.oplus.aiunit.vision.iu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.u3(this.i, (COUIButton) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit t3(GradientDrawable background) {
        Intrinsics.checkNotNullParameter(background, "$this$background");
        return Unit.INSTANCE;
    }

    public static final boolean t6(Events$WConnectEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return f9d.c(it);
    }

    public static final Unit u3(final ConnectDoctorFragment connectDoctorFragment, COUIButton button) {
        Intrinsics.checkNotNullParameter(button, "$this$button");
        button.setText(connectDoctorFragment.getString(R$string.device_settings_doctor_reconnect));
        button.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.qu3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConnectDoctorFragment.v3(this.i, view);
            }
        });
        connectDoctorFragment.linearParam(button, -1, w0h.b(44.0f), new Function1() { // from class: com.oplus.aiunit.vision.ru3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.A3((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit u5(final ConnectDoctorFragment connectDoctorFragment, final Events$OWStep events$OWStep, final COUICompProgressIndicator loading) {
        Intrinsics.checkNotNullParameter(loading, "$this$loading");
        Transformations.map(connectDoctorFragment.s5().m().b(), new Function1() { // from class: com.oplus.aiunit.vision.lw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.A5(this.i, events$OWStep, (Events$WConnectEvent) obj);
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.mw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.E5(loading, (Events$WConnectEvent) obj);
            }
        }));
        connectDoctorFragment.linearParam(loading, w0h.b(20.0f), w0h.b(20.0f), new Function1() { // from class: com.oplus.aiunit.vision.nw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.H5((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void v3(final ConnectDoctorFragment connectDoctorFragment, View view) {
        pqc.a().c("moduleid", 7);
        connectDoctorFragment.getListView().smoothScrollToPosition(0);
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.xu3
            @Override // java.lang.Runnable
            public final void run() {
                ConnectDoctorFragment.w3(this.i);
            }
        }, 333L);
    }

    public static final Unit v6(TextView textView, Scan scan, ConnectDoctorFragment connectDoctorFragment, Boolean bool) {
        String string;
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            scan.f();
            string = connectDoctorFragment.getString(R$string.device_settings_doctor_check_finish);
        } else {
            scan.e();
            string = connectDoctorFragment.getString(R$string.device_settings_doctor_check_ing);
        }
        textView.setText(string);
        return Unit.INSTANCE;
    }

    public static final void w3(ConnectDoctorFragment connectDoctorFragment) {
        connectDoctorFragment.s5().s();
    }

    public static final Unit w4(ConnectDoctorFragment connectDoctorFragment, final COUICompProgressIndicator loading) {
        Intrinsics.checkNotNullParameter(loading, "$this$loading");
        Transformations.map(connectDoctorFragment.s5().m().b(), new Function1() { // from class: com.oplus.aiunit.vision.rv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ConnectDoctorFragment.x4((Events$WConnectEvent) obj));
            }
        }).observe(connectDoctorFragment.requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.sv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.z4(loading, (Boolean) obj);
            }
        }));
        connectDoctorFragment.linearParam(loading, w0h.b(20.0f), w0h.b(20.0f), new Function1() { // from class: com.oplus.aiunit.vision.tv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.C4((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final boolean x4(Events$WConnectEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return f9d.c(it);
    }

    public static final Unit x6(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(16.0f);
        return Unit.INSTANCE;
    }

    public static final Unit y6(ConnectDoctorFragment connectDoctorFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setTextAppearance(R$style.COUIPreferenceSummaryStyle);
        textView.setTextSize(14.0f);
        textView.setTextAlignment(4);
        textView.setText(connectDoctorFragment.getString(R$string.device_settings_doctor_desc));
        ViewDsl.I1(connectDoctorFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.tt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.z6((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit z4(COUICompProgressIndicator cOUICompProgressIndicator, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        cOUICompProgressIndicator.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    public static final Unit z6(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(8.0f);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void E1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUIMenuPreference, Unit> function1) {
        super.E1(cOUIPreferenceCategory, str, z, function1);
    }

    public final void E3(PreferenceScreen preferenceScreen) {
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.ot3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.F3(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void F1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUICardInstructionPreference, Unit> function1) {
        super.F1(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void G7(@NotNull PreferenceScreen preferenceScreen, boolean z, @NotNull String str) {
        super.G7(preferenceScreen, z, str);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void H6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function1) {
        super.H6(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void I2(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super HCOUISwitchPreference, Unit> function1) {
        super.I2(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void I3(@NotNull PreferenceScreen preferenceScreen, boolean z, boolean z2, @NotNull CharSequence charSequence) {
        super.I3(preferenceScreen, z, z2, charSequence);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void M7(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, @NotNull Function1<? super COUINumberPicker, Unit> function1, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function12) {
        super.M7(cOUIPreferenceCategory, str, function1, z, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void P1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super HCOUIJumpPreference, Unit> function1) {
        super.P1(cOUIPreferenceCategory, z, function1);
    }

    public final void U6(PreferenceScreen preferenceScreen) {
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.pt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.V6(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void W2(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, boolean z2, @NotNull Function1<? super HCOUIPreference, Unit> function1) {
        super.W2(cOUIPreferenceCategory, z, z2, function1);
    }

    public final void W4(PreferenceScreen preferenceScreen) {
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.kt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.Z4(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void Y8(@NotNull PreferenceFragmentCompat preferenceFragmentCompat, boolean z, @NotNull Function1<? super PreferenceScreen, Unit> function1) {
        super.Y8(preferenceFragmentCompat, z, function1);
    }

    public final void a6(TextView textView) {
        textView.setTextColor(w0h.e(R$color.black_90alpha));
        textView.setGravity(16);
        textView.setTextSize(14.0f);
        textView.setMinimumHeight(w0h.b(48.0f));
        linearParam(textView, -1, -2, new Function1() { // from class: com.oplus.aiunit.vision.bw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.e6((LinearLayout.LayoutParams) obj);
            }
        });
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void b7(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, @NotNull Function0<Pair<Integer, Integer>> function0, int i, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull Function1<? super COUITimeLimitPicker, Unit> function1, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function12) {
        super.b7(cOUIPreferenceCategory, str, function0, i, function02, function03, function1, z, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void background(@NotNull T t, @NotNull GradientDrawable.Orientation orientation, @ColorInt @NotNull int[] iArr, @NotNull Function1<? super GradientDrawable, Unit> function1) {
        super.background(t, orientation, iArr, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @SuppressLint({"CheckResult"})
    @NotNull
    public View bottomButton(@NotNull BaseActivity baseActivity, @NotNull Function1<? super FrameLayout, Unit> function1) {
        return super.bottomButton(baseActivity, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> FrameLayout box(@NotNull T t, int i, int i2, @NotNull Function1<? super FrameLayout, Unit> function1) {
        return super.box(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void button(@NotNull T t, @NotNull Function1<? super COUIButton, Unit> function1) {
        super.button(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> COUICheckBox checkBox(@NotNull T t, int i, @NotNull Function1<? super COUICheckBox, Unit> function1) {
        return super.checkBox(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void column(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.column(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void d1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUICheckBoxPreference, Unit> function1) {
        super.d1(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void d7(@NotNull PreferenceScreen preferenceScreen, boolean z, @NotNull Function1<? super HCOUIPreferenceCategory, Unit> function1) {
        super.d7(preferenceScreen, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void h1(@NotNull PreferenceGroup preferenceGroup, int i, boolean z, @NotNull Function1<? super ViewGroup, Unit> function1) {
        super.h1(preferenceGroup, i, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void icon(@NotNull ViewGroup viewGroup, @NotNull Function1<? super ImageView, Unit> function1) {
        super.icon(viewGroup, function1);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment
    @NotNull
    public String k0() {
        return "";
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void l6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUISwitchWithDividerPreference, Unit> function1) {
        super.l6(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public LinearLayout.LayoutParams linearParam(@NotNull View view, int i, int i2, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> function1) {
        return super.linearParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void linearlayout(@NotNull T t, int i, int i2, float f, @NotNull Function1<? super LinearLayout, Unit> function1) {
        super.linearlayout(t, i, i2, f, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void loading(@NotNull T t, int i, @NotNull Function1<? super COUICompProgressIndicator, Unit> function1) {
        super.loading(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void m6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUIListPreference, Unit> function1) {
        super.m6(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <X, Y> LiveData<Y> mapChangeNoNull(@NotNull LiveData<X> liveData, @NotNull Function1<? super X, ? extends Y> function1) {
        return super.mapChangeNoNull(liveData, function1);
    }

    public final void n3() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.health.base.base.BaseActivity");
        final View viewBottomButton = bottomButton((BaseActivity) fragmentActivityRequireActivity, new Function1() { // from class: com.oplus.aiunit.vision.uv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.q3(this.i, (FrameLayout) obj);
            }
        });
        viewBottomButton.setVisibility(8);
        mapChangeNoNull(s5().m().b(), new Function1() { // from class: com.oplus.aiunit.vision.fw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.B3((Events$WConnectEvent) obj);
            }
        }).observe(requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.qw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.C3(viewBottomButton, this, (Boolean) obj);
            }
        }));
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <R, T> LiveData<R> observerOne(@NotNull LiveData<T> liveData, @NotNull Function1<? super T, ? extends R> function1) {
        return super.observerOne(liveData, function1);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceWithAppbarFragment, com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        n3();
        observerOne(s5().m().b(), new Function1() { // from class: com.oplus.aiunit.vision.gt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ConnectDoctorFragment.g6((Events$WConnectEvent) obj));
            }
        }).observe(requireActivity(), new ConnectDoctorActivity.a(new Function1() { // from class: com.oplus.aiunit.vision.rt3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.i6(this.i, (Boolean) obj);
            }
        }));
        ViewDsl.x7(this, getListView(), 0, 0, 0, w0h.b(16.0f), 7, null);
        PrefDsl.b8(this, this, false, new Function1() { // from class: com.oplus.aiunit.vision.cu3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.n6(this.i, (PreferenceScreen) obj);
            }
        }, 1, null);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2) {
        super.pading(t, i, i2);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceSummaryStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceSummaryStyle(textView, f);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceTitleStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceTitleStyle(textView, f);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void r5(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, @NotNull Calendar calendar, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function1) {
        super.r5(cOUIPreferenceCategory, str, calendar, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void row(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.row(t, i, i2, function1);
    }

    @NotNull
    public final OWClinicViewModel s5() {
        return (OWClinicViewModel) this.vm.getValue();
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void showCOUIAlertDialog(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super COUIAlertDialogBuilder, Unit> function1) throws Resources.NotFoundException {
        super.showCOUIAlertDialog(activity, str, str2, str3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void spacer(@NotNull T t, int i, int i2, int i3, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.spacer(t, i, i2, i3, layoutParams);
    }

    public final void t5(LinearLayout linearLayout, final Events$OWStep events$OWStep) {
        ViewDsl.l7(this, linearLayout, 0, new Function1() { // from class: com.oplus.aiunit.vision.yv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.u5(this.i, events$OWStep, (COUICompProgressIndicator) obj);
            }
        }, 1, null);
        icon(linearLayout, new Function1() { // from class: com.oplus.aiunit.vision.zv3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.L5(this.i, events$OWStep, (ImageView) obj);
            }
        });
        icon(linearLayout, new Function1() { // from class: com.oplus.aiunit.vision.aw3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ConnectDoctorFragment.T5(this.i, events$OWStep, (ImageView) obj);
            }
        });
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public TextView textView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super TextView, Unit> function1) {
        return super.textView(viewGroup, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public int themeBgColor(@NotNull Context context) {
        return super.themeBgColor(context);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> timeLimitPickerCreater(@NotNull Function0<Pair<Integer, Integer>> function0, int i, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull CharSequence charSequence, @NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super String, Unit> function12) {
        return super.timeLimitPickerCreater(function0, i, function02, function03, charSequence, function1, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void v9(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIMarkWithDividerPreference, Unit> function1) {
        super.v9(cOUIPreferenceCategory, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> valuePickerCreater(@NotNull Function1<? super COUINumberPicker, Unit> function1, @NotNull CharSequence charSequence, @NotNull Function1<Object, Unit> function12, @NotNull Function1<Object, Unit> function13) {
        return super.valuePickerCreater(function1, charSequence, function12, function13);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public View view(@NotNull ViewGroup viewGroup, int i, int i2, @NotNull Function0<? extends View> function0) {
        return super.view(viewGroup, i, i2, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void w1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIMarkPreference, Unit> function1) {
        super.w1(cOUIPreferenceCategory, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void x1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIInputPreference, Unit> function1) {
        super.x1(cOUIPreferenceCategory, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    @Nullable
    public PrefDsl.LayoutPreference x3(@NotNull PreferenceGroup preferenceGroup, int i, boolean z, boolean z2, @NotNull Function1<? super LinearLayout, Unit> function1) {
        return super.x3(preferenceGroup, i, z, z2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void z0(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super HCOUISwitchLoadingPreference, Unit> function1) {
        super.z0(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @SuppressLint({"AutoDispose", "CheckResult"})
    public void bottomButton(@NotNull FrameLayout frameLayout, @NotNull LiveData<String> liveData, @Nullable LiveData<Boolean> liveData2, @Nullable LiveData<Boolean> liveData3, @NotNull Function0<Unit> function0) {
        super.bottomButton(frameLayout, liveData, liveData2, liveData3, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }
}
