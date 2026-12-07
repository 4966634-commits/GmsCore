package com.google.android.libraries.wear.companion.esim.provisioning;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/CreateSetupFlowError;", "", "<init>", "(Ljava/lang/String;I)V", "UNSUPPORTED", "NOT_ESIM_WATCH", "java.com.google.android.libraries.wear.companion.esim.provisioning_provisioning"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CreateSetupFlowError {
    public static final CreateSetupFlowError NOT_ESIM_WATCH;
    public static final CreateSetupFlowError UNSUPPORTED;
    private static final /* synthetic */ CreateSetupFlowError[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        CreateSetupFlowError createSetupFlowError = new CreateSetupFlowError("UNSUPPORTED", 0);
        UNSUPPORTED = createSetupFlowError;
        CreateSetupFlowError createSetupFlowError2 = new CreateSetupFlowError("NOT_ESIM_WATCH", 1);
        NOT_ESIM_WATCH = createSetupFlowError2;
        CreateSetupFlowError[] createSetupFlowErrorArr = {createSetupFlowError, createSetupFlowError2};
        zza = createSetupFlowErrorArr;
        zzb = EnumEntriesKt.enumEntries(createSetupFlowErrorArr);
    }

    private CreateSetupFlowError(String str, int i) {
    }

    public static EnumEntries<CreateSetupFlowError> getEntries() {
        return zzb;
    }

    public static CreateSetupFlowError valueOf(String str) {
        return (CreateSetupFlowError) Enum.valueOf(CreateSetupFlowError.class, str);
    }

    public static CreateSetupFlowError[] values() {
        return (CreateSetupFlowError[]) zza.clone();
    }
}
