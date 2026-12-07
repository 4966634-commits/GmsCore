package com.google.android.libraries.wear.companion.init.configuration;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@PublicApi
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/libraries/wear/companion/init/configuration/CdmConfiguration;", "", "cdmPermissionSyncApi", "Lcom/google/android/libraries/wear/companion/companiondevicemanager/permissionsync/api/CdmPermissionSyncApi;", "<init>", "(Lcom/google/android/libraries/wear/companion/companiondevicemanager/permissionsync/api/CdmPermissionSyncApi;)V", "getCdmPermissionSyncApi", "()Lcom/google/android/libraries/wear/companion/companiondevicemanager/permissionsync/api/CdmPermissionSyncApi;", "java.com.google.android.libraries.wear.companion.init.configuration_configuration"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CdmConfiguration {
    private final CdmPermissionSyncApi zza;

    /* JADX WARN: Multi-variable type inference failed */
    public CdmConfiguration() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: getCdmPermissionSyncApi, reason: from getter */
    public final CdmPermissionSyncApi getZza() {
        return this.zza;
    }

    public CdmConfiguration(CdmPermissionSyncApi cdmPermissionSyncApi) {
        this.zza = cdmPermissionSyncApi;
    }

    public /* synthetic */ CdmConfiguration(CdmPermissionSyncApi cdmPermissionSyncApi, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(1 == (i & 1) ? null : cdmPermissionSyncApi);
    }
}
