package com.google.android.libraries.wear.companion.init.configuration;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/DeviceExperience;", "", "apiValue", "", "<init>", "(Ljava/lang/String;II)V", "getApiValue", "()I", "DEFAULT", "MATERIAL3", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DeviceExperience {
    public static final DeviceExperience DEFAULT;
    public static final DeviceExperience MATERIAL3;
    private static final /* synthetic */ DeviceExperience[] zzb;
    private static final /* synthetic */ EnumEntries zzc;
    private final int zza;

    static {
        DeviceExperience deviceExperience = new DeviceExperience("DEFAULT", 0, 0);
        DEFAULT = deviceExperience;
        DeviceExperience deviceExperience2 = new DeviceExperience("MATERIAL3", 1, 1);
        MATERIAL3 = deviceExperience2;
        DeviceExperience[] deviceExperienceArr = {deviceExperience, deviceExperience2};
        zzb = deviceExperienceArr;
        zzc = EnumEntriesKt.enumEntries(deviceExperienceArr);
    }

    private DeviceExperience(String str, int i, int i2) {
        this.zza = i2;
    }

    public static EnumEntries<DeviceExperience> getEntries() {
        return zzc;
    }

    public static DeviceExperience valueOf(String str) {
        return (DeviceExperience) Enum.valueOf(DeviceExperience.class, str);
    }

    public static DeviceExperience[] values() {
        return (DeviceExperience[]) zzb.clone();
    }

    /* renamed from: getApiValue, reason: from getter */
    public final int getZza() {
        return this.zza;
    }
}
