package com.google.android.libraries.wear.companion.speech;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@PublicApi
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/speech/ModelDownloadEndReason;", "", "<init>", "(Ljava/lang/String;I)V", "END_REASON_UNKNOWN", "END_REASON_COMPLETE", "END_REASON_SCHEDULED", "END_REASON_MODEL_UNAVAILABLE", "END_REASON_DOWNLOAD_ERROR", "END_REASON_NO_INTERNET_CONNECTION", "java.com.google.android.libraries.wear.companion.speech_speech"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ModelDownloadEndReason {
    public static final ModelDownloadEndReason END_REASON_COMPLETE;
    public static final ModelDownloadEndReason END_REASON_DOWNLOAD_ERROR;
    public static final ModelDownloadEndReason END_REASON_MODEL_UNAVAILABLE;
    public static final ModelDownloadEndReason END_REASON_NO_INTERNET_CONNECTION;
    public static final ModelDownloadEndReason END_REASON_SCHEDULED;
    public static final ModelDownloadEndReason END_REASON_UNKNOWN;
    private static final /* synthetic */ ModelDownloadEndReason[] zza;
    private static final /* synthetic */ EnumEntries zzb;

    static {
        ModelDownloadEndReason modelDownloadEndReason = new ModelDownloadEndReason("END_REASON_UNKNOWN", 0);
        END_REASON_UNKNOWN = modelDownloadEndReason;
        ModelDownloadEndReason modelDownloadEndReason2 = new ModelDownloadEndReason("END_REASON_COMPLETE", 1);
        END_REASON_COMPLETE = modelDownloadEndReason2;
        ModelDownloadEndReason modelDownloadEndReason3 = new ModelDownloadEndReason("END_REASON_SCHEDULED", 2);
        END_REASON_SCHEDULED = modelDownloadEndReason3;
        ModelDownloadEndReason modelDownloadEndReason4 = new ModelDownloadEndReason("END_REASON_MODEL_UNAVAILABLE", 3);
        END_REASON_MODEL_UNAVAILABLE = modelDownloadEndReason4;
        ModelDownloadEndReason modelDownloadEndReason5 = new ModelDownloadEndReason("END_REASON_DOWNLOAD_ERROR", 4);
        END_REASON_DOWNLOAD_ERROR = modelDownloadEndReason5;
        ModelDownloadEndReason modelDownloadEndReason6 = new ModelDownloadEndReason("END_REASON_NO_INTERNET_CONNECTION", 5);
        END_REASON_NO_INTERNET_CONNECTION = modelDownloadEndReason6;
        ModelDownloadEndReason[] modelDownloadEndReasonArr = {modelDownloadEndReason, modelDownloadEndReason2, modelDownloadEndReason3, modelDownloadEndReason4, modelDownloadEndReason5, modelDownloadEndReason6};
        zza = modelDownloadEndReasonArr;
        zzb = EnumEntriesKt.enumEntries(modelDownloadEndReasonArr);
    }

    private ModelDownloadEndReason(String str, int i) {
    }

    public static EnumEntries<ModelDownloadEndReason> getEntries() {
        return zzb;
    }

    public static ModelDownloadEndReason valueOf(String str) {
        return (ModelDownloadEndReason) Enum.valueOf(ModelDownloadEndReason.class, str);
    }

    public static ModelDownloadEndReason[] values() {
        return (ModelDownloadEndReason[]) zza.clone();
    }
}
