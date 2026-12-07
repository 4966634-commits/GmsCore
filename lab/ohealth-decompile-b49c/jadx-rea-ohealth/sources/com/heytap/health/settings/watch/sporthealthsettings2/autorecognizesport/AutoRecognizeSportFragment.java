package com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.coui.appcompat.preference.COUISwitchWithDividerPreference;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.autorecognizesport.AutoRecognizeSportFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.PrefStruct;
import com.oplus.aiunit.vision.bwk;
import com.oplus.aiunit.vision.hyj;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/autorecognizesport/AutoRecognizeSportFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/autorecognizesport/AutoRecognizeSportViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAutoRecognizeSportUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AutoRecognizeSportUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/autorecognizesport/AutoRecognizeSportFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,271:1\n107#2,7:272\n124#2,6:280\n1#3:279\n1869#4,2:286\n*S KotlinDebug\n*F\n+ 1 AutoRecognizeSportUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/autorecognizesport/AutoRecognizeSportFragment\n*L\n74#1:272,7\n82#1:280,6\n84#1:286,2\n*E\n"})
/* loaded from: classes11.dex */
public final class AutoRecognizeSportFragment extends BasicPreferenceFragment<AutoRecognizeSportViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 AutoRecognizeSportUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/autorecognizesport/AutoRecognizeSportFragment\n*L\n1#1,130:1\n200#2:131\n82#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof hyj)) {
                obj = null;
            }
            hyj hyjVar = (hyj) obj;
            Intrinsics.checkNotNull(hyjVar);
            return Boolean.valueOf(hyjVar.getEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class b implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public b(Preference preference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 AutoRecognizeSportUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/autorecognizesport/AutoRecognizeSportFragment\n*L\n1#1,130:1\n200#2:131\n74#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class c implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof hyj)) {
                obj = null;
            }
            hyj hyjVar = (hyj) obj;
            Intrinsics.checkNotNull(hyjVar);
            return Boolean.valueOf(hyjVar.getEnable());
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

    public static final Unit Q0(final AutoRecognizeSportFragment autoRecognizeSportFragment, hyj hyjVar, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        LiveData<Y> liveDataX = autoRecognizeSportFragment.q0().x(new a());
        Object context = category.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new AutoRecognizeSportFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(category)));
        category.setTitle(R$string.settings_health_auto_recognize_sport_type);
        for (final bwk bwkVar : hyjVar.b()) {
            PrefDsl.N7(autoRecognizeSportFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.qw0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AutoRecognizeSportFragment.R0(bwkVar, autoRecognizeSportFragment, (COUISwitchWithDividerPreference) obj);
                }
            }, 3, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit R0(final bwk bwkVar, final AutoRecognizeSportFragment autoRecognizeSportFragment, final COUISwitchWithDividerPreference switchWithDivider) {
        Intrinsics.checkNotNullParameter(switchWithDivider, "$this$switchWithDivider");
        switchWithDivider.setTitle(bwkVar.getDetail().getTitle());
        autoRecognizeSportFragment.r0(autoRecognizeSportFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.rw0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AutoRecognizeSportFragment.T0(this.i, bwkVar, (hyj) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.sw0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoRecognizeSportFragment.U0(switchWithDivider, ((Boolean) obj).booleanValue());
            }
        });
        autoRecognizeSportFragment.r0(autoRecognizeSportFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.tw0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AutoRecognizeSportFragment.V0(this.i, bwkVar, (hyj) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.uw0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AutoRecognizeSportFragment.W0(switchWithDivider, ((Integer) obj).intValue());
            }
        });
        switchWithDivider.setOnMainLayoutListener(new COUISwitchWithDividerPreference.e() { // from class: com.oplus.aiunit.vision.vw0
            @Override // com.coui.appcompat.preference.COUISwitchWithDividerPreference.e
            public final void a() {
                AutoRecognizeSportFragment.S0(this.a, bwkVar, switchWithDivider);
            }
        });
        autoRecognizeSportFragment.V9(switchWithDivider, new AutoRecognizeSportFragment$showScreen$2$2$1$6(autoRecognizeSportFragment, bwkVar, null));
        return Unit.INSTANCE;
    }

    public static final void S0(AutoRecognizeSportFragment autoRecognizeSportFragment, bwk bwkVar, COUISwitchWithDividerPreference cOUISwitchWithDividerPreference) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(autoRecognizeSportFragment), null, null, new AutoRecognizeSportFragment$showScreen$2$2$1$5$1(autoRecognizeSportFragment, bwkVar, cOUISwitchWithDividerPreference, null), 3, null);
    }

    public static final Boolean T0(AutoRecognizeSportFragment autoRecognizeSportFragment, bwk bwkVar, hyj changeBy) {
        Object next;
        PrefStruct detail;
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        Iterator<T> it = autoRecognizeSportFragment.q0().X().b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((bwk) next).getDetail().getTitle(), bwkVar.getDetail().getTitle())) {
                break;
            }
        }
        bwk bwkVar2 = (bwk) next;
        if (bwkVar2 == null || (detail = bwkVar2.getDetail()) == null) {
            return null;
        }
        return Boolean.valueOf(detail.getIsCheck());
    }

    public static final void U0(COUISwitchWithDividerPreference cOUISwitchWithDividerPreference, boolean z) {
        cOUISwitchWithDividerPreference.setChecked(z);
    }

    public static final Integer V0(AutoRecognizeSportFragment autoRecognizeSportFragment, bwk bwkVar, hyj changeBy) {
        Object next;
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        Iterator<T> it = autoRecognizeSportFragment.q0().X().b().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((bwk) next).getDetail().getTitle(), bwkVar.getDetail().getTitle())) {
                break;
            }
        }
        bwk bwkVar2 = (bwk) next;
        if (bwkVar2 != null) {
            return Integer.valueOf(bwkVar2.e());
        }
        return null;
    }

    public static final void W0(COUISwitchWithDividerPreference cOUISwitchWithDividerPreference, int i) {
        cOUISwitchWithDividerPreference.setSummary(i);
    }

    public static final Unit X0(final AutoRecognizeSportFragment autoRecognizeSportFragment, final int i, final int i2, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(autoRecognizeSportFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.pw0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AutoRecognizeSportFragment.Z0(i, i2, autoRecognizeSportFragment, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit Z0(int i, int i2, AutoRecognizeSportFragment autoRecognizeSportFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(i);
        switchLoading.setSummary(i2);
        LiveData<Y> liveDataX = autoRecognizeSportFragment.q0().x(new c());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new AutoRecognizeSportFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new d(switchLoading)));
        switchLoading.m(new AutoRecognizeSportFragment$showScreen$1$1$2(autoRecognizeSportFragment, null));
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        final hyj hyjVarX = q0().X();
        q0().h0().X1();
        final int i = q0().h0().O2() ? R$string.settings_health_auto_recognize_sport_new : R$string.settings_health_auto_recognize_sport;
        final int i2 = q0().h0().O2() ? R$string.settings_health_auto_recognize_sport_des_new : R$string.settings_health_auto_recognize_sport_des_watch3;
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.nw0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AutoRecognizeSportFragment.X0(this.i, i, i2, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.ow0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AutoRecognizeSportFragment.Q0(this.i, hyjVarX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
