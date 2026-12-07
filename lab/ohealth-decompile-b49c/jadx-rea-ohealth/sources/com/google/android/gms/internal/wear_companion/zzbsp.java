package com.google.android.gms.internal.wear_companion;

import android.accounts.AccountManager;
import android.content.Context;
import com.platform.account.webview.constant.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbsp implements zzjsm {
    private final zzjss zza;

    private zzbsp(zzjss zzjssVar) {
        this.zza = zzjssVar;
    }

    public static zzbsp zzc(zzjss zzjssVar) {
        return new zzbsp(zzjssVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final AccountManager zzb() {
        Context context = (Context) this.zza.zzb();
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService(Constants.PRODUCT);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.accounts.AccountManager");
        AccountManager accountManager = (AccountManager) systemService;
        zzjsr.zzb(accountManager);
        return accountManager;
    }
}
