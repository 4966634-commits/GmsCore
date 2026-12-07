package com.google.android.libraries.wear.companion.companiondevicemanager.internal;

import android.annotation.TargetApi;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.discoveryfilter.DiscoveryFilter;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public interface CdmAssociationManager {

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/companiondevicemanager/internal/CdmAssociationManager$WatchPairingStatus;", "", "<init>", "()V", "toString", "", "NotPaired", "Paired", "Lcom/google/android/libraries/wear/companion/companiondevicemanager/internal/CdmAssociationManager$WatchPairingStatus$NotPaired;", "Lcom/google/android/libraries/wear/companion/companiondevicemanager/internal/CdmAssociationManager$WatchPairingStatus$Paired;", "java.com.google.android.libraries.wear.companion.companiondevicemanager.internal_internal"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class WatchPairingStatus {
        private WatchPairingStatus() {
            throw null;
        }

        public String toString() {
            String simpleName = getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }

        public /* synthetic */ WatchPairingStatus(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    SingleValueStream zza(String str, boolean z, ConnectionType connectionType);

    SingleValueStream zzb(DiscoveryFilter discoveryFilter, boolean z, ConnectionType connectionType);

    SingleValueStream zzc(String str);

    boolean zzd(String str);

    boolean zze();

    List zzf();

    @TargetApi(31)
    void zzg(String str, boolean z);

    Object zzh(Continuation continuation);
}
