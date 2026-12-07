package com.google.android.libraries.wear.companion.esim.provisioning.fi;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\nH&J\b\u0010\f\u001a\u00020\nH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/fi/FetchActivationCodeStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/esim/provisioning/fi/FetchActivationCodeStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "startFetchingActivationCode", "", "finish", "abort", "Status", "java.com.google.android.libraries.wear.companion.esim.provisioning.fi_fi"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class FetchActivationCodeStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/google/android/libraries/wear/companion/esim/provisioning/fi/FetchActivationCodeStep$Status;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN_FAILURE", "SUCCESS", "UNSUPPORTED_CARRIER_APP_VERSION", "UNSUPPORTED_WEAR_COMPANION_APP_VERSION", "UNSUPPORTED_DEVICE_BUILD_VERSION", "TOO_MANY_DEVICES", "PHONE_ALREADY_PAIRED", "PHONE_SERVICE_NOT_ACTIVE", "IN_PROGRESS", "NOT_STARTED", "UNSUPPORTED_PLAN", "java.com.google.android.libraries.wear.companion.esim.provisioning.fi_fi"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Status {
        public static final Status IN_PROGRESS;
        public static final Status NOT_STARTED;
        public static final Status PHONE_ALREADY_PAIRED;
        public static final Status PHONE_SERVICE_NOT_ACTIVE;
        public static final Status SUCCESS;
        public static final Status TOO_MANY_DEVICES;
        public static final Status UNKNOWN_FAILURE;
        public static final Status UNSUPPORTED_CARRIER_APP_VERSION;
        public static final Status UNSUPPORTED_DEVICE_BUILD_VERSION;
        public static final Status UNSUPPORTED_PLAN;
        public static final Status UNSUPPORTED_WEAR_COMPANION_APP_VERSION;
        private static final /* synthetic */ Status[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Status status = new Status("UNKNOWN_FAILURE", 0);
            UNKNOWN_FAILURE = status;
            Status status2 = new Status("SUCCESS", 1);
            SUCCESS = status2;
            Status status3 = new Status("UNSUPPORTED_CARRIER_APP_VERSION", 2);
            UNSUPPORTED_CARRIER_APP_VERSION = status3;
            Status status4 = new Status("UNSUPPORTED_WEAR_COMPANION_APP_VERSION", 3);
            UNSUPPORTED_WEAR_COMPANION_APP_VERSION = status4;
            Status status5 = new Status("UNSUPPORTED_DEVICE_BUILD_VERSION", 4);
            UNSUPPORTED_DEVICE_BUILD_VERSION = status5;
            Status status6 = new Status("TOO_MANY_DEVICES", 5);
            TOO_MANY_DEVICES = status6;
            Status status7 = new Status("PHONE_ALREADY_PAIRED", 6);
            PHONE_ALREADY_PAIRED = status7;
            Status status8 = new Status("PHONE_SERVICE_NOT_ACTIVE", 7);
            PHONE_SERVICE_NOT_ACTIVE = status8;
            Status status9 = new Status("IN_PROGRESS", 8);
            IN_PROGRESS = status9;
            Status status10 = new Status("NOT_STARTED", 9);
            NOT_STARTED = status10;
            Status status11 = new Status("UNSUPPORTED_PLAN", 10);
            UNSUPPORTED_PLAN = status11;
            Status[] statusArr = {status, status2, status3, status4, status5, status6, status7, status8, status9, status10, status11};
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

    public abstract void abort();

    public abstract void finish();

    public abstract ValueStream<Status> getStatus();

    public abstract void startFetchingActivationCode();
}
