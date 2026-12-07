package com.google.android.libraries.wear.companion.init.requirements;

import android.content.Context;
import androidx.media3.exoplayer.offline.DownloadService;
import com.google.android.gms.internal.wear_companion.zzbne;
import com.google.android.gms.internal.wear_companion.zzbni;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\tR\u001c\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0016\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u001cX\u0080\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/google/android/libraries/wear/companion/init/requirements/SdkRequirements;", "", "<init>", "()V", DownloadService.KEY_REQUIREMENTS, "", "Lcom/google/android/libraries/wear/companion/init/requirements/SdkRequirement;", "getRequirements$annotations", "getRequirements", "()Ljava/util/List;", "allRequirementsPass", "", "context", "Landroid/content/Context;", "gmsPackageRequirement", "Lcom/google/android/libraries/wear/companion/init/requirements/SdkPackageRequirement;", "getGmsPackageRequirement$annotations", "getGmsPackageRequirement", "()Lcom/google/android/libraries/wear/companion/init/requirements/SdkPackageRequirement;", "chinaPackageRequirement", "getChinaPackageRequirement$annotations", "getChinaPackageRequirement", "androidOsRequirement", "Lcom/google/android/libraries/wear/companion/init/requirements/SdkOsRequirement;", "getAndroidOsRequirement$annotations", "getAndroidOsRequirement", "()Lcom/google/android/libraries/wear/companion/init/requirements/SdkOsRequirement;", "LOG", "Lcom/google/android/libraries/wear/common/logging/TagLogger;", "getLOG-9JnX4zQ$java_com_google_android_libraries_wear_companion_init_requirements_requirements", "()Ljava/lang/String;", "Ljava/lang/String;", "java.com.google.android.libraries.wear.companion.init.requirements_requirements"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SdkRequirements {
    public static final SdkRequirements INSTANCE = new SdkRequirements();
    private static final SdkPackageRequirement zza = new SdkPackageRequirement("com.google.android.gms", 213012000, zzc.zza);
    private static final SdkPackageRequirement zzb = new SdkPackageRequirement("com.google.android.wearable.app.cn", 0, new zzd(SdkPackageRequirement.INSTANCE));
    private static final SdkOsRequirement zzc = SdkOsRequirement.INSTANCE;
    private static final String zzd;

    static {
        String strZzb = zzbne.zzb("SdkRequirements");
        zzbni.zzb(strZzb);
        zzd = strZzb;
    }

    private SdkRequirements() {
    }

    @JvmStatic
    public static final boolean allRequirementsPass(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<SdkRequirement> requirements = getRequirements();
        if ((requirements instanceof Collection) && requirements.isEmpty()) {
            return true;
        }
        Iterator<T> it = requirements.iterator();
        while (it.hasNext()) {
            if (!((SdkRequirement) it.next()).passes(context)) {
                return false;
            }
        }
        return true;
    }

    public static final SdkOsRequirement getAndroidOsRequirement() {
        return zzc;
    }

    @Deprecated(message = "Get requirements from SdkRequirements.requirements")
    @JvmStatic
    public static /* synthetic */ void getAndroidOsRequirement$annotations() {
    }

    public static final SdkPackageRequirement getChinaPackageRequirement() {
        return zzb;
    }

    @Deprecated(message = "Get requirements from SdkRequirements.requirements")
    @JvmStatic
    public static /* synthetic */ void getChinaPackageRequirement$annotations() {
    }

    public static final SdkPackageRequirement getGmsPackageRequirement() {
        return zza;
    }

    @Deprecated(message = "Get requirements from SdkRequirements.requirements")
    @JvmStatic
    public static /* synthetic */ void getGmsPackageRequirement$annotations() {
    }

    public static final List<SdkRequirement> getRequirements() {
        return CollectionsKt.listOf((Object[]) new SdkRequirement[]{SdkOsRequirement.INSTANCE, SdkUserProfileRequirement.INSTANCE, zza, zzb});
    }

    @JvmStatic
    public static /* synthetic */ void getRequirements$annotations() {
    }

    /* renamed from: getLOG-9JnX4zQ$java_com_google_android_libraries_wear_companion_init_requirements_requirements, reason: not valid java name */
    public final String m4819x642e07ef() {
        return zzd;
    }
}
