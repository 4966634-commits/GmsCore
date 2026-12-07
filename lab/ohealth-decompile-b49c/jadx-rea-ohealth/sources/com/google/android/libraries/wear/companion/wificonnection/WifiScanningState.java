package com.google.android.libraries.wear.companion.wificonnection;

import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState;", "", "<init>", "()V", "NotScanning", "Scanning", "Failure", "ScanComplete", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState$Failure;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState$NotScanning;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState$ScanComplete;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState$Scanning;", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class WifiScanningState {

    @PublicApi
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState$Failure;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState;", "failureReason", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningFailureReason;", "<init>", "(Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningFailureReason;)V", "getFailureReason", "()Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningFailureReason;", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Failure extends WifiScanningState {
        private final WifiScanningFailureReason zza;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(WifiScanningFailureReason failureReason) {
            super(null);
            Intrinsics.checkNotNullParameter(failureReason, "failureReason");
            this.zza = failureReason;
        }

        /* renamed from: getFailureReason, reason: from getter */
        public final WifiScanningFailureReason getZza() {
            return this.zza;
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState$NotScanning;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NotScanning extends WifiScanningState {
        public static final NotScanning INSTANCE = new NotScanning();

        private NotScanning() {
            super(null);
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState$ScanComplete;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState;", "wifiNetworks", "", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiNetworkListingInfo;", "<init>", "(Ljava/util/List;)V", "getWifiNetworks", "()Ljava/util/List;", "component1", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "", "toString", "", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ScanComplete extends WifiScanningState {

        /* renamed from: zza, reason: from toString */
        private final List wifiNetworks;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ScanComplete(List<WifiNetworkListingInfo> wifiNetworks) {
            super(null);
            Intrinsics.checkNotNullParameter(wifiNetworks, "wifiNetworks");
            this.wifiNetworks = wifiNetworks;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ScanComplete copy$default(ScanComplete scanComplete, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = scanComplete.wifiNetworks;
            }
            return scanComplete.copy(list);
        }

        public final List<WifiNetworkListingInfo> component1() {
            return this.wifiNetworks;
        }

        public final ScanComplete copy(List<WifiNetworkListingInfo> wifiNetworks) {
            Intrinsics.checkNotNullParameter(wifiNetworks, "wifiNetworks");
            return new ScanComplete(wifiNetworks);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ScanComplete) && Intrinsics.areEqual(this.wifiNetworks, ((ScanComplete) other).wifiNetworks);
        }

        public final List<WifiNetworkListingInfo> getWifiNetworks() {
            return this.wifiNetworks;
        }

        public int hashCode() {
            return this.wifiNetworks.hashCode();
        }

        public String toString() {
            List list = this.wifiNetworks;
            StringBuilder sb = new StringBuilder(String.valueOf(list).length() + 27);
            sb.append("ScanComplete(wifiNetworks=");
            sb.append(list);
            sb.append(")");
            return sb.toString();
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState$Scanning;", "Lcom/google/android/libraries/wear/companion/wificonnection/WifiScanningState;", "<init>", "()V", "java.com.google.android.libraries.wear.companion.wificonnection_wificonnection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Scanning extends WifiScanningState {
        public static final Scanning INSTANCE = new Scanning();

        private Scanning() {
            super(null);
        }
    }

    private WifiScanningState() {
        throw null;
    }

    public /* synthetic */ WifiScanningState(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
