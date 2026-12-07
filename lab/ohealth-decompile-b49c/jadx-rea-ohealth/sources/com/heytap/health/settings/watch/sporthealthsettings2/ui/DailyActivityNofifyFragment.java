package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.DailyActivityNofifyFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.DailyActivityNotify;
import com.oplus.aiunit.vision.PrefStruct;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/DailyActivityNofifyFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/DailyActivityNofifyViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDailyActivityNofifyUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DailyActivityNofifyUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/DailyActivityNofifyFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n1#1,165:1\n107#2,7:166\n107#2,7:173\n107#2,7:180\n107#2,7:187\n*S KotlinDebug\n*F\n+ 1 DailyActivityNofifyUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/DailyActivityNofifyFragment\n*L\n44#1:166,7\n53#1:173,7\n62#1:180,7\n70#1:187,7\n*E\n"})
/* loaded from: classes11.dex */
public final class DailyActivityNofifyFragment extends BasicPreferenceFragment<DailyActivityNofifyViewModel> {
    public static final int q = BasicPreferenceFragment.p;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 DailyActivityNofifyUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/DailyActivityNofifyFragment\n*L\n1#1,130:1\n200#2:131\n44#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof DailyActivityNotify)) {
                obj = null;
            }
            DailyActivityNotify dailyActivityNotify = (DailyActivityNotify) obj;
            Intrinsics.checkNotNull(dailyActivityNotify);
            return Boolean.valueOf(dailyActivityNotify.getActivityComplete().getIsCheck());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 DailyActivityNofifyUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/DailyActivityNofifyFragment\n*L\n1#1,130:1\n200#2:131\n53#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class c implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof DailyActivityNotify)) {
                obj = null;
            }
            DailyActivityNotify dailyActivityNotify = (DailyActivityNotify) obj;
            Intrinsics.checkNotNull(dailyActivityNotify);
            PrefStruct activityPraise = dailyActivityNotify.getActivityPraise();
            if (activityPraise != null) {
                return Boolean.valueOf(activityPraise.getIsCheck());
            }
            return null;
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 DailyActivityNofifyUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/DailyActivityNofifyFragment\n*L\n1#1,130:1\n200#2:131\n62#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class e implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof DailyActivityNotify)) {
                obj = null;
            }
            DailyActivityNotify dailyActivityNotify = (DailyActivityNotify) obj;
            Intrinsics.checkNotNull(dailyActivityNotify);
            return Boolean.valueOf(dailyActivityNotify.getDailyReport().getIsCheck());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 DailyActivityNofifyUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/DailyActivityNofifyFragment\n*L\n1#1,130:1\n200#2:131\n70#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class g implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof DailyActivityNotify)) {
                obj = null;
            }
            DailyActivityNotify dailyActivityNotify = (DailyActivityNotify) obj;
            Intrinsics.checkNotNull(dailyActivityNotify);
            return Boolean.valueOf(dailyActivityNotify.getWeekReport().getIsCheck());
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

    public static final Unit I0(final DailyActivityNofifyFragment dailyActivityNofifyFragment, final DailyActivityNotify dailyActivityNotify, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F9(dailyActivityNofifyFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.ks4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DailyActivityNofifyFragment.L0(dailyActivityNotify, dailyActivityNofifyFragment, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        final PrefStruct activityPraise = dailyActivityNotify.getActivityPraise();
        if (activityPraise != null) {
            PrefDsl.F9(dailyActivityNofifyFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.ls4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DailyActivityNofifyFragment.M0(activityPraise, dailyActivityNofifyFragment, (HCOUISwitchLoadingPreference) obj);
                }
            }, 3, null);
        }
        PrefDsl.F9(dailyActivityNofifyFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.ms4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DailyActivityNofifyFragment.P0(dailyActivityNotify, dailyActivityNofifyFragment, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        PrefDsl.F9(dailyActivityNofifyFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.ns4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DailyActivityNofifyFragment.Q0(dailyActivityNotify, dailyActivityNofifyFragment, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit L0(DailyActivityNotify dailyActivityNotify, DailyActivityNofifyFragment dailyActivityNofifyFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(dailyActivityNotify.getActivityComplete().getTitle());
        switchLoading.setSummary(dailyActivityNotify.getActivityComplete().getSummary());
        LiveData<Y> liveDataX = dailyActivityNofifyFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new DailyActivityNofifyFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        switchLoading.m(new DailyActivityNofifyFragment$showScreen$1$1$2(dailyActivityNofifyFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit M0(PrefStruct prefStruct, DailyActivityNofifyFragment dailyActivityNofifyFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(prefStruct.getTitle());
        switchLoading.setSummary(prefStruct.getSummary());
        LiveData<Y> liveDataX = dailyActivityNofifyFragment.q0().x(new c());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new DailyActivityNofifyFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new d(switchLoading)));
        switchLoading.m(new DailyActivityNofifyFragment$showScreen$1$2$1$2(dailyActivityNofifyFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit P0(DailyActivityNotify dailyActivityNotify, DailyActivityNofifyFragment dailyActivityNofifyFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(dailyActivityNotify.getDailyReport().getTitle());
        switchLoading.setSummary(dailyActivityNotify.getDailyReport().getSummary());
        LiveData<Y> liveDataX = dailyActivityNofifyFragment.q0().x(new e());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new DailyActivityNofifyFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new f(switchLoading)));
        switchLoading.m(new DailyActivityNofifyFragment$showScreen$1$3$2(dailyActivityNofifyFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit Q0(DailyActivityNotify dailyActivityNotify, DailyActivityNofifyFragment dailyActivityNofifyFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(dailyActivityNotify.getWeekReport().getTitle());
        switchLoading.setSummary(dailyActivityNotify.getWeekReport().getSummary());
        LiveData<Y> liveDataX = dailyActivityNofifyFragment.q0().x(new g());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new DailyActivityNofifyFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new h(switchLoading)));
        switchLoading.m(new DailyActivityNofifyFragment$showScreen$1$4$2(dailyActivityNofifyFragment, null));
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        final DailyActivityNotify dailyActivityNotifyX = q0().X();
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.js4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DailyActivityNofifyFragment.I0(this.i, dailyActivityNotifyX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
