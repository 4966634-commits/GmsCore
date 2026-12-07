package com.google.android.gms.internal.wear_companion;

import android.content.Context;
import android.content.Intent;
import com.google.android.libraries.wear.common.result.Result;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzcjm {
    private zzcjm() {
        throw null;
    }

    public final Object zza(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            context.startService(intent);
            return Unit.INSTANCE;
        } catch (IllegalStateException e) {
            Result.Companion companion = Result.INSTANCE;
            new StringBuilder(intent.toString().length() + 25);
            intent.toString();
            return companion.createFailure(new IllegalStateException("Failed to start service: ".concat(intent.toString()), e));
        } catch (SecurityException e2) {
            Result.Companion companion2 = Result.INSTANCE;
            new StringBuilder(intent.toString().length() + 25);
            intent.toString();
            return companion2.createFailure(new IllegalStateException("Failed to start service: ".concat(intent.toString()), e2));
        }
    }

    public /* synthetic */ zzcjm(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
