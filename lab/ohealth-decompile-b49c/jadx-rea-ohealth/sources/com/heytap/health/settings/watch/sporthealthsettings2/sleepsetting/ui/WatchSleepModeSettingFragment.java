package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.COUISwitchLoadingPreference;
import com.heytap.health.settings.R$drawable;
import com.heytap.health.settings.R$plurals;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.WatchSleepModeSettingFragment;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.b;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.DialogCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIJumpPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.SleepSettingDataForUI;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pcj;
import com.oplus.aiunit.vision.twc;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.w0h;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0007J\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0015\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0011\u0010\u001d\u001a\u00020\u000e*\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u00020\u000e*\u00020\u001c¢\u0006\u0004\b\u001f\u0010\u001eJ\u0013\u0010 \u001a\u00020\u000e*\u00020\u001cH\u0016¢\u0006\u0004\b \u0010\u001eR\u0014\u0010#\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAndRemindSettingViewModel;", "<init>", "()V", "", "H2", "()Z", "G2", "isBedRemind", "K2", "(Z)Z", "J2", "Lcom/heytap/sporthealth/blib/helper/HCOUIPreferenceCategory;", "", "P2", "(Lcom/heytap/sporthealth/blib/helper/HCOUIPreferenceCategory;)V", "Lcom/oplus/aiunit/vision/qbj;", "data", "Y3", "(Lcom/heytap/sporthealth/blib/helper/HCOUIPreferenceCategory;Lcom/oplus/aiunit/vision/qbj;)V", "m2", "", "time", "", "L2", "(I)Ljava/lang/String;", "M2", "Landroidx/preference/PreferenceScreen;", "N2", "(Landroidx/preference/PreferenceScreen;)V", "a3", "w0", "q", "Ljava/lang/String;", "TAG", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepAndRemindSettingUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n+ 2 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment\n*L\n1#1,414:1\n116#2,6:415\n124#2,6:421\n107#2,7:427\n116#2,6:434\n124#2,6:440\n107#2,7:446\n124#2,6:453\n116#2,6:459\n107#2,7:465\n107#2,7:472\n124#2,6:479\n124#2,6:485\n107#2,7:491\n124#2,6:498\n124#2,6:504\n107#2,7:510\n107#2,7:517\n124#2,6:524\n*S KotlinDebug\n*F\n+ 1 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n122#1:415,6\n125#1:421,6\n126#1:427,7\n142#1:434,6\n149#1:440,6\n150#1:446,7\n161#1:453,6\n162#1:459,6\n169#1:465,7\n206#1:472,7\n201#1:479,6\n227#1:485,6\n228#1:491,7\n250#1:498,6\n268#1:504,6\n269#1:510,7\n334#1:517,7\n355#1:524,6\n*E\n"})
/* loaded from: classes11.dex */
public final class WatchSleepModeSettingFragment extends BasicPreferenceFragment<SleepAndRemindSettingViewModel> {
    public static final int r = BasicPreferenceFragment.p;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "Sleep-Setting";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n334#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class a implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getSleepRemindEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n228#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class a0 implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getStayUpRemindEnable());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class b0 implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public b0(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n355#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class c implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getSleepRemindEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n227#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class c0 implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getIsShowStayUp());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class d implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public d(Preference preference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class d0 implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public d0(Preference preference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n151#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class e implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getAutoRecognizeEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n250#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class e0 implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getIsShowStayUpRemindTime() && sleepSettingDataForUI.getStayUpRemindEnable());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class f0 implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public f0(Preference preference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n142#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$1\n*L\n117#1:131\n*E\n"})
    public static final class g implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getAutoRecognizeUIEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n269#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class g0 implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getSleepCloseMusicEnable());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class h0 implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public h0(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n149#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class i implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getIsSupportAutoRecognize());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n268#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class i0 implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getIsShowSleepCloseMusic());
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class j0 implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public j0(Preference preference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n170#3,2:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class k implements Function1<?, Boolean> {
        public final /* synthetic */ HCOUISwitchLoadingPreference i;

        public k(HCOUISwitchLoadingPreference hCOUISwitchLoadingPreference) {
            this.i = hCOUISwitchLoadingPreference;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            this.i.j();
            return Boolean.valueOf(sleepSettingDataForUI.getAccRestEnable());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n162#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$1\n*L\n117#1:131\n*E\n"})
    public static final class m implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getAccordRestUIEnable());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n161#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class o implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getIsShowAccordRest());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class p implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public p(Preference preference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n127#3,2:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class q implements Function1<?, Boolean> {
        public final /* synthetic */ HCOUISwitchLoadingPreference i;

        public q(HCOUISwitchLoadingPreference hCOUISwitchLoadingPreference) {
            this.i = hCOUISwitchLoadingPreference;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            this.i.j();
            return Boolean.valueOf(sleepSettingDataForUI.getBedtimeModeStateEnable());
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n122#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$1\n*L\n117#1:131\n*E\n"})
    public static final class s implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getBedtimeModeUIEnable());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$enableStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class t implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public t(Preference preference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n125#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class u implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getIsShowOpenBedtimeMode());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class v implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public v(Preference preference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n201#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$1\n*L\n125#1:131\n*E\n"})
    public static final class w implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getIsShowLinkagePhoneZenMode());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$visibleStateBy$2\n*L\n1#1,130:1\n*E\n"})
    public static final class x implements Function1<Boolean, Unit> {
        public final /* synthetic */ Preference i;

        public x(Preference preference) {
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
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 SleepAndRemindSettingUI.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/WatchSleepModeSettingFragment\n*L\n1#1,130:1\n200#2:131\n206#3:132\n*S KotlinDebug\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$3\n*L\n108#1:131\n*E\n"})
    public static final class y implements Function1<?, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            if (!(obj instanceof SleepSettingDataForUI)) {
                obj = null;
            }
            SleepSettingDataForUI sleepSettingDataForUI = (SleepSettingDataForUI) obj;
            Intrinsics.checkNotNull(sleepSettingDataForUI);
            return Boolean.valueOf(sleepSettingDataForUI.getLinkagePhoneZenMode());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicPreferenceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicPreferenceFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment$checkStateBy$4\n*L\n1#1,130:1\n*E\n"})
    public static final class z implements Function1<Boolean, Unit> {
        public final /* synthetic */ COUISwitchLoadingPreference i;

        public z(COUISwitchLoadingPreference cOUISwitchLoadingPreference) {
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

    public static final Integer A3(SleepSettingDataForUI changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getStayUpRemindTime());
    }

    public static final Unit B2(DialogCOUIPreference dialogCOUIPreference, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Pair<Integer, Integer> pairQ = dialogCOUIPreference.q(it);
        int iIntValue = pairQ.component1().intValue();
        int iIntValue2 = pairQ.component2().intValue();
        AlertDialog dialog = dialogCOUIPreference.getDialog();
        if (dialog != null) {
            dialog.setMessage(w2(iIntValue, iIntValue2));
        }
        return Unit.INSTANCE;
    }

    public static final void B3(DialogCOUIPreference dialogCOUIPreference, WatchSleepModeSettingFragment watchSleepModeSettingFragment, int i2) {
        dialogCOUIPreference.l(watchSleepModeSettingFragment.M2(i2));
    }

    public static final Unit C3(WatchSleepModeSettingFragment watchSleepModeSettingFragment, int i2, int i3, String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        f2b.o(watchSleepModeSettingFragment.TAG, "Remind stayUpRemindTime change hour=" + i2 + " minute=" + i3);
        if (watchSleepModeSettingFragment.H2()) {
            watchSleepModeSettingFragment.q0().P0(pcj.i(i2, i3));
        }
        return Unit.INSTANCE;
    }

    public static final Unit E2(WatchSleepModeSettingFragment watchSleepModeSettingFragment, DialogCOUIPreference dialogCOUIPreference, int i2, int i3, String str) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        f2b.o(watchSleepModeSettingFragment.TAG, "Remind bedRemindEnable change hour=" + i2 + " minute=" + i3);
        if (watchSleepModeSettingFragment.H2()) {
            dialogCOUIPreference.setDialogMessage(w2(i2, i3));
            watchSleepModeSettingFragment.q0().B0(pcj.i(i2, i3));
        }
        return Unit.INSTANCE;
    }

    public static final Unit E3(WatchSleepModeSettingFragment watchSleepModeSettingFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setPersistent(false);
        switchLoading.setTitle(watchSleepModeSettingFragment.getString(R$string.settings_guide_sleep_sound_title));
        switchLoading.setSummary(watchSleepModeSettingFragment.getString(R$string.settings_guide_sleep_sound_desc_new));
        LiveData<Y> liveDataX = watchSleepModeSettingFragment.q0().x(new i0());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new j0(switchLoading)));
        LiveData<Y> liveDataX2 = watchSleepModeSettingFragment.q0().x(new g0());
        Object context2 = switchLoading.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX2.observe((LifecycleOwner) context2, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new h0(switchLoading)));
        switchLoading.m(new WatchSleepModeSettingFragment$showNormal$4$5$3(watchSleepModeSettingFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit F3(final WatchSleepModeSettingFragment watchSleepModeSettingFragment, final boolean z2, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.W5(watchSleepModeSettingFragment, category, 0, false, false, new Function1() { // from class: com.oplus.aiunit.vision.b2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.M3(this.i, z2, (LinearLayout) obj);
            }
        }, 7, null);
        return Unit.INSTANCE;
    }

    public static final Unit M3(final WatchSleepModeSettingFragment watchSleepModeSettingFragment, final boolean z2, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        watchSleepModeSettingFragment.pading(layoutDsl, w0h.b(32.0f), w0h.b(26.0f));
        watchSleepModeSettingFragment.icon(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.x2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.O3((ImageView) obj);
            }
        });
        watchSleepModeSettingFragment.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.y2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.P3(z2, watchSleepModeSettingFragment, (TextView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit O2(WatchSleepModeSettingFragment watchSleepModeSettingFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        watchSleepModeSettingFragment.P2(category);
        watchSleepModeSettingFragment.m2(category, watchSleepModeSettingFragment.q0().X());
        watchSleepModeSettingFragment.Y3(category, watchSleepModeSettingFragment.q0().X());
        return Unit.INSTANCE;
    }

    public static final Unit O3(ImageView icon) {
        Intrinsics.checkNotNullParameter(icon, "$this$icon");
        icon.setImageResource(R$drawable.settings_sleep_setting_icon);
        return Unit.INSTANCE;
    }

    public static final Unit P3(boolean z2, WatchSleepModeSettingFragment watchSleepModeSettingFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        if (z2) {
            textView.setText(R$string.device_settings_sleep_setting_desc_2);
        } else {
            textView.setText(R$string.device_settings_sleep_setting_desc);
        }
        ViewDsl.M4(watchSleepModeSettingFragment, textView, null, 1, null);
        textView.setTextSize(12.0f);
        ViewDsl.I1(watchSleepModeSettingFragment, textView, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.e3p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.Q3((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit Q3(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(8.0f);
        return Unit.INSTANCE;
    }

    public static final Unit S2(final WatchSleepModeSettingFragment watchSleepModeSettingFragment, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setPersistent(false);
        jump.setTitle(watchSleepModeSettingFragment.getString(R$string.device_settings_title_accord_rest));
        watchSleepModeSettingFragment.r0(watchSleepModeSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.j2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.T2((SleepSettingDataForUI) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.k2p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchSleepModeSettingFragment.U2(jump, watchSleepModeSettingFragment, ((Integer) obj).intValue());
            }
        });
        watchSleepModeSettingFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.l2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.Y2(this.i, jump, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Integer T2(SleepSettingDataForUI changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getRestCount());
    }

    public static final void U2(HCOUIJumpPreference hCOUIJumpPreference, WatchSleepModeSettingFragment watchSleepModeSettingFragment, int i2) {
        hCOUIJumpPreference.setSummary(watchSleepModeSettingFragment.getResources().getQuantityString(R$plurals.device_settings_rest_count_v2, i2, Integer.valueOf(i2)));
    }

    public static final boolean V3(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.u8() || applyInfo.R7();
    }

    public static final Unit Y2(WatchSleepModeSettingFragment watchSleepModeSettingFragment, HCOUIJumpPreference hCOUIJumpPreference, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SleepAndRemindSettingViewModel sleepAndRemindSettingViewModelQ0 = watchSleepModeSettingFragment.q0();
        Context context = hCOUIJumpPreference.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        sleepAndRemindSettingViewModelQ0.U0(context);
        return Unit.INSTANCE;
    }

    public static final Unit Z3(final WatchSleepModeSettingFragment watchSleepModeSettingFragment, final SleepSettingDataForUI sleepSettingDataForUI, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setTitle(watchSleepModeSettingFragment.getString(R$string.settings_sleep_goal_title));
        watchSleepModeSettingFragment.r0(watchSleepModeSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.u2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.a4((SleepSettingDataForUI) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.v2p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchSleepModeSettingFragment.b4(jump, watchSleepModeSettingFragment, ((Integer) obj).intValue());
            }
        });
        watchSleepModeSettingFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.w2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.c4(jump, sleepSettingDataForUI, watchSleepModeSettingFragment, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Integer a4(SleepSettingDataForUI changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getSleepGoal());
    }

    public static final Unit b3(final boolean z2, final WatchSleepModeSettingFragment watchSleepModeSettingFragment, final SleepSettingDataForUI sleepSettingDataForUI, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setTitle(z2 ? watchSleepModeSettingFragment.getString(R$string.device_settings_auto_open_bedtime_mode) : watchSleepModeSettingFragment.getString(R$string.device_settings_auto_open_sleep_mode));
        PrefDsl.F9(watchSleepModeSettingFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.h3p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.m3(this.i, sleepSettingDataForUI, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        PrefDsl.F9(watchSleepModeSettingFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.i3p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.c3(this.i, z2, sleepSettingDataForUI, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        PrefDsl.F9(watchSleepModeSettingFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.j3p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.d3(this.i, z2, sleepSettingDataForUI, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        PrefDsl.F5(watchSleepModeSettingFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.k3p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.g3(this.i, (HCOUIJumpPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final void b4(HCOUIJumpPreference hCOUIJumpPreference, WatchSleepModeSettingFragment watchSleepModeSettingFragment, int i2) {
        if (i2 > 0) {
            hCOUIJumpPreference.j(watchSleepModeSettingFragment.L2(i2));
        }
    }

    public static final Unit c3(WatchSleepModeSettingFragment watchSleepModeSettingFragment, boolean z2, SleepSettingDataForUI sleepSettingDataForUI, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setPersistent(false);
        LiveData<Y> liveDataX = watchSleepModeSettingFragment.q0().x(new g());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new h(switchLoading)));
        switchLoading.setTitle(watchSleepModeSettingFragment.getString(R$string.device_settings_title_ai_recognize));
        switchLoading.setSummary(z2 ? watchSleepModeSettingFragment.getString(R$string.settings_sleep_mode_ai_desc) : watchSleepModeSettingFragment.getString(R$string.device_settings_ai_recognize_desc));
        LiveData<Y> liveDataX2 = watchSleepModeSettingFragment.q0().x(new i());
        Object context2 = switchLoading.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX2.observe((LifecycleOwner) context2, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new j(switchLoading)));
        LiveData<Y> liveDataX3 = watchSleepModeSettingFragment.q0().x(new e());
        Object context3 = switchLoading.getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX3.observe((LifecycleOwner) context3, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new f(switchLoading)));
        switchLoading.m(new WatchSleepModeSettingFragment$showNormal$2$2$4(watchSleepModeSettingFragment, sleepSettingDataForUI, null));
        return Unit.INSTANCE;
    }

    public static final Unit c4(HCOUIJumpPreference hCOUIJumpPreference, SleepSettingDataForUI sleepSettingDataForUI, final WatchSleepModeSettingFragment watchSleepModeSettingFragment, Preference it) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(it, "it");
        com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.b.l(hCOUIJumpPreference.getContext(), sleepSettingDataForUI.getSleepGoal(), new b.a() { // from class: com.oplus.aiunit.vision.d3p
            @Override // com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.b.a
            public final void a(int i2, int i3) {
                WatchSleepModeSettingFragment.d4(this.a, i2, i3);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit d3(WatchSleepModeSettingFragment watchSleepModeSettingFragment, boolean z2, SleepSettingDataForUI sleepSettingDataForUI, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setPersistent(false);
        LiveData<Y> liveDataX = watchSleepModeSettingFragment.q0().x(new o());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new p(switchLoading)));
        LiveData<Y> liveDataX2 = watchSleepModeSettingFragment.q0().x(new m());
        Object context2 = switchLoading.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX2.observe((LifecycleOwner) context2, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new n(switchLoading)));
        switchLoading.setTitle(watchSleepModeSettingFragment.getString(R$string.settings_sleep_model_according_habits));
        switchLoading.setSummary(z2 ? watchSleepModeSettingFragment.getString(R$string.settings_sleep_mode_rest_desc) : watchSleepModeSettingFragment.getString(R$string.device_settings_accord_rest_desc));
        LiveData<Y> liveDataX3 = watchSleepModeSettingFragment.q0().x(new k(switchLoading));
        Object context3 = switchLoading.getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX3.observe((LifecycleOwner) context3, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new l(switchLoading)));
        switchLoading.m(new WatchSleepModeSettingFragment$showNormal$2$3$4(watchSleepModeSettingFragment, z2, sleepSettingDataForUI, null));
        return Unit.INSTANCE;
    }

    public static final void d4(WatchSleepModeSettingFragment watchSleepModeSettingFragment, int i2, int i3) {
        f2b.o(watchSleepModeSettingFragment.TAG, "Sleep goal time change hour=" + i2 + " minute=" + i3);
        if (watchSleepModeSettingFragment.H2()) {
            watchSleepModeSettingFragment.q0().L0(pcj.i(i2, i3));
        }
    }

    public static final Unit g3(final WatchSleepModeSettingFragment watchSleepModeSettingFragment, final HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setPersistent(false);
        jump.setTitle(watchSleepModeSettingFragment.getString(R$string.device_settings_title_accord_rest));
        watchSleepModeSettingFragment.r0(watchSleepModeSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.z2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.h3((SleepSettingDataForUI) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.a3p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchSleepModeSettingFragment.j3(jump, watchSleepModeSettingFragment, ((Integer) obj).intValue());
            }
        });
        watchSleepModeSettingFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.c3p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.l3(this.i, jump, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Integer h3(SleepSettingDataForUI changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getRestCount());
    }

    public static final void j3(HCOUIJumpPreference hCOUIJumpPreference, WatchSleepModeSettingFragment watchSleepModeSettingFragment, int i2) {
        hCOUIJumpPreference.setSummary(watchSleepModeSettingFragment.getResources().getQuantityString(R$plurals.device_settings_rest_count_v2, i2, Integer.valueOf(i2)));
    }

    public static final Unit l3(WatchSleepModeSettingFragment watchSleepModeSettingFragment, HCOUIJumpPreference hCOUIJumpPreference, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SleepAndRemindSettingViewModel sleepAndRemindSettingViewModelQ0 = watchSleepModeSettingFragment.q0();
        Context context = hCOUIJumpPreference.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        sleepAndRemindSettingViewModelQ0.U0(context);
        return Unit.INSTANCE;
    }

    public static final Unit m3(WatchSleepModeSettingFragment watchSleepModeSettingFragment, SleepSettingDataForUI sleepSettingDataForUI, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setPersistent(false);
        LiveData<Y> liveDataX = watchSleepModeSettingFragment.q0().x(new s());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new t(switchLoading)));
        switchLoading.setTitle(watchSleepModeSettingFragment.getString(R$string.settings_sleep_mode_open_now));
        switchLoading.setSummary(watchSleepModeSettingFragment.getString(R$string.settings_sleep_mode_open_now_desc_2));
        LiveData<Y> liveDataX2 = watchSleepModeSettingFragment.q0().x(new u());
        Object context2 = switchLoading.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX2.observe((LifecycleOwner) context2, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new v(switchLoading)));
        LiveData<Y> liveDataX3 = watchSleepModeSettingFragment.q0().x(new q(switchLoading));
        Object context3 = switchLoading.getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX3.observe((LifecycleOwner) context3, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new r(switchLoading)));
        switchLoading.m(new WatchSleepModeSettingFragment$showNormal$2$1$4(watchSleepModeSettingFragment, sleepSettingDataForUI, null));
        return Unit.INSTANCE;
    }

    public static final Unit n2(WatchSleepModeSettingFragment watchSleepModeSettingFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setPersistent(false);
        switchLoading.setTitle(watchSleepModeSettingFragment.getString(R$string.settings_guide_emotion_title));
        switchLoading.setSummary(watchSleepModeSettingFragment.getString(R$string.device_settings_bed_remind_desc));
        LiveData<Y> liveDataX = watchSleepModeSettingFragment.q0().x(new a());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b(switchLoading)));
        switchLoading.m(new WatchSleepModeSettingFragment$bedRemindItem$1$2(watchSleepModeSettingFragment, null));
        return Unit.INSTANCE;
    }

    public static final Unit n3(final WatchSleepModeSettingFragment watchSleepModeSettingFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setTitle(watchSleepModeSettingFragment.getString(R$string.device_settings_title_link_device_phone));
        LiveData<Y> liveDataX = watchSleepModeSettingFragment.q0().x(new w());
        Object context = category.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new x(category)));
        PrefDsl.F9(watchSleepModeSettingFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.a2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.q3(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Pair p2(SleepSettingDataForUI sleepSettingDataForUI) {
        return TuplesKt.to(Integer.valueOf(pcj.e(sleepSettingDataForUI.getSleepRemindTime())), Integer.valueOf(pcj.g(sleepSettingDataForUI.getSleepRemindTime())));
    }

    public static final Unit q3(WatchSleepModeSettingFragment watchSleepModeSettingFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setPersistent(false);
        switchLoading.setTitle(watchSleepModeSettingFragment.getString(R$string.health_sleep_guide_zen_mode));
        switchLoading.setSummary(watchSleepModeSettingFragment.getString(R$string.device_settings_link_device_phone_desc));
        LiveData<Y> liveDataX = watchSleepModeSettingFragment.q0().x(new y());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new z(switchLoading)));
        switchLoading.m(new WatchSleepModeSettingFragment$showNormal$3$2$2(watchSleepModeSettingFragment, null));
        return Unit.INSTANCE;
    }

    public static final Pair s2() {
        return TuplesKt.to(3, 15);
    }

    public static final Unit s3(final WatchSleepModeSettingFragment watchSleepModeSettingFragment, final SleepSettingDataForUI sleepSettingDataForUI, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setTitle(watchSleepModeSettingFragment.getString(R$string.settings_guide_emotion_title));
        watchSleepModeSettingFragment.Y3(category, sleepSettingDataForUI);
        watchSleepModeSettingFragment.m2(category, sleepSettingDataForUI);
        PrefDsl.F9(watchSleepModeSettingFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.v1p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.t3(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        PrefDsl.e5(watchSleepModeSettingFragment, category, null, new Function0() { // from class: com.oplus.aiunit.vision.w1p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WatchSleepModeSettingFragment.u3(sleepSettingDataForUI);
            }
        }, 15, null, new Function0() { // from class: com.oplus.aiunit.vision.x1p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WatchSleepModeSettingFragment.v3();
            }
        }, null, false, new Function1() { // from class: com.oplus.aiunit.vision.y1p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.w3(this.i, (DialogCOUIPreference) obj);
            }
        }, 105, null);
        PrefDsl.F9(watchSleepModeSettingFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.z1p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.E3(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit t2(final WatchSleepModeSettingFragment watchSleepModeSettingFragment, SleepSettingDataForUI sleepSettingDataForUI, final DialogCOUIPreference timeLimitPicker) {
        Intrinsics.checkNotNullParameter(timeLimitPicker, "$this$timeLimitPicker");
        timeLimitPicker.setTitle(R$string.settings_sleep_remind_time);
        timeLimitPicker.setDialogTitle(R$string.settings_sleep_bed_time_remind_des);
        LiveData<Y> liveDataX = watchSleepModeSettingFragment.q0().x(new c());
        Object context = timeLimitPicker.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new d(timeLimitPicker)));
        watchSleepModeSettingFragment.r0(watchSleepModeSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.m2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.x2((SleepSettingDataForUI) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.n2p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchSleepModeSettingFragment.z2(timeLimitPicker, watchSleepModeSettingFragment, ((Integer) obj).intValue());
            }
        });
        timeLimitPicker.L(new Function1() { // from class: com.oplus.aiunit.vision.o2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.B2(timeLimitPicker, obj);
            }
        });
        timeLimitPicker.setDialogMessage(w2(pcj.e(sleepSettingDataForUI.getSleepRemindTime()), pcj.g(sleepSettingDataForUI.getSleepRemindTime())));
        timeLimitPicker.I(new Function3() { // from class: com.oplus.aiunit.vision.p2p
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return WatchSleepModeSettingFragment.E2(this.i, timeLimitPicker, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (String) obj3);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit t3(WatchSleepModeSettingFragment watchSleepModeSettingFragment, HCOUISwitchLoadingPreference switchLoading) {
        Intrinsics.checkNotNullParameter(switchLoading, "$this$switchLoading");
        switchLoading.setPersistent(false);
        switchLoading.setTitle(watchSleepModeSettingFragment.getString(R$string.health_sleep_guide_stay_up_bed_time_switch_title));
        switchLoading.setSummary(watchSleepModeSettingFragment.getString(R$string.settings_sleep_stay_up_bed_time_des));
        LiveData<Y> liveDataX = watchSleepModeSettingFragment.q0().x(new c0());
        Object context = switchLoading.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new d0(switchLoading)));
        LiveData<Y> liveDataX2 = watchSleepModeSettingFragment.q0().x(new a0());
        Object context2 = switchLoading.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX2.observe((LifecycleOwner) context2, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new b0(switchLoading)));
        switchLoading.m(new WatchSleepModeSettingFragment$showNormal$4$1$3(watchSleepModeSettingFragment, null));
        return Unit.INSTANCE;
    }

    public static final Pair u3(SleepSettingDataForUI sleepSettingDataForUI) {
        return TuplesKt.to(Integer.valueOf(pcj.e(sleepSettingDataForUI.getStayUpRemindTime())), Integer.valueOf(pcj.g(sleepSettingDataForUI.getStayUpRemindTime())));
    }

    public static final Pair v3() {
        return TuplesKt.to(3, 15);
    }

    public static final String w2(int i2, int i3) {
        return (i2 <= 0 || i3 <= 0) ? i2 > 0 ? w0h.k(R$string.settings_sleep_bed_time_des3, i2) : i3 > 0 ? w0h.k(R$string.settings_sleep_bed_time_des4, i3) : w0h.j(R$string.settings_sleep_point_in_time) : w0h.l(R$string.settings_sleep_bed_time_des2, i2, i3);
    }

    public static final Unit w3(final WatchSleepModeSettingFragment watchSleepModeSettingFragment, final DialogCOUIPreference timeLimitPicker) {
        Intrinsics.checkNotNullParameter(timeLimitPicker, "$this$timeLimitPicker");
        timeLimitPicker.setTitle(R$string.settings_sleep_stay_up_bed_time_title);
        timeLimitPicker.setDialogTitle(R$string.settings_sleep_stay_up_bed_time_remind_des);
        LiveData<Y> liveDataX = watchSleepModeSettingFragment.q0().x(new e0());
        Object context = timeLimitPicker.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataX.observe((LifecycleOwner) context, new WatchSleepModeSettingFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new f0(timeLimitPicker)));
        watchSleepModeSettingFragment.r0(watchSleepModeSettingFragment.q0().x(new Function1() { // from class: com.oplus.aiunit.vision.r2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.A3((SleepSettingDataForUI) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.s2p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchSleepModeSettingFragment.B3(timeLimitPicker, watchSleepModeSettingFragment, ((Integer) obj).intValue());
            }
        });
        timeLimitPicker.I(new Function3() { // from class: com.oplus.aiunit.vision.t2p
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return WatchSleepModeSettingFragment.C3(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (String) obj3);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Integer x2(SleepSettingDataForUI changeBy) {
        Intrinsics.checkNotNullParameter(changeBy, "$this$changeBy");
        return Integer.valueOf(changeBy.getSleepRemindTime());
    }

    public static final void z2(DialogCOUIPreference dialogCOUIPreference, WatchSleepModeSettingFragment watchSleepModeSettingFragment, int i2) {
        dialogCOUIPreference.l(i2 == 0 ? watchSleepModeSettingFragment.getString(R$string.settings_sleep_point_in_time) : w0h.m(R$string.device_settings_remind_before, watchSleepModeSettingFragment.L2(i2)));
    }

    public final boolean G2() {
        if (lo4.managerApi.isCurrentConnected()) {
            return true;
        }
        iin.e(getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
        return false;
    }

    public final boolean H2() {
        return true;
    }

    public final boolean J2() {
        NotificationListenerUtil.Companion companion = NotificationListenerUtil.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (companion.g(contextRequireContext)) {
            return true;
        }
        com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.b.k(getActivity());
        return false;
    }

    public final boolean K2(boolean isBedRemind) {
        if (!twc.a(getContext())) {
            com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.b.j(getContext(), isBedRemind ? R$string.settings_sleep_bed_time_notification_dialog_desc : R$string.settings_sleep_stay_up_time_notification_dialog_desc);
            return false;
        }
        if (pcj.j()) {
            return true;
        }
        com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.b.i(getContext(), isBedRemind ? R$string.settings_sleep_bed_time_banner_notification_dialog_desc_v2 : R$string.settings_sleep_stay_up_time_banner_notification_dialog_desc_v2);
        return false;
    }

    public final String L2(int time) throws Resources.NotFoundException {
        int iE = pcj.e(time);
        int iG = pcj.g(time);
        if (iE > 0 && iG > 0) {
            String string = getString(R$string.settings_sleep_user_habit_sleep_length_desc_v2, Integer.valueOf(iE), Integer.valueOf(iG));
            Intrinsics.checkNotNull(string);
            return string;
        }
        if (iE > 0) {
            String quantityString = getResources().getQuantityString(R$plurals.settings_sleep_user_habit_sleep_length_hour_desc, iE, Integer.valueOf(iE));
            Intrinsics.checkNotNull(quantityString);
            return quantityString;
        }
        String string2 = getString(R$string.settings_sleep_user_habit_sleep_length_minute_desc, Integer.valueOf(iG));
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final String M2(int time) {
        String strValueOf = String.valueOf(pcj.e(time));
        String strValueOf2 = String.valueOf(pcj.g(time));
        if (strValueOf.length() < 2) {
            strValueOf = "0" + strValueOf;
        }
        if (strValueOf2.length() < 2) {
            strValueOf2 = "0" + strValueOf2;
        }
        return strValueOf + ":" + strValueOf2;
    }

    public final void N2(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.g3p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.O2(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    public final void P2(HCOUIPreferenceCategory hCOUIPreferenceCategory) {
        PrefDsl.F5(this, hCOUIPreferenceCategory, false, new Function1() { // from class: com.oplus.aiunit.vision.h2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.S2(this.i, (HCOUIJumpPreference) obj);
            }
        }, 1, null);
    }

    public final void Y3(HCOUIPreferenceCategory hCOUIPreferenceCategory, final SleepSettingDataForUI sleepSettingDataForUI) {
        PrefDsl.F5(this, hCOUIPreferenceCategory, false, new Function1() { // from class: com.oplus.aiunit.vision.i2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.Z3(this.i, sleepSettingDataForUI, (HCOUIJumpPreference) obj);
            }
        }, 1, null);
    }

    public final void a3(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        final SleepSettingDataForUI sleepSettingDataForUIX = q0().X();
        final boolean zS = pcj.s();
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.f2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.F3(this.i, zS, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.q2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.b3(zS, this, sleepSettingDataForUIX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.b3p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.n3(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.f3p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.s3(this.i, sleepSettingDataForUIX, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    public final void m2(HCOUIPreferenceCategory hCOUIPreferenceCategory, final SleepSettingDataForUI sleepSettingDataForUI) {
        PrefDsl.F9(this, hCOUIPreferenceCategory, null, false, new Function1() { // from class: com.oplus.aiunit.vision.c2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.n2(this.i, (HCOUISwitchLoadingPreference) obj);
            }
        }, 3, null);
        PrefDsl.e5(this, hCOUIPreferenceCategory, null, new Function0() { // from class: com.oplus.aiunit.vision.d2p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WatchSleepModeSettingFragment.p2(sleepSettingDataForUI);
            }
        }, 15, null, new Function0() { // from class: com.oplus.aiunit.vision.e2p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WatchSleepModeSettingFragment.s2();
            }
        }, null, false, new Function1() { // from class: com.oplus.aiunit.vision.g2p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WatchSleepModeSettingFragment.t2(this.i, sleepSettingDataForUI, (DialogCOUIPreference) obj);
            }
        }, 105, null);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        if (((Boolean) ur5.d(lo4.managerApi.getCurrentConnectId()).a(new Function1() { // from class: com.oplus.aiunit.vision.u1p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WatchSleepModeSettingFragment.V3((uv5) obj));
            }
        })).booleanValue()) {
            N2(preferenceScreen);
        } else {
            a3(preferenceScreen);
        }
    }
}
