package com.google.android.libraries.wear.companion.companiondevicemanager;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.watch.Watch;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

@PublicApi
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u000fJ\b\u0010\u0002\u001a\u00020\u0003H'J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003H&J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u000eH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/companiondevicemanager/CompanionDeviceManagerApi;", "", "isAvailable", "", "associate", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "Lcom/google/android/libraries/wear/companion/companiondevicemanager/CompanionDeviceManagerApi$AssociationStatus;", "watch", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "enableDeviceProfile", "dissociate", "isAssociated", "hasAssociation", "getAssociationCount", "", "AssociationStatus", "java.com.google.android.libraries.wear.companion.companiondevicemanager_companiondevicemanager"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface CompanionDeviceManagerApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/companiondevicemanager/CompanionDeviceManagerApi$AssociationStatus;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCEEDED", "FAILED", "USER_DENIED", "CDM_NOT_AVAILABLE", "CDM_ASSOCIATE_CANCELED", "CDM_DISCOVERY_TIMEOUT", "java.com.google.android.libraries.wear.companion.companiondevicemanager_companiondevicemanager"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class AssociationStatus {
        public static final AssociationStatus CDM_ASSOCIATE_CANCELED;
        public static final AssociationStatus CDM_DISCOVERY_TIMEOUT;
        public static final AssociationStatus CDM_NOT_AVAILABLE;
        public static final AssociationStatus FAILED;
        public static final AssociationStatus SUCCEEDED;
        public static final AssociationStatus USER_DENIED;
        private static final /* synthetic */ AssociationStatus[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            AssociationStatus associationStatus = new AssociationStatus("SUCCEEDED", 0);
            SUCCEEDED = associationStatus;
            AssociationStatus associationStatus2 = new AssociationStatus("FAILED", 1);
            FAILED = associationStatus2;
            AssociationStatus associationStatus3 = new AssociationStatus("USER_DENIED", 2);
            USER_DENIED = associationStatus3;
            AssociationStatus associationStatus4 = new AssociationStatus("CDM_NOT_AVAILABLE", 3);
            CDM_NOT_AVAILABLE = associationStatus4;
            AssociationStatus associationStatus5 = new AssociationStatus("CDM_ASSOCIATE_CANCELED", 4);
            CDM_ASSOCIATE_CANCELED = associationStatus5;
            AssociationStatus associationStatus6 = new AssociationStatus("CDM_DISCOVERY_TIMEOUT", 5);
            CDM_DISCOVERY_TIMEOUT = associationStatus6;
            AssociationStatus[] associationStatusArr = {associationStatus, associationStatus2, associationStatus3, associationStatus4, associationStatus5, associationStatus6};
            zza = associationStatusArr;
            zzb = EnumEntriesKt.enumEntries(associationStatusArr);
        }

        private AssociationStatus(String str, int i) {
        }

        public static EnumEntries<AssociationStatus> getEntries() {
            return zzb;
        }

        public static AssociationStatus valueOf(String str) {
            return (AssociationStatus) Enum.valueOf(AssociationStatus.class, str);
        }

        public static AssociationStatus[] values() {
            return (AssociationStatus[]) zza.clone();
        }
    }

    default SingleValueStream<AssociationStatus> associate(Watch watch) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        return associate(watch, true);
    }

    SingleValueStream<AssociationStatus> associate(Watch watch, boolean enableDeviceProfile);

    SingleValueStream<AssociationStatus> dissociate(Watch watch);

    int getAssociationCount();

    boolean hasAssociation();

    boolean isAssociated(Watch watch);

    @Deprecated(message = "Always returns true as minimum SDK is now O.")
    boolean isAvailable();
}
