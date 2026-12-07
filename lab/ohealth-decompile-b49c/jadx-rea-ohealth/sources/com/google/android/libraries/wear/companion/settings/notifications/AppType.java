package com.google.android.libraries.wear.companion.settings.notifications;

import androidx.health.connect.client.records.metadata.DeviceTypes;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/wear/companion/settings/notifications/AppType;", "", "<init>", "(Ljava/lang/String;I)V", "PHONE_PERSONAL", "PHONE_WORK_PROFILE", DeviceTypes.WATCH, "java.com.google.android.libraries.wear.companion.settings.notifications_notifications"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AppType {
    public static final AppType PHONE_PERSONAL;
    public static final AppType PHONE_WORK_PROFILE;
    public static final AppType WATCH;
    private static final /* synthetic */ AppType[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        AppType appType = new AppType("PHONE_PERSONAL", 0);
        PHONE_PERSONAL = appType;
        AppType appType2 = new AppType("PHONE_WORK_PROFILE", 1);
        PHONE_WORK_PROFILE = appType2;
        AppType appType3 = new AppType(DeviceTypes.WATCH, 2);
        WATCH = appType3;
        AppType[] appTypeArr = {appType, appType2, appType3};
        zza = appTypeArr;
        zzb = EnumEntriesKt.enumEntries(appTypeArr);
    }

    private AppType(String str, int i) {
    }

    public static EnumEntries<AppType> getEntries() {
        return zzb;
    }

    public static AppType valueOf(String str) {
        return (AppType) Enum.valueOf(AppType.class, str);
    }

    public static AppType[] values() {
        return (AppType[]) zza.clone();
    }
}
