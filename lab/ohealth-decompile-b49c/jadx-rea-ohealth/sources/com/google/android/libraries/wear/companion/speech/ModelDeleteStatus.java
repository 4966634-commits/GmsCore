package com.google.android.libraries.wear.companion.speech;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/google/android/libraries/wear/companion/speech/ModelDeleteStatus;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "SUCCESS", "FAILURE", "MODEL_UNAVAILABLE", "PERMISSION_DENIED", "java.com.google.android.libraries.wear.companion.speech_speech"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ModelDeleteStatus {
    public static final ModelDeleteStatus FAILURE;
    public static final ModelDeleteStatus MODEL_UNAVAILABLE;
    public static final ModelDeleteStatus PERMISSION_DENIED;
    public static final ModelDeleteStatus SUCCESS;
    public static final ModelDeleteStatus UNKNOWN;
    private static final /* synthetic */ ModelDeleteStatus[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        ModelDeleteStatus modelDeleteStatus = new ModelDeleteStatus("UNKNOWN", 0);
        UNKNOWN = modelDeleteStatus;
        ModelDeleteStatus modelDeleteStatus2 = new ModelDeleteStatus("SUCCESS", 1);
        SUCCESS = modelDeleteStatus2;
        ModelDeleteStatus modelDeleteStatus3 = new ModelDeleteStatus("FAILURE", 2);
        FAILURE = modelDeleteStatus3;
        ModelDeleteStatus modelDeleteStatus4 = new ModelDeleteStatus("MODEL_UNAVAILABLE", 3);
        MODEL_UNAVAILABLE = modelDeleteStatus4;
        ModelDeleteStatus modelDeleteStatus5 = new ModelDeleteStatus("PERMISSION_DENIED", 4);
        PERMISSION_DENIED = modelDeleteStatus5;
        ModelDeleteStatus[] modelDeleteStatusArr = {modelDeleteStatus, modelDeleteStatus2, modelDeleteStatus3, modelDeleteStatus4, modelDeleteStatus5};
        zza = modelDeleteStatusArr;
        zzb = EnumEntriesKt.enumEntries(modelDeleteStatusArr);
    }

    private ModelDeleteStatus(String str, int i) {
    }

    public static EnumEntries<ModelDeleteStatus> getEntries() {
        return zzb;
    }

    public static ModelDeleteStatus valueOf(String str) {
        return (ModelDeleteStatus) Enum.valueOf(ModelDeleteStatus.class, str);
    }

    public static ModelDeleteStatus[] values() {
        return (ModelDeleteStatus[]) zza.clone();
    }
}
