package com.google.android.libraries.wear.companion.init.configuration;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/ScreenItemsSize;", "", "apiValue", "", "<init>", "(Ljava/lang/String;II)V", "getApiValue", "()I", "DEFAULT", "SMALL", "MEDIUM", "LARGE", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ScreenItemsSize {
    public static final ScreenItemsSize DEFAULT;
    public static final ScreenItemsSize LARGE;
    public static final ScreenItemsSize MEDIUM;
    public static final ScreenItemsSize SMALL;
    private static final /* synthetic */ ScreenItemsSize[] zzb;
    private static final /* synthetic */ EnumEntries zzc;
    private final int zza;

    static {
        ScreenItemsSize screenItemsSize = new ScreenItemsSize("DEFAULT", 0, 0);
        DEFAULT = screenItemsSize;
        ScreenItemsSize screenItemsSize2 = new ScreenItemsSize("SMALL", 1, 1);
        SMALL = screenItemsSize2;
        ScreenItemsSize screenItemsSize3 = new ScreenItemsSize("MEDIUM", 2, 2);
        MEDIUM = screenItemsSize3;
        ScreenItemsSize screenItemsSize4 = new ScreenItemsSize("LARGE", 3, 3);
        LARGE = screenItemsSize4;
        ScreenItemsSize[] screenItemsSizeArr = {screenItemsSize, screenItemsSize2, screenItemsSize3, screenItemsSize4};
        zzb = screenItemsSizeArr;
        zzc = EnumEntriesKt.enumEntries(screenItemsSizeArr);
    }

    private ScreenItemsSize(String str, int i, int i2) {
        this.zza = i2;
    }

    public static EnumEntries<ScreenItemsSize> getEntries() {
        return zzc;
    }

    public static ScreenItemsSize valueOf(String str) {
        return (ScreenItemsSize) Enum.valueOf(ScreenItemsSize.class, str);
    }

    public static ScreenItemsSize[] values() {
        return (ScreenItemsSize[]) zzb.clone();
    }

    /* renamed from: getApiValue, reason: from getter */
    public final int getZza() {
        return this.zza;
    }
}
