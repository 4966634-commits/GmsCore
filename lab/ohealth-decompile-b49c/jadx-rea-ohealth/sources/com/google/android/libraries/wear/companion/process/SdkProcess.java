package com.google.android.libraries.wear.companion.process;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/process/SdkProcess;", "", "<init>", "(Ljava/lang/String;I)V", "PERSISTENT", "APPLICATION", "java.com.google.android.libraries.wear.companion.process_process"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SdkProcess {
    public static final SdkProcess APPLICATION;
    public static final SdkProcess PERSISTENT;
    private static final /* synthetic */ SdkProcess[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        SdkProcess sdkProcess = new SdkProcess("PERSISTENT", 0);
        PERSISTENT = sdkProcess;
        SdkProcess sdkProcess2 = new SdkProcess("APPLICATION", 1);
        APPLICATION = sdkProcess2;
        SdkProcess[] sdkProcessArr = {sdkProcess, sdkProcess2};
        zza = sdkProcessArr;
        zzb = EnumEntriesKt.enumEntries(sdkProcessArr);
    }

    private SdkProcess(String str, int i) {
    }

    public static EnumEntries<SdkProcess> getEntries() {
        return zzb;
    }

    public static SdkProcess valueOf(String str) {
        return (SdkProcess) Enum.valueOf(SdkProcess.class, str);
    }

    public static SdkProcess[] values() {
        return (SdkProcess[]) zza.clone();
    }
}
