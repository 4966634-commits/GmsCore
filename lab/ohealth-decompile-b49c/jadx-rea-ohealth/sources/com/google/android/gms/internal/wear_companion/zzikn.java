package com.google.android.gms.internal.wear_companion;

import android.text.Html;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
final /* synthetic */ class zzikn implements Function1 {
    static final /* synthetic */ zzikn zza = new zzikn();

    private /* synthetic */ zzikn() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strEscapeHtml = Html.escapeHtml(it);
        Intrinsics.checkNotNullExpressionValue(strEscapeHtml, "escapeHtml(...)");
        return strEscapeHtml;
    }
}
