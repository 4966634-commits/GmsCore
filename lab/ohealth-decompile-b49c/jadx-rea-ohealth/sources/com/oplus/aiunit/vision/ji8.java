package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public class ji8 implements p2h {
    public Status i;

    @Nullable
    public GoogleSignInAccount j;

    public ji8(@Nullable GoogleSignInAccount googleSignInAccount, @NonNull Status status) {
        this.j = googleSignInAccount;
        this.i = status;
    }

    @Nullable
    public GoogleSignInAccount a() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.p2h
    @NonNull
    public Status getStatus() {
        return this.i;
    }
}
