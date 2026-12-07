package com.google.android.libraries.wear.companion.featurestates;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/wear/companion/featurestates/Status;", "", "id", "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "STATUS_UNKNOWN", "STATUS_ENABLED", "STATUS_DISABLED", "java.com.google.android.libraries.wear.companion.featurestates_featurestates"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Status {
    public static final Status STATUS_DISABLED;
    public static final Status STATUS_ENABLED;
    public static final Status STATUS_UNKNOWN;
    private static final /* synthetic */ Status[] zzb;
    private static final /* synthetic */ EnumEntries zzc;
    private final int zza;

    static {
        Status status = new Status("STATUS_UNKNOWN", 0, 0);
        STATUS_UNKNOWN = status;
        Status status2 = new Status("STATUS_ENABLED", 1, 1);
        STATUS_ENABLED = status2;
        Status status3 = new Status("STATUS_DISABLED", 2, 2);
        STATUS_DISABLED = status3;
        Status[] statusArr = {status, status2, status3};
        zzb = statusArr;
        zzc = EnumEntriesKt.enumEntries(statusArr);
    }

    private Status(String str, int i, int i2) {
        this.zza = i2;
    }

    public static EnumEntries<Status> getEntries() {
        return zzc;
    }

    public static Status valueOf(String str) {
        return (Status) Enum.valueOf(Status.class, str);
    }

    public static Status[] values() {
        return (Status[]) zzb.clone();
    }

    /* renamed from: getId, reason: from getter */
    public final int getZza() {
        return this.zza;
    }
}
