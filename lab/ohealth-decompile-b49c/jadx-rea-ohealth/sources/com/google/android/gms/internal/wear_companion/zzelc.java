package com.google.android.gms.internal.wear_companion;

import android.media.session.MediaSession;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzelc {
    private zzelc() {
        throw null;
    }

    public final zzeld zza(MediaSession.Token legacyToken) {
        Intrinsics.checkNotNullParameter(legacyToken, "legacyToken");
        return new zzeld(legacyToken.toString(), null);
    }

    public /* synthetic */ zzelc(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
