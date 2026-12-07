package com.google.android.libraries.wear.companion.watch;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/watch/UnpairError;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "LOCKSCREEN_TOO_MANY_ATTEMPTS", "java.com.google.android.libraries.wear.companion.watch_watch"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class UnpairError {
    public static final UnpairError LOCKSCREEN_TOO_MANY_ATTEMPTS;
    public static final UnpairError UNKNOWN;
    private static final /* synthetic */ UnpairError[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        UnpairError unpairError = new UnpairError("UNKNOWN", 0);
        UNKNOWN = unpairError;
        UnpairError unpairError2 = new UnpairError("LOCKSCREEN_TOO_MANY_ATTEMPTS", 1);
        LOCKSCREEN_TOO_MANY_ATTEMPTS = unpairError2;
        UnpairError[] unpairErrorArr = {unpairError, unpairError2};
        zza = unpairErrorArr;
        zzb = EnumEntriesKt.enumEntries(unpairErrorArr);
    }

    private UnpairError(String str, int i) {
    }

    public static EnumEntries<UnpairError> getEntries() {
        return zzb;
    }

    public static UnpairError valueOf(String str) {
        return (UnpairError) Enum.valueOf(UnpairError.class, str);
    }

    public static UnpairError[] values() {
        return (UnpairError[]) zza.clone();
    }
}
