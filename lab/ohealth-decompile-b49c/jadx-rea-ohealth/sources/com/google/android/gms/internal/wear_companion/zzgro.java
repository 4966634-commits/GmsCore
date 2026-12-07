package com.google.android.gms.internal.wear_companion;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.pm.PackageInfoCompat;
import androidx.health.connect.client.records.CervicalMucusRecord;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.init.configuration.DeviceExperience;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ThemeConfiguration;
import com.google.android.libraries.wear.companion.setup.AppInstallSetupStep;
import com.google.android.libraries.wear.companion.setup.StepCompletionProvider;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes3.dex */
public final class zzgro extends AppInstallSetupStep {
    public static final /* synthetic */ int zza = 0;
    private static final zzgrd zzb = new zzgrd(null);
    private static final long zzs;
    private static final zzdbp zzt;
    private final zzgzz zzc;
    private final zzgnx zzd;
    private final CoroutineDispatcher zze;
    private final zzbpj zzf;
    private final zzdsw zzg;
    private final Context zzh;
    private final com.google.android.libraries.wear.companion.experience.zzk zzi;
    private Job zzj;
    private StepCompletionProvider zzk;
    private String zzl;
    private final Object zzm;

    @GuardedBy("statusLock")
    private final zzbpg zzn;
    private final ValueStream zzo;
    private long zzp;
    private String zzq;
    private StyleConfiguration zzr;
    private final zzdrl zzu;

    static {
        Duration.Companion companion = Duration.INSTANCE;
        zzs = DurationKt.toDuration(10, DurationUnit.SECONDS);
        zzt = com.google.android.libraries.wear.companion.setup.zza.zza().zzb("[AppInstallSetupStep]");
    }

    public zzgro(zzgzz setupState, zzgnx setupLogger, CoroutineDispatcher mainDispatcher, zzbpj eventLogger, zzdsw invisibleActivityProvider, Context appContext, com.google.android.libraries.wear.companion.experience.zzk experienceApiInternal, zzdrl featureFlags) {
        Intrinsics.checkNotNullParameter(setupState, "setupState");
        Intrinsics.checkNotNullParameter(setupLogger, "setupLogger");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        Intrinsics.checkNotNullParameter(invisibleActivityProvider, "invisibleActivityProvider");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(experienceApiInternal, "experienceApiInternal");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        this.zzc = setupState;
        this.zzd = setupLogger;
        this.zze = mainDispatcher;
        this.zzf = eventLogger;
        this.zzg = invisibleActivityProvider;
        this.zzh = appContext;
        this.zzi = experienceApiInternal;
        this.zzu = featureFlags;
        this.zzm = new Object();
        zzbpg zzbpgVar = new zzbpg(null);
        this.zzn = zzbpgVar;
        this.zzo = zzbpgVar.zzc();
    }

