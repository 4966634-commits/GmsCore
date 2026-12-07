package com.google.android.libraries.wear.companion.setup.steps.emulator;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\nH&J\n\u0010\f\u001a\u0004\u0018\u00010\rH'R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/emulator/EmulatorConnectionSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/steps/emulator/EmulatorConnectionSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "connectToEmulator", "", "cancel", "finish", "", "Status", "java.com.google.android.libraries.wear.companion.setup.steps.emulator_emulator"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class EmulatorConnectionSetupStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/emulator/EmulatorConnectionSetupStep$Status;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_STARTED", "CONNECTING", "CANCELED", "API_ERROR", "EMULATOR_NOT_FOUND", "SUCCESS", "java.com.google.android.libraries.wear.companion.setup.steps.emulator_emulator"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Status {
        public static final Status API_ERROR;
        public static final Status CANCELED;
        public static final Status CONNECTING;
        public static final Status EMULATOR_NOT_FOUND;
        public static final Status NOT_STARTED;
        public static final Status SUCCESS;
        private static final /* synthetic */ Status[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Status status = new Status("NOT_STARTED", 0);
            NOT_STARTED = status;
            Status status2 = new Status("CONNECTING", 1);
            CONNECTING = status2;
            Status status3 = new Status("CANCELED", 2);
            CANCELED = status3;
            Status status4 = new Status("API_ERROR", 3);
            API_ERROR = status4;
            Status status5 = new Status("EMULATOR_NOT_FOUND", 4);
            EMULATOR_NOT_FOUND = status5;
            Status status6 = new Status("SUCCESS", 5);
            SUCCESS = status6;
            Status[] statusArr = {status, status2, status3, status4, status5, status6};
            zza = statusArr;
            zzb = EnumEntriesKt.enumEntries(statusArr);
        }

        private Status(String str, int i) {
        }

        public static EnumEntries<Status> getEntries() {
            return zzb;
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public static Status[] values() {
            return (Status[]) zza.clone();
        }
    }

    public abstract void cancel();

    public abstract void connectToEmulator();

    public abstract String finish();

    public abstract ValueStream<Status> getStatus();
}
