package com.google.android.gms.internal.wear_companion;

import android.accounts.Account;
import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.accounts.SupervisedAccount;
import com.google.android.libraries.wear.companion.accounts.TransferredAccount;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzbqn extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    int zzd;
    final /* synthetic */ List zze;
    final /* synthetic */ zzbqq zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbqn(List list, zzbqq zzbqqVar, Continuation continuation) {
        super(2, continuation);
        this.zze = list;
        this.zzf = zzbqqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbqn(this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbqn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b7, code lost:
    
        if (r12 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0166, code lost:
    
        if (r12 != r1) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02d4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0208 -> B:71:0x020e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzbqq zzbqqVar;
        Iterator it;
        Object objZze;
        TransferredAccount transferredAccount;
        String str;
        Object objZza;
        zzbqq zzbqqVar2;
        Object zza;
        Object objZzf;
        Object objM4798errorOrNullimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzd;
        int i2 = 5;
        int i3 = 2;
        if (i != 0) {
            if (i == 1) {
                transferredAccount = (TransferredAccount) this.zzc;
                it = (Iterator) this.zzb;
                zzbqqVar = (zzbqq) this.zza;
                ResultKt.throwOnFailure(obj);
                objZzf = ((Result) obj).getZza();
                if (Result.m4803isSuccessimpl(objZzf)) {
                    String str2 = zzbqq.zzB;
                    if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                        Iterator<String> it2 = StringsKt.chunked("Successfully recorded supervised account sync event", 4064 - str2.length()).iterator();
                        while (it2.hasNext()) {
                            Log.d(str2, it2.next());
                        }
                    }
                }
                Object objM4798errorOrNullimpl2 = Result.m4798errorOrNullimpl(objZzf);
                if (objM4798errorOrNullimpl2 != null) {
                    Exception exc = (Exception) objM4798errorOrNullimpl2;
                    String str3 = zzbqq.zzB;
                    if (Log.isLoggable(str3, i2)) {
                        Iterator<String> it3 = StringsKt.chunked("Failed to record consent for supervised account sync: ".concat(String.valueOf(exc.getMessage())), 4064 - str3.length()).iterator();
                        while (it3.hasNext()) {
                            Log.w(str3, it3.next());
                        }
                    }
                }
                Iterator it4 = it;
                TransferredAccount transferredAccount2 = transferredAccount;
                zzdqr zzdqrVar = zzbqqVar.zze;
                str = zzbqqVar.zzs;
                if (str == null) {
                }
                Account account = transferredAccount2.getAccount();
                String str4 = zzbqqVar.zzv;
                this.zza = zzbqqVar;
                this.zzb = it4;
                this.zzc = null;
                this.zzd = 3;
                objZza = zzdqrVar.zza(str, account, str4, this);
                if (objZza != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 2) {
                transferredAccount = (TransferredAccount) this.zzc;
                it = (Iterator) this.zzb;
                zzbqqVar = (zzbqq) this.zza;
                ResultKt.throwOnFailure(obj);
                objZze = ((Result) obj).getZza();
                if (Result.m4803isSuccessimpl(objZze)) {
                    String str5 = zzbqq.zzB;
                    if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, 4)) {
                        Iterator<String> it5 = StringsKt.chunked("Successfully recorded account sync event", 4064 - str5.length()).iterator();
                        while (it5.hasNext()) {
                            Log.d(str5, it5.next());
                        }
                    }
                }
                Object objM4798errorOrNullimpl3 = Result.m4798errorOrNullimpl(objZze);
                if (objM4798errorOrNullimpl3 != null) {
                    Exception exc2 = (Exception) objM4798errorOrNullimpl3;
                    String str6 = zzbqq.zzB;
                    if (Log.isLoggable(str6, i2)) {
                        Iterator<String> it6 = StringsKt.chunked("Failed to record consent account sync: ".concat(String.valueOf(exc2.getMessage())), 4064 - str6.length()).iterator();
                        while (it6.hasNext()) {
                            Log.w(str6, it6.next());
                        }
                    }
                }
                Iterator it42 = it;
                TransferredAccount transferredAccount22 = transferredAccount;
                zzdqr zzdqrVar2 = zzbqqVar.zze;
                str = zzbqqVar.zzs;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("peerId");
                    str = null;
                }
                Account account2 = transferredAccount22.getAccount();
                String str42 = zzbqqVar.zzv;
                this.zza = zzbqqVar;
                this.zzb = it42;
                this.zzc = null;
                this.zzd = 3;
                objZza = zzdqrVar2.zza(str, account2, str42, this);
                if (objZza != coroutine_suspended) {
                    it = it42;
                    zzbqqVar2 = zzbqqVar;
                    zza = objZza;
                    if (Result.m4803isSuccessimpl(zza)) {
                    }
                    objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
                    if (objM4798errorOrNullimpl != null) {
                    }
                    zzbqqVar = zzbqqVar2;
                    i2 = 5;
                    i3 = 2;
                    if (!it.hasNext()) {
                    }
                }
                return coroutine_suspended;
            }
            Iterator it7 = (Iterator) this.zzb;
            zzbqq zzbqqVar3 = (zzbqq) this.zza;
            ResultKt.throwOnFailure(obj);
            zza = ((Result) obj).getZza();
            it = it7;
            zzbqqVar2 = zzbqqVar3;
            if (Result.m4803isSuccessimpl(zza)) {
                String str7 = zzbqq.zzB;
                if (Log.isLoggable(str7, 4)) {
                    String str8 = zzbqqVar2.zzs;
                    if (str8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("peerId");
                        str8 = null;
                    }
                    StringBuilder sb = new StringBuilder(String.valueOf(str8).length() + 53);
                    sb.append("Fast Pair Account association for node ID: ");
                    sb.append(str8);
                    sb.append(" succeeded");
                    Iterator<String> it8 = StringsKt.chunked(sb.toString(), 4064 - str7.length()).iterator();
                    while (it8.hasNext()) {
                        Log.i(str7, it8.next());
                    }
                }
            }
            objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(zza);
            if (objM4798errorOrNullimpl != null) {
                zzdqq zzdqqVar = (zzdqq) objM4798errorOrNullimpl;
                String str9 = zzbqq.zzB;
                if (Log.isLoggable(str9, 6)) {
                    String str10 = zzbqqVar2.zzs;
                    if (str10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("peerId");
                        str10 = null;
                    }
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str10).length() + 58 + zzdqqVar.toString().length());
                    sb2.append("Fast Pair Account association for node ID: ");
                    sb2.append(str10);
                    sb2.append(" failed. error=");
                    sb2.append(zzdqqVar);
                    Iterator<String> it9 = StringsKt.chunked(sb2.toString(), 4064 - str9.length()).iterator();
                    while (it9.hasNext()) {
                        Log.e(str9, it9.next());
                    }
                }
            }
            zzbqqVar = zzbqqVar2;
            i2 = 5;
            i3 = 2;
            if (!it.hasNext()) {
                return Unit.INSTANCE;
            }
            transferredAccount = (TransferredAccount) it.next();
            if (!zzbqqVar.zzz || zzbqqVar.zzx == null || zzbqqVar.zzy == null) {
                String parentId = transferredAccount instanceof SupervisedAccount ? ((SupervisedAccount) transferredAccount).getParentId() : null;
                zzcwp zzcwpVar = zzbqqVar.zzh;
                String name = transferredAccount.getAccount().name;
                Intrinsics.checkNotNullExpressionValue(name, "name");
                boolean z = zzbqqVar.zzt;
                this.zza = zzbqqVar;
                this.zzb = it;
                this.zzc = transferredAccount;
                this.zzd = i3;
                objZze = zzcwpVar.zze(name, parentId, z, this);
            } else {
                zzcwp zzcwpVar2 = zzbqqVar.zzh;
                Account account3 = zzbqqVar.zzx;
                Intrinsics.checkNotNull(account3);
                String name2 = account3.name;
                Intrinsics.checkNotNullExpressionValue(name2, "name");
                String str11 = zzbqqVar.zzy;
                Intrinsics.checkNotNull(str11);
                boolean z2 = zzbqqVar.zzt;
                this.zza = zzbqqVar;
                this.zzb = it;
                this.zzc = transferredAccount;
                this.zzd = 1;
                objZzf = zzcwpVar2.zzf(name2, str11, z2, this);
            }
            return coroutine_suspended;
        }
        ResultKt.throwOnFailure(obj);
        List list = this.zze;
        zzbqqVar = this.zzf;
        it = list.iterator();
        if (!it.hasNext()) {
        }
    }
}
