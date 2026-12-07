package com.google.android.libraries.wear.companion.accounts.internal;

import android.accounts.Account;
import com.google.android.libraries.wear.common.stream.ValueStream;

/* loaded from: classes4.dex */
public interface zzk {
    static /* synthetic */ ValueStream zzv(zzk zzkVar, boolean z, boolean z2, boolean z3, Account account, String str, boolean z4, boolean z5, String str2, int i, Object obj) {
        boolean z6 = z2 & ((i & 2) == 0);
        boolean z7 = z3 & ((i & 4) == 0);
        if ((i & 8) != 0) {
            account = null;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        return zzkVar.zzc(1 == ((z ? 1 : 0) & ((i & 1) ^ 1)), z6, z7, account, str, ((i & 32) == 0) & z4, false, (i & 128) == 0 ? str2 : null);
    }

    ValueStream zzc(boolean z, boolean z2, boolean z3, Account account, String str, boolean z4, boolean z5, String str2);

    void zzd(byte[] bArr);

    void zze();

    void zzf();
}
