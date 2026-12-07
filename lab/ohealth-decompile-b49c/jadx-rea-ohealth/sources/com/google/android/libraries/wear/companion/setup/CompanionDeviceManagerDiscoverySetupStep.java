package com.google.android.libraries.wear.companion.setup;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.gms.internal.wear_companion.zzfgp;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzf;
import com.google.android.libraries.wear.companion.discoveryfilter.DiscoveryFilter;
import com.heytap.health.dataShare.StravaActivity;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\nH&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "startDiscovery", "", "discoveryFilter", "Lcom/google/android/libraries/wear/companion/discoveryfilter/DiscoveryFilter;", "navigateBack", "", "finish", "Status", "Error", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class CompanionDeviceManagerDiscoverySetupStep implements SetupStep {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Error;", "", "<init>", "(Ljava/lang/String;I)V", "ERROR_BLUETOOTH_ADAPTER_OFF", "ERROR_CDM_ASSOCIATE_FAILED", "ERROR_CDM_ASSOCIATE_USER_DENIED", "ERROR_CDM_NOT_AVAILABLE", "ERROR_CDM_DISCOVERY_TIMEOUT", "ERROR_CDM_ASSOCIATE_CANCELED", "ERROR_PHONE_SWITCHING_UNSUPPORTED", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Error {
        public static final Error ERROR_BLUETOOTH_ADAPTER_OFF;
        public static final Error ERROR_CDM_ASSOCIATE_CANCELED;
        public static final Error ERROR_CDM_ASSOCIATE_FAILED;
        public static final Error ERROR_CDM_ASSOCIATE_USER_DENIED;
        public static final Error ERROR_CDM_DISCOVERY_TIMEOUT;
        public static final Error ERROR_CDM_NOT_AVAILABLE;
        public static final Error ERROR_PHONE_SWITCHING_UNSUPPORTED;
        private static final /* synthetic */ Error[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Error error = new Error("ERROR_BLUETOOTH_ADAPTER_OFF", 0);
            ERROR_BLUETOOTH_ADAPTER_OFF = error;
            Error error2 = new Error("ERROR_CDM_ASSOCIATE_FAILED", 1);
            ERROR_CDM_ASSOCIATE_FAILED = error2;
            Error error3 = new Error("ERROR_CDM_ASSOCIATE_USER_DENIED", 2);
            ERROR_CDM_ASSOCIATE_USER_DENIED = error3;
            Error error4 = new Error("ERROR_CDM_NOT_AVAILABLE", 3);
            ERROR_CDM_NOT_AVAILABLE = error4;
            Error error5 = new Error("ERROR_CDM_DISCOVERY_TIMEOUT", 4);
            ERROR_CDM_DISCOVERY_TIMEOUT = error5;
            Error error6 = new Error("ERROR_CDM_ASSOCIATE_CANCELED", 5);
            ERROR_CDM_ASSOCIATE_CANCELED = error6;
            Error error7 = new Error("ERROR_PHONE_SWITCHING_UNSUPPORTED", 6);
            ERROR_PHONE_SWITCHING_UNSUPPORTED = error7;
            Error[] errorArr = {error, error2, error3, error4, error5, error6, error7};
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

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Status;", "", "<init>", "()V", "NotStarted", zzfgp.zzc, "Success", "Failed", "Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Status$Success;", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static abstract class Status {

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Status;", StravaActivity.ERROR, "Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Error;", "<init>", "(Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Error;)V", "getError", "()Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Error;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Status$InProgress;", "Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class InProgress extends Status {
            public static final InProgress INSTANCE = new InProgress();

            private InProgress() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof InProgress);
            }

            public int hashCode() {
                return -307581014;
            }

            public String toString() {
                return zzfgp.zzc;
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NotStarted extends Status {
            public static final NotStarted INSTANCE = new NotStarted();

            private NotStarted() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NotStarted);
            }

            public int hashCode() {
                return -2091164826;
            }

            public String toString() {
                return "NotStarted";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Status$Success;", "Lcom/google/android/libraries/wear/companion/setup/CompanionDeviceManagerDiscoverySetupStep$Status;", "btDeviceAddress", "", "associatedDeviceIsWear2", "", "watchPairingStatus", "Lcom/google/android/libraries/wear/companion/companiondevicemanager/internal/CdmAssociationManager$WatchPairingStatus;", "<init>", "(Ljava/lang/String;ZLcom/google/android/libraries/wear/companion/companiondevicemanager/internal/CdmAssociationManager$WatchPairingStatus;)V", "getBtDeviceAddress", "()Ljava/lang/String;", "getAssociatedDeviceIsWear2", "()Z", "getWatchPairingStatus", "()Lcom/google/android/libraries/wear/companion/companiondevicemanager/internal/CdmAssociationManager$WatchPairingStatus;", "component1", "component2", "component3", "copy", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends Status {

            /* renamed from: zza, reason: from toString */
            private final String btDeviceAddress;

            /* renamed from: zzb, reason: from toString */
            private final boolean associatedDeviceIsWear2;

            /* renamed from: zzc, reason: from toString */
            private final CdmAssociationManager.WatchPairingStatus watchPairingStatus;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(String btDeviceAddress, boolean z, CdmAssociationManager.WatchPairingStatus watchPairingStatus) {
                super(null);
                Intrinsics.checkNotNullParameter(btDeviceAddress, "btDeviceAddress");
                Intrinsics.checkNotNullParameter(watchPairingStatus, "watchPairingStatus");
                this.btDeviceAddress = btDeviceAddress;
                this.associatedDeviceIsWear2 = z;
                this.watchPairingStatus = watchPairingStatus;
            }

            public static /* synthetic */ Success copy$default(Success success, String str, boolean z, CdmAssociationManager.WatchPairingStatus watchPairingStatus, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = success.btDeviceAddress;
                }
                if ((i & 2) != 0) {
                    z = success.associatedDeviceIsWear2;
                }
                if ((i & 4) != 0) {
                    watchPairingStatus = success.watchPairingStatus;
                }
                return success.copy(str, z, watchPairingStatus);
            }

            /* renamed from: component1, reason: from getter */
            public final String getBtDeviceAddress() {
                return this.btDeviceAddress;
            }

            /* renamed from: component2, reason: from getter */
            public final boolean getAssociatedDeviceIsWear2() {
                return this.associatedDeviceIsWear2;
            }

            /* renamed from: component3, reason: from getter */
            public final CdmAssociationManager.WatchPairingStatus getWatchPairingStatus() {
                return this.watchPairingStatus;
            }

            public final Success copy(String btDeviceAddress, boolean associatedDeviceIsWear2, CdmAssociationManager.WatchPairingStatus watchPairingStatus) {
                Intrinsics.checkNotNullParameter(btDeviceAddress, "btDeviceAddress");
                Intrinsics.checkNotNullParameter(watchPairingStatus, "watchPairingStatus");
                return new Success(btDeviceAddress, associatedDeviceIsWear2, watchPairingStatus);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.areEqual(this.btDeviceAddress, success.btDeviceAddress) && this.associatedDeviceIsWear2 == success.associatedDeviceIsWear2 && Intrinsics.areEqual(this.watchPairingStatus, success.watchPairingStatus);
            }

            public final boolean getAssociatedDeviceIsWear2() {
                return this.associatedDeviceIsWear2;
            }

            public final String getBtDeviceAddress() {
                return this.btDeviceAddress;
            }

            public final CdmAssociationManager.WatchPairingStatus getWatchPairingStatus() {
                return this.watchPairingStatus;
            }

            public int hashCode() {
                return (((this.btDeviceAddress.hashCode() * 31) + Boolean.hashCode(this.associatedDeviceIsWear2)) * 31) + this.watchPairingStatus.hashCode();
            }

            public String toString() {
                String str = this.btDeviceAddress;
                int length = String.valueOf(str).length();
                boolean z = this.associatedDeviceIsWear2;
                int length2 = String.valueOf(z).length();
                CdmAssociationManager.WatchPairingStatus watchPairingStatus = this.watchPairingStatus;
                StringBuilder sb = new StringBuilder(length + 50 + length2 + 21 + String.valueOf(watchPairingStatus).length() + 1);
                sb.append("Success(btDeviceAddress=");
                sb.append(str);
                sb.append(", associatedDeviceIsWear2=");
                sb.append(z);
                sb.append(", watchPairingStatus=");
                sb.append(watchPairingStatus);
                sb.append(")");
                return sb.toString();
            }

            public /* synthetic */ Success(String str, boolean z, CdmAssociationManager.WatchPairingStatus watchPairingStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, z & ((i & 2) == 0), (i & 4) != 0 ? zzf.zza : watchPairingStatus);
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

    public abstract boolean navigateBack();

    public abstract void startDiscovery();

    public abstract void startDiscovery(DiscoveryFilter discoveryFilter);
}
