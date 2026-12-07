package com.google.android.libraries.wear.companion.setup.watchsetupstatus;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/watchsetupstatus/WatchSetupStatus;", "", "<init>", "(Ljava/lang/String;I)V", "STARTED", "FINISHED", "ABORTED", "java.com.google.android.libraries.wear.companion.setup.watchsetupstatus_watchsetupstatus"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class WatchSetupStatus {
    public static final WatchSetupStatus ABORTED;
    public static final WatchSetupStatus FINISHED;
    public static final WatchSetupStatus STARTED;
    private static final /* synthetic */ WatchSetupStatus[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        WatchSetupStatus watchSetupStatus = new WatchSetupStatus("STARTED", 0);
        STARTED = watchSetupStatus;
        WatchSetupStatus watchSetupStatus2 = new WatchSetupStatus("FINISHED", 1);
        FINISHED = watchSetupStatus2;
        WatchSetupStatus watchSetupStatus3 = new WatchSetupStatus("ABORTED", 2);
        ABORTED = watchSetupStatus3;
        WatchSetupStatus[] watchSetupStatusArr = {watchSetupStatus, watchSetupStatus2, watchSetupStatus3};
        zza = watchSetupStatusArr;
        zzb = EnumEntriesKt.enumEntries(watchSetupStatusArr);
    }

    private WatchSetupStatus(String str, int i) {
    }

    public static EnumEntries<WatchSetupStatus> getEntries() {
        return zzb;
    }

    public static WatchSetupStatus valueOf(String str) {
        return (WatchSetupStatus) Enum.valueOf(WatchSetupStatus.class, str);
    }

    public static WatchSetupStatus[] values() {
        return (WatchSetupStatus[]) zza.clone();
    }
}
