package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi;
import kotlin.Result;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes3.dex */
final class zzctn implements CdmPermissionSyncApi.SystemDataTransferResultReceiver {
    final /* synthetic */ CancellableContinuation zza;

    public zzctn(CancellableContinuation cancellableContinuation) {
        this.zza = cancellableContinuation;
    }

    @Override // com.google.android.libraries.wear.companion.companiondevicemanager.permissionsync.api.CdmPermissionSyncApi.SystemDataTransferResultReceiver
    /* renamed from: onCompletion-YJowjSg, reason: not valid java name */
    public final void mo4793onCompletionYJowjSg(Object obj) {
        this.zza.resumeWith(Result.m4889constructorimpl(com.google.android.libraries.wear.common.result.Result.m4794boximpl(obj)));
    }
}
