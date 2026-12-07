package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
final class zzewv {
    private zzewv() {
        throw null;
    }

    public final boolean zza(String mime) {
        Intrinsics.checkNotNullParameter(mime, "mime");
        return StringsKt.startsWith$default(mime, "image/", false, 2, (Object) null);
    }

    public /* synthetic */ zzewv(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
