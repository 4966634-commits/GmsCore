package com.google.android.libraries.wear.companion.experience;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbpe;
import com.google.android.gms.internal.wear_companion.zzbpj;
import com.google.android.gms.internal.wear_companion.zzcoa;
import com.google.android.gms.internal.wear_companion.zzcpw;
import com.google.android.gms.internal.wear_companion.zzdrl;
import com.google.android.gms.wearable.AppTheme;
import com.google.android.gms.wearable.ExperienceClient;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.init.configuration.DeviceExperience;
import com.google.android.libraries.wear.companion.init.configuration.ScreenAlignment;
import com.google.android.libraries.wear.companion.init.configuration.ScreenItemsSize;
import com.google.android.libraries.wear.companion.init.configuration.StyleConfiguration;
import com.google.android.libraries.wear.companion.init.configuration.ThemeConfiguration;
import com.google.common.util.concurrent.h;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.qgd;
import com.oplus.aiunit.vision.tfd;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class zzi implements zzk {
    private final ExperienceClient zza;
    private final PackageManager zzb;
    private final Context zzc;
    private final zzbpj zzd;
    private StyleConfiguration zze;
    private final zzdrl zzf;

    public zzi(ExperienceClient experienceClient, PackageManager packageManager, Context appContext, zzdrl featureFlags, zzbpj eventLogger) {
        Intrinsics.checkNotNullParameter(experienceClient, "experienceClient");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
        this.zza = experienceClient;
        this.zzb = packageManager;
        this.zzc = appContext;
        this.zzf = featureFlags;
        this.zzd = eventLogger;
    }

    public static /* synthetic */ Unit zzf(zzi zziVar, Result result) {
        Object value = result.getValue();
        if (Result.m4896isSuccessimpl(value)) {
            zziVar.zze = (StyleConfiguration) value;
        }
        return Unit.INSTANCE;
    }

    private final AppTheme zzi(StyleConfiguration styleConfiguration) {
        AppTheme.Builder deviceExperience = new AppTheme.Builder().setScreenItemsSize(styleConfiguration.getScreenItemsSize().getZza()).setScreenAlignment(styleConfiguration.getAlignment().getZza()).setDeviceExperience(styleConfiguration.getDeviceExperience().getZza());
        Boolean dynamicColorEnabled = styleConfiguration.getDynamicColorEnabled();
        if (Intrinsics.areEqual(dynamicColorEnabled, Boolean.TRUE)) {
            deviceExperience.setDynamicColor(1);
        } else if (Intrinsics.areEqual(dynamicColorEnabled, Boolean.FALSE)) {
            deviceExperience.setDynamicColor(2);
        }
        ThemeConfiguration theme = styleConfiguration.getTheme();
        if (theme != null) {
            int i = zzh.zza[theme.ordinal()];
            if (i == 1) {
                deviceExperience.setColorTheme(2);
            } else if (i == 2) {
                deviceExperience.setColorTheme(3);
            } else if (i == 3) {
                deviceExperience.setColorTheme(1);
            }
        }
        deviceExperience.setDeviceExperience(0);
        AppTheme appThemeBuild = deviceExperience.build();
        Intrinsics.checkNotNullExpressionValue(appThemeBuild, "build(...)");
        return appThemeBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzj(zzbpe zzbpeVar, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        String str = zzj.zza;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Received exception retrieving app theme, returning default style configuration. ", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next(), exception);
            }
        }
        Result.Companion companion = Result.INSTANCE;
        zzbpeVar.zzb(Result.m4888boximpl(Result.m4889constructorimpl(ResultKt.createFailure(exception))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzk(zzbpe zzbpeVar, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        String str = zzj.zza;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Received exception retrieving canonical app theme, returning failure exception. ", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next(), exception);
            }
        }
        Result.Companion companion = Result.INSTANCE;
        zzbpeVar.zzb(Result.m4888boximpl(Result.m4889constructorimpl(ResultKt.createFailure(exception))));
    }

    @Override // com.google.android.libraries.wear.companion.experience.ExperienceApi
    public final SingleValueStream<Result<StyleConfiguration>> getAppTheme() {
        final zzbpe zzbpeVar = new zzbpe(null);
        if (zzcpw.zza(this.zzb, 230510000L)) {
            zzbpj.zzb(this.zzd, zzcoa.zzb, null, 0L, 6, null);
            nkm<AppTheme> appTheme = this.zza.getAppTheme(this.zzc.getPackageName());
            Executor executorA = h.a();
            final Function1 function1 = new Function1() { // from class: com.google.android.libraries.wear.companion.experience.zza
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    AppTheme appTheme2 = (AppTheme) obj;
                    int colorTheme = appTheme2.getColorTheme();
                    zzi zziVar = this;
                    ThemeConfiguration themeConfigurationZzc = zziVar.zzc(colorTheme);
                    Boolean boolZzd = zziVar.zzd(appTheme2.getDynamicColor());
                    ScreenItemsSize screenItemsSizeZze = zziVar.zze(appTheme2.getScreenItemsSize());
                    ScreenAlignment screenAlignmentZzb = zziVar.zzb(appTheme2.getScreenAlignment());
                    appTheme2.getDeviceExperience();
                    zzbpeVar.zzb(Result.m4888boximpl(Result.m4889constructorimpl(new StyleConfiguration(themeConfigurationZzc, boolZzd, screenItemsSizeZze, screenAlignmentZzb, DeviceExperience.DEFAULT))));
                    return Unit.INSTANCE;
                }
            };
            appTheme.g(executorA, new qgd() { // from class: com.google.android.libraries.wear.companion.experience.zzb
                @Override // com.oplus.aiunit.vision.qgd
                public final /* synthetic */ void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            }).e(h.a(), new tfd() { // from class: com.google.android.libraries.wear.companion.experience.zzc
                @Override // com.oplus.aiunit.vision.tfd
                public final /* synthetic */ void onFailure(Exception exc) {
                    zzi.zzj(zzbpeVar, exc);
                }
            });
            return zzbpeVar.zzc();
        }
        String str = zzj.zza;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Did not set app theme. GMS version too low returning default style configuration. ", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
        Result.Companion companion = Result.INSTANCE;
        zzbpeVar.zzb(Result.m4888boximpl(Result.m4889constructorimpl(ResultKt.createFailure(new Exception("Api not available, GMS version too low")))));
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.experience.ExperienceApi
    public final SingleValueStream<Result<StyleConfiguration>> getCanonicalAppTheme(StyleConfiguration styleConfiguration) {
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        final zzbpe zzbpeVar = new zzbpe(null);
        if (zzcpw.zza(this.zzb, 244810000L)) {
            zzbpj.zzb(this.zzd, zzcoa.zzc, null, 0L, 6, null);
            nkm<AppTheme> canonicalAppTheme = this.zza.getCanonicalAppTheme(zzi(styleConfiguration));
            final Function1 function1 = new Function1() { // from class: com.google.android.libraries.wear.companion.experience.zzd
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Object invoke(Object obj) {
                    AppTheme appTheme = (AppTheme) obj;
                    int colorTheme = appTheme.getColorTheme();
                    zzi zziVar = this;
                    ThemeConfiguration themeConfigurationZzc = zziVar.zzc(colorTheme);
                    Boolean boolZzd = zziVar.zzd(appTheme.getDynamicColor());
                    ScreenItemsSize screenItemsSizeZze = zziVar.zze(appTheme.getScreenItemsSize());
                    ScreenAlignment screenAlignmentZzb = zziVar.zzb(appTheme.getScreenAlignment());
                    appTheme.getDeviceExperience();
                    zzbpeVar.zzb(Result.m4888boximpl(Result.m4889constructorimpl(new StyleConfiguration(themeConfigurationZzc, boolZzd, screenItemsSizeZze, screenAlignmentZzb, DeviceExperience.DEFAULT))));
                    return Unit.INSTANCE;
                }
            };
            canonicalAppTheme.f(new qgd() { // from class: com.google.android.libraries.wear.companion.experience.zze
                @Override // com.oplus.aiunit.vision.qgd
                public final /* synthetic */ void onSuccess(Object obj) {
                    function1.invoke(obj);
                }
            }).d(new tfd() { // from class: com.google.android.libraries.wear.companion.experience.zzf
                @Override // com.oplus.aiunit.vision.tfd
                public final /* synthetic */ void onFailure(Exception exc) {
                    zzi.zzk(zzbpeVar, exc);
                }
            });
            return zzbpeVar.zzc();
        }
        String str = zzj.zza;
        if (Log.isLoggable(str, 5)) {
            Iterator<String> it = StringsKt.chunked("Did not get canonical app theme. GMS version too low returning default style configuration. ", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.w(str, it.next());
            }
        }
        Result.Companion companion = Result.INSTANCE;
        zzbpeVar.zzb(Result.m4888boximpl(Result.m4889constructorimpl(ResultKt.createFailure(new Exception("Api not available, GMS version too low")))));
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.experience.ExperienceApi
    public final StyleConfiguration getDefaultAppTheme() {
        return new StyleConfiguration(ThemeConfiguration.SYSTEM, null, null, null, null, 30, null);
    }

    @Override // com.google.android.libraries.wear.companion.experience.ExperienceApi
    public final void setAppTheme(StyleConfiguration styleConfiguration) {
        Intrinsics.checkNotNullParameter(styleConfiguration, "styleConfiguration");
        if (!zzcpw.zza(this.zzb, 230200000L)) {
            String str = zzj.zza;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Did not set app theme. GMS version too low. ", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        String str2 = zzj.zza;
        if (Log.isLoggable(str2, zzbne.zza() ? 3 : 4)) {
            new StringBuilder(String.valueOf(styleConfiguration).length() + 19);
            Objects.toString(styleConfiguration);
            Iterator<String> it2 = StringsKt.chunked("Setting app theme: ".concat(String.valueOf(styleConfiguration)), 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.d(str2, it2.next());
            }
        }
        AppTheme appThemeZzi = zzi(styleConfiguration);
        zzbpj.zzb(this.zzd, zzcoa.zza, null, 0L, 6, null);
        this.zza.setAppTheme(appThemeZzi);
        this.zze = null;
    }

    @Override // com.google.android.libraries.wear.companion.experience.zzk
    public final SingleValueStream zza() {
        StyleConfiguration styleConfiguration = this.zze;
        if (styleConfiguration != null) {
            return new zzbpe(Result.m4888boximpl(Result.m4889constructorimpl(styleConfiguration))).zzc();
        }
        String str = zzj.zza;
        if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
            Iterator<String> it = StringsKt.chunked("No cache available, start fetching.", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.d(str, it.next());
            }
        }
        SingleValueStream<Result<StyleConfiguration>> appTheme = getAppTheme();
        appTheme.subscribe(new Function1() { // from class: com.google.android.libraries.wear.companion.experience.zzg
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzi.zzf(this.zza, (Result) obj);
            }
        });
        return appTheme;
    }

    @VisibleForTesting
    public final ScreenAlignment zzb(int i) {
        return i != 0 ? i != 1 ? i != 2 ? ScreenAlignment.DEFAULT : ScreenAlignment.CENTER : ScreenAlignment.START : ScreenAlignment.DEFAULT;
    }

    @VisibleForTesting
    public final ThemeConfiguration zzc(int i) {
        if (i != 0 && i != 1) {
            if (i == 2) {
                return ThemeConfiguration.LIGHT;
            }
            if (i != 3) {
                return null;
            }
            return ThemeConfiguration.DARK;
        }
        return ThemeConfiguration.SYSTEM;
    }

    @VisibleForTesting
    public final Boolean zzd(int i) {
        if (i == 1) {
            return Boolean.TRUE;
        }
        if (i != 2) {
            return null;
        }
        return Boolean.FALSE;
    }

    @VisibleForTesting
    public final ScreenItemsSize zze(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? ScreenItemsSize.DEFAULT : ScreenItemsSize.LARGE : ScreenItemsSize.MEDIUM : ScreenItemsSize.SMALL : ScreenItemsSize.DEFAULT;
    }
}
