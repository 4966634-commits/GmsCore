package com.heytap.health.settings.watch.sporthealthsettings2.snoringriskassessment;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.snoringriskassessment.SnoringRiskFragment;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.SnoringRisk;
import com.oplus.aiunit.vision.puj;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/snoringriskassessment/SnoringRiskFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/snoringriskassessment/SnoringRiskViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnoringRiskUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnoringRiskUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/snoringriskassessment/SnoringRiskFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n1#1,213:1\n107#2,7:214\n107#2,7:221\n107#2,7:228\n107#2,7:235\n*S KotlinDebug\n*F\n+ 1 SnoringRiskUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/snoringriskassessment/SnoringRiskFragment\n*L\n49#1:214,7\n60#1:221,7\n68#1:228,7\n76#1:235,7\n*E\n"})
/* loaded from: classes11.dex */
public final class SnoringRiskFragment extends BasicPreferenceFragment<SnoringRiskViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SnoringRiskUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/snoringriskassessment/SnoringRiskFragment\n*L\n1#1,130:1\n200#2:131\n49#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SnoringRisk)) {
                obj = null;
            }
            SnoringRisk snoringRisk = (SnoringRisk) obj;
            Intrinsics.checkNotNull(snoringRisk);
            return Boolean.valueOf(snoringRisk.getSnoringRiskAssessmentSwitch());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class b implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public b(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SnoringRiskUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/snoringriskassessment/SnoringRiskFragment\n*L\n1#1,130:1\n200#2:131\n60#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class c implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SnoringRisk)) {
                obj = null;
            }
            SnoringRisk snoringRisk = (SnoringRisk) obj;
            Intrinsics.checkNotNull(snoringRisk);
            return Boolean.valueOf(snoringRisk.getAutomaticSnoringMonitorSwitch());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SnoringRiskUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/snoringriskassessment/SnoringRiskFragment\n*L\n1#1,130:1\n200#2:131\n68#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class e implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SnoringRisk)) {
                obj = null;
            }
            SnoringRisk snoringRisk = (SnoringRisk) obj;
            Intrinsics.checkNotNull(snoringRisk);
            return Boolean.valueOf(snoringRisk.getAutoCleanUpSwitch());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SnoringRiskUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/snoringriskassessment/SnoringRiskFragment\n*L\n1#1,130:1\n200#2:131\n76#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class g implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SnoringRisk)) {
                obj = null;
            }
            SnoringRisk snoringRisk = (SnoringRisk) obj;
            Intrinsics.checkNotNull(snoringRisk);
            return Boolean.valueOf(snoringRisk.getSaveToCloudSwitch());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class h implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public h(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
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

    public static final Unit U0(final SnoringRiskFragment snoringRiskFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        snoringRiskFragment.pading(layoutDsl, w0h.b(32.0f), w0h.b(26.0f));
        snoringRiskFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.prj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoringRiskFragment.V0(this.i, (TextView) obj);
            }
        });
        snoringRiskFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.qrj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoringRiskFragment.W0(this.i, (TextView) obj);
            }
        });
        snoringRiskFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.rrj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoringRiskFragment.a1(this.i, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit V0(SnoringRiskFragment snoringRiskFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        snoringRiskFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        textView.setText(R$string.settings_health_snoring_audio_file_save_tip1);
        return Unit.INSTANCE;
    }

    public static final Unit W0(SnoringRiskFragment snoringRiskFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        snoringRiskFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        String strJ = w0h.j(R$string.settings_health_snoring_audio_set_up_protection);
        String strM = w0h.m(R$string.settings_health_snoring_audio_file_save_tip2, strJ);
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        puj.b(textView, strM, strJ, snoringRiskFragment.themeColor(context), new Function0() { // from class: com.oplus.aiunit.vision.grj
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SnoringRiskFragment.X0();
            }
        });
        ViewDsl.I1(snoringRiskFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.hrj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoringRiskFragment.Z0((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit X0() {
        u1.c().a("/settings/SportPermissionActivity").navigation();
        return Unit.INSTANCE;
    }

    public static final Unit Z0(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(6.0f);
        linearParam.bottomMargin = w0h.b(6.0f);
        return Unit.INSTANCE;
    }

    public static final Unit a1(SnoringRiskFragment snoringRiskFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        snoringRiskFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        textView.setText(R$string.band_understand_more_tips);
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(snoringRiskFragment.themeColor(context));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.irj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SnoringRiskFragment.b1(view);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void b1(View view) {
        u1.c().a("/sleep/SleepSnoreDescriptionActivity").navigation();
    }

    public static final Unit c1(final SnoringRiskFragment snoringRiskFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(snoringRiskFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.orj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoringRiskFragment.e1(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit e1(SnoringRiskFragment snoringRiskFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_health_snoring_risk_assessment);
        switchLoading.setSummary(R$string.settings_health_snoring_risk_assessment_desc);
        LiveData<Y> liveDataX = snoringRiskFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SnoringRiskFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        switchLoading.m(new SnoringRiskFragment$showScreen$1$1$2(snoringRiskFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit f1(final SnoringRiskFragment snoringRiskFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setTitle(R$string.settings_health_snoring_audio_file_save_item_title);
        PrefDsl.F9(snoringRiskFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.lrj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoringRiskFragment.i1(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        PrefDsl.F9(snoringRiskFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.mrj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoringRiskFragment.j1(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        PrefDsl.F9(snoringRiskFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.nrj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoringRiskFragment.k1(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit i1(SnoringRiskFragment snoringRiskFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_health_snoring_audio_file_auto_stop_title);
        switchLoading.setSummary(R$string.settings_health_snoring_audio_file_auto_stop_desc);
        LiveData<Y> liveDataX = snoringRiskFragment.q0().x(new c());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SnoringRiskFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new d(switchLoading)));
        switchLoading.m(new SnoringRiskFragment$showScreen$2$1$2(snoringRiskFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit j1(SnoringRiskFragment snoringRiskFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_health_snoring_audio_file_auto_clean_up_title);
        switchLoading.setSummary(R$string.settings_health_snoring_audio_file_auto_clean_up_desc);
        LiveData<Y> liveDataX = snoringRiskFragment.q0().x(new e());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SnoringRiskFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new f(switchLoading)));
        switchLoading.m(new SnoringRiskFragment$showScreen$2$2$2(snoringRiskFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit k1(SnoringRiskFragment snoringRiskFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_health_snoring_audio_file_save_clips_to_cloud_title);
        switchLoading.setSummary(R$string.settings_health_snoring_audio_file_save_clips_to_cloud_desc);
        LiveData<Y> liveDataX = snoringRiskFragment.q0().x(new g());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SnoringRiskFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new h(switchLoading)));
        switchLoading.m(new SnoringRiskFragment$showScreen$2$3$2(snoringRiskFragment, null));
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.frj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoringRiskFragment.c1(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.jrj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoringRiskFragment.f1(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.W5(this, preferenceScreen, R$layout.lib_ui_layout_linearlayout_preference, false, false, new Function1() { // from class: com.oplus.aiunit.vision.krj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SnoringRiskFragment.U0(this.i, (LinearLayout) obj);
            }
        }, 6, null);
    }
}
