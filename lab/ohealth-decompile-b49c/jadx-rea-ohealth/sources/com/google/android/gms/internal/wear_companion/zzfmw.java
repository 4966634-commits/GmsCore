package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.optin.permissions.PermissionApi;

/* loaded from: classes3.dex */
public final /* synthetic */ class zzfmw {
    public static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[PermissionApi.PermissionType.values().length];
        try {
            iArr[PermissionApi.PermissionType.BLUETOOTH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PermissionApi.PermissionType.CALENDAR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PermissionApi.PermissionType.CONTACTS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[PermissionApi.PermissionType.LOCATION.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[PermissionApi.PermissionType.PHONE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[PermissionApi.PermissionType.SMS.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        zza = iArr;
    }
}
