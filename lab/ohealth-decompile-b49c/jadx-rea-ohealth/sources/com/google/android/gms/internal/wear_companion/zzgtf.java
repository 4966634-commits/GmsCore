package com.google.android.gms.internal.wear_companion;

import androidx.activity.result.ActivityResult;
import java.util.Objects;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
final class zzgtf implements Function0 {
    final /* synthetic */ ActivityResult zza;

    public zzgtf(ActivityResult activityResult) {
        this.zza = activityResult;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        ActivityResult activityResult = this.zza;
        new StringBuilder(String.valueOf(activityResult).length() + 60);
        Objects.toString(activityResult);
        return "Got result back from permission sync user consent activity: ".concat(String.valueOf(activityResult));
    }
}
