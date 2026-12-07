package com.google.android.libraries.wear.companion.optin.permissions;

import androidx.health.connect.client.records.metadata.DeviceTypes;
import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001:\u0001\nJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/optin/permissions/PermissionApi;", "", "isPermissionGranted", "", "type", "Lcom/google/android/libraries/wear/companion/optin/permissions/PermissionApi$PermissionType;", "requestPermission", "Lcom/google/android/libraries/wear/common/stream/SingleValueStream;", "willPermissionDialogPopUp", "requestPermissionBySystemSetting", "PermissionType", "java.com.google.android.libraries.wear.companion.optin.permissions_permissions"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface PermissionApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/optin/permissions/PermissionApi$PermissionType;", "", "<init>", "(Ljava/lang/String;I)V", "BLUETOOTH", "CALENDAR", "CONTACTS", "LOCATION", DeviceTypes.PHONE, "SMS", "java.com.google.android.libraries.wear.companion.optin.permissions_permissions"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class PermissionType {
        public static final PermissionType BLUETOOTH;
        public static final PermissionType CALENDAR;
        public static final PermissionType CONTACTS;
        public static final PermissionType LOCATION;
        public static final PermissionType PHONE;
        public static final PermissionType SMS;
        private static final /* synthetic */ PermissionType[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            PermissionType permissionType = new PermissionType("BLUETOOTH", 0);
            BLUETOOTH = permissionType;
            PermissionType permissionType2 = new PermissionType("CALENDAR", 1);
            CALENDAR = permissionType2;
            PermissionType permissionType3 = new PermissionType("CONTACTS", 2);
            CONTACTS = permissionType3;
            PermissionType permissionType4 = new PermissionType("LOCATION", 3);
            LOCATION = permissionType4;
            PermissionType permissionType5 = new PermissionType(DeviceTypes.PHONE, 4);
            PHONE = permissionType5;
            PermissionType permissionType6 = new PermissionType("SMS", 5);
            SMS = permissionType6;
            PermissionType[] permissionTypeArr = {permissionType, permissionType2, permissionType3, permissionType4, permissionType5, permissionType6};
            zza = permissionTypeArr;
            zzb = EnumEntriesKt.enumEntries(permissionTypeArr);
        }

        private PermissionType(String str, int i) {
        }

        public static EnumEntries<PermissionType> getEntries() {
            return zzb;
        }

        public static PermissionType valueOf(String str) {
            return (PermissionType) Enum.valueOf(PermissionType.class, str);
        }

        public static PermissionType[] values() {
            return (PermissionType[]) zza.clone();
        }
    }

    boolean isPermissionGranted(PermissionType type);

    SingleValueStream<Boolean> requestPermission(PermissionType type);

    SingleValueStream<Boolean> requestPermissionBySystemSetting(PermissionType type);

    SingleValueStream<Boolean> willPermissionDialogPopUp(PermissionType type);
}
