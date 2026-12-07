package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgid extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgid(String str) {
        super("StepCompletionProvider already invalidated");
        Intrinsics.checkNotNullParameter("StepCompletionProvider already invalidated", "message");
    }
}
