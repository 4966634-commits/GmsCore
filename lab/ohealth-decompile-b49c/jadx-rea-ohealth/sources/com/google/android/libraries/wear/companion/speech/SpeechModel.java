package com.google.android.libraries.wear.companion.speech;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0001\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/speech/SpeechModel;", "", "status", "Lcom/google/android/libraries/wear/companion/speech/SpeechModel$Status;", "getStatus", "()Lcom/google/android/libraries/wear/companion/speech/SpeechModel$Status;", "Status", "LanguagePack", "Lcom/google/android/libraries/wear/companion/speech/SpeechModel$LanguagePack;", "java.com.google.android.libraries.wear.companion.speech_speech"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface SpeechModel {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/speech/SpeechModel$Status;", "", "<init>", "(Ljava/lang/String;I)V", "java.com.google.android.libraries.wear.companion.speech_speech"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Status {
        public static final Status zza;
        public static final Status zzb;
        public static final Status zzc;
        private static final /* synthetic */ Status[] zzd;
        private static final /* synthetic */ EnumEntries zze;

        static {
            Status status = new Status("AVAILABLE", 0);
            zza = status;
            Status status2 = new Status("INSTALLED", 1);
            zzb = status2;
            Status status3 = new Status("PENDING", 2);
            zzc = status3;
            Status[] statusArr = {status, status2, status3};
            zzd = statusArr;
            zze = EnumEntriesKt.enumEntries(statusArr);
        }

        private Status(String str, int i) {
        }

        public static Status[] values() {
            return (Status[]) zzd.clone();
        }
    }

    Status getStatus();
}
