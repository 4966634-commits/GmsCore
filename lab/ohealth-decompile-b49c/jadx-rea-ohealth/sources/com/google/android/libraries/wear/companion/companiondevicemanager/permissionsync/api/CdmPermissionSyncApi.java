package com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api;

import android.content.IntentSender;
import android.net.MacAddress;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.oplus.wearable.linkservice.sdk.Node;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0002\u0016\u0017J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH&J \u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/companiondevicemanager/permissionsync/api/CdmPermissionSyncApi;", "", "isApiAvailable", "", "()Z", "getAssociatedDeviceInfo", "", "Lcom/google/android/libraries/wear/companion/companiondevicemanager/permissionsync/api/CdmPermissionSyncApi$CdmAssociationInfo;", "buildPermissionTransferUserConsentIntent", "Landroid/content/IntentSender;", "associationId", "", "attachSystemDataTransport", "", "inputStream", "Ljava/io/InputStream;", "outputStream", "Ljava/io/OutputStream;", "startSystemDataTransfer", "resultReceiver", "Lcom/google/android/libraries/wear/companion/companiondevicemanager/permissionsync/api/CdmPermissionSyncApi$SystemDataTransferResultReceiver;", "detachSystemDataTransport", "CdmAssociationInfo", "SystemDataTransferResultReceiver", "java.com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api_api"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface CdmPermissionSyncApi {

    @PublicApi
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/google/android/libraries/wear/companion/companiondevicemanager/permissionsync/api/CdmPermissionSyncApi$CdmAssociationInfo;", "", "id", "", Node.ADDRESS, "Landroid/net/MacAddress;", "displayName", "", "<init>", "(ILandroid/net/MacAddress;Ljava/lang/String;)V", "getId", "()I", "getAddress", "()Landroid/net/MacAddress;", "getDisplayName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "toString", "java.com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api_api"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CdmAssociationInfo {

        /* renamed from: zza, reason: from toString */
        private final int id;

        /* renamed from: zzb, reason: from toString */
        private final MacAddress address;

        /* renamed from: zzc, reason: from toString */
        private final String displayName;

        public CdmAssociationInfo(int i, MacAddress macAddress, String str) {
            this.id = i;
            this.address = macAddress;
            this.displayName = str;
        }

        public static /* synthetic */ CdmAssociationInfo copy$default(CdmAssociationInfo cdmAssociationInfo, int i, MacAddress macAddress, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = cdmAssociationInfo.id;
            }
            if ((i2 & 2) != 0) {
                macAddress = cdmAssociationInfo.address;
            }
            if ((i2 & 4) != 0) {
                str = cdmAssociationInfo.displayName;
            }
            return cdmAssociationInfo.copy(i, macAddress, str);
        }

        /* renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final MacAddress getAddress() {
            return this.address;
        }

        /* renamed from: component3, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        public final CdmAssociationInfo copy(int id, MacAddress address, String displayName) {
            return new CdmAssociationInfo(id, address, displayName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CdmAssociationInfo)) {
                return false;
            }
            CdmAssociationInfo cdmAssociationInfo = (CdmAssociationInfo) other;
            return this.id == cdmAssociationInfo.id && Intrinsics.areEqual(this.address, cdmAssociationInfo.address) && Intrinsics.areEqual(this.displayName, cdmAssociationInfo.displayName);
        }

        public final MacAddress getAddress() {
            return this.address;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final int getId() {
            return this.id;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.id) * 31;
            MacAddress macAddress = this.address;
            int iHashCode2 = (iHashCode + (macAddress == null ? 0 : macAddress.hashCode())) * 31;
            String str = this.displayName;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            int i = this.id;
            int length = String.valueOf(i).length();
            MacAddress macAddress = this.address;
            int length2 = String.valueOf(macAddress).length();
            String str = this.displayName;
            StringBuilder sb = new StringBuilder(length + 32 + length2 + 14 + String.valueOf(str).length() + 1);
            sb.append("CdmAssociationInfo(id=");
            sb.append(i);
            sb.append(", address=");
            sb.append(macAddress);
            sb.append(", displayName=");
            sb.append(str);
            sb.append(")");
            return sb.toString();
        }

        public /* synthetic */ CdmAssociationInfo(int i, MacAddress macAddress, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, (i2 & 2) != 0 ? null : macAddress, (i2 & 4) != 0 ? null : str);
        }
    }

    @PublicApi
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J5\u0010\u0002\u001a\u00020\u00032$\u0010\u0004\u001a \u0012\u0004\u0012\u00020\u0003\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u0005j\f\u0012\b\u0012\u00060\u0006j\u0002`\u0007`\bH&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/companiondevicemanager/permissionsync/api/CdmPermissionSyncApi$SystemDataTransferResultReceiver;", "", "onCompletion", "", "result", "Lcom/google/android/libraries/wear/common/result/Result;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lcom/google/android/libraries/wear/common/result/SuccessOr;", "onCompletion-YJowjSg", "(Ljava/lang/Object;)V", "java.com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api_api"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface SystemDataTransferResultReceiver {
        /* renamed from: onCompletion-YJowjSg */
        void mo4793onCompletionYJowjSg(Object result);
    }

    void attachSystemDataTransport(int associationId, InputStream inputStream, OutputStream outputStream) throws IllegalStateException;

    IntentSender buildPermissionTransferUserConsentIntent(int associationId);

    void detachSystemDataTransport(int associationId) throws IllegalStateException;

    List<CdmAssociationInfo> getAssociatedDeviceInfo();

    boolean isApiAvailable();

    void startSystemDataTransfer(int associationId, SystemDataTransferResultReceiver resultReceiver) throws IllegalStateException;
}
