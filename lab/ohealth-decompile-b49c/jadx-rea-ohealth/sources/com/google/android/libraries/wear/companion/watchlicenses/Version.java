package com.google.android.libraries.wear.companion.watchlicenses;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/watchlicenses/Version;", "", "<init>", "(Ljava/lang/String;I)V", "V1", "V2", "java.com.google.android.libraries.wear.companion.watchlicenses_watchlicenses"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Version {
    public static final Version V1;
    public static final Version V2;
    private static final /* synthetic */ Version[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        Version version = new Version("V1", 0);
        V1 = version;
        Version version2 = new Version("V2", 1);
        V2 = version2;
        Version[] versionArr = {version, version2};
        zza = versionArr;
        zzb = EnumEntriesKt.enumEntries(versionArr);
    }

    private Version(String str, int i) {
    }

    public static EnumEntries<Version> getEntries() {
        return zzb;
    }

    public static Version valueOf(String str) {
        return (Version) Enum.valueOf(Version.class, str);
    }

    public static Version[] values() {
        return (Version[]) zza.clone();
    }
}
