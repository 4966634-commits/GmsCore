package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.notification.parser.BigPictureImage;
import com.google.android.libraries.wear.companion.notification.parser.CustomStyle;

/* loaded from: classes3.dex */
public final class zzfav implements CustomStyle {
    public static final zzfau zza = new zzfau(null);
    private final CharSequence zzb;
    private final CharSequence zzc;
    private final BigPictureImage zzd;

    public zzfav(CharSequence charSequence, CharSequence charSequence2, BigPictureImage bigPictureImage) {
        this.zzb = charSequence;
        this.zzc = charSequence2;
        this.zzd = bigPictureImage;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.CustomStyle
    public final CharSequence getBody() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.CustomStyle
    public final BigPictureImage getImage() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.CustomStyle
    public final CharSequence getTitle() {
        return this.zzb;
    }
}
