package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.GuardedBy;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.accounts.AccountsTransferResult;
import com.google.android.libraries.wear.companion.accounts.GetAccountsError;
import com.google.android.libraries.wear.companion.accounts.GoogleAccount;
import com.google.android.libraries.wear.companion.accounts.GoogleAccountsModel;
import com.google.android.libraries.wear.companion.accounts.RemoveAccountsError;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzbrn implements GoogleAccountsModel {
    public com.google.android.libraries.wear.companion.accounts.internal.zzc zza;
    public com.google.android.libraries.wear.companion.accounts.internal.zzd zzb;
    public com.google.android.libraries.wear.companion.accounts.internal.zzf zzc;
    public zzbmi zzd;
    private final String zze;
    private final String[] zzf;
    private final Object zzg;

    @GuardedBy("transferResultLock")
    private zzbpe zzh;

    public zzbrn(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        this.zze = nodeId;
        zzbnf zzbnfVar = zzbng.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 2);
        sb.append("[");
        sb.append(nodeId);
        sb.append("]");
        this.zzf = zzbnfVar.zza("GoogleAccountsModel", sb.toString());
        this.zzg = new Object();
    }

    @Override // com.google.android.libraries.wear.companion.accounts.GoogleAccountsModel
    public final void abortTransfer() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzd().zza()), null, null, new zzbrl(this, null), 3, null);
    }

    @Override // com.google.android.libraries.wear.companion.accounts.GoogleAccountsModel
    public final ValueStream<Result<List<GoogleAccount>, GetAccountsError>> getGoogleAccounts() {
        String[] strArr = this.zzf;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("getting Google Accounts", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return zzb().zzc();
    }

    @Override // com.google.android.libraries.wear.companion.accounts.GoogleAccountsModel
    public final SingleValueStream<Result<Unit, RemoveAccountsError>> removeAccounts(List<GoogleAccount> accounts) {
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        String[] strArr = this.zzf;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(accounts).length() + 19);
            Objects.toString(accounts);
            for (String str : StringsKt.chunked("removing accounts: ".concat(String.valueOf(accounts)), length)) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return zzc().zzd(this.zze, accounts);
    }

    @Override // com.google.android.libraries.wear.companion.accounts.GoogleAccountsModel
    public final SingleValueStream<Result<Unit, RemoveAccountsError>> removeAllAccounts() {
        String[] strArr = this.zzf;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("removing accounts: all", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return zzc().zze(this.zze);
    }

    @Override // com.google.android.libraries.wear.companion.accounts.GoogleAccountsModel
    public final SingleValueStream<AccountsTransferResult> transferGoogleAccounts() {
        SingleValueStream<AccountsTransferResult> singleValueStreamZzc;
        synchronized (this.zzg) {
            if (this.zzh != null) {
                throw new IllegalStateException("Accounts transfer already in progress");
            }
            zzbpe zzbpeVar = new zzbpe(null);
            this.zzh = zzbpeVar;
            Intrinsics.checkNotNull(zzbpeVar);
            singleValueStreamZzc = zzbpeVar.zzc();
            Unit unit = Unit.INSTANCE;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(zzd().zza()), null, null, new zzbrm(this, false, null, null), 3, null);
        return singleValueStreamZzc;
    }

    public final com.google.android.libraries.wear.companion.accounts.internal.zzc zza() {
        com.google.android.libraries.wear.companion.accounts.internal.zzc zzcVar = this.zza;
        if (zzcVar != null) {
            return zzcVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accountsTransferController");
        return null;
    }

    public final com.google.android.libraries.wear.companion.accounts.internal.zzd zzb() {
        com.google.android.libraries.wear.companion.accounts.internal.zzd zzdVar = this.zzb;
        if (zzdVar != null) {
            return zzdVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("getAccountsController");
        return null;
    }

    public final com.google.android.libraries.wear.companion.accounts.internal.zzf zzc() {
        com.google.android.libraries.wear.companion.accounts.internal.zzf zzfVar = this.zzc;
        if (zzfVar != null) {
            return zzfVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("removeAccountsController");
        return null;
    }

    public final zzbmi zzd() {
        zzbmi zzbmiVar = this.zzd;
        if (zzbmiVar != null) {
            return zzbmiVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mainCoroutineDispatcher");
        return null;
    }

    public final void zze() {
        zzdss zzdssVar;
        zzdsu zzdsuVar = zzdsu.zza;
        zzdsuVar.zzc();
        zzjxg zzjxgVar = (zzjxg) zzdsuVar.zza().zzH().get(zzbrn.class);
        if (zzjxgVar == null || (zzdssVar = (zzdss) zzjxgVar.zzb()) == null) {
            throw new IllegalArgumentException("Invalid type");
        }
        Intrinsics.checkNotNull(zzdssVar, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.inject.injector.ClassInjector<T of com.google.android.libraries.wear.companion.inject.injector.ComponentInjector.getInjector>");
        zzdssVar.zza(this);
        zzb().zzd(this.zze);
    }
}
