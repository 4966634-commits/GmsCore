package com.google.android.gms.internal.wear_companion;

import android.os.OutcomeReceiver;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzctg implements OutcomeReceiver {
    final /* synthetic */ CdmPermissionSyncApi.SystemDataTransferResultReceiver zza;

    public zzctg(CdmPermissionSyncApi.SystemDataTransferResultReceiver systemDataTransferResultReceiver) {
        this.zza = systemDataTransferResultReceiver;
    }

    public final /* synthetic */ void onError(Throwable th) {
        Exception exception = (Exception) th;
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.zza.mo4793onCompletionYJowjSg(Result.INSTANCE.createFailure(exception));
    }

    public final /* synthetic */ void onResult(Object obj) {
        this.zza.mo4793onCompletionYJowjSg(Unit.INSTANCE);
    }
}
