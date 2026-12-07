package com.google.android.libraries.wear.companion.setup;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.CdmAssociationManager;
import com.google.android.libraries.wear.companion.companiondevicemanager.internal.zzf;
import com.google.android.libraries.wear.companion.discoveryfilter.DiscoveryFilter;
import com.google.android.libraries.wear.companion.init.configuration.DeviceExperience;
import com.heytap.health.dataShare.StravaActivity;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0003\u0013\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\nH&J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0012H&R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep;", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "<init>", "()V", "status", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Status;", "getStatus", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "startDiscovery", "", "discoveryFilter", "Lcom/google/android/libraries/wear/companion/discoveryfilter/DiscoveryFilter;", "stopDiscovery", "selectDevice", "discoveredDevice", "Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$DiscoveredDevice;", "navigateBack", "", "DiscoveredDevice", "Error", "Status", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class WatchDiscoverySetupStep implements SetupStep {

    @PublicApi
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$DiscoveredDevice;", "", "name", "", Node.ADDRESS, "watchPreviousPairingStatus", "Lcom/google/android/libraries/wear/companion/companiondevicemanager/internal/CdmAssociationManager$WatchPairingStatus;", "deviceSetupExperience", "Lcom/google/android/libraries/wear/companion/init/configuration/DeviceExperience;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/google/android/libraries/wear/companion/companiondevicemanager/internal/CdmAssociationManager$WatchPairingStatus;Lcom/google/android/libraries/wear/companion/init/configuration/DeviceExperience;)V", "getName", "()Ljava/lang/String;", "getAddress", "getWatchPreviousPairingStatus", "()Lcom/google/android/libraries/wear/companion/companiondevicemanager/internal/CdmAssociationManager$WatchPairingStatus;", "getDeviceSetupExperience", "()Lcom/google/android/libraries/wear/companion/init/configuration/DeviceExperience;", "component1", "component2", "component3", "component4", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DiscoveredDevice {

        /* renamed from: zza, reason: from toString */
        private final String name;

        /* renamed from: zzb, reason: from toString */
        private final String address;

        /* renamed from: zzc, reason: from toString */
        private final CdmAssociationManager.WatchPairingStatus watchPreviousPairingStatus;

        /* renamed from: zzd, reason: from toString */
        private final DeviceExperience deviceSetupExperience;

        public DiscoveredDevice(String str, String address, CdmAssociationManager.WatchPairingStatus watchPreviousPairingStatus, DeviceExperience deviceSetupExperience) {
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(watchPreviousPairingStatus, "watchPreviousPairingStatus");
            Intrinsics.checkNotNullParameter(deviceSetupExperience, "deviceSetupExperience");
            this.name = str;
            this.address = address;
            this.watchPreviousPairingStatus = watchPreviousPairingStatus;
            this.deviceSetupExperience = deviceSetupExperience;
        }

        public static /* synthetic */ DiscoveredDevice copy$default(DiscoveredDevice discoveredDevice, String str, String str2, CdmAssociationManager.WatchPairingStatus watchPairingStatus, DeviceExperience deviceExperience, int i, Object obj) {
            if ((i & 1) != 0) {
                str = discoveredDevice.name;
            }
            if ((i & 2) != 0) {
                str2 = discoveredDevice.address;
            }
            if ((i & 4) != 0) {
                watchPairingStatus = discoveredDevice.watchPreviousPairingStatus;
            }
            if ((i & 8) != 0) {
                deviceExperience = discoveredDevice.deviceSetupExperience;
            }
            return discoveredDevice.copy(str, str2, watchPairingStatus, deviceExperience);
        }

        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component2, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        /* renamed from: component3, reason: from getter */
        public final CdmAssociationManager.WatchPairingStatus getWatchPreviousPairingStatus() {
            return this.watchPreviousPairingStatus;
        }

        /* renamed from: component4, reason: from getter */
        public final DeviceExperience getDeviceSetupExperience() {
            return this.deviceSetupExperience;
        }

        public final DiscoveredDevice copy(String name, String address, CdmAssociationManager.WatchPairingStatus watchPreviousPairingStatus, DeviceExperience deviceSetupExperience) {
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(watchPreviousPairingStatus, "watchPreviousPairingStatus");
            Intrinsics.checkNotNullParameter(deviceSetupExperience, "deviceSetupExperience");
            return new DiscoveredDevice(name, address, watchPreviousPairingStatus, deviceSetupExperience);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiscoveredDevice)) {
                return false;
            }
            DiscoveredDevice discoveredDevice = (DiscoveredDevice) other;
            return Intrinsics.areEqual(this.name, discoveredDevice.name) && Intrinsics.areEqual(this.address, discoveredDevice.address) && Intrinsics.areEqual(this.watchPreviousPairingStatus, discoveredDevice.watchPreviousPairingStatus) && this.deviceSetupExperience == discoveredDevice.deviceSetupExperience;
        }

        public final String getAddress() {
            return this.address;
        }

        public final DeviceExperience getDeviceSetupExperience() {
            return this.deviceSetupExperience;
        }

        public final String getName() {
            return this.name;
        }

        public final CdmAssociationManager.WatchPairingStatus getWatchPreviousPairingStatus() {
            return this.watchPreviousPairingStatus;
        }

        public int hashCode() {
            String str = this.name;
            return ((((((str == null ? 0 : str.hashCode()) * 31) + this.address.hashCode()) * 31) + this.watchPreviousPairingStatus.hashCode()) * 31) + this.deviceSetupExperience.hashCode();
        }

        public String toString() {
            String str = this.name;
            int length = String.valueOf(str).length();
            String str2 = this.address;
            int length2 = String.valueOf(str2).length();
            CdmAssociationManager.WatchPairingStatus watchPairingStatus = this.watchPreviousPairingStatus;
            int length3 = String.valueOf(watchPairingStatus).length();
            DeviceExperience deviceExperience = this.deviceSetupExperience;
            StringBuilder sb = new StringBuilder(length + 32 + length2 + 29 + length3 + 24 + String.valueOf(deviceExperience).length() + 1);
            sb.append("DiscoveredDevice(name=");
            sb.append(str);
            sb.append(", address=");
            sb.append(str2);
            sb.append(", watchPreviousPairingStatus=");
            sb.append(watchPairingStatus);
            sb.append(", deviceSetupExperience=");
            sb.append(deviceExperience);
            sb.append(")");
            return sb.toString();
        }

        public /* synthetic */ DiscoveredDevice(String str, String str2, CdmAssociationManager.WatchPairingStatus watchPairingStatus, DeviceExperience deviceExperience, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? zzf.zza : watchPairingStatus, (i & 8) != 0 ? DeviceExperience.DEFAULT : deviceExperience);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Error;", "", "<init>", "(Ljava/lang/String;I)V", "BLUETOOTH_ADAPTER_OFF", "MISSING_LOCATION_PERMISSION", "UNKNOWN", "ERROR_PHONE_SWITCHING_UNSUPPORTED", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class Error {
        public static final Error BLUETOOTH_ADAPTER_OFF;
        public static final Error ERROR_PHONE_SWITCHING_UNSUPPORTED;
        public static final Error MISSING_LOCATION_PERMISSION;
        public static final Error UNKNOWN;
        private static final /* synthetic */ Error[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            Error error = new Error("BLUETOOTH_ADAPTER_OFF", 0);
            BLUETOOTH_ADAPTER_OFF = error;
            Error error2 = new Error("MISSING_LOCATION_PERMISSION", 1);
            MISSING_LOCATION_PERMISSION = error2;
            Error error3 = new Error("UNKNOWN", 2);
            UNKNOWN = error3;
            Error error4 = new Error("ERROR_PHONE_SWITCHING_UNSUPPORTED", 3);
            ERROR_PHONE_SWITCHING_UNSUPPORTED = error4;
            Error[] errorArr = {error, error2, error3, error4};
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

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Status;", "", "<init>", "()V", "Failed", "NotStarted", "Scanning", "Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Status$Scanning;", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static abstract class Status {

        @PublicApi
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Status$Failed;", "Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Status;", StravaActivity.ERROR, "Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Error;", "<init>", "(Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Error;)V", "getError", "()Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Error;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Status$NotStarted;", "Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Status;", "<init>", "()V", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NotStarted extends Status {
            public static final NotStarted INSTANCE = new NotStarted();

            private NotStarted() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof NotStarted);
            }

            public int hashCode() {
                return -1169885986;
            }

            public String toString() {
                return "NotStarted";
            }
        }

        @PublicApi
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Status$Scanning;", "Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$Status;", "devices", "", "Lcom/google/android/libraries/wear/companion/setup/WatchDiscoverySetupStep$DiscoveredDevice;", "<init>", "(Ljava/util/List;)V", "getDevices", "()Ljava/util/List;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.setup_setup"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Scanning extends Status {
            private final List zza;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Scanning(List<DiscoveredDevice> devices) {
                super(null);
                Intrinsics.checkNotNullParameter(devices, "devices");
                this.zza = devices;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Scanning copy$default(Scanning scanning, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = scanning.zza;
                }
                return scanning.copy(list);
            }

            public final List<DiscoveredDevice> component1() {
                return this.zza;
            }

            public final Scanning copy(List<DiscoveredDevice> devices) {
                Intrinsics.checkNotNullParameter(devices, "devices");
                return new Scanning(devices);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Scanning) && Intrinsics.areEqual(this.zza, ((Scanning) other).zza);
            }

            public final List<DiscoveredDevice> getDevices() {
                return this.zza;
            }

            public int hashCode() {
                return this.zza.hashCode();
            }

            public String toString() {
                return zzb.zza(this.zza, "Scanning(devices=", (byte) 18);
            }
        }

        private Status() {
            throw null;
        }

        public /* synthetic */ Status(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public abstract ValueStream<Status> getStatus();

    public abstract boolean navigateBack();

    public abstract void selectDevice(DiscoveredDevice discoveredDevice);

    public abstract void startDiscovery();

    public abstract void startDiscovery(DiscoveryFilter discoveryFilter);

    public abstract void stopDiscovery();
}
