package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.remoteevent.RemoteEventHandler;
import com.google.android.libraries.wear.companion.remoteevent.RemoteEventResponse;
import com.google.android.libraries.wear.companion.remoteevent.RemoteEventResponseFailureCode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfxc implements RemoteEventHandler {
    private final zzbla zza;

    public zzfxc(zzbla messageClientSender) {
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        this.zza = messageClientSender;
    }

    @Override // com.google.android.libraries.wear.companion.remoteevent.RemoteEventHandler
    public final void sendResponse(String sourceNodeId, RemoteEventResponse eventResponse) {
        zzaew zzaewVar;
        byte[] bArrZzah;
        Intrinsics.checkNotNullParameter(sourceNodeId, "sourceNodeId");
        Intrinsics.checkNotNullParameter(eventResponse, "eventResponse");
        if (eventResponse.isSuccess()) {
            zzafh zzafhVarZza = zzafh.zza.zza(zzaff.zza());
            zzafhVarZza.zzb(eventResponse.getEventId());
            zzafhVarZza.zzc(true);
            bArrZzah = zzafhVarZza.zza().zzah();
            Intrinsics.checkNotNull(bArrZzah);
        } else {
            zzaew[] zzaewVarArrValues = zzaew.values();
            int length = zzaewVarArrValues.length;
            int i = 0;
            while (true) {
                zzaewVar = null;
                if (i >= length) {
                    break;
                }
                zzaew zzaewVar2 = zzaewVarArrValues[i];
                String strName = zzaewVar2.name();
                RemoteEventResponseFailureCode failureCode = eventResponse.getFailureCode();
                if (Intrinsics.areEqual(strName, failureCode != null ? failureCode.name() : null)) {
                    zzaewVar = zzaewVar2;
                    break;
                }
                i++;
            }
            zzafh zzafhVarZza2 = zzafh.zza.zza(zzaff.zza());
            zzafhVarZza2.zzb(eventResponse.getEventId());
            zzafhVarZza2.zzc(false);
            if (zzaewVar == null) {
                zzaewVar = zzaew.RESPONSE_FAILURE;
            }
            zzafhVarZza2.zzd(zzaewVar);
            String failureMessage = eventResponse.getFailureMessage();
            if (failureMessage == null) {
                failureMessage = "";
            }
            zzafhVarZza2.zze(failureMessage);
            bArrZzah = zzafhVarZza2.zza().zzah();
            Intrinsics.checkNotNull(bArrZzah);
        }
        byte[] bArr = bArrZzah;
        zzbla zzblaVar = this.zza;
        String strZza = zzafn.zzc.zza();
        Intrinsics.checkNotNullExpressionValue(strZza, "getPath(...)");
        zzbla.zzb(zzblaVar, sourceNodeId, strZza, bArr, null, 8, null);
    }
}
