package com.google.android.gms.internal.wear_companion;

import android.content.pm.ApplicationInfo;
import android.content.pm.LauncherActivityInfo;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.UserHandle;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.google.android.libraries.wear.companion.init.configuration.MemoryOptimizationConfiguration;
import com.google.android.libraries.wear.companion.settings.notifications.App;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzgem implements zzgda {
    private final LauncherApps zza;
    private final PackageManager zzb;
    private final MemoryOptimizationConfiguration zzc;
    private final CoroutineDispatcher zzd;

    public zzgem(LauncherApps launcherApps, PackageManager packageManager, MemoryOptimizationConfiguration memoryOptimizationConfiguration, CoroutineDispatcher mainDispatcher) {
        Intrinsics.checkNotNullParameter(launcherApps, "launcherApps");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(memoryOptimizationConfiguration, "memoryOptimizationConfiguration");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        this.zza = launcherApps;
        this.zzb = packageManager;
        this.zzc = memoryOptimizationConfiguration;
        this.zzd = mainDispatcher;
    }

    private final zzgct zzd(LauncherActivityInfo launcherActivityInfo, final UserHandle userHandle) {
        PackageManager packageManager = this.zzb;
        final ApplicationInfo applicationInfo = launcherActivityInfo.getApplicationInfo();
        String string = packageManager.getApplicationLabel(applicationInfo).toString();
        Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzgek
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Object invoke() {
                return zzgem.zze(this.zza, applicationInfo, userHandle);
            }
        };
        Drawable drawable = this.zzc.getOptimizeNotificationAppIcons() ? null : (Drawable) function0.invoke();
        String packageName = applicationInfo.packageName;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        return new zzgct(new App(string, packageName, drawable, AppType.PHONE_WORK_PROFILE, new zzciu(new zzgel(function0), this.zzd), null, 32, null), Long.valueOf(launcherActivityInfo.getFirstInstallTime()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Drawable zze(zzgem zzgemVar, ApplicationInfo applicationInfo, UserHandle userHandle) {
        try {
            PackageManager packageManager = zzgemVar.zzb;
            Drawable applicationIcon = packageManager.getApplicationIcon(applicationInfo);
            Intrinsics.checkNotNullExpressionValue(applicationIcon, "getApplicationIcon(...)");
            return packageManager.getUserBadgedIcon(applicationIcon, userHandle);
        } catch (Exception e) {
            String str = zzgen.zza;
            if (!Log.isLoggable(str, 6)) {
                return null;
            }
            Iterator<String> it = StringsKt.chunked("Failed to retrieve badged icon", 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.e(str, it.next(), e);
            }
            return null;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgda
    @WorkerThread
    public final List zza() {
        Object next;
        LauncherApps launcherApps = this.zza;
        List<UserHandle> profiles = launcherApps.getProfiles();
        Intrinsics.checkNotNullExpressionValue(profiles, "getProfiles(...)");
        Iterator<T> it = profiles.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!Intrinsics.areEqual((UserHandle) next, Process.myUserHandle())) {
                break;
            }
        }
        UserHandle userHandle = (UserHandle) next;
        if (userHandle == null) {
            return CollectionsKt.emptyList();
        }
        List<LauncherActivityInfo> activityList = launcherApps.getActivityList(null, userHandle);
        Intrinsics.checkNotNullExpressionValue(activityList, "getActivityList(...)");
        HashSet hashSet = new HashSet();
        ArrayList<LauncherActivityInfo> arrayList = new ArrayList();
        for (Object obj : activityList) {
            if (hashSet.add(((LauncherActivityInfo) obj).getApplicationInfo().packageName)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (LauncherActivityInfo launcherActivityInfo : arrayList) {
            Intrinsics.checkNotNull(launcherActivityInfo);
            arrayList2.add(zzd(launcherActivityInfo, userHandle));
        }
        return arrayList2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgda
    public final zzgct zzb(String packageName) {
        Object next;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        LauncherApps launcherApps = this.zza;
        List<UserHandle> profiles = launcherApps.getProfiles();
        Intrinsics.checkNotNullExpressionValue(profiles, "getProfiles(...)");
        Iterator<T> it = profiles.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!Intrinsics.areEqual((UserHandle) next, Process.myUserHandle())) {
                break;
            }
        }
        UserHandle userHandle = (UserHandle) next;
        if (userHandle != null) {
            List<LauncherActivityInfo> activityList = launcherApps.getActivityList(packageName, userHandle);
            Intrinsics.checkNotNullExpressionValue(activityList, "getActivityList(...)");
            LauncherActivityInfo launcherActivityInfo = (LauncherActivityInfo) CollectionsKt.firstOrNull((List) activityList);
            if (launcherActivityInfo != null) {
                return zzd(launcherActivityInfo, userHandle);
            }
        }
        return null;
    }
}
