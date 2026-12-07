package com.oplus.aiunit.vision;

import android.accounts.Account;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public final class oos implements p2h {
    public final Status i;
    public final Account j;

    public oos(Status status, Account account) {
        this.i = status;
        this.j = account;
    }

    @Override // com.oplus.aiunit.vision.p2h
    public final Status getStatus() {
        return this.i;
    }
}
