package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* loaded from: classes3.dex */
public class sta {

    @NonNull
    public final vta i;

    public sta(@NonNull vta vtaVar) {
        this.i = vtaVar;
    }

    @NonNull
    public static vta c(@NonNull Activity activity) {
        return d(new rta(activity));
    }

    @NonNull
    public static vta d(@NonNull rta rtaVar) {
        if (rtaVar.a()) {
            return com.google.android.gms.common.api.internal.zzd.g0(rtaVar.d());
        }
        if (rtaVar.b()) {
            return com.google.android.gms.common.api.internal.zza.a(rtaVar.c());
        }
        throw new IllegalArgumentException("Can't get fragment for unexpected activity.");
    }

    @MainThread
    public void a(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
    }

    @NonNull
    public Activity b() {
        Activity activityA = this.i.A();
        ise.l(activityA);
        return activityA;
    }

    @MainThread
    public void e(int i, int i2, @Nullable Intent intent) {
    }

    @MainThread
    public void f(@Nullable Bundle bundle) {
    }

    @MainThread
    public void g() {
    }

    @MainThread
    public void h() {
    }

    @MainThread
    public void i(@NonNull Bundle bundle) {
    }

    @MainThread
    public void j() {
    }

    @MainThread
    public void k() {
    }
}
