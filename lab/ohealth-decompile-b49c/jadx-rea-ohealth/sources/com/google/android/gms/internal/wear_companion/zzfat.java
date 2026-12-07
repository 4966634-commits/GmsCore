package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.notification.parser.BigTextStyle;

/* loaded from: classes3.dex */
public final class zzfat implements BigTextStyle {
    public static final zzfas zza = new zzfas(null);
    private final CharSequence zzb;
    private final CharSequence zzc;
    private final CharSequence zzd;

    public zzfat(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        this.zzb = charSequence;
        this.zzc = charSequence2;
        this.zzd = charSequence3;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.BigTextStyle
    public final CharSequence getBigText() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.BigTextStyle
    public final CharSequence getBigTitle() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.BigTextStyle
    public final CharSequence getBody() {
        return this.zzc;
    }
}
