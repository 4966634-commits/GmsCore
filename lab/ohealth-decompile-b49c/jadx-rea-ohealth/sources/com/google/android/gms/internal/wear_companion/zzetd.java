package com.google.android.gms.internal.wear_companion;

import android.text.Html;
import android.text.Spanned;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzetd {
    public static final zzetd zza = new zzetd();

    private zzetd() {
    }

    public final String zza(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (!(charSequence instanceof Spanned)) {
            return charSequence instanceof String ? CollectionsKt.joinToString$default(StringsKt.lines(charSequence), "<br>", null, null, 0, null, zzesy.zza, 30, null) : charSequence.toString();
        }
        try {
            String html = Html.toHtml((Spanned) charSequence);
            Intrinsics.checkNotNull(html);
            return html;
        } catch (NullPointerException unused) {
            return CollectionsKt.joinToString$default(StringsKt.lines(charSequence), "<br>", null, null, 0, null, zzetb.zza, 30, null);
        }
    }

    public final zzetc zzb(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (!(charSequence instanceof Spanned)) {
            return new zzetc(CollectionsKt.joinToString$default(StringsKt.lines(charSequence), "<br>", null, null, 0, null, zzeta.zza, 30, null), charSequence.toString());
        }
        try {
            String html = Html.toHtml((Spanned) charSequence);
            Intrinsics.checkNotNullExpressionValue(html, "toHtml(...)");
            return new zzetc(html, null);
        } catch (NullPointerException unused) {
            return new zzetc(CollectionsKt.joinToString$default(StringsKt.lines(charSequence), "<br>", null, null, 0, null, zzesz.zza, 30, null), charSequence.toString());
        }
    }

    public final CharSequence zzc(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Spanned spannedFromHtml = Html.fromHtml(str);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        return StringsKt.trimEnd(spannedFromHtml);
    }
}
