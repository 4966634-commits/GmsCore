package com.google.android.libraries.wear.companion.lockscreen;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/wear/companion/lockscreen/LockScreenType;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "PIN", "GESTURE", "java.com.google.android.libraries.wear.companion.lockscreen_lockscreen"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LockScreenType {
    public static final LockScreenType GESTURE;
    public static final LockScreenType NONE;
    public static final LockScreenType PIN;
    private static final /* synthetic */ LockScreenType[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        LockScreenType lockScreenType = new LockScreenType("NONE", 0);
        NONE = lockScreenType;
        LockScreenType lockScreenType2 = new LockScreenType("PIN", 1);
        PIN = lockScreenType2;
        LockScreenType lockScreenType3 = new LockScreenType("GESTURE", 2);
        GESTURE = lockScreenType3;
        LockScreenType[] lockScreenTypeArr = {lockScreenType, lockScreenType2, lockScreenType3};
        zza = lockScreenTypeArr;
        zzb = EnumEntriesKt.enumEntries(lockScreenTypeArr);
    }

    private LockScreenType(String str, int i) {
    }

    public static EnumEntries<LockScreenType> getEntries() {
        return zzb;
    }

    public static LockScreenType valueOf(String str) {
        return (LockScreenType) Enum.valueOf(LockScreenType.class, str);
    }

    public static LockScreenType[] values() {
        return (LockScreenType[]) zza.clone();
    }
}
