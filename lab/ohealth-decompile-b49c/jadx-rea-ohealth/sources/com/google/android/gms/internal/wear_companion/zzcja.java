package com.google.android.gms.internal.wear_companion;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcja extends Exception {
    public zzcja(int i, Exception cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 35);
        sb.append("Unable to send message after ");
        sb.append(i);
        sb.append(" tries");
        super(sb.toString(), cause);
    }
}
