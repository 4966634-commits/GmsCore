package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.notification.parser.StandardStyle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfce implements StandardStyle {
    public static final zzfcd zza = new zzfcd(null);
    private final CharSequence zzb;

    public zzfce(CharSequence body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.zzb = body;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.StandardStyle
    public final CharSequence getBody() {
        return this.zzb;
    }
}
