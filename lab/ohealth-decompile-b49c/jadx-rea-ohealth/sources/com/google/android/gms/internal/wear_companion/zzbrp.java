package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.accounts.GoogleAccount;
import com.google.android.libraries.wear.companion.accounts.RemoveAccountsError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzbrp extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbrr zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzbpe zze;
    final /* synthetic */ List zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbrp(zzbrr zzbrrVar, String str, zzbpe zzbpeVar, List list, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzbrrVar;
        this.zzd = str;
        this.zze = zzbpeVar;
        this.zzf = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbrp(this.zzc, this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbrp) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzbrp zzbrpVar;
        zzbrr zzbrrVar;
        Object objCreateFailure;
        byte[] bArr;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzbib zzbibVarZza = this.zzc.zza();
            String strZza = zzy.zzd.zza();
            Intrinsics.checkNotNullExpressionValue(strZza, "getCapability(...)");
            this.zzb = 1;
            zzbrpVar = this;
            obj = zzbibVarZza.zzc(strZza, false, zzbrpVar);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            zzbrrVar = (zzbrr) this.zza;
            ResultKt.throwOnFailure(obj);
            zzbrpVar = this;
            bArr = (byte[]) obj;
            str = zzbrs.zza;
            if (Log.isLoggable(str, 4)) {
                Integer numBoxInt = bArr != null ? Boxing.boxInt(bArr.length) : null;
                new StringBuilder(String.valueOf(numBoxInt).length() + 21);
                Iterator<String> it = StringsKt.chunked("responseBytes?.size: ".concat(String.valueOf(numBoxInt)), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            if (bArr != null) {
                objCreateFailure = Result.INSTANCE.createFailure(new zzbrt(RemoveAccountsError.Status.UNKNOWN, null, 2, null));
            } else {
                try {
                    zzah zzahVarZzc = zzah.zzc(bArr);
                    Intrinsics.checkNotNull(zzahVarZzc);
                    List listZza = zzahVarZzc.zza();
                    Intrinsics.checkNotNullExpressionValue(listZza, "getAccountList(...)");
                    List<zzab> list = listZza;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (zzab zzabVar : list) {
                        String str2 = zzbrs.zza;
                        if (Log.isLoggable(str2, 4)) {
                            String strZza2 = zzabVar.zza();
                            String strZzb = zzabVar.zzb();
                            StringBuilder sb = new StringBuilder(String.valueOf(strZza2).length() + 15 + String.valueOf(strZzb).length());
                            sb.append("email: ");
                            sb.append(strZza2);
                            sb.append(", type: ");
                            sb.append(strZzb);
                            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                            while (it2.hasNext()) {
                                Log.i(str2, it2.next());
                            }
                        }
                        String strZza3 = zzabVar.zza();
                        Intrinsics.checkNotNullExpressionValue(strZza3, "getAccountEmail(...)");
                        String strZzb2 = zzabVar.zzb();
                        Intrinsics.checkNotNullExpressionValue(strZzb2, "getType(...)");
                        arrayList.add(new GoogleAccount(strZza3, strZzb2));
                    }
                    String str3 = zzbrs.zza;
                    if (Log.isLoggable(str3, 4)) {
                        zzak zzakVarZzb = zzahVarZzc.zzb();
                        new StringBuilder(String.valueOf(zzakVarZzb).length() + 37);
                        Objects.toString(zzakVarZzb);
                        Iterator<String> it3 = StringsKt.chunked("Remove accounts response.statusCode: ".concat(String.valueOf(zzakVarZzb)), 4064 - str3.length()).iterator();
                        while (it3.hasNext()) {
                            Log.i(str3, it3.next());
                        }
                    }
                    if (zzahVarZzc.zzb() == zzak.SUCCESS) {
                        objCreateFailure = Unit.INSTANCE;
                    } else {
                        zzak zzakVarZzb2 = zzahVarZzc.zzb();
                        Intrinsics.checkNotNullExpressionValue(zzakVarZzb2, "getStatusCode(...)");
                        RemoveAccountsError.Status statusZzh = zzbrrVar.zzh(zzakVarZzb2);
                        String str4 = zzbrs.zza;
                        if (Log.isLoggable(str4, 6)) {
                            new StringBuilder(String.valueOf(statusZzh).length() + 33);
                            Objects.toString(statusZzh);
                            Iterator<String> it4 = StringsKt.chunked("Remove accounts response status: ".concat(String.valueOf(statusZzh)), 4064 - str4.length()).iterator();
                            while (it4.hasNext()) {
                                Log.e(str4, it4.next());
                            }
                        }
                        objCreateFailure = Result.INSTANCE.createFailure(new zzbrt(statusZzh, arrayList));
                    }
                } catch (zzjkj e) {
                    String str5 = zzbrs.zza;
                    if (Log.isLoggable(str5, 5)) {
                        Iterator<String> it5 = StringsKt.chunked("delete failed parsing response", 4064 - str5.length()).iterator();
                        while (it5.hasNext()) {
                            Log.w(str5, it5.next(), e);
                        }
                    }
                    objCreateFailure = Result.INSTANCE.createFailure(new zzbrt(RemoveAccountsError.Status.ERROR_PARSING_DATA, null, 2, null));
                }
            }
            zzbrpVar.zze.zzb(Result.m4794boximpl(objCreateFailure));
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        zzbrpVar = this;
        String str6 = zzbrpVar.zzd;
        Set set = (Set) obj;
        String str7 = zzbrs.zza;
        if (Log.isLoggable(str7, 4)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(set).length() + 26 + String.valueOf(str6).length());
            sb2.append("supportedNodes: ");
            sb2.append(set);
            sb2.append(", nodeId: ");
            sb2.append(str6);
            Iterator<String> it6 = StringsKt.chunked(sb2.toString(), 4064 - str7.length()).iterator();
            while (it6.hasNext()) {
                Log.i(str7, it6.next());
            }
        }
        boolean zContains = set.contains(str6);
        List<GoogleAccount> list2 = zzbrpVar.zzf;
        zzbrr zzbrrVar2 = zzbrpVar.zzc;
        if (!zContains) {
            String str8 = zzbrs.zza;
            if (Log.isLoggable(str8, 4)) {
                Iterator<String> it7 = StringsKt.chunked("supported: false", 4064 - str8.length()).iterator();
                while (it7.hasNext()) {
                    Log.i(str8, it7.next());
                }
            }
            objCreateFailure = Result.INSTANCE.createFailure(new zzbrt(RemoveAccountsError.Status.WATCH_NOT_SUPPORTED, null, 2, null));
            zzbrpVar.zze.zzb(Result.m4794boximpl(objCreateFailure));
            return Unit.INSTANCE;
        }
        String str9 = zzbrs.zza;
        if (Log.isLoggable(str9, 4)) {
            Iterator<String> it8 = StringsKt.chunked("start deleting", 4064 - str9.length()).iterator();
            while (it8.hasNext()) {
                Log.i(str9, it8.next());
            }
        }
        zzad zzadVarZza = zzae.zza();
        Intrinsics.checkNotNullExpressionValue(zzadVarZza, "newBuilder(...)");
        for (GoogleAccount googleAccount : list2) {
            zzaa zzaaVarZzc = zzab.zzc();
            zzaaVarZzc.zza(googleAccount.getEmail());
            zzaaVarZzc.zzb(googleAccount.getType());
            zzadVarZza.zza((zzab) zzaaVarZzc.zzR());
        }
        zzbla zzblaVarZzb = zzbrrVar2.zzb();
        String strZza4 = zzy.zzb.zza();
        Intrinsics.checkNotNullExpressionValue(strZza4, "getPath(...)");
        byte[] bArrZzah = ((zzae) zzadVarZza.zzR()).zzah();
        Intrinsics.checkNotNullExpressionValue(bArrZzah, "toByteArray(...)");
        zzbrpVar.zza = zzbrrVar2;
        zzbrpVar.zzb = 2;
        zzbrp zzbrpVar2 = zzbrpVar;
        obj = zzbla.zzd(zzblaVarZzb, str6, strZza4, bArrZzah, null, zzbrpVar2, 8, null);
        zzbrpVar = zzbrpVar2;
        if (obj != coroutine_suspended) {
            zzbrrVar = zzbrrVar2;
            bArr = (byte[]) obj;
            str = zzbrs.zza;
            if (Log.isLoggable(str, 4)) {
            }
            if (bArr != null) {
            }
            zzbrpVar.zze.zzb(Result.m4794boximpl(objCreateFailure));
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
