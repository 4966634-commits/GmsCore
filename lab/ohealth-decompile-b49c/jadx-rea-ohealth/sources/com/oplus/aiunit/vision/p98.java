package com.oplus.aiunit.vision;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.api.a;
import com.google.android.gms.location.LocationRequest;

/* loaded from: classes3.dex */
public interface p98 extends com.google.android.gms.common.api.d<a.d.c> {
    @NonNull
    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    nkm<Void> c(@NonNull LocationRequest locationRequest, @NonNull nza nzaVar, @Nullable Looper looper);

    @NonNull
    nkm<Void> f(@NonNull nza nzaVar);
}
