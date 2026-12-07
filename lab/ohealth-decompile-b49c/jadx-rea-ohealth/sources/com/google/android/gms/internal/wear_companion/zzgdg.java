package com.google.android.gms.internal.wear_companion;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.libraries.wear.companion.init.configuration.MemoryOptimizationConfiguration;
import com.google.android.libraries.wear.companion.settings.notifications.App;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzgdg implements zzgcu {
    private final PackageManager zza;
    private final zzgda zzb;
    private final zzgcz zzc;
    private final LauncherApps zzd;
    private final CoroutineDispatcher zze;
    private final MemoryOptimizationConfiguration zzf;

    public zzgdg(PackageManager packageManager, zzgda workAppsModel, zzgcz watchAppsModel, LauncherApps launcherApps, CoroutineDispatcher mainDispatcher, MemoryOptimizationConfiguration memoryOptimizationConfiguration) {
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(workAppsModel, "workAppsModel");
        Intrinsics.checkNotNullParameter(watchAppsModel, "watchAppsModel");
        Intrinsics.checkNotNullParameter(launcherApps, "launcherApps");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(memoryOptimizationConfiguration, "memoryOptimizationConfiguration");
        this.zza = packageManager;
        this.zzb = workAppsModel;
        this.zzc = watchAppsModel;
        this.zzd = launcherApps;
        this.zze = mainDispatcher;
        this.zzf = memoryOptimizationConfiguration;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcu
    @WorkerThread
    public final List zza() {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        List<ResolveInfo> listQueryIntentActivities = this.zza.queryIntentActivities(intent, 0);
        Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "queryIntentActivities(...)");
        HashSet hashSet = new HashSet();
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            final ApplicationInfo applicationInfo = it.next().activityInfo.applicationInfo;
            String packageName = applicationInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            String strZzd = zzd(packageName, null);
            if (strZzd == null) {
                strZzd = applicationInfo.packageName;
            }
            String str = strZzd;
            String packageName2 = applicationInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
            Long lZze = zze(packageName2);
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgdc
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    ApplicationInfo applicationInfo2 = applicationInfo;
                    zzgdg zzgdgVar = this.zza;
                    String packageName3 = applicationInfo2.packageName;
                    Intrinsics.checkNotNullExpressionValue(packageName3, "packageName");
                    return zzgdgVar.zzc(packageName3, null);
                }
            };
            zzciu zzciuVar = new zzciu(new zzgdf(function0), this.zze);
            Drawable drawable = this.zzf.getOptimizeNotificationAppIcons() ? null : (Drawable) function0.invoke();
            Intrinsics.checkNotNull(str);
            String packageName3 = applicationInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName3, "packageName");
            hashSet.add(new zzgct(new App(str, packageName3, drawable, AppType.PHONE_PERSONAL, zzciuVar, null, 32, null), lZze));
        }
        List listZzb = this.zzc.zzb();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzb, 10));
        Iterator it2 = listZzb.iterator();
        while (it2.hasNext()) {
            arrayList.add(new zzgct((App) it2.next(), null));
        }
        List mutableList = CollectionsKt.toMutableList((Collection) hashSet);
        mutableList.addAll(this.zzb.zza());
        mutableList.addAll(arrayList);
        return mutableList;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcu
    public final zzgct zzb(zzgab appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        final String strZza = appKey.zza();
        int i = zzgdd.zza[appKey.zzb().ordinal()];
        if (i == 1) {
            String strZzd = zzd(strZza, null);
            if (strZzd != null) {
                Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgdb
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Object invoke() {
                        return this.zza.zzc(strZza, null);
                    }
                };
                zzciu zzciuVar = new zzciu(new zzgde(function0), this.zze);
                return new zzgct(new App(strZzd, strZza, this.zzf.getOptimizeNotificationAppIcons() ? null : (Drawable) function0.invoke(), AppType.PHONE_PERSONAL, zzciuVar, null, 32, null), zze(strZza));
            }
        } else {
            if (i == 2) {
                return this.zzb.zzb(strZza);
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            App appZza = this.zzc.zza(strZza);
            if (appZza != null) {
                return new zzgct(appZza, null);
            }
        }
        return null;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcu
    public final Drawable zzc(String packageName, UserHandle userHandle) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Drawable userBadgedIcon = null;
        if (userHandle == null) {
            try {
                return this.zza.getApplicationIcon(packageName);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
        try {
            try {
                applicationInfo = this.zzd.getApplicationInfo(packageName, 0, userHandle);
            } catch (Exception e) {
                String str = zzgdh.zza;
                if (Log.isLoggable(str, 6)) {
                    Iterator<String> it = StringsKt.chunked("Failed to retrieve application info", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next(), e);
                    }
                }
                applicationInfo = null;
            }
            if (applicationInfo == null) {
                return null;
            }
            try {
                PackageManager packageManager = this.zza;
                Drawable applicationIcon = packageManager.getApplicationIcon(applicationInfo);
                Intrinsics.checkNotNullExpressionValue(applicationIcon, "getApplicationIcon(...)");
                userBadgedIcon = packageManager.getUserBadgedIcon(applicationIcon, userHandle);
                return userBadgedIcon;
            } catch (Exception e2) {
                String str2 = zzgdh.zza;
                if (!Log.isLoggable(str2, 6)) {
                    return null;
                }
                Iterator<String> it2 = StringsKt.chunked("Failed to retrieve badged icon", 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next(), e2);
                }
                return null;
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            String str3 = zzgdh.zza;
            if (Log.isLoggable(str3, 6)) {
                Iterator<String> it3 = StringsKt.chunked("Couldn't fetch app icon for ".concat(String.valueOf(packageName)), 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.e(str3, it3.next());
                }
            }
            return userBadgedIcon;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgcu
    public final String zzd(String packageName, UserHandle userHandle) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (userHandle == null) {
            try {
                PackageManager packageManager = this.zza;
                return packageManager.getApplicationLabel(packageManager.getApplicationInfo(packageName, 0)).toString();
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
        try {
            try {
                applicationInfo = this.zzd.getApplicationInfo(packageName, 0, userHandle);
            } catch (Exception e) {
                String str = zzgdh.zza;
                if (Log.isLoggable(str, 6)) {
                    Iterator<String> it = StringsKt.chunked("Failed to retrieve application info", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.e(str, it.next(), e);
                    }
                }
                applicationInfo = null;
            }
            if (applicationInfo != null) {
                return this.zza.getApplicationLabel(applicationInfo).toString();
            }
            return null;
        } catch (PackageManager.NameNotFoundException unused2) {
            String str2 = zzgdh.zza;
            if (Log.isLoggable(str2, 6)) {
                Iterator<String> it2 = StringsKt.chunked("Couldn't find app name for ".concat(String.valueOf(packageName)), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next());
                }
            }
            return null;
        }
    }

    public final Long zze(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            return Long.valueOf(this.zza.getPackageInfo(packageName, 0).firstInstallTime);
        } catch (PackageManager.NameNotFoundException unused) {
            String str = zzgdh.zza;
            if (!Log.isLoggable(str, 6)) {
                return null;
            }
            Iterator<String> it = StringsKt.chunked("PackageInfo not found for package: ".concat(String.valueOf(packageName)), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next());
            }
            return null;
        }
    }
}
