package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.notification.parser.BigPictureImage;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureStyle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfar implements BigPictureStyle {
    public static final zzfaq zza = new zzfaq(null);
    private final BigPictureImage zzb;
    private final CharSequence zzc;
    private final CharSequence zzd;
    private final CharSequence zze;

    public zzfar(BigPictureImage bigPicture, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        Intrinsics.checkNotNullParameter(bigPicture, "bigPicture");
        this.zzb = bigPicture;
        this.zzc = charSequence;
        this.zzd = charSequence2;
        this.zze = charSequence3;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.BigPictureStyle
    public final BigPictureImage getBigPicture() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.BigPictureStyle
    public final CharSequence getBigTitle() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.BigPictureStyle
    public final CharSequence getBody() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.BigPictureStyle
    public final CharSequence getSummary() {
        return this.zze;
    }
}
