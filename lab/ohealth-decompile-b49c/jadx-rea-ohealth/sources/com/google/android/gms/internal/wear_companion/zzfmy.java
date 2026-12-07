package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.optin.permissions.PermissionApi;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzfmy implements PermissionApi {
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zza;
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zzb;
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zzc;
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zzd;
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zze;
    private final com.google.android.libraries.wear.companion.optin.permissions.zza zzf;
    private final AtomicBoolean zzg;
    private final CoroutineScope zzh;

    public zzfmy(com.google.android.libraries.wear.companion.optin.permissions.zza bluetoothPermissionManager, com.google.android.libraries.wear.companion.optin.permissions.zza calendarPermissionManager, com.google.android.libraries.wear.companion.optin.permissions.zza contactsPermissionManager, com.google.android.libraries.wear.companion.optin.permissions.zza locationPermissionManager, com.google.android.libraries.wear.companion.optin.permissions.zza phonePermissionManager, com.google.android.libraries.wear.companion.optin.permissions.zza smsPermissionManager, zzbmi mainCoroutineDispatcher) {
        Intrinsics.checkNotNullParameter(bluetoothPermissionManager, "bluetoothPermissionManager");
        Intrinsics.checkNotNullParameter(calendarPermissionManager, "calendarPermissionManager");
        Intrinsics.checkNotNullParameter(contactsPermissionManager, "contactsPermissionManager");
        Intrinsics.checkNotNullParameter(locationPermissionManager, "locationPermissionManager");
        Intrinsics.checkNotNullParameter(phonePermissionManager, "phonePermissionManager");
        Intrinsics.checkNotNullParameter(smsPermissionManager, "smsPermissionManager");
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        this.zza = bluetoothPermissionManager;
        this.zzb = calendarPermissionManager;
        this.zzc = contactsPermissionManager;
        this.zzd = locationPermissionManager;
        this.zze = phonePermissionManager;
        this.zzf = smsPermissionManager;
        this.zzg = new AtomicBoolean(false);
        this.zzh = CoroutineScopeKt.CoroutineScope(mainCoroutineDispatcher.zza());
    }

    private final com.google.android.libraries.wear.companion.optin.permissions.zza zzb(PermissionApi.PermissionType permissionType) {
        switch (zzfmw.zza[permissionType.ordinal()]) {
            case 1:
                return this.zza;
            case 2:
                return this.zzb;
            case 3:
                return this.zzc;
            case 4:
                return this.zzd;
            case 5:
                return this.zze;
            case 6:
                return this.zzf;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final SingleValueStream zzc(SingleValueStream singleValueStream) {
        if (this.zzg.getAndSet(true)) {
            throw new IllegalStateException("Permission request is already in progress");
        }
        zzbpe zzbpeVar = new zzbpe(null);
        BuildersKt__Builders_commonKt.launch$default(this.zzh, null, null, new zzfmx(singleValueStream, zzbpeVar, this, null), 3, null);
        return zzbpeVar.zzc();
    }

    @Override // com.google.android.libraries.wear.companion.optin.permissions.PermissionApi
    public final boolean isPermissionGranted(PermissionApi.PermissionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return zzb(type).zza();
    }

    @Override // com.google.android.libraries.wear.companion.optin.permissions.PermissionApi
    public final SingleValueStream<Boolean> requestPermission(PermissionApi.PermissionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return zzc(zzb(type).zzb());
    }

    @Override // com.google.android.libraries.wear.companion.optin.permissions.PermissionApi
    public final SingleValueStream<Boolean> requestPermissionBySystemSetting(PermissionApi.PermissionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return zzc(zzb(type).zzd());
    }

    @Override // com.google.android.libraries.wear.companion.optin.permissions.PermissionApi
    public final SingleValueStream<Boolean> willPermissionDialogPopUp(PermissionApi.PermissionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return zzc(zzb(type).zzc());
    }
}
