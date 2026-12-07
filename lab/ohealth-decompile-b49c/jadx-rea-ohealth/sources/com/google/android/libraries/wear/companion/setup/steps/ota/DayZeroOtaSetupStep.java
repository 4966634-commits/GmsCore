package com.google.android.libraries.wear.companion.setup.steps.ota;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.wificonnection.WifiConnectionModel;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001:\u0003\u000e\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\fH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "getConnectionManager", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$WifiConnectionManager;", "requestUpdate", "", "finish", "Status", "Error", "WifiConnectionManager", "java.com.google.android.libraries.wear.companion.setup.steps.ota_ota"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class DayZeroOtaSetupStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Error;", "", "<init>", "(Ljava/lang/String;I)V", "UNRECOVERABLE", "RECOVERABLE", "UNKNOWN", "java.com.google.android.libraries.wear.companion.setup.steps.ota_ota"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Error {
        public static final Error RECOVERABLE;
        public static final Error UNKNOWN;
        public static final Error UNRECOVERABLE;
        private static final /* synthetic */ Error[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Error error = new Error("UNRECOVERABLE", 0);
            UNRECOVERABLE = error;
            Error error2 = new Error("RECOVERABLE", 1);
            RECOVERABLE = error2;
            Error error3 = new Error("UNKNOWN", 2);
            UNKNOWN = error3;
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

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0006\u0007\b\t\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u0082\u0001\t\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status;", "", "<init>", "()V", "toString", "", "NotStarted", "NoUpdateAvailable", "WaitingInstall", "ConnectToWifi", "UpdateInProgress", "VerifyingUpdate", "WaitingReboot", "Success", "Failed", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$ConnectToWifi;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$NoUpdateAvailable;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$Success;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$UpdateInProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$VerifyingUpdate;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$WaitingInstall;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$WaitingReboot;", "java.com.google.android.libraries.wear.companion.setup.steps.ota_ota"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static abstract class Status {

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$ConnectToWifi;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.ota_ota"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ConnectToWifi extends Status {
            public static final ConnectToWifi INSTANCE = new ConnectToWifi();

            private ConnectToWifi() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status;", StravaActivity.ERROR, "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Error;", "<init>", "(Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Error;)V", "getError", "()Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Error;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.ota_ota"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed extends Status {

            /* renamed from: zza, reason: from toString */
            private final Error error;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failed(Error error) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            public static /* synthetic */ Failed copy$default(Failed failed, Error error, int i, Object obj) {
                if ((i & 1) != 0) {
                    error = failed.error;
                }
                return failed.copy(error);
            }

            /* renamed from: component1, reason: from getter */
            public final Error getError() {
                return this.error;
            }

            public final Failed copy(Error error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Failed(error);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && this.error == ((Failed) other).error;
            }

            public final Error getError() {
                return this.error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            @Override // com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep.Status
            public String toString() {
                Error error = this.error;
                StringBuilder sb = new StringBuilder(String.valueOf(error).length() + 14);
                sb.append("Failed(error=");
                sb.append(error);
                sb.append(")");
                return sb.toString();
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$NoUpdateAvailable;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.ota_ota"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NoUpdateAvailable extends Status {
            public static final NoUpdateAvailable INSTANCE = new NoUpdateAvailable();

            private NoUpdateAvailable() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.ota_ota"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NotStarted extends Status {
            public static final NotStarted INSTANCE = new NotStarted();

            private NotStarted() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$Success;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.ota_ota"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Success extends Status {
            public static final Success INSTANCE = new Success();

            private Success() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$UpdateInProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status;", "buildNumber", "", "<init>", "(Ljava/lang/String;)V", "getBuildNumber", "()Ljava/lang/String;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.setup.steps.ota_ota"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class UpdateInProgress extends Status {

            /* renamed from: zza, reason: from toString */
            private final String buildNumber;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateInProgress(String buildNumber) {
                super(null);
                Intrinsics.checkNotNullParameter(buildNumber, "buildNumber");
                this.buildNumber = buildNumber;
            }

            public static /* synthetic */ UpdateInProgress copy$default(UpdateInProgress updateInProgress, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = updateInProgress.buildNumber;
                }
                return updateInProgress.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getBuildNumber() {
                return this.buildNumber;
            }

            public final UpdateInProgress copy(String buildNumber) {
                Intrinsics.checkNotNullParameter(buildNumber, "buildNumber");
                return new UpdateInProgress(buildNumber);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UpdateInProgress) && Intrinsics.areEqual(this.buildNumber, ((UpdateInProgress) other).buildNumber);
            }

            public final String getBuildNumber() {
                return this.buildNumber;
            }

            public int hashCode() {
                return this.buildNumber.hashCode();
            }

            @Override // com.google.android.libraries.wear.companion.setup.steps.ota.DayZeroOtaSetupStep.Status
            public String toString() {
                String str = this.buildNumber;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 30);
                sb.append("UpdateInProgress(buildNumber=");
                sb.append(str);
                sb.append(")");
                return sb.toString();
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$VerifyingUpdate;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.ota_ota"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class VerifyingUpdate extends Status {
            public static final VerifyingUpdate INSTANCE = new VerifyingUpdate();

            private VerifyingUpdate() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$WaitingInstall;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.ota_ota"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class WaitingInstall extends Status {
            public static final WaitingInstall INSTANCE = new WaitingInstall();

            private WaitingInstall() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status$WaitingReboot;", "Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.ota_ota"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class WaitingReboot extends Status {
            public static final WaitingReboot INSTANCE = new WaitingReboot();

            private WaitingReboot() {
                super(null);
            }
        }

        private Status() {
            throw null;
        }

        public String toString() {
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }

        public /* synthetic */ Status(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/ota/DayZeroOtaSetupStep$WifiConnectionManager;", "", "wifiConnectionModel", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiConnectionModel;", "getWifiConnectionModel", "()Lcom/google/android/libraries/wear/companion/wificonnection/WifiConnectionModel;", "resumeDayZeroOta", "", "java.com.google.android.libraries.wear.companion.setup.steps.ota_ota"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface WifiConnectionManager {
        WifiConnectionModel getWifiConnectionModel();

        void resumeDayZeroOta();
    }

    public abstract void finish();

    public abstract WifiConnectionManager getConnectionManager();

    public abstract ValueStream<Status> getStatus();

    public abstract void requestUpdate();
}