    private final void zzA(AppInstallSetupStep.Status status, String str) {
        synchronized (this.zzm) {
            AppInstallSetupStep.Status status2 = (AppInstallSetupStep.Status) this.zzn.zza();
            if (!Intrinsics.areEqual(status2, status)) {
                StringBuilder sb = new StringBuilder(str.length() + 21 + String.valueOf(status2).length() + 12 + String.valueOf(status).length() + 1);
                sb.append(str);
                sb.append(" called when step is ");
                sb.append(status2);
                sb.append(" instead of ");
                sb.append(status);
                sb.append(".");
                throw new IllegalStateException(sb.toString());
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void zzB() {
        synchronized (this.zzm) {
            if (Intrinsics.areEqual(this.zzn.zza(), AppInstallSetupStep.Status.InProgress.INSTANCE)) {
                throw new IllegalStateException("App install is in progress.");
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final String zzC(Object obj) {
        int length = obj.toString().length();
        StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 5);
        sb.append("len(");
        sb.append(length);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzD(final zzgro zzgroVar, final ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(registry, "registry");
        ActivityResultLauncher activityResultLauncherZza = registry.zza("AppInstallSetupStep", activity, new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.google.android.gms.internal.wear_companion.zzgqs
            @Override // androidx.activity.result.ActivityResultCallback
            public final /* synthetic */ void onActivityResult(Object obj) {
                zzgro.zzt(activity, zzgroVar, (ActivityResult) obj);
            }
        });
        try {
            Intent intent = new Intent();
            final StyleConfiguration styleConfiguration = zzgroVar.zzr;
            String str = null;
            if (styleConfiguration == null) {
                Intrinsics.throwUninitializedPropertyAccessException("styleConfiguration");
                styleConfiguration = null;
            }
            zzt.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgrb
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzgro.zzr(this.zza, styleConfiguration);
                }
            });
            intent.setComponent(new ComponentName("com.google.android.gms", "com.google.android.gms.wearable.playsetup.ui.AppInstallActivity"));
            String str2 = zzgroVar.zzl;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("peerId");
            } else {
                str = str2;
            }
            intent.putExtra("node_id", str);
            intent.putExtra("caller_id", zzgroVar.zzh.getPackageName());
            if (styleConfiguration.getTheme() != null) {
                ThemeConfiguration theme = styleConfiguration.getTheme();
                String str3 = "system";
                if (zzgroVar.zzz() >= 221212000 && theme != null) {
                    int i = zzgre.zza[theme.ordinal()];
                    if (i == 1) {
                        str3 = "dark";
                    } else if (i == 2) {
                        str3 = CervicalMucusRecord.Sensation.LIGHT;
                    }
                }
                intent.putExtra("theme", str3);
            }
            if (styleConfiguration.getDynamicColorEnabled() != null) {
                intent.putExtra("is_dynamic_color_enabled", styleConfiguration.getDynamicColorEnabled());
            }
            activityResultLauncherZza.launch(intent);
        } catch (ActivityNotFoundException e) {
            zzt.zzd(e, zzgqt.zza);
            zzgroVar.zzd(new AppInstallSetupStep.Status.Failed(AppInstallSetupStep.Error.NOT_SUPPORTED));
        }
    }

    public static final /* synthetic */ boolean zzm(zzgro zzgroVar) {
        PackageManager packageManager = zzgroVar.zzh.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.google.android.gms", "com.google.android.gms.wearable.playsetup.ui.AppInstallActivity"));
        final ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
        final long jZzz = zzgroVar.zzz();
        final boolean z = resolveInfoResolveActivity != null && jZzz >= 220212000;
        zzt.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgqd
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i = zzgro.zza;
                boolean z2 = z;
                int length = String.valueOf(z2).length();
                ResolveInfo resolveInfo = resolveInfoResolveActivity;
                int length2 = String.valueOf(resolveInfo).length();
                long j = jZzz;
                StringBuilder sb = new StringBuilder(length + 52 + length2 + 14 + String.valueOf(j).length());
                sb.append("GMS play app installation available: ");
                sb.append(z2);
                sb.append(", resolveInfo: ");
                sb.append(resolveInfo);
                sb.append(", gmsVersion: ");
                sb.append(j);
                return sb.toString();
            }
        });
        return z || zzgroVar.zzx();
    }

    public static /* synthetic */ String zzp(zzgro zzgroVar) {
        zzgzz zzgzzVar = zzgroVar.zzc;
        boolean zZzL = zzgzzVar.zzL();
        boolean zZzj = zzgzzVar.zzj();
        boolean zZzN = zzgzzVar.zzN();
        boolean zIsPhoneSwitching = zzgzzVar.isPhoneSwitching();
        boolean zZzV = zzgzzVar.zzV();
        Object value = zzgzzVar.zzaq().zzc().zzf().getValue();
        int length = String.valueOf(zZzL).length();
        int length2 = String.valueOf(zZzj).length();
        int length3 = String.valueOf(zZzN).length();
        int length4 = String.valueOf(zIsPhoneSwitching).length();
        StringBuilder sb = new StringBuilder(length + 88 + length2 + 31 + length3 + 19 + length4 + 30 + String.valueOf(zZzV).length() + 17 + String.valueOf(value).length() + 1);
        sb.append("Play AppInstall Step is not available, isAccountTransferred: ");
        sb.append(zZzL);
        sb.append(", isAppInstallUiAvailable: ");
        sb.append(zZzj);
        sb.append(",supervisedAccountTransferred: ");
        sb.append(zZzN);
        sb.append(",isPhoneSwitching: ");
        sb.append(zIsPhoneSwitching);
        sb.append(", hasPlayAppInstallSucceeded: ");
        sb.append(zZzV);
        sb.append(",restore status: ");
        sb.append(value);
        sb.append(".");
        return sb.toString();
    }

    public static /* synthetic */ String zzq(zzgro zzgroVar, String str, StyleConfiguration styleConfiguration) {
        String strZzC = zzgroVar.zzC(Long.valueOf(zzgroVar.zzp));
        String str2 = zzgroVar.zzl;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("peerId");
            str2 = null;
        }
        String strZzC2 = zzgroVar.zzC(str);
        ThemeConfiguration theme = styleConfiguration.getTheme();
        String strName = styleConfiguration.getScreenItemsSize().name();
        String strName2 = styleConfiguration.getAlignment().name();
        Boolean dynamicColorEnabled = styleConfiguration.getDynamicColorEnabled();
        boolean z = styleConfiguration.getDeviceExperience() == DeviceExperience.MATERIAL3;
        StringBuilder sb = new StringBuilder(strZzC.length() + 70 + String.valueOf(str2).length() + 34 + strZzC2.length() + 23 + String.valueOf(theme).length() + 21 + String.valueOf(strName).length() + 20 + String.valueOf(strName2).length() + 28 + String.valueOf(dynamicColorEnabled).length() + 35 + String.valueOf(z).length());
        sb.append("Creating Phonesky Play App Installation Intent: android_id: ");
        sb.append(strZzC);
        sb.append(",node_id: ");
        sb.append(str2);
        sb.append(", device_type: WEAR, authAccount: ");
        sb.append(strZzC2);
        sb.append(", theme_configuration: ");
        sb.append(theme);
        sb.append(", screen_items_size: ");
        sb.append(strName);
        sb.append(", screen_alignment: ");
        sb.append(strName2);
        sb.append(", is_dynamic_color_enabled: ");
        sb.append(dynamicColorEnabled);
        sb.append(",is_material_3_experience_enabled: ");
        sb.append(z);
        return sb.toString();
    }

    public static /* synthetic */ String zzr(zzgro zzgroVar, StyleConfiguration styleConfiguration) {
        String str = zzgroVar.zzl;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("peerId");
            str = null;
        }
        String packageName = zzgroVar.zzh.getPackageName();
        ThemeConfiguration theme = styleConfiguration.getTheme();
        Boolean dynamicColorEnabled = styleConfiguration.getDynamicColorEnabled();
        int length = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 67 + String.valueOf(packageName).length() + 7 + String.valueOf(theme).length() + 28 + String.valueOf(dynamicColorEnabled).length());
        sb.append("starting GMS Play App Installation activity: node_id: ");
        sb.append(str);
        sb.append(", caller_id: ");
        sb.append(packageName);
        sb.append("theme: ");
        sb.append(theme);
        sb.append(", is_dynamic_color_enabled: ");
        sb.append(dynamicColorEnabled);
        return sb.toString();
    }

    public static /* synthetic */ void zzs(ComponentActivity componentActivity, zzgro zzgroVar, final ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        zzdbp zzdbpVar = zzt;
        zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgqj
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i = zzgro.zza;
                ActivityResult activityResult2 = activityResult;
                Intent data = activityResult2.getData();
                Intent data2 = activityResult2.getData();
                Bundle extras = data2 != null ? data2.getExtras() : null;
                StringBuilder sb = new StringBuilder(String.valueOf(activityResult2).length() + 33 + String.valueOf(data).length() + 10 + String.valueOf(extras).length());
                sb.append("Phonesky activityResult: ");
                sb.append(activityResult2);
                sb.append(", data: ");
                sb.append(data);
                sb.append(", extras: ");
                sb.append(extras);
                return sb.toString();
            }
        });
        componentActivity.finish();
        int resultCode = activityResult.getResultCode();
        if (resultCode == -1) {
            zzgroVar.zza();
            return;
        }
        if (resultCode == 0) {
            zzgroVar.zzb();
        } else if (resultCode == 1) {
            zzgroVar.zzc();
        } else {
            zzdbpVar.zzc(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgqk
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i = zzgro.zza;
                    int resultCode2 = activityResult.getResultCode();
                    StringBuilder sb = new StringBuilder(String.valueOf(resultCode2).length() + 49);
                    sb.append("Phonesky app install failed, unknown resultCode: ");
                    sb.append(resultCode2);
                    return sb.toString();
                }
            });
            zzgroVar.zzy();
        }
    }

    public static /* synthetic */ void zzt(ComponentActivity componentActivity, zzgro zzgroVar, final ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        zzdbp zzdbpVar = zzt;
        zzdbpVar.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgqq
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i = zzgro.zza;
                ActivityResult activityResult2 = activityResult;
                Intent data = activityResult2.getData();
                Intent data2 = activityResult2.getData();
                Bundle extras = data2 != null ? data2.getExtras() : null;
                StringBuilder sb = new StringBuilder(String.valueOf(activityResult2).length() + 28 + String.valueOf(data).length() + 10 + String.valueOf(extras).length());
                sb.append("GMS activityResult: ");
                sb.append(activityResult2);
                sb.append(", data: ");
                sb.append(data);
                sb.append(", extras: ");
                sb.append(extras);
                return sb.toString();
            }
        });
        componentActivity.finish();
        int resultCode = activityResult.getResultCode();
        if (resultCode == -1) {
            zzgroVar.zza();
            return;
        }
        if (resultCode == 0) {
            zzgroVar.zzb();
            return;
        }
        if (resultCode == 1) {
            zzgroVar.zzc();
            return;
        }
        zzdbpVar.zzc(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgqr
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i = zzgro.zza;
                int resultCode2 = activityResult.getResultCode();
                StringBuilder sb = new StringBuilder(String.valueOf(resultCode2).length() + 20);
                sb.append("failed, resultCode: ");
                sb.append(resultCode2);
                return sb.toString();
            }
        });
        final int resultCode2 = activityResult.getResultCode();
        zzgroVar.zzA(AppInstallSetupStep.Status.InProgress.INSTANCE, "failedGms()");
        zzdbpVar.zzc(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgqh
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i = zzgro.zza;
                int i2 = resultCode2;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 42);
                sb.append("Play App Installation failed, resultCode: ");
                sb.append(i2);
                return sb.toString();
            }
        });
        zzgroVar.zzd(new AppInstallSetupStep.Status.Failed(resultCode2 == 2 ? AppInstallSetupStep.Error.NOT_SUPPORTED : AppInstallSetupStep.Error.UNKNOWN));
    }

    public static /* synthetic */ void zzu(final zzgro zzgroVar, final ComponentActivity activity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze registry) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(registry, "registry");
        ActivityResultLauncher activityResultLauncherZza = registry.zza("AppInstallSetupStep", activity, new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.google.android.gms.internal.wear_companion.zzgql
            @Override // androidx.activity.result.ActivityResultCallback
            public final /* synthetic */ void onActivityResult(Object obj) {
                zzgro.zzs(activity, zzgroVar, (ActivityResult) obj);
            }
        });
        try {
            zzt.zzg(zzgqp.zza);
            activityResultLauncherZza.launch(zzgroVar.zzw());
        } catch (Exception e) {
            if (e instanceof ActivityNotFoundException) {
                zzt.zzf(e, zzgqo.zza);
            } else {
                zzt.zzf(e, zzgqm.zza);
            }
            zzgroVar.zzy();
        }
    }

    private final Intent zzw() {
        if (this.zzp == 0) {
            throw new IllegalStateException("Invalid watch Android ID while creating phonesky app install intent");
        }
        final String str = this.zzq;
        if (str == null || str.length() == 0) {
            throw new IllegalStateException("No account transferred for phonesky app install");
        }
        String str2 = this.zzl;
        String str3 = null;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("peerId");
            str2 = null;
        }
        if (str2.length() <= 0) {
            throw new IllegalStateException("Empty peer id for phonesky app install");
        }
        Intent intent = new Intent();
        final StyleConfiguration styleConfiguration = this.zzr;
        if (styleConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("styleConfiguration");
            styleConfiguration = null;
        }
        zzt.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgqx
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzgro.zzq(this.zza, str, styleConfiguration);
            }
        });
        intent.setPackage("com.android.vending");
        intent.setAction("com.google.android.finsky.PLAY_REMOTE_SETUP");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.putExtra("android_id", String.valueOf(this.zzp));
        String str4 = this.zzl;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("peerId");
        } else {
            str3 = str4;
        }
        intent.putExtra("node_id", str3);
        intent.putExtra("device_type", "WEAR");
        intent.putExtra("authAccount", str);
        ThemeConfiguration theme = styleConfiguration.getTheme();
        if (theme != null) {
            intent.putExtra("theme_configuration", theme.name());
        }
        intent.putExtra("screen_items_size", styleConfiguration.getScreenItemsSize().name());
        intent.putExtra("screen_alignment", styleConfiguration.getAlignment().name());
        Boolean dynamicColorEnabled = styleConfiguration.getDynamicColorEnabled();
        if (dynamicColorEnabled != null) {
            intent.putExtra("is_dynamic_color_enabled", dynamicColorEnabled.booleanValue());
        }
        intent.putExtra("is_material_3_experience_enabled", styleConfiguration.getDeviceExperience() == DeviceExperience.MATERIAL3);
        return intent;
    }

    private final boolean zzx() {
        PackageManager packageManager = this.zzh.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        try {
            final boolean z = packageManager.resolveActivity(zzw(), 65536) != null;
            zzt.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgqz
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    int i = zzgro.zza;
                    boolean z2 = z;
                    StringBuilder sb = new StringBuilder(String.valueOf(z2).length() + 42);
                    sb.append("Phonesky play app installation available: ");
                    sb.append(z2);
                    return sb.toString();
                }
            });
            return z;
        } catch (IllegalStateException e) {
            zzt.zzf(e, zzgqy.zza);
            return false;
        }
    }

    private final void zzy() {
        this.zzg.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzgra
            @Override // com.google.android.gms.internal.wear_companion.zzdsv
            public final /* synthetic */ void zza(ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
                zzgro.zzD(this.zza, componentActivity, zzeVar);
            }
        });
    }

    private final long zzz() {
        PackageManager packageManager = this.zzh.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        return PackageInfoCompat.getLongVersionCode(packageManager.getPackageInfo("com.google.android.gms", 0));
    }

    @Override // com.google.android.libraries.wear.companion.setup.AppInstallSetupStep
    public final void finish() {
        zzB();
        zzt.zzi(zzgqn.zza);
        StepCompletionProvider stepCompletionProvider = this.zzk;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    @Override // com.google.android.libraries.wear.companion.setup.AppInstallSetupStep
    public final ValueStream<AppInstallSetupStep.Status> getStatus() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final boolean isAvailable() {
        zzbuv zzbuvVar;
        zzbux zzbuxVarZzc;
        StateFlow stateFlowZzf;
        zzgzz zzgzzVar = this.zzc;
        zzhxk zzhxkVarZzd = zzgzzVar.zzd();
        if (zzhxkVarZzd == null || (zzbuxVarZzc = zzhxkVarZzd.zzc()) == null || (stateFlowZzf = zzbuxVarZzc.zzf()) == null || (zzbuvVar = (zzbuv) stateFlowZzf.getValue()) == null) {
            zzbuvVar = zzbuv.zza;
        }
        zzbuv zzbuvVar2 = zzbuv.zza;
        boolean z = false;
        if (zzgzzVar.zzL() && zzgzzVar.zzj() && !zzgzzVar.zzN() && !zzgzzVar.isPhoneSwitching() && !zzgzzVar.zzV() && zzbuvVar == zzbuvVar2) {
            z = true;
        }
        if (!z) {
            zzt.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgrc
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzgro.zzp(this.zza);
                }
            });
        }
        return z;
    }

    @Override // com.google.android.libraries.wear.companion.setup.AppInstallSetupStep
    public final boolean navigateBack() {
        boolean z;
        synchronized (this.zzm) {
            try {
                z = false;
                if (!(this.zzn.zza() instanceof AppInstallSetupStep.Status.InProgress)) {
                    StepCompletionProvider stepCompletionProvider = this.zzk;
                    if (stepCompletionProvider == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
                        stepCompletionProvider = null;
                    }
                    if (stepCompletionProvider.navigateBack()) {
                        z = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStarted(StepCompletionProvider stepCompletionProvider) {
        Intrinsics.checkNotNullParameter(stepCompletionProvider, "stepCompletionProvider");
        zzt.zzg(zzgqc.zza);
        this.zzk = stepCompletionProvider;
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.zzj = completableJobJob$default;
        Intrinsics.checkNotNull(completableJobJob$default);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze.plus(completableJobJob$default)), null, null, new zzgrn(this, stepCompletionProvider, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.setup.SetupStep
    public final void onStepStopped() {
        Job job = this.zzj;
        if (job != null) {
            job.cancel(new CancellationException("Step was stopped"));
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.AppInstallSetupStep
    public final void showAppChooser() {
        zzt.zzg(zzgqv.zza);
        zzB();
        zzd(AppInstallSetupStep.Status.InProgress.INSTANCE);
        if (zzx()) {
            this.zzg.zza(new zzdsv() { // from class: com.google.android.gms.internal.wear_companion.zzgqw
                @Override // com.google.android.gms.internal.wear_companion.zzdsv
                public final /* synthetic */ void zza(ComponentActivity componentActivity, com.google.android.libraries.wear.companion.invisibleactivity.impl.zze zzeVar) {
                    zzgro.zzu(this.zza, componentActivity, zzeVar);
                }
            });
        } else {
            zzy();
        }
    }

    @Override // com.google.android.libraries.wear.companion.setup.AppInstallSetupStep
    public final void skip() {
        zzB();
        zzt.zzi(zzgqu.zza);
        this.zzd.zzc(this, zzbpo.zzb, zzbpp.zzc);
        StepCompletionProvider stepCompletionProvider = this.zzk;
        if (stepCompletionProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepCompletionProvider");
            stepCompletionProvider = null;
        }
        stepCompletionProvider.finish();
    }

    public final String toString() {
        AppInstallSetupStep.Status status;
        synchronized (this.zzm) {
            status = (AppInstallSetupStep.Status) this.zzn.zza();
        }
        boolean zIsAvailable = isAvailable();
        StringBuilder sb = new StringBuilder(String.valueOf(zIsAvailable).length() + 43 + String.valueOf(status).length() + 1);
        sb.append("AppInstallSetupStepImpl(available=");
        sb.append(zIsAvailable);
        sb.append(", status=");
        sb.append(status);
        sb.append(")");
        return sb.toString();
    }

    @VisibleForTesting
    public final void zza() {
        zzA(AppInstallSetupStep.Status.InProgress.INSTANCE, "successGmsOrPhonesky()");
        zzt.zzg(zzgqe.zza);
        this.zzc.zzW(true);
        zzd(AppInstallSetupStep.Status.Success.INSTANCE);
    }

    @VisibleForTesting
    public final void zzb() {
        zzA(AppInstallSetupStep.Status.InProgress.INSTANCE, "canceledGmsOrPhonesky()");
        zzt.zzg(zzgqf.zza);
        zzd(AppInstallSetupStep.Status.Canceled.INSTANCE);
    }

    @VisibleForTesting
    public final void zzc() {
        zzA(AppInstallSetupStep.Status.InProgress.INSTANCE, "skippedGmsOrPhonesky()");
        zzt.zzg(zzgqg.zza);
        zzd(AppInstallSetupStep.Status.UserSkipped.INSTANCE);
    }

    @VisibleForTesting(otherwise = 2)
    public final void zzd(final AppInstallSetupStep.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        synchronized (this.zzm) {
            this.zzn.zzb(status);
            Unit unit = Unit.INSTANCE;
        }
        zzt.zzg(new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgqi
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                int i = zzgro.zza;
                AppInstallSetupStep.Status status2 = status;
                new StringBuilder(String.valueOf(status2).length() + 11);
                Objects.toString(status2);
                return "setStatus: ".concat(String.valueOf(status2));
            }
        });
        if (Intrinsics.areEqual(status, new AppInstallSetupStep.Status.Failed(AppInstallSetupStep.Error.NOT_SUPPORTED))) {
            this.zzc.zzk(false);
        }
    }
}
