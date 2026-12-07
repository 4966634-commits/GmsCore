package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUIMenuPreference;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.settings.R$plurals;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingMainFragment;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.DialogCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIJumpPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.SHSettingHomeData;
import com.oplus.aiunit.vision.apk;
import com.oplus.aiunit.vision.fw0;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.yok;
import com.oplus.aiunit.vision.zyk;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0011\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J#\u0010\u0016\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J#\u0010\u0017\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J#\u0010\u0018\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0014J#\u0010\u0019\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0014J#\u0010\u001a\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u0013\u0010\u001b\u001a\u00020\u0010*\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainVm;", "<init>", "()V", "", "", "T6", "(Z)Ljava/lang/String;", "n6", "()Z", "Landroidx/preference/PreferenceScreen;", "Lcom/oplus/aiunit/vision/yok;", "ability", "showGroupTitle", "onlyStepAndCalorie", "", "i4", "(Landroidx/preference/PreferenceScreen;Lcom/oplus/aiunit/vision/yok;ZZ)V", "G6", "(Landroidx/preference/PreferenceScreen;Lcom/oplus/aiunit/vision/yok;Z)V", "H5", "v6", "F7", "q6", "U6", "O7", "w0", "(Landroidx/preference/PreferenceScreen;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSHSettingMainUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SHSettingMainUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n+ 3 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,725:1\n107#2,7:726\n116#2,6:733\n107#2,7:739\n107#2,7:746\n107#2,7:753\n107#2,7:760\n107#2,7:767\n107#2,7:779\n107#2,7:786\n107#2,7:793\n107#2,7:800\n116#2,6:807\n38#3,5:774\n*S KotlinDebug\n*F\n+ 1 SHSettingMainUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment\n*L\n395#1:726,7\n406#1:733,6\n407#1:739,7\n414#1:746,7\n455#1:753,7\n551#1:760,7\n579#1:767,7\n602#1:779,7\n610#1:786,7\n619#1:793,7\n627#1:800,7\n628#1:807,6\n587#1:774,5\n*E\n"})
/* loaded from: classes11.dex */
public final class SHSettingMainFragment extends BasicPreferenceFragment<SHSettingMainVm> {
    public static final int q = BasicPreferenceFragment.p;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SHSettingMainUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment\n*L\n1#1,130:1\n200#2:131\n455#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SHSettingHomeData)) {
                obj = null;
            }
            SHSettingHomeData sHSettingHomeData = (SHSettingHomeData) obj;
            Intrinsics.checkNotNull(sHSettingHomeData);
            return Boolean.valueOf(sHSettingHomeData.getSettings().getMenstrualCycleSettings().getSwitchEnable());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SHSettingMainUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment\n*L\n1#1,130:1\n200#2:131\n395#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class c implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SHSettingHomeData)) {
                obj = null;
            }
            SHSettingHomeData sHSettingHomeData = (SHSettingHomeData) obj;
            Intrinsics.checkNotNull(sHSettingHomeData);
            return Boolean.valueOf(sHSettingHomeData.getSettings().getStressAutoMeasure().getSwitchEnable());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SHSettingMainUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment\n*L\n1#1,130:1\n200#2:131\n407#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class e implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SHSettingHomeData)) {
                obj = null;
            }
            SHSettingHomeData sHSettingHomeData = (SHSettingHomeData) obj;
            Intrinsics.checkNotNull(sHSettingHomeData);
            return Boolean.valueOf(sHSettingHomeData.getSettings().getBreatheRelax().getSwitchEnable());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SHSettingMainUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment\n*L\n1#1,130:1\n200#2:131\n406#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$1\n*L\n117#1:131\n*E\n"})
    public static final class g implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SHSettingHomeData)) {
                obj = null;
            }
            SHSettingHomeData sHSettingHomeData = (SHSettingHomeData) obj;
            Intrinsics.checkNotNull(sHSettingHomeData);
            return Boolean.valueOf(sHSettingHomeData.getSettings().getStressAutoMeasure().getSwitchEnable());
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SHSettingMainUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment\n*L\n1#1,130:1\n200#2:131\n414#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class i implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SHSettingHomeData)) {
                obj = null;
            }
            SHSettingHomeData sHSettingHomeData = (SHSettingHomeData) obj;
            Intrinsics.checkNotNull(sHSettingHomeData);
            return Boolean.valueOf(sHSettingHomeData.getSettings().getAchievementReminderSettings().getSwitchEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class j implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public j(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SHSettingMainUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment\n*L\n1#1,130:1\n200#2:131\n627#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class k implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SHSettingHomeData)) {
                obj = null;
            }
            SHSettingHomeData sHSettingHomeData = (SHSettingHomeData) obj;
            Intrinsics.checkNotNull(sHSettingHomeData);
            return Boolean.valueOf(sHSettingHomeData.getSettings().getDoubleClickVoiceBroadcast().getSwitchEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class l implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public l(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SHSettingMainUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment\n*L\n1#1,130:1\n200#2:131\n628#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$1\n*L\n117#1:131\n*E\n"})
    public static final class m implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SHSettingHomeData)) {
                obj = null;
            }
            SHSettingHomeData sHSettingHomeData = (SHSettingHomeData) obj;
            Intrinsics.checkNotNull(sHSettingHomeData);
            return Boolean.valueOf(sHSettingHomeData.getSettings().getSportsVoiceBroadcast().getSwitchEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class n implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public n(Preference preference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SHSettingMainUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment\n*L\n1#1,130:1\n200#2:131\n551#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class o implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SHSettingHomeData)) {
                obj = null;
            }
            SHSettingHomeData sHSettingHomeData = (SHSettingHomeData) obj;
            Intrinsics.checkNotNull(sHSettingHomeData);
            return Boolean.valueOf(sHSettingHomeData.getSettings().getSportsAutoPause().getSwitchEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class p implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public p(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SHSettingMainUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment\n*L\n1#1,130:1\n200#2:131\n580#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class q implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SHSettingHomeData)) {
                obj = null;
            }
            SHSettingHomeData sHSettingHomeData = (SHSettingHomeData) obj;
            Intrinsics.checkNotNull(sHSettingHomeData);
            return Boolean.valueOf(sHSettingHomeData.getSettings().getSportsAutoRecognize().getAutoRecognizeSportEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class r implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public r(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SHSettingMainUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment\n*L\n1#1,130:1\n200#2:131\n602#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class s implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SHSettingHomeData)) {
                obj = null;
            }
            SHSettingHomeData sHSettingHomeData = (SHSettingHomeData) obj;
            Intrinsics.checkNotNull(sHSettingHomeData);
            return Boolean.valueOf(sHSettingHomeData.getSettings().getContinueSportRemindSettings().getSwitchEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class t implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public t(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SHSettingMainUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment\n*L\n1#1,130:1\n200#2:131\n610#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class u implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SHSettingHomeData)) {
                obj = null;
            }
            SHSettingHomeData sHSettingHomeData = (SHSettingHomeData) obj;
            Intrinsics.checkNotNull(sHSettingHomeData);
            return Boolean.valueOf(sHSettingHomeData.getSettings().getEndSportRemindSettings().getSwitchEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class v implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public v(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SHSettingMainUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainFragment\n*L\n1#1,130:1\n200#2:131\n619#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class w implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SHSettingHomeData)) {
                obj = null;
            }
            SHSettingHomeData sHSettingHomeData = (SHSettingHomeData) obj;
            Intrinsics.checkNotNull(sHSettingHomeData);
            return Boolean.valueOf(sHSettingHomeData.getSettings().getSportsVoiceBroadcast().getSwitchEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class x implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public x(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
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

    public static final Unit A5(SHSettingMainFragment sHSettingMainFragment, COUINumberPicker valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        valuePicker.setMinValue(1);
        valuePicker.setMaxValue(20);
        valuePicker.setValue(sHSettingMainFragment.q0().X().getSettings().getCalorieGoal().getSettingValue() / 100);
        valuePicker.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.rkh
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i2) {
                return SHSettingMainFragment.E5(i2);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit A7(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.i1(fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    public static final Unit B6(SHSettingMainFragment sHSettingMainFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_physical_mental_health_achievement_reminder);
        LiveData<Y> liveDataX = sHSettingMainFragment.q0().x(new i());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SHSettingMainFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new j(switchLoading)));
        switchLoading.m(new SHSettingMainFragment$physicalMentalHealthGroup$1$3$2(sHSettingMainFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit B7(final SHSettingMainFragment sHSettingMainFragment, HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.device_settings_title_rest);
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.zkh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.E7(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final String C4(int i2) {
        return w0h.h(R$plurals.settings_watch_exercise_time_goal_value, i2 * 5);
    }

    public static final Unit C6(final SHSettingMainFragment sHSettingMainFragment, HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.settings_physical_mental_health_goal_settings);
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.slh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.E6(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void C8(HCOUIJumpPreference hCOUIJumpPreference, SHSettingMainFragment sHSettingMainFragment, boolean z) {
        hCOUIJumpPreference.j(sHSettingMainFragment.T6(z));
    }

    public static final Unit D8(SHSettingMainFragment sHSettingMainFragment, int i2, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.W0(i2, fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    public static final String E5(int i2) {
        return w0h.k(R$string.settings_watch_calorie_goal_value, i2 * 100);
    }

    public static final Unit E6(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.d1(fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    public static final Unit E7(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.g1(fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit E8(SHSettingMainFragment sHSettingMainFragment, yok yokVar, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        LiveData<Y> liveDataX = sHSettingMainFragment.q0().x(new q());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SHSettingMainFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new r(switchLoading)));
        switchLoading.setTitle(R$string.settings_health_auto_recognize_sport);
        if (yokVar.x3()) {
            switchLoading.setSummary(R$string.settings_health_auto_recognize_sport_des_heisenberg);
        } else {
            if (!(yokVar instanceof uv5)) {
                throw new RuntimeException(yokVar + " not is " + uv5.class.getCanonicalName());
            }
            if (((uv5) yokVar).j8()) {
                switchLoading.setSummary(R$string.settings_health_auto_recognize_sport_des_watch_free);
            } else {
                switchLoading.setSummary(R$string.settings_health_auto_recognize_sport_des);
            }
        }
        switchLoading.m(new SHSettingMainFragment$sportSettingGroup$1$3$3(sHSettingMainFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit F8(SHSettingMainFragment sHSettingMainFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_health_auto_recognize_sport_continue);
        switchLoading.setSummary(R$string.settings_health_auto_recognize_sport_continue_desc);
        LiveData<Y> liveDataX = sHSettingMainFragment.q0().x(new s());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SHSettingMainFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new t(switchLoading)));
        switchLoading.m(new SHSettingMainFragment$sportSettingGroup$1$4$2(sHSettingMainFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit G8(SHSettingMainFragment sHSettingMainFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_health_auto_recognize_sport_finish);
        switchLoading.setSummary(R$string.settings_health_auto_recognize_sport_finish_desc);
        LiveData<Y> liveDataX = sHSettingMainFragment.q0().x(new u());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SHSettingMainFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new v(switchLoading)));
        switchLoading.m(new SHSettingMainFragment$sportSettingGroup$1$5$2(sHSettingMainFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit I6(boolean z, final SHSettingMainFragment sHSettingMainFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        if (z) {
            category.setTitle(R$string.settings_security_guard);
        }
        PrefDsl.F5(sHSettingMainFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.tih
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.J6(this.i, (HCOUIJumpPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit I7(boolean z, final SHSettingMainFragment sHSettingMainFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        if (z) {
            category.setTitle(R$string.settings_spo2);
        }
        PrefDsl.F5(sHSettingMainFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.bkh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.K7(this.i, (HCOUIJumpPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit I8(SHSettingMainFragment sHSettingMainFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_health_sports_voice_broadcast);
        switchLoading.setSummary(R$string.settings_health_sports_voice_broadcast_des);
        LiveData<Y> liveDataX = sHSettingMainFragment.q0().x(new w());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SHSettingMainFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new x(switchLoading)));
        switchLoading.m(new SHSettingMainFragment$sportSettingGroup$1$6$2(sHSettingMainFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit J6(final SHSettingMainFragment sHSettingMainFragment, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.settings_fall_down);
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.llh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.K6((SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.mlh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.M6(jump, sHSettingMainFragment, ((Boolean) obj).booleanValue());
            }
        });
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.nlh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.S6(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit K4(final SHSettingMainFragment sHSettingMainFragment, final DialogCOUIPreference valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        int i2 = R$string.settings_watch_exercise_time_goal;
        valuePicker.setDialogTitle(i2);
        valuePicker.setTitle(i2);
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.lkh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.L4((SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.mkh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.N4(valuePicker, ((Integer) obj).intValue());
            }
        });
        sHSettingMainFragment.s4(valuePicker, new Function1() { // from class: com.oplus.aiunit.vision.nkh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.O4(this.i, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Boolean K6(SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Boolean.valueOf(changeBy.getSettings().getFallDown().getSwitchEnable());
    }

    public static final Unit K7(final SHSettingMainFragment sHSettingMainFragment, HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.band_blood_oxygen_monitor);
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.kkh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.L7(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Integer L4(SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getSettings().getExerciseTimeGoal().getSettingValue());
    }

    public static final Unit L5(boolean z, final SHSettingMainFragment sHSettingMainFragment, yok yokVar, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        if (z) {
            category.setTitle(R$string.settings_heart_rate);
        }
        PrefDsl.F5(sHSettingMainFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.gjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.O5(this.i, (HCOUIJumpPreference) obj);
            }
        }, 1, null);
        PrefDsl.F5(sHSettingMainFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.hjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.V5(this.i, (HCOUIJumpPreference) obj);
            }
        }, 1, null);
        sHSettingMainFragment.P1(category, yokVar.A(), new Function1() { // from class: com.oplus.aiunit.vision.ijh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.e6(this.i, (HCOUIJumpPreference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit L7(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.k1(fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    public static final void M6(HCOUIJumpPreference hCOUIJumpPreference, SHSettingMainFragment sHSettingMainFragment, boolean z) {
        hCOUIJumpPreference.j(sHSettingMainFragment.T6(z));
    }

    public static final void N4(DialogCOUIPreference dialogCOUIPreference, int i2) {
        dialogCOUIPreference.l(w0h.h(R$plurals.settings_watch_exercise_time_goal_value, i2));
    }

    public static final Unit O4(SHSettingMainFragment sHSettingMainFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sHSettingMainFragment), null, null, new SHSettingMainFragment$dailyActivityGroup$1$6$3$1(sHSettingMainFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit O5(final SHSettingMainFragment sHSettingMainFragment, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.settings_watch_auto_measure_heart_rate);
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.clh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.R5((SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.elh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.S5(this.i, jump, (Pair) obj);
            }
        });
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.flh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.T5(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit P4(SHSettingMainFragment sHSettingMainFragment, COUINumberPicker valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        valuePicker.setMinValue(3);
        valuePicker.setMaxValue(12);
        valuePicker.setValue(sHSettingMainFragment.q0().X().getSettings().getActivityGoal().getSettingValue());
        valuePicker.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.pih
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i2) {
                return SHSettingMainFragment.Q4(i2);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit P7(boolean z, final SHSettingMainFragment sHSettingMainFragment, final yok yokVar, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        if (z) {
            category.setTitle(R$string.settings_sports);
        }
        PrefDsl.F9(sHSettingMainFragment, category, null, yokVar.f6(), new Function1() { // from class: com.oplus.aiunit.vision.jjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.x8(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 1, null);
        if (yokVar.k() || yokVar.O2()) {
            if (yokVar.a2() || yokVar.O2()) {
                PrefDsl.F5(sHSettingMainFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.njh
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SHSettingMainFragment.y8(yokVar, sHSettingMainFragment, (HCOUIJumpPreference) obj);
                    }
                }, 1, null);
            } else {
                PrefDsl.F9(sHSettingMainFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.ojh
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SHSettingMainFragment.E8(this.i, yokVar, (HCOUISwitchLoadingPreference) obj);
                    }
                }, 3, null);
            }
        }
        PrefDsl.F9(sHSettingMainFragment, category, null, yokVar.A0(), new Function1() { // from class: com.oplus.aiunit.vision.pjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.F8(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 1, null);
        PrefDsl.F9(sHSettingMainFragment, category, null, yokVar.A0(), new Function1() { // from class: com.oplus.aiunit.vision.qjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.G8(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 1, null);
        PrefDsl.F9(sHSettingMainFragment, category, null, yokVar.g0(), new Function1() { // from class: com.oplus.aiunit.vision.rjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.I8(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 1, null);
        PrefDsl.F9(sHSettingMainFragment, category, null, yokVar.W2(), new Function1() { // from class: com.oplus.aiunit.vision.sjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.Q7(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 1, null);
        PrefDsl.F5(sHSettingMainFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.tjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.R7(this.i, (HCOUIJumpPreference) obj);
            }
        }, 1, null);
        PrefDsl.o6(sHSettingMainFragment, category, null, sHSettingMainFragment.q0().h0().z5(), new Function1() { // from class: com.oplus.aiunit.vision.ujh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.Y7(this.i, (COUIMenuPreference) obj);
            }
        }, 1, null);
        sHSettingMainFragment.P1(category, yokVar.a1(), new Function1() { // from class: com.oplus.aiunit.vision.vjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.d8(this.i, (HCOUIJumpPreference) obj);
            }
        });
        if (yokVar.y5()) {
            sHSettingMainFragment.P1(category, yokVar.n3(), new Function1() { // from class: com.oplus.aiunit.vision.kjh
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SHSettingMainFragment.l8(this.i, (HCOUIJumpPreference) obj);
                }
            });
            PrefDsl.F5(sHSettingMainFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.mjh
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SHSettingMainFragment.t8(this.i, (HCOUIJumpPreference) obj);
                }
            }, 1, null);
        }
        return Unit.INSTANCE;
    }

    public static final String Q4(int i2) {
        return w0h.h(R$plurals.settings_watch_activity_goal_value, i2);
    }

    public static final Unit Q7(SHSettingMainFragment sHSettingMainFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_double_click_screen_voice_broadcast_title);
        switchLoading.setSummary(R$string.settings_double_click_screen_voice_broadcast_desc);
        LiveData<Y> liveDataX = sHSettingMainFragment.q0().x(new k());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SHSettingMainFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new l(switchLoading)));
        LiveData<Y> liveDataX2 = sHSettingMainFragment.q0().x(new m());
        Object context2 = switchLoading.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX2.observe((LifecycleOwner) context2, new SHSettingMainFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new n(switchLoading)));
        switchLoading.m(new SHSettingMainFragment$sportSettingGroup$1$7$3(sHSettingMainFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit R4(final SHSettingMainFragment sHSettingMainFragment, final DialogCOUIPreference valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        int i2 = R$string.settings_watch_activity_goal;
        valuePicker.setDialogTitle(i2);
        valuePicker.setTitle(i2);
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.hmh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.T4((SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.imh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.W4(valuePicker, ((Integer) obj).intValue());
            }
        });
        sHSettingMainFragment.s4(valuePicker, new Function1() { // from class: com.oplus.aiunit.vision.jmh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.Z4(this.i, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Pair R5(SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        fw0 autoMeasureHeartRate = changeBy.getSettings().getAutoMeasureHeartRate();
        return TuplesKt.to(Boolean.valueOf(autoMeasureHeartRate.getAutoMeasureHeartRateEnable()), Integer.valueOf(autoMeasureHeartRate.getHeartRateInterval()));
    }

    public static final Unit R7(final SHSettingMainFragment sHSettingMainFragment, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.settings_watch_high_rate_notification_01);
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.xlh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.S7((SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.ylh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.V7(jump, sHSettingMainFragment, (Pair) obj);
            }
        });
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.amh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.W7(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void S5(SHSettingMainFragment sHSettingMainFragment, HCOUIJumpPreference hCOUIJumpPreference, Pair it) {
        String strJ;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((Boolean) it.getFirst()).booleanValue()) {
            hCOUIJumpPreference.j(sHSettingMainFragment.T6(((Boolean) it.getFirst()).booleanValue()));
            return;
        }
        if (!sHSettingMainFragment.n6()) {
            hCOUIJumpPreference.j(sHSettingMainFragment.T6(((Boolean) it.getFirst()).booleanValue()));
            return;
        }
        int iIntValue = ((Number) it.getSecond()).intValue();
        if (iIntValue == 0) {
            strJ = w0h.j(R$string.settings_real_time_monitor_title);
        } else if (iIntValue == 1) {
            strJ = ((Boolean) ur5.d(sHSettingMainFragment.q0().getCom.heytap.accessory.pair.seeker.IDeviceEvent.FLAG_MAC java.lang.String()).a(SHSettingMainFragment$heartRateGuardGroup$1$1$2$1.INSTANCE)).booleanValue() ? w0h.j(R$string.settings_interval_monitor_title) : w0h.j(R$string.settings_heart_rate_detech_per_two_minute);
        } else if (iIntValue == 2) {
            strJ = w0h.j(R$string.settings_heart_rate_detech_per_six_minute);
        } else if (iIntValue == 3) {
            strJ = w0h.j(R$string.settings_monitor_ai);
        } else if (iIntValue != 4) {
            strJ = sHSettingMainFragment.T6(((Boolean) it.getFirst()).booleanValue());
        }
        hCOUIJumpPreference.j(strJ);
    }

    public static final Unit S6(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.b1(fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    public static final Pair S7(SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        zyk sportsHeartRate = changeBy.getSettings().getSportsHeartRate();
        return TuplesKt.to(Boolean.valueOf(sportsHeartRate.getHighRateNotificationEnable()), Integer.valueOf(sportsHeartRate.getHighHeartRateValue()));
    }

    public static final Integer T4(SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getSettings().getActivityGoal().getSettingValue());
    }

    public static final Unit T5(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.c1(fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    public static final Unit V5(final SHSettingMainFragment sHSettingMainFragment, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.settings_quite_heart_rate_warning);
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.wkh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.X5((SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.xkh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.Y5(jump, sHSettingMainFragment, (Pair) obj);
            }
        });
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.ykh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.a6(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit V6(boolean z, boolean z2, final SHSettingMainFragment sHSettingMainFragment, final yok yokVar, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        if (z && z2) {
            category.setTitle(R$string.settings_sleep);
        }
        sHSettingMainFragment.P1(category, yokVar.U3() || yokVar.x4(), new Function1() { // from class: com.oplus.aiunit.vision.zlh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.X6(this.i, yokVar, (HCOUIJumpPreference) obj);
            }
        });
        sHSettingMainFragment.P1(category, yokVar.c3(), new Function1() { // from class: com.oplus.aiunit.vision.kmh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.j7(this.i, (HCOUIJumpPreference) obj);
            }
        });
        sHSettingMainFragment.P1(category, yokVar.l3(), new Function1() { // from class: com.oplus.aiunit.vision.qih
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.q7(this.i, (HCOUIJumpPreference) obj);
            }
        });
        sHSettingMainFragment.P1(category, yokVar.j2(), new Function1() { // from class: com.oplus.aiunit.vision.rih
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.v7(this.i, (HCOUIJumpPreference) obj);
            }
        });
        PrefDsl.F5(sHSettingMainFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.sih
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.B7(this.i, (HCOUIJumpPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final void V7(HCOUIJumpPreference hCOUIJumpPreference, SHSettingMainFragment sHSettingMainFragment, Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        hCOUIJumpPreference.j(((Boolean) it.getFirst()).booleanValue() ? ((Number) it.getSecond()).intValue() > 0 ? w0h.k(R$string.settings_watch_high_rate_value, ((Number) it.getSecond()).intValue()) : "" : sHSettingMainFragment.T6(((Boolean) it.getFirst()).booleanValue()));
    }

    public static final void W4(DialogCOUIPreference dialogCOUIPreference, int i2) {
        dialogCOUIPreference.l(w0h.h(R$plurals.settings_watch_activity_goal_value, i2));
    }

    public static final Unit W7(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.l1(fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    public static final Pair X5(SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        fw0 autoMeasureHeartRate = changeBy.getSettings().getAutoMeasureHeartRate();
        return TuplesKt.to(Boolean.valueOf(autoMeasureHeartRate.getAutoMeasureHeartRateEnable() && autoMeasureHeartRate.getHeartRateInterval() != 2), Boolean.valueOf(changeBy.getSettings().getQuietHeartRate().getQuietRateNotificationEnable()));
    }

    public static final Unit X6(final SHSettingMainFragment sHSettingMainFragment, final yok yokVar, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.settings_health_snoring_risk);
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.dkh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.Y6(yokVar, (SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.ekh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.e7(jump, sHSettingMainFragment, ((Boolean) obj).booleanValue());
            }
        });
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.fkh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.i7(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void Y5(HCOUIJumpPreference hCOUIJumpPreference, SHSettingMainFragment sHSettingMainFragment, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) pair.component2()).booleanValue();
        hCOUIJumpPreference.setEnabled(zBooleanValue);
        hCOUIJumpPreference.j(zBooleanValue ? sHSettingMainFragment.T6(zBooleanValue2) : zBooleanValue2 ? w0h.j(R$string.settings_state_on) : w0h.j(com.heytap.health.device_settings.impl.R$string.settings_state_off));
    }

    public static final Boolean Y6(yok yokVar, SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Boolean.valueOf(yokVar.U3() ? changeBy.getSettings().getOsa().getSwitchEnable() : changeBy.getSettings().getSpo2().getOximetryEnable() && changeBy.getSettings().getSpo2().getOximetryType() == 0);
    }

    public static final Unit Y7(final SHSettingMainFragment sHSettingMainFragment, final COUIMenuPreference menu) {
        Intrinsics.checkNotNullParameter(menu, "$this$menu");
        menu.setTitle(R$string.settings_sport_data_projection_screen);
        menu.setEntries(new String[]{w0h.j(R$string.settings_sport_data_projection_screen_each_inquiry), w0h.j(R$string.settings_sport_data_projection_screen_always_allow), w0h.j(R$string.settings_sport_data_projection_screen_always_off)});
        menu.setSummary(R$string.settings_sport_data_projection_screen_desc);
        menu.setEntryValues(new String[]{"0", "1", "2"});
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.plh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.Z7((SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.qlh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.a8(menu, ((Integer) obj).intValue());
            }
        });
        menu.u(true);
        sHSettingMainFragment.s4(menu, new Function1() { // from class: com.oplus.aiunit.vision.rlh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.c8(this.i, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit Z4(SHSettingMainFragment sHSettingMainFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sHSettingMainFragment), null, null, new SHSettingMainFragment$dailyActivityGroup$1$8$3$1(sHSettingMainFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Integer Z7(SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getSettings().getSportCastQueryModeSettings().getSettingValue());
    }

    public static final Unit a5(final SHSettingMainFragment sHSettingMainFragment, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.settings_watch_sedentary_remind);
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.emh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.f5((SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.fmh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.g5(jump, sHSettingMainFragment, ((Boolean) obj).booleanValue());
            }
        });
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.gmh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.h5(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit a6(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.e1(fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    public static final void a8(COUIMenuPreference cOUIMenuPreference, int i2) {
        cOUIMenuPreference.setValue(String.valueOf(i2));
        cOUIMenuPreference.j(i2 != 1 ? i2 != 2 ? w0h.j(R$string.settings_sport_data_projection_screen_each_inquiry) : w0h.j(R$string.settings_sport_data_projection_screen_always_off) : w0h.j(R$string.settings_sport_data_projection_screen_always_allow));
    }

    public static final Unit c8(SHSettingMainFragment sHSettingMainFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sHSettingMainFragment), null, null, new SHSettingMainFragment$sportSettingGroup$1$9$3$1(sHSettingMainFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit d8(final SHSettingMainFragment sHSettingMainFragment, HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.settings_units_title);
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.alh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.j8(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit e6(final SHSettingMainFragment sHSettingMainFragment, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.settings_afib_heart_rhythm_abnormal_warn);
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.gkh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.g6((SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.ikh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.i6(jump, sHSettingMainFragment, ((Boolean) obj).booleanValue());
            }
        });
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.jkh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.k6(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void e7(HCOUIJumpPreference hCOUIJumpPreference, SHSettingMainFragment sHSettingMainFragment, boolean z) {
        hCOUIJumpPreference.j(sHSettingMainFragment.T6(z));
    }

    public static final Boolean f5(SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Boolean.valueOf(changeBy.getSettings().getSedentary().getSedentaryRemindEnable());
    }

    public static final void g5(HCOUIJumpPreference hCOUIJumpPreference, SHSettingMainFragment sHSettingMainFragment, boolean z) {
        hCOUIJumpPreference.j(sHSettingMainFragment.T6(z));
    }

    public static final Boolean g6(SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Boolean.valueOf(changeBy.getSettings().getAfib().getSwitchEnable());
    }

    public static final Unit h5(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.f1(fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    public static final void i6(HCOUIJumpPreference hCOUIJumpPreference, SHSettingMainFragment sHSettingMainFragment, boolean z) {
        hCOUIJumpPreference.j(sHSettingMainFragment.T6(z));
    }

    public static final Unit i7(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.j1(fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    public static final Unit j4(boolean z, final SHSettingMainFragment sHSettingMainFragment, final yok yokVar, boolean z2, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        if (z) {
            category.setTitle(R$string.settings_activity);
        }
        PrefDsl.s6(sHSettingMainFragment, category, "settings_activity", new Function1() { // from class: com.oplus.aiunit.vision.vih
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.k4(this.i, (COUINumberPicker) obj);
            }
        }, false, new Function1() { // from class: com.oplus.aiunit.vision.wih
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.q5(this.i, (DialogCOUIPreference) obj);
            }
        }, 4, null);
        PrefDsl.s6(sHSettingMainFragment, category, "settings_calorie", new Function1() { // from class: com.oplus.aiunit.vision.xih
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.A5(this.i, (COUINumberPicker) obj);
            }
        }, false, new Function1() { // from class: com.oplus.aiunit.vision.yih
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.m4(this.i, (DialogCOUIPreference) obj);
            }
        }, 4, null);
        sHSettingMainFragment.M7(category, "settings_exercise", new Function1() { // from class: com.oplus.aiunit.vision.zih
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.z4(this.i, (COUINumberPicker) obj);
            }
        }, yokVar.l6(), new Function1() { // from class: com.oplus.aiunit.vision.bjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.K4(this.i, (DialogCOUIPreference) obj);
            }
        });
        sHSettingMainFragment.M7(category, "settings_act", new Function1() { // from class: com.oplus.aiunit.vision.cjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.P4(this.i, (COUINumberPicker) obj);
            }
        }, yokVar.l6(), new Function1() { // from class: com.oplus.aiunit.vision.djh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.R4(this.i, (DialogCOUIPreference) obj);
            }
        });
        if (!z2) {
            PrefDsl.F5(sHSettingMainFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.ejh
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SHSettingMainFragment.a5(this.i, (HCOUIJumpPreference) obj);
                }
            }, 1, null);
            sHSettingMainFragment.P1(category, yokVar.U4(), new Function1() { // from class: com.oplus.aiunit.vision.fjh
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SHSettingMainFragment.m5(yokVar, sHSettingMainFragment, (HCOUIJumpPreference) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Unit j7(final SHSettingMainFragment sHSettingMainFragment, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        final boolean zBooleanValue = ((Boolean) ur5.d(sHSettingMainFragment.q0().getCom.heytap.accessory.pair.seeker.IDeviceEvent.FLAG_MAC java.lang.String()).a(SHSettingMainFragment$sleepSettingGroup$1$2$onePlus$1.INSTANCE)).booleanValue();
        if (zBooleanValue) {
            jump.setTitle(com.heytap.health.band.R$string.band_sleep_blood_oxygen_monitor_setting);
        } else {
            jump.setTitle(R$string.band_sleep_spo2_interval_monitor);
        }
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.tkh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.k7(zBooleanValue, (SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.ukh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.n7(jump, sHSettingMainFragment, ((Boolean) obj).booleanValue());
            }
        });
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.vkh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.o7(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit j8(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        sHSettingMainFragment.q0().m1();
        return Unit.INSTANCE;
    }

    public static final Unit k4(SHSettingMainFragment sHSettingMainFragment, COUINumberPicker valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        valuePicker.setMinValue(2);
        valuePicker.setMaxValue(20);
        valuePicker.setValue(sHSettingMainFragment.q0().X().getSettings().getStepGoal().getSettingValue() / 1000);
        valuePicker.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.ckh
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i2) {
                return SHSettingMainFragment.l4(i2);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit k6(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.V0(fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    public static final Boolean k7(boolean z, SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Boolean.valueOf(z ? changeBy.getSettings().getSpo2().getOximetryEnable() : changeBy.getSettings().getSpo2().getOximetryEnable() && changeBy.getSettings().getSpo2().getOximetryType() == 1);
    }

    public static final String l4(int i2) {
        return w0h.k(R$string.settings_watch_step_goal_value, i2 * 1000);
    }

    public static final Unit l8(final SHSettingMainFragment sHSettingMainFragment, HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.settings_sports_data_item_set_new);
        jump.setSummary(R$string.settings_sports_data_item_set_desc_new);
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.jlh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.m8(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit m4(final SHSettingMainFragment sHSettingMainFragment, final DialogCOUIPreference valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        int i2 = fwk.K() ? R$string.settings_watch_calorie_goal_british : R$string.settings_watch_calorie_goal;
        valuePicker.setDialogTitle(i2);
        valuePicker.setTitle(i2);
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.glh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.w4((SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.hlh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.x4(valuePicker, sHSettingMainFragment, ((Integer) obj).intValue());
            }
        });
        sHSettingMainFragment.s4(valuePicker, new Function1() { // from class: com.oplus.aiunit.vision.ilh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.r4(this.i, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit m5(yok yokVar, final SHSettingMainFragment sHSettingMainFragment, HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.settings_daily_activity_notification);
        if (yokVar.x3()) {
            jump.setSummary(R$string.settings_daily_activity_notification_desc);
        }
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.blh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.p5(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit m8(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.Y0(fragmentActivityRequireActivity, "data_from_watch");
        return Unit.INSTANCE;
    }

    public static final void n7(HCOUIJumpPreference hCOUIJumpPreference, SHSettingMainFragment sHSettingMainFragment, boolean z) {
        hCOUIJumpPreference.j(sHSettingMainFragment.T6(z));
    }

    public static final Unit o7(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.X0(fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    public static final Unit p5(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.a1(fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    public static final Unit q5(final SHSettingMainFragment sHSettingMainFragment, final DialogCOUIPreference valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        int i2 = R$string.settings_watch_step_goal;
        valuePicker.setDialogTitle(i2);
        valuePicker.setTitle(i2);
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.bmh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.s5((SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.cmh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.t5(valuePicker, ((Integer) obj).intValue());
            }
        });
        sHSettingMainFragment.s4(valuePicker, new Function1() { // from class: com.oplus.aiunit.vision.dmh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.u5(this.i, obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit q7(final SHSettingMainFragment sHSettingMainFragment, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.settings_health_sleep_breathing_rate_monitor);
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.mih
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.r7((SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.nih
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.t7(jump, sHSettingMainFragment, ((Boolean) obj).booleanValue());
            }
        });
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.oih
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.u7(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit r4(SHSettingMainFragment sHSettingMainFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sHSettingMainFragment), null, null, new SHSettingMainFragment$dailyActivityGroup$1$4$3$1(sHSettingMainFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit r6(boolean z, final SHSettingMainFragment sHSettingMainFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        if (z) {
            category.setTitle(R$string.settings_menstrual_cycle);
        }
        PrefDsl.F9(sHSettingMainFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.uih
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.t6(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Boolean r7(SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Boolean.valueOf(changeBy.getSettings().getBreatheRate().getSwitchEnable());
    }

    public static final Integer s5(SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getSettings().getStepGoal().getSettingValue());
    }

    public static final void t5(DialogCOUIPreference dialogCOUIPreference, int i2) {
        dialogCOUIPreference.l(w0h.k(R$string.settings_watch_step_goal_value, i2));
    }

    public static final Unit t6(SHSettingMainFragment sHSettingMainFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_menstrual_cycle_title);
        LiveData<Y> liveDataX = sHSettingMainFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SHSettingMainFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        switchLoading.m(new SHSettingMainFragment$menstrualCycleGroup$1$1$2(sHSettingMainFragment, null));
        return Unit.INSTANCE;
    }

    public static final void t7(HCOUIJumpPreference hCOUIJumpPreference, SHSettingMainFragment sHSettingMainFragment, boolean z) {
        hCOUIJumpPreference.j(sHSettingMainFragment.T6(z));
    }

    public static final Unit t8(final SHSettingMainFragment sHSettingMainFragment, HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.settings_custom_sports);
        jump.setSummary(R$string.settings_custom_sports_desc);
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.klh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.v8(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit u5(SHSettingMainFragment sHSettingMainFragment, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(sHSettingMainFragment), null, null, new SHSettingMainFragment$dailyActivityGroup$1$2$3$1(sHSettingMainFragment, it, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit u7(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        sHSettingMainVmQ0.h1(fragmentActivityRequireActivity);
        return Unit.INSTANCE;
    }

    public static final Unit v7(final SHSettingMainFragment sHSettingMainFragment, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(R$string.settings_sleep_rapid_eye_movement_monitor);
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.ulh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.w7((SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.vlh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.y7(jump, sHSettingMainFragment, ((Boolean) obj).booleanValue());
            }
        });
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.wlh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.A7(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit v8(SHSettingMainFragment sHSettingMainFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SHSettingMainVm sHSettingMainVmQ0 = sHSettingMainFragment.q0();
        FragmentActivity fragmentActivityRequireActivity = sHSettingMainFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        SHSettingMainVm.Z0(sHSettingMainVmQ0, fragmentActivityRequireActivity, null, 2, null);
        return Unit.INSTANCE;
    }

    public static final Integer w4(SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getSettings().getCalorieGoal().getSettingValue());
    }

    public static final Boolean w7(SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Boolean.valueOf(changeBy.getSettings().getSleepRem().getSwitchEnable());
    }

    public static final void x4(DialogCOUIPreference dialogCOUIPreference, SHSettingMainFragment sHSettingMainFragment, int i2) {
        int iE = fwk.e(i2);
        dialogCOUIPreference.l(fwk.K() ? sHSettingMainFragment.getResources().getQuantityString(R$plurals.settings_watch_kilojoule_goal_value, iE, Integer.valueOf(iE)) : w0h.k(R$string.settings_watch_calorie_goal_value, iE));
    }

    public static final Unit x6(boolean z, final boolean z2, final SHSettingMainFragment sHSettingMainFragment, yok yokVar, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        if (z) {
            if (z2) {
                category.setTitle(R$string.settings_physical_mental_health);
            } else {
                category.setTitle(R$string.settings_stress);
            }
        }
        PrefDsl.F9(sHSettingMainFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.xjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.y6(z2, sHSettingMainFragment, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        PrefDsl.F9(sHSettingMainFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.yjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.z6(z2, sHSettingMainFragment, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        PrefDsl.F9(sHSettingMainFragment, category, null, yokVar.z2(), new Function1() { // from class: com.oplus.aiunit.vision.zjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.B6(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 1, null);
        sHSettingMainFragment.P1(category, z2, new Function1() { // from class: com.oplus.aiunit.vision.akh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.C6(this.i, (HCOUIJumpPreference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit x8(SHSettingMainFragment sHSettingMainFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setTitle(R$string.settings_watch_auto_pause);
        switchLoading.setSummary(R$string.settings_watch_auto_pause_des_v2);
        LiveData<Y> liveDataX = sHSettingMainFragment.q0().x(new o());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SHSettingMainFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new p(switchLoading)));
        switchLoading.m(new SHSettingMainFragment$sportSettingGroup$1$1$2(sHSettingMainFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit y6(boolean z, SHSettingMainFragment sHSettingMainFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        if (z) {
            switchLoading.setTitle(R$string.settings_physical_mental_health_auto_monitor);
            switchLoading.setSummary(R$string.settings_physical_mental_health_auto_monitor_desc);
        } else {
            switchLoading.setTitle(R$string.settings_stress_auto_measure);
            switchLoading.setSummary(R$string.settings_stress_auto_measure_desc_heisenberg);
        }
        LiveData<Y> liveDataX = sHSettingMainFragment.q0().x(new c());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SHSettingMainFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new d(switchLoading)));
        switchLoading.m(new SHSettingMainFragment$physicalMentalHealthGroup$1$1$2(sHSettingMainFragment, null));
        return Unit.INSTANCE;
    }

    public static final void y7(HCOUIJumpPreference hCOUIJumpPreference, SHSettingMainFragment sHSettingMainFragment, boolean z) {
        hCOUIJumpPreference.j(sHSettingMainFragment.T6(z));
    }

    public static final Unit y8(yok yokVar, final SHSettingMainFragment sHSettingMainFragment, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        final int i2 = yokVar.O2() ? R$string.settings_health_auto_recognize_sport_new : R$string.settings_health_auto_recognize_sport;
        jump.setTitle(i2);
        sHSettingMainFragment.r0(sHSettingMainFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.okh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.z8((SHSettingHomeData) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.pkh
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SHSettingMainFragment.C8(jump, sHSettingMainFragment, ((Boolean) obj).booleanValue());
            }
        });
        sHSettingMainFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.qkh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.D8(this.i, i2, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit z4(SHSettingMainFragment sHSettingMainFragment, COUINumberPicker valuePicker) {
        Intrinsics.checkNotNullParameter(valuePicker, "$this$valuePicker");
        valuePicker.setMinValue(1);
        valuePicker.setMaxValue(12);
        valuePicker.setValue(sHSettingMainFragment.q0().X().getSettings().getExerciseTimeGoal().getSettingValue() / 5);
        valuePicker.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.tlh
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i2) {
                return SHSettingMainFragment.C4(i2);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit z6(boolean z, SHSettingMainFragment sHSettingMainFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        if (z) {
            switchLoading.setTitle(R$string.settings_physical_mental_health_remind);
        } else {
            switchLoading.setTitle(R$string.settings_breath_relax_remind);
        }
        LiveData<Y> liveDataX = sHSettingMainFragment.q0().x(new g());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new SHSettingMainFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new h(switchLoading)));
        LiveData<Y> liveDataX2 = sHSettingMainFragment.q0().x(new e());
        Object context2 = switchLoading.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX2.observe((LifecycleOwner) context2, new SHSettingMainFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new f(switchLoading)));
        switchLoading.m(new SHSettingMainFragment$physicalMentalHealthGroup$1$2$3(sHSettingMainFragment, null));
        return Unit.INSTANCE;
    }

    public static final Boolean z8(SHSettingHomeData changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Boolean.valueOf(changeBy.getSettings().getSportsAutoRecognize().getAutoRecognizeSportEnable());
    }

    public final void F7(PreferenceScreen preferenceScreen, yok yokVar, final boolean z) {
        d7(preferenceScreen, yokVar.J5(), new Function1() { // from class: com.oplus.aiunit.vision.ljh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.I7(z, this, (HCOUIPreferenceCategory) obj);
            }
        });
    }

    public final void G6(PreferenceScreen preferenceScreen, yok yokVar, final boolean z) {
        d7(preferenceScreen, yokVar.W0(), new Function1() { // from class: com.oplus.aiunit.vision.lih
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.I6(z, this, (HCOUIPreferenceCategory) obj);
            }
        });
    }

    public final void H5(PreferenceScreen preferenceScreen, final yok yokVar, final boolean z) {
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.dlh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.L5(z, this, yokVar, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    public final void O7(PreferenceScreen preferenceScreen, final yok yokVar, final boolean z) {
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.ajh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.P7(z, this, yokVar, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    public final String T6(boolean z) {
        return w0h.j(z ? R$string.settings_state_on : com.heytap.health.device_settings.impl.R$string.settings_state_off);
    }

    public final void U6(PreferenceScreen preferenceScreen, final yok yokVar, final boolean z) {
        final boolean z2 = yokVar.g2() || yokVar.U3() || yokVar.x4() || yokVar.c3() || yokVar.l3() || yokVar.j2();
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.wjh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.V6(z, z2, this, yokVar, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    public final void i4(PreferenceScreen preferenceScreen, final yok yokVar, final boolean z, final boolean z2) {
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.olh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.j4(z, this, yokVar, z2, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    public final boolean n6() {
        return q0().h0().I4();
    }

    public final void q6(PreferenceScreen preferenceScreen, yok yokVar, final boolean z) {
        d7(preferenceScreen, yokVar.j5(), new Function1() { // from class: com.oplus.aiunit.vision.hkh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.r6(z, this, (HCOUIPreferenceCategory) obj);
            }
        });
    }

    public final void v6(PreferenceScreen preferenceScreen, final yok yokVar, final boolean z) {
        final boolean zC = yokVar.c();
        d7(preferenceScreen, yokVar.V(), new Function1() { // from class: com.oplus.aiunit.vision.skh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingMainFragment.x6(z, zC, this, yokVar, (HCOUIPreferenceCategory) obj);
            }
        });
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        yok yokVarA = apk.a(q0().getCom.heytap.accessory.pair.seeker.IDeviceEvent.FLAG_MAC java.lang.String());
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        SHSettingMainUI sHSettingMainUI = fragmentActivityRequireActivity instanceof SHSettingMainUI ? (SHSettingMainUI) fragmentActivityRequireActivity : null;
        boolean z = false;
        int page_type = sHSettingMainUI != null ? sHSettingMainUI.getPage_type() : 0;
        boolean zO0 = q0().O0();
        if (page_type == 0 && !zO0) {
            z = true;
        }
        if (zO0 || page_type == 0 || page_type == 1) {
            i4(preferenceScreen, yokVarA, z, zO0);
        }
        if (zO0) {
            return;
        }
        if (page_type == 0 || page_type == 2) {
            G6(preferenceScreen, yokVarA, z);
        }
        if (page_type == 0 || page_type == 3) {
            H5(preferenceScreen, yokVarA, z);
        }
        if (page_type == 0 || page_type == 4) {
            v6(preferenceScreen, yokVarA, z);
        }
        if (page_type == 0 || page_type == 5) {
            F7(preferenceScreen, yokVarA, z);
        }
        if (page_type == 0 || page_type == 6) {
            q6(preferenceScreen, yokVarA, z);
        }
        if (page_type == 0 || page_type == 7) {
            U6(preferenceScreen, yokVarA, z);
        }
        if (page_type == 0 || page_type == 8) {
            O7(preferenceScreen, yokVarA, z);
        }
    }
}
