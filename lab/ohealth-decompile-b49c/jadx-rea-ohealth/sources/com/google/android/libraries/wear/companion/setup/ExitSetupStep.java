package com.google.android.libraries.wear.companion.setup;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzfgp;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.odsa.push.esfcm.zza;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u000fH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "talkbackTurnedOff", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "", "getTalkbackTurnedOff", "()Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "notifyDataItemsWritten", "", "finish", "Status", "Error", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class ExitSetupStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Error;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", zza.zzb.zzh, "TARGET_NODE_NOT_CONNECTED", "DATASYNC_INVALID_TARGET_NODE", "DATASYNC_CANCELLED", "FAILED_TO_DETACH", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Error {
        public static final Error DATASYNC_CANCELLED;
        public static final Error DATASYNC_INVALID_TARGET_NODE;
        public static final Error FAILED_TO_DETACH;
        public static final Error TARGET_NODE_NOT_CONNECTED;
        public static final Error TIMEOUT;
        public static final Error UNKNOWN;
        private static final /* synthetic */ Error[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Error error = new Error("UNKNOWN", 0);
            UNKNOWN = error;
            Error error2 = new Error(zza.zzb.zzh, 1);
            TIMEOUT = error2;
            Error error3 = new Error("TARGET_NODE_NOT_CONNECTED", 2);
            TARGET_NODE_NOT_CONNECTED = error3;
            Error error4 = new Error("DATASYNC_INVALID_TARGET_NODE", 3);
            DATASYNC_INVALID_TARGET_NODE = error4;
            Error error5 = new Error("DATASYNC_CANCELLED", 4);
            DATASYNC_CANCELLED = error5;
            Error error6 = new Error("FAILED_TO_DETACH", 5);
            FAILED_TO_DETACH = error6;
            Error[] errorArr = {error, error2, error3, error4, error5, error6};
            zza = errorArr;
            zzb = EnumEntriesKt.enumEntries(errorArr);
        }

        private Error(String str, int i) {
        }

        public static EnumEntries<Error> getEntries() {
            return zzb;
        }

        public static Error valueOf(String str) {
            return (Error) Enum.valueOf(Error.class, str);
        }

        public static Error[] values() {
            return (Error[]) zza.clone();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status;", "", "<init>", "()V", "NotStarted", zzfgp.zzc, "AwaitingDataItemsWrittenNotification", "AwaitingDataSyncCompletion", "Failed", "Success", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status$AwaitingDataItemsWrittenNotification;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status$AwaitingDataSyncCompletion;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status$Success;", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static abstract class Status {

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status$AwaitingDataItemsWrittenNotification;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class AwaitingDataItemsWrittenNotification extends Status {
            public static final AwaitingDataItemsWrittenNotification INSTANCE = new AwaitingDataItemsWrittenNotification();

            private AwaitingDataItemsWrittenNotification() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof AwaitingDataItemsWrittenNotification);
            }

            public int hashCode() {
                return -935190965;
            }

            public String toString() {
                return "AwaitingDataItemsWrittenNotification";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status$AwaitingDataSyncCompletion;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class AwaitingDataSyncCompletion extends Status {
            public static final AwaitingDataSyncCompletion INSTANCE = new AwaitingDataSyncCompletion();

            private AwaitingDataSyncCompletion() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof AwaitingDataSyncCompletion);
            }

            public int hashCode() {
                return 1753300640;
            }

            public String toString() {
                return "AwaitingDataSyncCompletion";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status;", StravaActivity.ERROR, "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Error;", "<init>", "(Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Error;)V", "getError", "()Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Error;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed extends Status {
            private final Error zza;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(Error error) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.zza = error;
            }

            public static /* synthetic */ Failed copy$default(Failed failed, Error error, int i, Object obj) {
                if ((i & 1) != 0) {
                    error = failed.zza;
                }
                return failed.copy(error);
            }

            /* renamed from: component1, reason: from getter */
            public final Error getZza() {
                return this.zza;
            }

            public final Failed copy(Error error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Failed(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && this.zza == ((Failed) other).zza;
            }

            public final Error getError() {
                return this.zza;
            }

            public int hashCode() {
                return this.zza.hashCode();
            }

            public String toString() {
                return zzb.zza(this.zza, "Failed(error=", (byte) 14);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class InProgress extends Status {
            public static final InProgress INSTANCE = new InProgress();

            private InProgress() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof InProgress);
            }

            public int hashCode() {
                return -1468421115;
            }

            public String toString() {
                return zzfgp.zzc;
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NotStarted extends Status {
            public static final NotStarted INSTANCE = new NotStarted();

            private NotStarted() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NotStarted);
            }

            public int hashCode() {
                return 1042962369;
            }

            public String toString() {
                return "NotStarted";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status$Success;", "Lcom/google/android/libraries/wear/companion/setup/ExitSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends Status {
            public static final Success INSTANCE = new Success();

            private Success() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Success);
            }

            public int hashCode() {
                return 11793232;
            }

            public String toString() {
                return "Success";
            }
        }

        private Status() {
            throw null;
        }

        public /* synthetic */ Status(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public abstract void finish();

    public abstract ValueStream<Status> getStatus();

    public abstract SingleValueStream<Boolean> getTalkbackTurnedOff();

    public abstract void notifyDataItemsWritten();
}
