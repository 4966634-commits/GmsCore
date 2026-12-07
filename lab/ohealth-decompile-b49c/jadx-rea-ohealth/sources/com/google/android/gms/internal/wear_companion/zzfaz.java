package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.notification.parser.InboxStyle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfaz implements InboxStyle {
    public static final zzfay zza = new zzfay(null);
    private final List zzb;
    private final CharSequence zzc;
    private final CharSequence zzd;

    public zzfaz(List texts, CharSequence charSequence, CharSequence charSequence2) {
        Intrinsics.checkNotNullParameter(texts, "texts");
        this.zzb = texts;
        this.zzc = charSequence;
        this.zzd = charSequence2;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.InboxStyle
    public final CharSequence getBigTitle() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.InboxStyle
    public final CharSequence getBody() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.notification.parser.InboxStyle
    public final List<CharSequence> getTexts() {
        return this.zzb;
    }
}
