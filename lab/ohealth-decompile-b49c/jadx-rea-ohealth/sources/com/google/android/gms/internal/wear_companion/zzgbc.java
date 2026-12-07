package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzgbc implements Function1 {
    public static final zzgbc zza = new zzgbc();

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        NotificationMuteState state = (NotificationMuteState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        zzgaw zzgawVar = state instanceof zzgaw ? (zzgaw) state : null;
        if (zzgawVar != null) {
            return zzgawVar.zza();
        }
        return null;
    }
}
