package com.google.android.libraries.wear.companion.setup.steps.restore;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzfgp;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.result.SuccessOrFailure;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001:\u0003\u000f\u0010\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH'J\b\u0010\u000e\u001a\u00020\nH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "finish", "", "skip", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/common/result/SuccessOrFailure;", "showRestoreUi", "Status", "Error", "WifiConnectionManager", "java.com.google.android.libraries.wear.companion.setup.steps.restore_restore"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class RestoreSetupStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Error;", "", "<init>", "(Ljava/lang/String;I)V", "SEND_RESTORE_MESSAGE_FAILED", "RESTORE_FAILED", "java.com.google.android.libraries.wear.companion.setup.steps.restore_restore"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Error {
        public static final Error RESTORE_FAILED;
        public static final Error SEND_RESTORE_MESSAGE_FAILED;
        private static final /* synthetic */ Error[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Error error = new Error("SEND_RESTORE_MESSAGE_FAILED", 0);
            SEND_RESTORE_MESSAGE_FAILED = error;
            Error error2 = new Error("RESTORE_FAILED", 1);
            RESTORE_FAILED = error2;
            Error[] errorArr = {error, error2};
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

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u0082\u0001\u0007\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status;", "", "<init>", "()V", "toString", "", "Initializing", "Initialized", zzfgp.zzc, "PausedForWifi", "Success", "Skipped", "Failed", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status$Initialized;", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status$Initializing;", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status$PausedForWifi;", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status$Skipped;", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status$Success;", "java.com.google.android.libraries.wear.companion.setup.steps.restore_restore"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static abstract class Status {

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status;", StravaActivity.ERROR, "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Error;", "<init>", "(Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Error;)V", "getError", "()Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Error;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup.steps.restore_restore"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            @Override // com.google.android.libraries.wear.companion.setup.steps.restore.RestoreSetupStep.Status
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
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.restore_restore"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class InProgress extends Status {
            public static final InProgress INSTANCE = new InProgress();

            private InProgress() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status$Initialized;", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.restore_restore"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Initialized extends Status {
            public static final Initialized INSTANCE = new Initialized();

            private Initialized() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status$Initializing;", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.restore_restore"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Initializing extends Status {
            public static final Initializing INSTANCE = new Initializing();

            private Initializing() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status$PausedForWifi;", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status;", "connectionManager", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$WifiConnectionManager;", "<init>", "(Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$WifiConnectionManager;)V", "getConnectionManager", "()Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$WifiConnectionManager;", "java.com.google.android.libraries.wear.companion.setup.steps.restore_restore"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class PausedForWifi extends Status {
            private final WifiConnectionManager zza;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PausedForWifi(WifiConnectionManager connectionManager) {
                super(null);
                Intrinsics.checkNotNullParameter(connectionManager, "connectionManager");
                this.zza = connectionManager;
            }

            /* renamed from: getConnectionManager, reason: from getter */
            public final WifiConnectionManager getZza() {
                return this.zza;
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status$Skipped;", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.restore_restore"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Skipped extends Status {
            public static final Skipped INSTANCE = new Skipped();

            private Skipped() {
                super(null);
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status$Success;", "Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$Status;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.setup.steps.restore_restore"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Success extends Status {
            public static final Success INSTANCE = new Success();

            private Success() {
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
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/steps/restore/RestoreSetupStep$WifiConnectionManager;", "", "wifiConnectionModel", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiConnectionModel;", "getWifiConnectionModel", "()Lcom/google/android/libraries/wear/companion/wificonnection/WifiConnectionModel;", "resumeRestore", "", "java.com.google.android.libraries.wear.companion.setup.steps.restore_restore"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface WifiConnectionManager {
        WifiConnectionModel getWifiConnectionModel();

        void resumeRestore();
    }

    public abstract void finish();

    public abstract ValueStream<Status> getStatus();

    public abstract void showRestoreUi();

    public abstract SingleValueStream<SuccessOrFailure> skip();
}
