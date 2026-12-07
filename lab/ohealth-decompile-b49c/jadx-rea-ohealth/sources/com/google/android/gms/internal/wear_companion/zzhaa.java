package com.google.android.gms.internal.wear_companion;

import android.accounts.Account;
import com.google.android.libraries.wear.companion.accounts.TransferredAccount;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzhaa {
    public static final String zza(zzgzz zzgzzVar) {
        Account account;
        Intrinsics.checkNotNullParameter(zzgzzVar, "<this>");
        TransferredAccount transferredAccount = (TransferredAccount) CollectionsKt.firstOrNull(zzgzzVar.zzl());
        if (transferredAccount == null || (account = transferredAccount.getAccount()) == null) {
            return null;
        }
        return account.name;
    }
}
