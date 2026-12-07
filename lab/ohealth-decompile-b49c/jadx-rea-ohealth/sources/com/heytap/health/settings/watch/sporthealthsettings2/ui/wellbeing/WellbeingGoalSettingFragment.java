package com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.preference.PreferenceScreen;
import androidx.preference.TwoStatePreference;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUIMarkPreference;
import com.coui.appcompat.preference.COUIMarkWithDividerPreference;
import com.heytap.health.settings.R$plurals;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.DialogCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.puj;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bR#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\f\u001a\u0004\b\u0011\u0010\u000eR#\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingViewModel;", "<init>", "()V", "Landroidx/preference/PreferenceScreen;", "", "w0", "(Landroidx/preference/PreferenceScreen;)V", "Lkotlin/Pair;", "", "q", "Lkotlin/Pair;", "getSTEP_LIMIT", "()Lkotlin/Pair;", "STEP_LIMIT", "r", "getACTIVITY_LIMIT", "ACTIVITY_LIMIT", CmcdData.STREAMING_FORMAT_SS, "getBREATH_LIMIT", "BREATH_LIMIT", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWellbeingGoalSettingUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WellbeingGoalSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n1#1,294:1\n99#2,6:295\n99#2,6:301\n99#2,6:307\n99#2,6:313\n99#2,6:319\n99#2,6:325\n99#2,6:331\n*S KotlinDebug\n*F\n+ 1 WellbeingGoalSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingFragment\n*L\n64#1:295,6\n98#1:301,6\n132#1:307,6\n194#1:313,6\n206#1:319,6\n244#1:325,6\n278#1:331,6\n*E\n"})
/* loaded from: classes11.dex */
public final class WellbeingGoalSettingFragment extends BasicPreferenceFragment<WellbeingGoalSettingViewModel> {
    public static final int t = BasicPreferenceFragment.p;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Pair<Integer, Integer> STEP_LIMIT = TuplesKt.to(2, 20);

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Pair<Integer, Integer> ACTIVITY_LIMIT = TuplesKt.to(3, 12);

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Pair<Integer, Integer> BREATH_LIMIT = TuplesKt.to(1, 60);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 WellbeingGoalSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingFragment\n*L\n1#1,130:1\n200#2:131\n98#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n*L\n100#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof DeviceSettings)) {
                obj = null;
            }
            DeviceSettings deviceSettings = (DeviceSettings) obj;
            Intrinsics.checkNotNull(deviceSettings);
            return Boolean.valueOf(StringsKt.contains$default((CharSequence) deviceSettings.getNewGoalSettingSelected().getSettingValue(), (CharSequence) "5", false, 2, (Object) null));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class b implements Function1<Boolean, Unit> {
        public final /* synthetic */ TwoStatePreference i;

        public b(TwoStatePreference twoStatePreference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 WellbeingGoalSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingFragment\n*L\n1#1,130:1\n200#2:131\n132#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n*L\n100#1:131\n*E\n"})
    public static final class c implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof DeviceSettings)) {
                obj = null;
            }
            DeviceSettings deviceSettings = (DeviceSettings) obj;
            Intrinsics.checkNotNull(deviceSettings);
            return Boolean.valueOf(StringsKt.contains$default((CharSequence) deviceSettings.getNewGoalSettingSelected().getSettingValue(), (CharSequence) "6", false, 2, (Object) null));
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 WellbeingGoalSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingFragment\n*L\n1#1,130:1\n200#2:131\n64#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n*L\n100#1:131\n*E\n"})
    public static final class e implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof DeviceSettings)) {
                obj = null;
            }
            DeviceSettings deviceSettings = (DeviceSettings) obj;
            Intrinsics.checkNotNull(deviceSettings);
            return Boolean.valueOf(StringsKt.contains$default((CharSequence) deviceSettings.getNewGoalSettingSelected().getSettingValue(), (CharSequence) "4", false, 2, (Object) null));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class f implements Function1<Boolean, Unit> {
        public final /* synthetic */ TwoStatePreference i;

        public f(TwoStatePreference twoStatePreference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 WellbeingGoalSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingFragment\n*L\n1#1,130:1\n200#2:131\n194#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n*L\n100#1:131\n*E\n"})
    public static final class g implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof DeviceSettings)) {
                obj = null;
            }
            DeviceSettings deviceSettings = (DeviceSettings) obj;
            Intrinsics.checkNotNull(deviceSettings);
            return Boolean.valueOf(StringsKt.contains$default((CharSequence) deviceSettings.getNewGoalSettingSelected().getSettingValue(), (CharSequence) "2", false, 2, (Object) null));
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 WellbeingGoalSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingFragment\n*L\n1#1,130:1\n200#2:131\n206#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n*L\n100#1:131\n*E\n"})
    public static final class i implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof DeviceSettings)) {
                obj = null;
            }
            DeviceSettings deviceSettings = (DeviceSettings) obj;
            Intrinsics.checkNotNull(deviceSettings);
            return Boolean.valueOf(StringsKt.contains$default((CharSequence) deviceSettings.getNewGoalSettingSelected().getSettingValue(), (CharSequence) "3", false, 2, (Object) null));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class j implements Function1<Boolean, Unit> {
        public final /* synthetic */ TwoStatePreference i;

        public j(TwoStatePreference twoStatePreference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 WellbeingGoalSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingFragment\n*L\n1#1,130:1\n200#2:131\n244#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n*L\n100#1:131\n*E\n"})
    public static final class k implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof DeviceSettings)) {
                obj = null;
            }
            DeviceSettings deviceSettings = (DeviceSettings) obj;
            Intrinsics.checkNotNull(deviceSettings);
            return Boolean.valueOf(StringsKt.contains$default((CharSequence) deviceSettings.getNewGoalSettingSelected().getSettingValue(), (CharSequence) "8", false, 2, (Object) null));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class l implements Function1<Boolean, Unit> {
        public final /* synthetic */ TwoStatePreference i;

        public l(TwoStatePreference twoStatePreference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 WellbeingGoalSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/wellbeing/WellbeingGoalSettingFragment\n*L\n1#1,130:1\n200#2:131\n278#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$1\n*L\n100#1:131\n*E\n"})
    public static final class m implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof DeviceSettings)) {
                obj = null;
            }
            DeviceSettings deviceSettings = (DeviceSettings) obj;
            Intrinsics.checkNotNull(deviceSettings);
            return Boolean.valueOf(StringsKt.contains$default((CharSequence) deviceSettings.getNewGoalSettingSelected().getSettingValue(), (CharSequence) "9", false, 2, (Object) null));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class n implements Function1<Boolean, Unit> {
        public final /* synthetic */ TwoStatePreference i;

        public n(TwoStatePreference twoStatePreference) {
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

    public static final Unit A3(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment, final COUIMarkWithDividerPreference markWithDivider) {
        Intrinsics.checkNotNullParameter(markWithDivider, "$this$markWithDivider");
        markWithDivider.setTitle(wellbeingGoalSettingFragment.getString(R$string.settings_wellbeing_early_sleep));
        wellbeingGoalSettingFragment.r0(wellbeingGoalSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.ajp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.B3((DeviceSettings) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.bjp
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WellbeingGoalSettingFragment.C3(markWithDivider, wellbeingGoalSettingFragment, ((Integer) obj).intValue());
            }
        });
        markWithDivider.setOnMainLayoutListener(new COUIMarkWithDividerPreference.e() { // from class: com.oplus.aiunit.vision.cjp
            @Override // com.coui.appcompat.preference.COUIMarkWithDividerPreference.e
            public final void a() throws Resources.NotFoundException {
                WellbeingGoalSettingFragment.E3(this.a);
            }
        });
        LiveData<Y> liveDataX = wellbeingGoalSettingFragment.q0().x(new g());
        Object context = markWithDivider.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WellbeingGoalSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new h(markWithDivider)));
        wellbeingGoalSettingFragment.z3(markWithDivider, new WellbeingGoalSettingFragment$showScreen$4$1$5(wellbeingGoalSettingFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit B2(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setTitle(R$string.settings_wellbeing_good_mood_desc);
        PrefDsl.w6(wellbeingGoalSettingFragment, category, false, false, new Function1() { // from class: com.oplus.aiunit.vision.lkp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.E2(this.i, (HCOUIPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Integer B3(DeviceSettings changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getRegularEarlyBedtimeSettings().getSettingValue());
    }

    public static final void C3(COUIMarkWithDividerPreference cOUIMarkWithDividerPreference, WellbeingGoalSettingFragment wellbeingGoalSettingFragment, int i2) {
        int i3 = R$string.settings_sleep_early_unit;
        int i4 = i2 / 60;
        if (i4 == 24) {
            i4 = 0;
        }
        String strL = w0h.l(i3, i4, i2 % 60);
        Context context = cOUIMarkWithDividerPreference.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        cOUIMarkWithDividerPreference.setSummary(puj.d(strL, wellbeingGoalSettingFragment.themeColor(context)));
    }

    public static final Unit E2(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, HCOUIPreference text) {
        Intrinsics.checkNotNullParameter(text, "$this$text");
        text.setTitle(R$string.settings_wellbeing_good_mood);
        text.setSummary(wellbeingGoalSettingFragment.getString(R$string.settings_wellbeing_mind_state_desc));
        return Unit.INSTANCE;
    }

    public static final void E3(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment) throws Resources.NotFoundException {
        FragmentActivity fragmentActivityRequireActivity = wellbeingGoalSettingFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ViewDsl.l2(wellbeingGoalSettingFragment, fragmentActivityRequireActivity, w0h.j(R$string.settings_wellbeing_early_sleep), null, null, ViewDsl.C7(wellbeingGoalSettingFragment, new Function0() { // from class: com.oplus.aiunit.vision.sjp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WellbeingGoalSettingFragment.F3(this.i);
            }
        }, 15, new Function0() { // from class: com.oplus.aiunit.vision.ujp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WellbeingGoalSettingFragment.M3();
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.vjp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WellbeingGoalSettingFragment.O3();
            }
        }, null, null, new Function1() { // from class: com.oplus.aiunit.vision.wjp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.P3(this.i, (String) obj);
            }
        }, 48, null), 6, null);
    }

    public static final Pair F3(WellbeingGoalSettingFragment wellbeingGoalSettingFragment) {
        return TuplesKt.to(Integer.valueOf(wellbeingGoalSettingFragment.q0().X().getRegularEarlyBedtimeSettings().getSettingValue() / 60), Integer.valueOf(wellbeingGoalSettingFragment.q0().X().getRegularEarlyBedtimeSettings().getSettingValue() % 60));
    }

    public static final Unit G2(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setTitle(R$string.settings_wellbeing_moderate_exercise);
        PrefDsl.Z6(wellbeingGoalSettingFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.okp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.c3(this.i, (COUIMarkWithDividerPreference) obj);
            }
        }, 1, null);
        PrefDsl.Z6(wellbeingGoalSettingFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.nip
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.H2(this.i, (COUIMarkWithDividerPreference) obj);
            }
        }, 1, null);
        PrefDsl.Z6(wellbeingGoalSettingFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.oip
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.P2(this.i, (COUIMarkWithDividerPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit H2(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment, final COUIMarkWithDividerPreference markWithDivider) {
        Intrinsics.checkNotNullParameter(markWithDivider, "$this$markWithDivider");
        markWithDivider.setTitle(wellbeingGoalSettingFragment.getString(R$string.settings_wellbeing_exercise_duration));
        wellbeingGoalSettingFragment.r0(wellbeingGoalSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.njp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.J2((DeviceSettings) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.ojp
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WellbeingGoalSettingFragment.K2(markWithDivider, wellbeingGoalSettingFragment, ((Integer) obj).intValue());
            }
        });
        markWithDivider.setOnMainLayoutListener(new COUIMarkWithDividerPreference.e() { // from class: com.oplus.aiunit.vision.pjp
            @Override // com.coui.appcompat.preference.COUIMarkWithDividerPreference.e
            public final void a() throws Resources.NotFoundException {
                WellbeingGoalSettingFragment.L2(this.a);
            }
        });
        LiveData<Y> liveDataX = wellbeingGoalSettingFragment.q0().x(new a());
        Object context = markWithDivider.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WellbeingGoalSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(markWithDivider)));
        wellbeingGoalSettingFragment.z3(markWithDivider, new WellbeingGoalSettingFragment$showScreen$2$2$5(wellbeingGoalSettingFragment, null));
        return Unit.INSTANCE;
    }

    public static final Integer J2(DeviceSettings changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getExerciseTimeGoal().getSettingValue());
    }

    public static final void K2(COUIMarkWithDividerPreference cOUIMarkWithDividerPreference, WellbeingGoalSettingFragment wellbeingGoalSettingFragment, int i2) {
        String strK = w0h.k(R$string.settings_minute_day, i2);
        Context context = cOUIMarkWithDividerPreference.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        cOUIMarkWithDividerPreference.setSummary(puj.d(strK, wellbeingGoalSettingFragment.themeColor(context)));
    }

    public static final void L2(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment) throws Resources.NotFoundException {
        FragmentActivity fragmentActivityRequireActivity = wellbeingGoalSettingFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ViewDsl.l2(wellbeingGoalSettingFragment, fragmentActivityRequireActivity, w0h.j(R$string.settings_wellbeing_exercise_duration), null, null, ViewDsl.H3(wellbeingGoalSettingFragment, new Function1() { // from class: com.oplus.aiunit.vision.qjp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.M2(this.i, (COUINumberPicker) obj);
            }
        }, null, null, new Function1() { // from class: com.oplus.aiunit.vision.rjp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.O2(this.i, obj);
            }
        }, 6, null), 6, null);
    }

    public static final Unit M2(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, COUINumberPicker valuePickerCreater) {
        Intrinsics.checkNotNullParameter(valuePickerCreater, "$this$valuePickerCreater");
        valuePickerCreater.setMinValue(1);
        valuePickerCreater.setMaxValue(12);
        valuePickerCreater.setValue(wellbeingGoalSettingFragment.q0().X().getExerciseTimeGoal().getSettingValue() / 5);
        valuePickerCreater.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.gkp
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i2) {
                return WellbeingGoalSettingFragment.N2(i2);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Pair M3() {
        return TuplesKt.to(20, 45);
    }

    public static final String N2(int i2) {
        return w0h.h(R$plurals.settings_watch_exercise_time_goal_value, i2 * 5);
    }

    public static final Unit O2(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(wellbeingGoalSettingFragment), null, null, new WellbeingGoalSettingFragment$showScreen$2$2$3$2$1(wellbeingGoalSettingFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Pair O3() {
        return TuplesKt.to(24, 45);
    }

    public static final Unit P2(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment, final COUIMarkWithDividerPreference markWithDivider) {
        Intrinsics.checkNotNullParameter(markWithDivider, "$this$markWithDivider");
        markWithDivider.setTitle(wellbeingGoalSettingFragment.getString(R$string.settings_watch_calorie));
        wellbeingGoalSettingFragment.r0(wellbeingGoalSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.tip
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.S2((DeviceSettings) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.uip
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WellbeingGoalSettingFragment.T2(markWithDivider, wellbeingGoalSettingFragment, ((Integer) obj).intValue());
            }
        });
        markWithDivider.setOnMainLayoutListener(new COUIMarkWithDividerPreference.e() { // from class: com.oplus.aiunit.vision.vip
            @Override // com.coui.appcompat.preference.COUIMarkWithDividerPreference.e
            public final void a() throws Resources.NotFoundException {
                WellbeingGoalSettingFragment.U2(this.a);
            }
        });
        LiveData<Y> liveDataX = wellbeingGoalSettingFragment.q0().x(new c());
        Object context = markWithDivider.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WellbeingGoalSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new d(markWithDivider)));
        wellbeingGoalSettingFragment.z3(markWithDivider, new WellbeingGoalSettingFragment$showScreen$2$3$5(wellbeingGoalSettingFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit P3(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Pair<Integer, Integer> hourMinute = wellbeingGoalSettingFragment.toHourMinute(it);
        wellbeingGoalSettingFragment.q0().L0(hourMinute.component1().intValue(), hourMinute.component2().intValue());
        return Unit.INSTANCE;
    }

    public static final Unit Q3(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, COUIMarkPreference mark) {
        Intrinsics.checkNotNullParameter(mark, "$this$mark");
        mark.setTitle(wellbeingGoalSettingFragment.getString(R$string.settings_wellbeing_sleep_duration));
        mark.setSummary(wellbeingGoalSettingFragment.getString(R$string.settings_wellbeing_sleep_more_than_7_hours));
        LiveData<Y> liveDataX = wellbeingGoalSettingFragment.q0().x(new i());
        Object context = mark.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WellbeingGoalSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new j(mark)));
        wellbeingGoalSettingFragment.V9(mark, new WellbeingGoalSettingFragment$showScreen$4$2$2(wellbeingGoalSettingFragment, null));
        return Unit.INSTANCE;
    }

    public static final Integer S2(DeviceSettings changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getCalorieGoal().getSettingValue());
    }

    public static final void T2(COUIMarkWithDividerPreference cOUIMarkWithDividerPreference, WellbeingGoalSettingFragment wellbeingGoalSettingFragment, int i2) {
        String strK = w0h.k(R$string.settings_watch_calorie_goal_value, i2);
        Context context = cOUIMarkWithDividerPreference.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        cOUIMarkWithDividerPreference.setSummary(puj.d(strK, wellbeingGoalSettingFragment.themeColor(context)));
    }

    public static final void U2(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment) throws Resources.NotFoundException {
        FragmentActivity fragmentActivityRequireActivity = wellbeingGoalSettingFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ViewDsl.l2(wellbeingGoalSettingFragment, fragmentActivityRequireActivity, w0h.j(R$string.settings_watch_calorie), null, null, ViewDsl.H3(wellbeingGoalSettingFragment, new Function1() { // from class: com.oplus.aiunit.vision.bkp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.Y2(this.i, (COUINumberPicker) obj);
            }
        }, null, null, new Function1() { // from class: com.oplus.aiunit.vision.ckp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.b3(this.i, obj);
            }
        }, 6, null), 6, null);
    }

    public static final Unit V3(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setTitle(R$string.settings_wellbeing_reduce_stress);
        PrefDsl.Z6(wellbeingGoalSettingFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.pip
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.Y3(this.i, (COUIMarkWithDividerPreference) obj);
            }
        }, 1, null);
        PrefDsl.Z6(wellbeingGoalSettingFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.qip
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.g4(this.i, (COUIMarkWithDividerPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit Y2(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, COUINumberPicker valuePickerCreater) {
        Intrinsics.checkNotNullParameter(valuePickerCreater, "$this$valuePickerCreater");
        valuePickerCreater.setMinValue(1);
        valuePickerCreater.setMaxValue(20);
        valuePickerCreater.setValue(wellbeingGoalSettingFragment.q0().X().getCalorieGoal().getSettingValue() / 100);
        valuePickerCreater.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.hkp
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i2) {
                return WellbeingGoalSettingFragment.a3(i2);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit Y3(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment, final COUIMarkWithDividerPreference markWithDivider) {
        Intrinsics.checkNotNullParameter(markWithDivider, "$this$markWithDivider");
        markWithDivider.setTitle(wellbeingGoalSettingFragment.getString(R$string.settings_physical_mental_health_meditation_breath_goal));
        wellbeingGoalSettingFragment.r0(wellbeingGoalSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.wip
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.Z3((DeviceSettings) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.yip
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WellbeingGoalSettingFragment.a4(markWithDivider, wellbeingGoalSettingFragment, ((Integer) obj).intValue());
            }
        });
        markWithDivider.setOnMainLayoutListener(new COUIMarkWithDividerPreference.e() { // from class: com.oplus.aiunit.vision.zip
            @Override // com.coui.appcompat.preference.COUIMarkWithDividerPreference.e
            public final void a() throws Resources.NotFoundException {
                WellbeingGoalSettingFragment.b4(this.a);
            }
        });
        LiveData<Y> liveDataX = wellbeingGoalSettingFragment.q0().x(new k());
        Object context = markWithDivider.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WellbeingGoalSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new l(markWithDivider)));
        wellbeingGoalSettingFragment.z3(markWithDivider, new WellbeingGoalSettingFragment$showScreen$5$1$5(wellbeingGoalSettingFragment, null));
        return Unit.INSTANCE;
    }

    public static final Integer Z3(DeviceSettings changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getMeditationBreathSettings().getSettingValue());
    }

    public static final String a3(int i2) {
        return w0h.k(R$string.settings_watch_calorie_goal_value, i2 * 100);
    }

    public static final void a4(COUIMarkWithDividerPreference cOUIMarkWithDividerPreference, WellbeingGoalSettingFragment wellbeingGoalSettingFragment, int i2) {
        String strH = w0h.h(R$plurals.settings_watch_exercise_time_goal_value, i2);
        FragmentActivity fragmentActivityRequireActivity = wellbeingGoalSettingFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        cOUIMarkWithDividerPreference.setSummary(puj.d(strH, wellbeingGoalSettingFragment.themeColor(fragmentActivityRequireActivity)));
    }

    public static final Unit b3(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(wellbeingGoalSettingFragment), null, null, new WellbeingGoalSettingFragment$showScreen$2$3$3$2$1(wellbeingGoalSettingFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final void b4(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment) throws Resources.NotFoundException {
        FragmentActivity fragmentActivityRequireActivity = wellbeingGoalSettingFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ViewDsl.l2(wellbeingGoalSettingFragment, fragmentActivityRequireActivity, w0h.j(R$string.settings_physical_mental_health_meditation_breath_goal), null, null, ViewDsl.H3(wellbeingGoalSettingFragment, new Function1() { // from class: com.oplus.aiunit.vision.dkp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.c4(this.i, (COUINumberPicker) obj);
            }
        }, null, null, new Function1() { // from class: com.oplus.aiunit.vision.fkp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.d4(this.i, obj);
            }
        }, 6, null), 6, null);
    }

    public static final Unit c3(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment, final COUIMarkWithDividerPreference markWithDivider) {
        Intrinsics.checkNotNullParameter(markWithDivider, "$this$markWithDivider");
        markWithDivider.setTitle(wellbeingGoalSettingFragment.getString(R$string.settings_watch_step));
        wellbeingGoalSettingFragment.r0(wellbeingGoalSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.djp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.d3((DeviceSettings) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.ejp
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WellbeingGoalSettingFragment.g3(markWithDivider, wellbeingGoalSettingFragment, ((Integer) obj).intValue());
            }
        });
        markWithDivider.setOnMainLayoutListener(new COUIMarkWithDividerPreference.e() { // from class: com.oplus.aiunit.vision.fjp
            @Override // com.coui.appcompat.preference.COUIMarkWithDividerPreference.e
            public final void a() throws Resources.NotFoundException {
                WellbeingGoalSettingFragment.h3(this.a);
            }
        });
        LiveData<Y> liveDataX = wellbeingGoalSettingFragment.q0().x(new e());
        Object context = markWithDivider.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WellbeingGoalSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new f(markWithDivider)));
        wellbeingGoalSettingFragment.z3(markWithDivider, new WellbeingGoalSettingFragment$showScreen$2$1$5(wellbeingGoalSettingFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit c4(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, COUINumberPicker valuePickerCreater) {
        Intrinsics.checkNotNullParameter(valuePickerCreater, "$this$valuePickerCreater");
        valuePickerCreater.setMinValue(wellbeingGoalSettingFragment.BREATH_LIMIT.getFirst().intValue());
        valuePickerCreater.setMaxValue(wellbeingGoalSettingFragment.BREATH_LIMIT.getSecond().intValue());
        valuePickerCreater.setValue(wellbeingGoalSettingFragment.q0().X().getMeditationBreathSettings().getSettingValue());
        valuePickerCreater.setUnitText(w0h.h(R$plurals.settings_watch_minute, wellbeingGoalSettingFragment.q0().X().getMeditationBreathSettings().getSettingValue()));
        return Unit.INSTANCE;
    }

    public static final Integer d3(DeviceSettings changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getStepGoal().getSettingValue());
    }

    public static final Unit d4(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(wellbeingGoalSettingFragment), null, null, new WellbeingGoalSettingFragment$showScreen$5$1$3$2$1(wellbeingGoalSettingFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final void g3(COUIMarkWithDividerPreference cOUIMarkWithDividerPreference, WellbeingGoalSettingFragment wellbeingGoalSettingFragment, int i2) {
        String strK = w0h.k(R$string.settings_watch_step_goal_value, i2);
        FragmentActivity fragmentActivityRequireActivity = wellbeingGoalSettingFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        cOUIMarkWithDividerPreference.setSummary(puj.d(strK, wellbeingGoalSettingFragment.themeColor(fragmentActivityRequireActivity)));
    }

    public static final Unit g4(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment, final COUIMarkWithDividerPreference markWithDivider) {
        Intrinsics.checkNotNullParameter(markWithDivider, "$this$markWithDivider");
        markWithDivider.setTitle(wellbeingGoalSettingFragment.getString(R$string.settings_wellbeing_sunshine_duration));
        wellbeingGoalSettingFragment.r0(wellbeingGoalSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.kjp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.h4((DeviceSettings) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.ljp
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WellbeingGoalSettingFragment.i4(markWithDivider, wellbeingGoalSettingFragment, ((Integer) obj).intValue());
            }
        });
        markWithDivider.setOnMainLayoutListener(new COUIMarkWithDividerPreference.e() { // from class: com.oplus.aiunit.vision.mjp
            @Override // com.coui.appcompat.preference.COUIMarkWithDividerPreference.e
            public final void a() throws Resources.NotFoundException {
                WellbeingGoalSettingFragment.j4(this.a);
            }
        });
        LiveData<Y> liveDataX = wellbeingGoalSettingFragment.q0().x(new m());
        Object context = markWithDivider.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WellbeingGoalSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new n(markWithDivider)));
        wellbeingGoalSettingFragment.z3(markWithDivider, new WellbeingGoalSettingFragment$showScreen$5$2$5(wellbeingGoalSettingFragment, null));
        return Unit.INSTANCE;
    }

    public static final void h3(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment) throws Resources.NotFoundException {
        FragmentActivity fragmentActivityRequireActivity = wellbeingGoalSettingFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ViewDsl.l2(wellbeingGoalSettingFragment, fragmentActivityRequireActivity, w0h.j(R$string.settings_watch_step), null, null, ViewDsl.H3(wellbeingGoalSettingFragment, new Function1() { // from class: com.oplus.aiunit.vision.xjp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.j3(this.i, (COUINumberPicker) obj);
            }
        }, null, null, new Function1() { // from class: com.oplus.aiunit.vision.yjp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.m3(this.i, obj);
            }
        }, 6, null), 6, null);
    }

    public static final Integer h4(DeviceSettings changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getSunshineDurationSettings().getSettingValue());
    }

    public static final void i4(COUIMarkWithDividerPreference cOUIMarkWithDividerPreference, WellbeingGoalSettingFragment wellbeingGoalSettingFragment, int i2) {
        String strK = w0h.k(R$string.settings_minute_day, i2);
        FragmentActivity fragmentActivityRequireActivity = wellbeingGoalSettingFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        cOUIMarkWithDividerPreference.setSummary(puj.d(strK, wellbeingGoalSettingFragment.themeColor(fragmentActivityRequireActivity)));
    }

    public static final Unit j3(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, COUINumberPicker valuePickerCreater) {
        Intrinsics.checkNotNullParameter(valuePickerCreater, "$this$valuePickerCreater");
        valuePickerCreater.setMinValue(wellbeingGoalSettingFragment.STEP_LIMIT.getFirst().intValue());
        valuePickerCreater.setMaxValue(wellbeingGoalSettingFragment.STEP_LIMIT.getSecond().intValue());
        valuePickerCreater.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.ikp
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i2) {
                return WellbeingGoalSettingFragment.l3(i2);
            }
        });
        valuePickerCreater.setSelectedValueWidth(w0h.b(53.0f));
        valuePickerCreater.setUnitText(w0h.j(R$string.settings_step));
        valuePickerCreater.setValue(wellbeingGoalSettingFragment.q0().X().getStepGoal().getSettingValue() / 1000);
        return Unit.INSTANCE;
    }

    public static final void j4(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment) throws Resources.NotFoundException {
        FragmentActivity fragmentActivityRequireActivity = wellbeingGoalSettingFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ViewDsl.l2(wellbeingGoalSettingFragment, fragmentActivityRequireActivity, w0h.j(R$string.settings_wellbeing_sunshine_duration), null, null, ViewDsl.H3(wellbeingGoalSettingFragment, new Function1() { // from class: com.oplus.aiunit.vision.zjp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.k4(this.i, (COUINumberPicker) obj);
            }
        }, null, null, new Function1() { // from class: com.oplus.aiunit.vision.akp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.m4(this.i, obj);
            }
        }, 6, null), 6, null);
    }

    public static final Unit k4(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, COUINumberPicker valuePickerCreater) {
        Intrinsics.checkNotNullParameter(valuePickerCreater, "$this$valuePickerCreater");
        valuePickerCreater.setMinValue(2);
        valuePickerCreater.setMaxValue(24);
        valuePickerCreater.setValue(wellbeingGoalSettingFragment.q0().X().getSunshineDurationSettings().getSettingValue() / 5);
        valuePickerCreater.setSelectedValueWidth(w0h.b(30.0f));
        valuePickerCreater.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.jkp
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i2) {
                return WellbeingGoalSettingFragment.l4(i2);
            }
        });
        valuePickerCreater.setUnitText(w0h.h(R$plurals.settings_watch_minute, wellbeingGoalSettingFragment.q0().X().getSunshineDurationSettings().getSettingValue()));
        return Unit.INSTANCE;
    }

    public static final String l3(int i2) {
        return String.valueOf(i2 * 1000);
    }

    public static final String l4(int i2) {
        return String.valueOf(i2 * 5);
    }

    public static final Unit m3(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(wellbeingGoalSettingFragment), null, null, new WellbeingGoalSettingFragment$showScreen$2$1$3$2$1(wellbeingGoalSettingFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit m4(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wellbeingGoalSettingFragment.q0().S0(wellbeingGoalSettingFragment.N0(it) * 5);
        return Unit.INSTANCE;
    }

    public static final Unit n3(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment, final DeviceSettings deviceSettings, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setTitle(R$string.settings_wellbeing_less_sedentary);
        PrefDsl.s6(wellbeingGoalSettingFragment, category, "activity_goal", new Function1() { // from class: com.oplus.aiunit.vision.rip
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.q3(this.i, deviceSettings, (COUINumberPicker) obj);
            }
        }, false, new Function1() { // from class: com.oplus.aiunit.vision.sip
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.s3(this.i, (DialogCOUIPreference) obj);
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    public static final Unit q3(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, DeviceSettings deviceSettings, COUINumberPicker valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        valuePicker.setMinValue(wellbeingGoalSettingFragment.ACTIVITY_LIMIT.getFirst().intValue());
        valuePicker.setMaxValue(wellbeingGoalSettingFragment.ACTIVITY_LIMIT.getSecond().intValue());
        valuePicker.setUnitText(w0h.h(R$plurals.settings_watch_rate, 1));
        valuePicker.setValue(deviceSettings.getActivityGoal().getSettingValue());
        return Unit.INSTANCE;
    }

    public static final Unit r4(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, PreferenceScreen preferenceScreen, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.l1(wellbeingGoalSettingFragment, preferenceScreen, false, w0h.j(R$string.settings_wellbeing_footer_desc), 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit s3(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment, final DialogCOUIPreference valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        int i2 = R$string.settings_watch_activity;
        valuePicker.setDialogTitle(i2);
        valuePicker.setTitle(i2);
        wellbeingGoalSettingFragment.r0(wellbeingGoalSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.gjp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.t3((DeviceSettings) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.hjp
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WellbeingGoalSettingFragment.u3(valuePicker, ((Integer) obj).intValue());
            }
        });
        wellbeingGoalSettingFragment.s4(valuePicker, new Function1() { // from class: com.oplus.aiunit.vision.jjp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.v3(this.i, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Integer t3(DeviceSettings changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getActivityGoal().getSettingValue());
    }

    public static final void u3(DialogCOUIPreference dialogCOUIPreference, int i2) {
        dialogCOUIPreference.l(w0h.h(R$plurals.settings_watch_activity_goal_value, i2));
    }

    public static final Unit v3(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(wellbeingGoalSettingFragment), null, null, new WellbeingGoalSettingFragment$showScreen$3$2$3$1(wellbeingGoalSettingFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit w3(final WellbeingGoalSettingFragment wellbeingGoalSettingFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setTitle(R$string.settings_wellbeing_better_sleep);
        PrefDsl.Z6(wellbeingGoalSettingFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.mkp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.A3(this.i, (COUIMarkWithDividerPreference) obj);
            }
        }, 1, null);
        PrefDsl.T3(wellbeingGoalSettingFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.nkp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.Q3(this.i, (COUIMarkPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull final PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        final DeviceSettings deviceSettingsX = q0().X();
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.mip
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.B2(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.xip
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.G2(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.ijp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.n3(this.i, deviceSettingsX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.tjp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.w3(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.ekp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.V3(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.kkp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WellbeingGoalSettingFragment.r4(this.i, preferenceScreen, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}
