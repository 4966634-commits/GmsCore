package com.google.android.gms.internal.auth;

import android.accounts.Account;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.d2s;
import com.oplus.aiunit.vision.esr;
import com.oplus.aiunit.vision.oos;

/* loaded from: classes3.dex */
final class zzk extends zzn {
    private final /* synthetic */ d2s zzaf;

    public zzk(d2s d2sVar) {
    }

    @Override // com.google.android.gms.internal.auth.zzn, com.google.android.gms.auth.account.zza
    public final void zzc(Account account) {
        new oos(account != null ? Status.RESULT_SUCCESS : esr.a, account);
        throw null;
    }
}
