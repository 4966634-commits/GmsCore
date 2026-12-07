package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.accounts.RemoveAccountsError;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzbrr implements com.google.android.libraries.wear.companion.accounts.internal.zzf {
    private final zzbmi zza;
    private final zzbib zzb;
    private final zzbla zzc;
    private final zzgzz zzd;
    private final zzdrl zze;

    public zzbrr(zzbmi mainCoroutineDispatcher, zzbib capabilityManager, zzbla messageClientSender, zzdrl featureFlags, zzgzz setupStateInternal) {
        Intrinsics.checkNotNullParameter(mainCoroutineDispatcher, "mainCoroutineDispatcher");
        Intrinsics.checkNotNullParameter(capabilityManager, "capabilityManager");
        Intrinsics.checkNotNullParameter(messageClientSender, "messageClientSender");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(setupStateInternal, "setupStateInternal");
        this.zza = mainCoroutineDispatcher;
        this.zzb = capabilityManager;
        this.zzc = messageClientSender;
        this.zze = featureFlags;
        this.zzd = setupStateInternal;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RemoveAccountsError.Status zzh(zzak zzakVar) {
        int i = zzbro.zza[zzakVar.ordinal()];
        if (i == 1) {
            return RemoveAccountsError.Status.UNKNOWN;
        }
        if (i == 2) {
            throw new IllegalArgumentException("No need to map status code SUCCESS");
        }
        if (i == 3) {
            return RemoveAccountsError.Status.ERROR_INVALID_ARGUMENT;
        }
        if (i == 4) {
            return RemoveAccountsError.Status.ERROR_PARSING_DATA;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzi(byte[] bArr) {
        if (bArr == null) {
            return Result.INSTANCE.createFailure(new zzbrt(RemoveAccountsError.Status.ERROR_PARSING_DATA, null, 2, null));
        }
        try {
            zzah zzahVarZzc = zzah.zzc(bArr);
            Intrinsics.checkNotNull(zzahVarZzc);
            String str = zzbrs.zza;
            if (Log.isLoggable(str, 4)) {
                zzak zzakVarZzb = zzahVarZzc.zzb();
                new StringBuilder(String.valueOf(zzakVarZzb).length() + 41);
                Objects.toString(zzakVarZzb);
                Iterator<String> it = StringsKt.chunked("Remove all accounts response.statusCode: ".concat(String.valueOf(zzakVarZzb)), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            if (zzahVarZzc.zzb() == zzak.SUCCESS) {
                return Unit.INSTANCE;
            }
            zzak zzakVarZzb2 = zzahVarZzc.zzb();
            Intrinsics.checkNotNullExpressionValue(zzakVarZzb2, "getStatusCode(...)");
            RemoveAccountsError.Status statusZzh = zzh(zzakVarZzb2);
            String str2 = zzbrs.zza;
            if (Log.isLoggable(str2, 6)) {
                new StringBuilder(String.valueOf(statusZzh).length() + 37);
                Objects.toString(statusZzh);
                Iterator<String> it2 = StringsKt.chunked("Remove all accounts response status: ".concat(String.valueOf(statusZzh)), 4064 - str2.length()).iterator();
                while (it2.hasNext()) {
                    Log.e(str2, it2.next());
                }
            }
            return Result.INSTANCE.createFailure(new zzbrt(statusZzh, null, 2, null));
        } catch (zzjkj e) {
            String str3 = zzbrs.zza;
            if (Log.isLoggable(str3, 5)) {
                Iterator<String> it3 = StringsKt.chunked("Remove all accounts failed while parsing response", 4064 - str3.length()).iterator();
                while (it3.hasNext()) {
                    Log.w(str3, it3.next(), e);
                }
            }
            return Result.INSTANCE.createFailure(new zzbrt(RemoveAccountsError.Status.ERROR_PARSING_DATA, null, 2, null));
        }
    }

    public final zzbib zza() {
        return this.zzb;
    }

    public final zzbla zzb() {
        return this.zzc;
    }

    public final zzgzz zzc() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.accounts.internal.zzf
    public final SingleValueStream zzd(String nodeId, List accounts) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        String str = zzbrs.zza;
        if (Log.isLoggable(str, 4)) {
            StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 39 + String.valueOf(accounts).length());
            sb.append("removing Accounts, nodeId: ");
            sb.append(nodeId);
            sb.append(", accounts: ");
            sb.append(accounts);
            Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
            while (it.hasNext()) {
                Log.i(str, it.next());
            }
        }
        zzbpe zzbpeVar = new zzbpe(null);
        SingleValueStream singleValueStreamZzc = zzbpeVar.zzc();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zza.zza()), null, null, new zzbrp(this, nodeId, zzbpeVar, accounts, null), 3, null);
        return singleValueStreamZzc;
    }

    @Override // com.google.android.libraries.wear.companion.accounts.internal.zzf
    public final SingleValueStream zze(String nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        zzbpe zzbpeVar = new zzbpe(null);
        SingleValueStream singleValueStreamZzc = zzbpeVar.zzc();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zza.zza()), null, null, new zzbrq(this, nodeId, zzbpeVar, null), 3, null);
        return singleValueStreamZzc;
    }
}
