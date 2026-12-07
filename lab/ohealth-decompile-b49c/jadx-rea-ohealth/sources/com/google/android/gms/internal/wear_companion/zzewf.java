package com.google.android.gms.internal.wear_companion;

import android.text.SpannableStringBuilder;
import com.google.android.libraries.wear.companion.notification.parser.BigPictureImage;
import com.google.android.libraries.wear.companion.notification.parser.CustomStyle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final class zzewf {
    private CharSequence zza;
    private BigPictureImage zzb;
    private final SpannableStringBuilder zzc = new SpannableStringBuilder();
    private boolean zzd = true;

    private final void zzd(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = this.zzc;
        if (spannableStringBuilder.length() > 0) {
            spannableStringBuilder.append((CharSequence) "\n");
        }
        spannableStringBuilder.append(charSequence);
    }

    public final CustomStyle zza() {
        SpannableStringBuilder spannableStringBuilder = this.zzc;
        CharSequence charSequence = this.zza;
        if (spannableStringBuilder.length() == 0) {
            spannableStringBuilder = null;
        }
        return new zzfav(charSequence, spannableStringBuilder, this.zzb);
    }

    public final void zzb(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return;
        }
        if (!this.zzd) {
            zzd(text);
            return;
        }
        if (text.length() < 40) {
            this.zza = text;
        } else {
            zzd(text);
        }
        this.zzd = false;
    }

    public final void zzc(BigPictureImage bigPictureImage) {
        Intrinsics.checkNotNullParameter(bigPictureImage, "bigPictureImage");
        this.zzb = bigPictureImage;
    }
}
