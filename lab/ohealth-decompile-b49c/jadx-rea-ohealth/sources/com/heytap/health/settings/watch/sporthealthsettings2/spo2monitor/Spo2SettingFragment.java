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
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import androidx.preference.TwoStatePreference;
import com.coui.appcompat.preference.COUIMarkPreference;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.band.R$drawable;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.Spo2SettingFragment;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.hxj;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2SettingFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2SettingViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "", "q", "I", "BLOOD_OXYGEN_INDEX", "r", "INTERVAL", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpo2SettingUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Spo2SettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2SettingFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n1#1,163:1\n107#2,7:164\n124#2,6:171\n99#2,6:177\n124#2,6:183\n99#2,6:189\n*S KotlinDebug\n*F\n+ 1 Spo2SettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2SettingFragment\n*L\n42#1:164,7\n48#1:171,6\n49#1:177,6\n59#1:183,6\n60#1:189,6\n*E\n"})
/* loaded from: classes11.dex */
public final class Spo2SettingFragment extends BasicPreferenceFragment<Spo2SettingViewModel> {
    public static final int s = BasicPreferenceFragment.p;

    /* renamed from: q, reason: from kotlin metadata */
    public final int BLOOD_OXYGEN_INDEX = 4;

    /* renamed from: r, reason: from kotlin metadata */
    public final int INTERVAL = 1;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 Spo2SettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2SettingFragment\n*L\n1#1,130:1\n200#2:131\n42#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof hxj)) {
                obj = null;
            }
            hxj hxjVar = (hxj) obj;
            Intrinsics.checkNotNull(hxjVar);
            return Boolean.valueOf(hxjVar.getOximetryEnable());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 Spo2SettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2SettingFragment\n*L\n1#1,130:1\n200#2:131\n49#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n*L\n100#1:131\n*E\n"})
    public static final class c implements Function1<?, Boolean> {
        public c() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof hxj)) {
                obj = null;
            }
            hxj hxjVar = (hxj) obj;
            Intrinsics.checkNotNull(hxjVar);
            return Boolean.valueOf(hxjVar.getOximetryType() == Spo2SettingFragment.this.INTERVAL);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class d implements Function1<Boolean, Unit> {
        public final /* synthetic */ TwoStatePreference i;

        public d(TwoStatePreference twoStatePreference) {
            this.i = twoStatePreference;
        }

        public final void a(Boolean bool) {
            TwoStatePreference twoStatePreference = this.i;
            Intrinsics.checkNotNull(bool);
            twoStatePreference.setChecked(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 Spo2SettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2SettingFragment\n*L\n1#1,130:1\n200#2:131\n48#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class e implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof hxj)) {
                obj = null;
            }
            hxj hxjVar = (hxj) obj;
            Intrinsics.checkNotNull(hxjVar);
            return Boolean.valueOf(hxjVar.getOximetryEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class f implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public f(Preference preference) {
            this.i = preference;
        }

        public final void a(Boolean bool) {
            Preference preference = this.i;
            Intrinsics.checkNotNull(bool);
            preference.setVisible(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 Spo2SettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2SettingFragment\n*L\n1#1,130:1\n200#2:131\n60#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n*L\n100#1:131\n*E\n"})
    public static final class g implements Function1<?, Boolean> {
        public g() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof hxj)) {
                obj = null;
            }
            hxj hxjVar = (hxj) obj;
            Intrinsics.checkNotNull(hxjVar);
            return Boolean.valueOf(hxjVar.getOximetryType() != Spo2SettingFragment.this.INTERVAL);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class h implements Function1<Boolean, Unit> {
        public final /* synthetic */ TwoStatePreference i;

        public h(TwoStatePreference twoStatePreference) {
            this.i = twoStatePreference;
        }

        public final void a(Boolean bool) {
            TwoStatePreference twoStatePreference = this.i;
            Intrinsics.checkNotNull(bool);
            twoStatePreference.setChecked(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 Spo2SettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2SettingFragment\n*L\n1#1,130:1\n200#2:131\n59#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class i implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof hxj)) {
                obj = null;
            }
            hxj hxjVar = (hxj) obj;
            Intrinsics.checkNotNull(hxjVar);
            return Boolean.valueOf(hxjVar.getOximetryEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class j implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public j(Preference preference) {
            this.i = preference;
        }

        public final void a(Boolean bool) {
            Preference preference = this.i;
            Intrinsics.checkNotNull(bool);
            preference.setVisible(bool.booleanValue());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool);
            return Unit.INSTANCE;
        }
    }

    public static final Unit A1(Spo2SettingFragment spo2SettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.band_to_understanding_blood_oxygen_tip2);
        spo2SettingFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit B1(Spo2SettingFragment spo2SettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.band_to_understanding_blood_oxygen_tip3);
        spo2SettingFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit b1(final Spo2SettingFragment spo2SettingFragment, final hxj hxjVar, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(spo2SettingFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.zwj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.c1(this.i, hxjVar, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        PrefDsl.T3(spo2SettingFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.axj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.e1(this.i, (COUIMarkPreference) obj);
            }
        }, 1, null);
        PrefDsl.T3(spo2SettingFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.bxj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.i1(this.i, (COUIMarkPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit c1(Spo2SettingFragment spo2SettingFragment, hxj hxjVar, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(com.heytap.health.band.R$string.band_sleep_blood_oxygen_monitor);
        LiveData<Y> liveDataX = spo2SettingFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new Spo2SettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        switchLoading.m(new Spo2SettingFragment$showScreen$1$1$2(spo2SettingFragment, hxjVar, null));
        return Unit.INSTANCE;
    }

    public static final Unit e1(final Spo2SettingFragment spo2SettingFragment, COUIMarkPreference mark) {
        Intrinsics.checkNotNullParameter(mark, "$this$mark");
        LiveData<Y> liveDataX = spo2SettingFragment.q0().x(new e());
        Object context = mark.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new Spo2SettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new f(mark)));
        LiveData<Y> liveDataX2 = spo2SettingFragment.q0().x(spo2SettingFragment.new c());
        Object context2 = mark.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX2.observe((LifecycleOwner) context2, new Spo2SettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new d(mark)));
        mark.setTitle(R$string.band_interval_monitor_title);
        mark.setSummary(R$string.band_interval_monitor_desc);
        spo2SettingFragment.m7(mark, new Function1() { // from class: com.oplus.aiunit.vision.xwj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.f1(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit f1(Spo2SettingFragment spo2SettingFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(spo2SettingFragment), null, null, new Spo2SettingFragment$showScreen$1$2$3$1(spo2SettingFragment, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit i1(final Spo2SettingFragment spo2SettingFragment, COUIMarkPreference mark) {
        Intrinsics.checkNotNullParameter(mark, "$this$mark");
        LiveData<Y> liveDataX = spo2SettingFragment.q0().x(new i());
        Object context = mark.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new Spo2SettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new j(mark)));
        LiveData<Y> liveDataX2 = spo2SettingFragment.q0().x(spo2SettingFragment.new g());
        Object context2 = mark.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX2.observe((LifecycleOwner) context2, new Spo2SettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new h(mark)));
        mark.setTitle(R$string.band_real_time_monitor_title);
        mark.setSummary(R$string.band_real_time_monitor_desc);
        spo2SettingFragment.m7(mark, new Function1() { // from class: com.oplus.aiunit.vision.vwj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.j1(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit j1(Spo2SettingFragment spo2SettingFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(spo2SettingFragment), null, null, new Spo2SettingFragment$showScreen$1$3$3$1(spo2SettingFragment, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit k1(final Spo2SettingFragment spo2SettingFragment, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        spo2SettingFragment.pading(layoutDsl, w0h.b(32.0f), w0h.b(26.0f));
        spo2SettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.cxj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.n1(this.i, (TextView) obj);
            }
        });
        spo2SettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.dxj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.o1(this.i, (TextView) obj);
            }
        });
        spo2SettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.exj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.q1(this.i, (TextView) obj);
            }
        });
        spo2SettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.fxj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.s1(this.i, (TextView) obj);
            }
        });
        spo2SettingFragment.icon(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.gxj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.u1(this.i, (ImageView) obj);
            }
        });
        spo2SettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.qwj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.A1(this.i, (TextView) obj);
            }
        });
        spo2SettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.rwj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.B1(this.i, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit n1(Spo2SettingFragment spo2SettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.band_to_understanding_blood_oxygen);
        spo2SettingFragment.preferenceTitleStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit o1(Spo2SettingFragment spo2SettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.band_to_understanding_blood_oxygen_tip1);
        spo2SettingFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        return Unit.INSTANCE;
    }

    public static final Unit q1(final Spo2SettingFragment spo2SettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.band_understand_more_tips);
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(spo2SettingFragment.themeColor(context));
        spo2SettingFragment.preferenceSummaryStyle(textView, Float.valueOf(12.0f));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.swj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Spo2SettingFragment.r1(this.i, view);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void r1(Spo2SettingFragment spo2SettingFragment, View view) {
        u1.c().a("/bloodoxygen/BloodOxygenDescriptionActivity").withInt("sleep_show_index", spo2SettingFragment.BLOOD_OXYGEN_INDEX).navigation();
    }

    public static final Unit s1(Spo2SettingFragment spo2SettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(R$string.band_to_spo2_measure_title);
        spo2SettingFragment.preferenceTitleStyle(textView, Float.valueOf(12.0f));
        ViewDsl.I1(spo2SettingFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.wwj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.t1((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit t1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(6.0f);
        return Unit.INSTANCE;
    }

    public static final Unit u1(Spo2SettingFragment spo2SettingFragment, ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setImageResource(((Boolean) ur5.d(spo2SettingFragment.q0().getCom.heytap.accessory.pair.seeker.IDeviceEvent.FLAG_MAC java.lang.String()).a(new Function1() { // from class: com.oplus.aiunit.vision.twj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(Spo2SettingFragment.v1((uv5) obj));
            }
        })).booleanValue() ? R$drawable.band_spo2_hand : com.heytap.health.settings.R$drawable.settings_spo2_device_wear);
        ViewDsl.I1(spo2SettingFragment, icon, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.uwj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.z1((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final boolean v1(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.F7() || applyInfo.j8();
    }

    public static final Unit z1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(24.0f);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        final hxj hxjVarX = q0().X();
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.pwj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.b1(this.i, hxjVarX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.W5(this, preferenceScreen, R$layout.lib_ui_layout_linearlayout_preference, false, false, new Function1() { // from class: com.oplus.aiunit.vision.ywj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Spo2SettingFragment.k1(this.i, (LinearLayout) obj);
            }
        }, 6, null);
    }
}
