package com.google.android.libraries.wear.companion.setup;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzfgp;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "finish", "", "Status", "Error", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class WatchConnectionSetupStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Error;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "API_ERROR", "SYSTEM_UPDATE_REQUIRED", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Error {
        public static final Error API_ERROR;
        public static final Error SYSTEM_UPDATE_REQUIRED;
        public static final Error UNKNOWN;
        private static final /* synthetic */ Error[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Error error = new Error("UNKNOWN", 0);
            UNKNOWN = error;
            Error error2 = new Error("API_ERROR", 1);
            API_ERROR = error2;
            Error error3 = new Error("SYSTEM_UPDATE_REQUIRED", 2);
            SYSTEM_UPDATE_REQUIRED = error3;
            Error[] errorArr = {error, error2, error3};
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

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status;", "", "<init>", "()V", "NotStarted", zzfgp.zzc, "Success", "Failed", "Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status$Success;", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static abstract class Status {

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status;", StravaActivity.ERROR, "Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Error;", "<init>", "(Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Error;)V", "getError", "()Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Error;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status;", "progress", "", "<init>", "(I)V", "getProgress", "()I", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class InProgress extends Status {

            /* renamed from: zza, reason: from toString */
            private final int progress;

            public InProgress(int i) {
                super(null);
                this.progress = i;
            }

            public static /* synthetic */ InProgress copy$default(InProgress inProgress, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = inProgress.progress;
                }
                return inProgress.copy(i);
            }

            /* renamed from: component1, reason: from getter */
            public final int getProgress() {
                return this.progress;
            }

            public final InProgress copy(int progress) {
                return new InProgress(progress);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof InProgress) && this.progress == ((InProgress) other).progress;
            }

            public final int getProgress() {
                return this.progress;
            }

            public int hashCode() {
                return Integer.hashCode(this.progress);
            }

            public String toString() {
                int i = this.progress;
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
                sb.append("InProgress(progress=");
                sb.append(i);
                sb.append(")");
                return sb.toString();
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NotStarted extends Status {
            public static final NotStarted INSTANCE = new NotStarted();

            private NotStarted() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NotStarted);
            }

            public int hashCode() {
                return -259102082;
            }

            public String toString() {
                return "NotStarted";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status$Success;", "Lcom/google/android/libraries/wear/companion/setup/WatchConnectionSetupStep$Status;", "peerId", "", "<init>", "(Ljava/lang/String;)V", "getPeerId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends Status {

            /* renamed from: zza, reason: from toString */
            private final String peerId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(String peerId) {
                super(null);
                Intrinsics.checkNotNullParameter(peerId, "peerId");
                this.peerId = peerId;
            }

            public static /* synthetic */ Success copy$default(Success success, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = success.peerId;
                }
                return success.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getPeerId() {
                return this.peerId;
            }

            public final Success copy(String peerId) {
                Intrinsics.checkNotNullParameter(peerId, "peerId");
                return new Success(peerId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.peerId, ((Success) other).peerId);
            }

            public final String getPeerId() {
                return this.peerId;
            }

            public int hashCode() {
                return this.peerId.hashCode();
            }

            public String toString() {
                String str = this.peerId;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 16);
                sb.append("Success(peerId=");
                sb.append(str);
                sb.append(")");
                return sb.toString();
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
}
