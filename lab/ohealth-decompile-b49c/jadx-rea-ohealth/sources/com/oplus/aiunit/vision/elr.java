package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public final class elr implements p2h {
    public final Status i;

    @Nullable
    public final Credential j;

    public elr(Status status, @Nullable Credential credential) {
        this.i = status;
        this.j = credential;
    }

    public static elr a(Status status) {
        return new elr(status, null);
    }

    @Override // com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.i;
    }
}
