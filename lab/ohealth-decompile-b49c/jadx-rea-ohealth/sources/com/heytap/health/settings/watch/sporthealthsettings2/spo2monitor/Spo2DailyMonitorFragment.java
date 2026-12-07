package com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUIListPreference;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.settings.R$drawable;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.Spo2DailyMonitorFragment;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.evj;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2DailyMonitorFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2DailyMonitorViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpo2DailyMonitorUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Spo2DailyMonitorUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2DailyMonitorFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n1#1,179:1\n107#2,7:180\n116#2,6:187\n107#2,7:193\n116#2,6:200\n*S KotlinDebug\n*F\n+ 1 Spo2DailyMonitorUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2DailyMonitorFragment\n*L\n47#1:180,7\n55#1:187,6\n56#1:193,7\n67#1:200,6\n*E\n"})
/* loaded from: classes11.dex */
public final class Spo2DailyMonitorFragment extends BasicPreferenceFragment<Spo2DailyMonitorViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 Spo2DailyMonitorUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2DailyMonitorFragment\n*L\n1#1,130:1\n200#2:131\n68#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$1\n*L\n117#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof evj)) {
                obj = null;
            }
            evj evjVar = (evj) obj;
            Intrinsics.checkNotNull(evjVar);
            return Boolean.valueOf(evjVar.getSpo2AllDayMonitorEnable() && evjVar.getLowSpo2WarningEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class b implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public b(Preference preference) {
            this.i = preference;
        }

        public final void a(Boolean bool) {
            Preference preference = this.i;
            Intrinsics.checkNotNull(bool);
            preference.setEnabled(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 Spo2DailyMonitorUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2DailyMonitorFragment\n*L\n1#1,130:1\n200#2:131\n47#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class c implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof evj)) {
                obj = null;
            }
            evj evjVar = (evj) obj;
            Intrinsics.checkNotNull(evjVar);
            return Boolean.valueOf(evjVar.getSpo2AllDayMonitorEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class d implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public d(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
            this.i = cOUISwitchLoadingPreference;
        }

        public final void a(Boolean bool) {
            this.i.j();
            COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.i;
            Intrinsics.checkNotNull(bool);
            cOUISwitchLoadingPreference.setChecked(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 Spo2DailyMonitorUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2DailyMonitorFragment\n*L\n1#1,130:1\n200#2:131\n56#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class e implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof evj)) {
                obj = null;
            }
            evj evjVar = (evj) obj;
            Intrinsics.checkNotNull(evjVar);
            return Boolean.valueOf(evjVar.getLowSpo2WarningEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class f implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public f(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
            this.i = cOUISwitchLoadingPreference;
        }

        public final void a(Boolean bool) {
            this.i.j();
            COUISwitchLoadingPreference cOUISwitchLoadingPreference = this.i;
            Intrinsics.checkNotNull(bool);
            cOUISwitchLoadingPreference.setChecked(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 Spo2DailyMonitorUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2DailyMonitorFragment\n*L\n1#1,130:1\n200#2:131\n55#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$1\n*L\n117#1:131\n*E\n"})
    public static final class g implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof evj)) {
                obj = null;
            }
            evj evjVar = (evj) obj;
            Intrinsics.checkNotNull(evjVar);
            return Boolean.valueOf(evjVar.getSpo2AllDayMonitorEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class h implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public h(Preference preference) {
            this.i = preference;
        }

        public final void a(Boolean bool) {
            Preference preference = this.i;
            Intrinsics.checkNotNull(bool);
            preference.setEnabled(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    public static final Unit A1(Spo2DailyMonitorFragment spo2DailyMonitorFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        spo2DailyMonitorFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        textView.setText(R$string.band_to_understanding_blood_oxygen_tip2);
        return Unit.INSTANCE;
    }

    public static final Unit B1(Spo2DailyMonitorFragment spo2DailyMonitorFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        spo2DailyMonitorFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        textView.setText(R$string.band_to_understanding_blood_oxygen_tip3);
        return Unit.INSTANCE;
    }

    public static final Unit C1(Spo2DailyMonitorFragment spo2DailyMonitorFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        spo2DailyMonitorFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        ViewDsl.I1(spo2DailyMonitorFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.lvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.L1((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(spo2DailyMonitorFragment.themeColor(context));
        textView.setText(R$string.band_understand_more_tips);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mvj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Spo2DailyMonitorFragment.N1(view);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit L1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(6.0f);
        return Unit.INSTANCE;
    }

    public static final void N1(View view) {
        u1.c().a("/bloodoxygen/BloodOxygenDescriptionActivity").navigation();
    }

    public static final Unit c1(final Spo2DailyMonitorFragment spo2DailyMonitorFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        layoutDsl.setClickable(false);
        spo2DailyMonitorFragment.icon(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.uvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.e1(this.i, (ImageView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit e1(Spo2DailyMonitorFragment spo2DailyMonitorFragment, ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setImageResource(R$drawable.settings_device_spo2_monitor);
        ViewDsl.I1(spo2DailyMonitorFragment, icon, -1, w0h.b(256.0f), null, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit f1(final Spo2DailyMonitorFragment spo2DailyMonitorFragment, final evj evjVar, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(spo2DailyMonitorFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.vvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.o1(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        PrefDsl.F9(spo2DailyMonitorFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.wvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.q1(this.i, evjVar, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        PrefDsl.d6(spo2DailyMonitorFragment, category, "low_warning", false, new Function1() { // from class: com.oplus.aiunit.vision.xvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.i1(this.i, (COUIListPreference) obj);
            }
        }, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit i1(final Spo2DailyMonitorFragment spo2DailyMonitorFragment, final COUIListPreference singleSelect) {
        Intrinsics.checkNotNullParameter(singleSelect, "$this$singleSelect");
        singleSelect.setDialogTitle(R$string.settings_spo2_watch_step_goal);
        singleSelect.setDialogMessage(R$string.settings_spo2_low_warning_tip3);
        singleSelect.setEntries(new String[]{"80%", "85%", "90%"});
        singleSelect.setEntryValues(new String[]{"80", "85", "90"});
        singleSelect.setTitle(R$string.band_low_blood_oxygen_warning_value);
        LiveData<Y> liveDataX = spo2DailyMonitorFragment.q0().x(new a());
        Object context = singleSelect.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new Spo2DailyMonitorFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(singleSelect)));
        spo2DailyMonitorFragment.r0(spo2DailyMonitorFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.nvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.k1((evj) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.ovj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Spo2DailyMonitorFragment.n1(singleSelect, ((Integer) obj).intValue());
            }
        });
        spo2DailyMonitorFragment.s4(singleSelect, new Function1() { // from class: com.oplus.aiunit.vision.pvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.j1(this.i, singleSelect, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit j1(Spo2DailyMonitorFragment spo2DailyMonitorFragment, COUIListPreference cOUIListPreference, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(spo2DailyMonitorFragment), null, null, new Spo2DailyMonitorFragment$showScreen$2$3$4$1(cOUIListPreference, it, spo2DailyMonitorFragment, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Integer k1(evj changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getLowSpo2WarningValue());
    }

    public static final void n1(COUIListPreference cOUIListPreference, int i) {
        cOUIListPreference.setValue(String.valueOf(i));
        cOUIListPreference.o(i + "%");
    }

    public static final Unit o1(Spo2DailyMonitorFragment spo2DailyMonitorFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.band_blood_oxygen_monitor);
        switchLoading.setSummary(R$string.band_blood_oxygen_monitor_desc);
        LiveData<Y> liveDataX = spo2DailyMonitorFragment.q0().x(new c());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new Spo2DailyMonitorFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new d(switchLoading)));
        switchLoading.m(new Spo2DailyMonitorFragment$showScreen$2$1$2(spo2DailyMonitorFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit q1(Spo2DailyMonitorFragment spo2DailyMonitorFragment, evj evjVar, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.band_low_blood_oxygen_warning_title);
        switchLoading.setSummary(R$string.band_low_blood_oxygen_warning_desc);
        LiveData<Y> liveDataX = spo2DailyMonitorFragment.q0().x(new g());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new Spo2DailyMonitorFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new h(switchLoading)));
        LiveData<Y> liveDataX2 = spo2DailyMonitorFragment.q0().x(new e());
        Object context2 = switchLoading.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX2.observe((LifecycleOwner) context2, new Spo2DailyMonitorFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new f(switchLoading)));
        switchLoading.m(new Spo2DailyMonitorFragment$showScreen$2$2$3(spo2DailyMonitorFragment, evjVar, null));
        return Unit.INSTANCE;
    }

    public static final Unit r1(final Spo2DailyMonitorFragment spo2DailyMonitorFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        ViewDsl.o3(spo2DailyMonitorFragment, layoutDsl, w0h.b(32.0f), 0, 2, null);
        spo2DailyMonitorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.yvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.s1(this.i, (TextView) obj);
            }
        });
        spo2DailyMonitorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.zvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.u1(this.i, (TextView) obj);
            }
        });
        spo2DailyMonitorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.awj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.v1(this.i, (TextView) obj);
            }
        });
        spo2DailyMonitorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.ivj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.A1(this.i, (TextView) obj);
            }
        });
        spo2DailyMonitorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.jvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.B1(this.i, (TextView) obj);
            }
        });
        spo2DailyMonitorFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.kvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.C1(this.i, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit s1(Spo2DailyMonitorFragment spo2DailyMonitorFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        spo2DailyMonitorFragment.preferenceTitleStyle(textView, Float.valueOf(12.0f));
        ViewDsl.I1(spo2DailyMonitorFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.qvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.t1((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        textView.setText(R$string.band_to_understanding_blood_oxygen);
        return Unit.INSTANCE;
    }

    public static final Unit t1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(26.0f);
        linearParam.bottomMargin = w0h.b(4.0f);
        return Unit.INSTANCE;
    }

    public static final Unit u1(Spo2DailyMonitorFragment spo2DailyMonitorFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        spo2DailyMonitorFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        textView.setText(R$string.band_to_understanding_blood_oxygen_tip1);
        return Unit.INSTANCE;
    }

    public static final Unit v1(Spo2DailyMonitorFragment spo2DailyMonitorFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        spo2DailyMonitorFragment.preferenceTitleStyle(textView, Float.valueOf(12.0f));
        ViewDsl.I1(spo2DailyMonitorFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.rvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.z1((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        textView.setText(R$string.band_to_spo2_measure_title);
        return Unit.INSTANCE;
    }

    public static final Unit z1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(26.0f);
        linearParam.bottomMargin = w0h.b(4.0f);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        final evj evjVarX = q0().X();
        int i = R$layout.lib_ui_layout_linearlayout_preference;
        PrefDsl.W5(this, preferenceScreen, i, false, false, new Function1() { // from class: com.oplus.aiunit.vision.hvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.c1(this.i, (LinearLayout) obj);
            }
        }, 6, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.svj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.f1(this.i, evjVarX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.W5(this, preferenceScreen, i, false, false, new Function1() { // from class: com.oplus.aiunit.vision.tvj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2DailyMonitorFragment.r1(this.i, (LinearLayout) obj);
            }
        }, 6, null);
    }
}
