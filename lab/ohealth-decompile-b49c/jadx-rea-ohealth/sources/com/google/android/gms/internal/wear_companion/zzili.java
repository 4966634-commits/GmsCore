package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.watchlicenses.LicenseContent;
import com.google.android.libraries.wear.companion.watchlicenses.LicenseKey;
import java.io.IOException;
import java.util.Objects;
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
final class zzili extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ LicenseKey zzd;
    final /* synthetic */ zzilr zze;
    final /* synthetic */ zzbpe zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzili(LicenseKey licenseKey, zzilr zzilrVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzd = licenseKey;
        this.zze = zzilrVar;
        this.zzf = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzili(this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzili) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x020d  */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws IOException {
        Object objZza;
        zzilr zzilrVar;
        Object objZzs;
        LicenseKey licenseKey;
        ?? r16;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        boolean z = false;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String strZza = zzrb.zzc.zza();
            LicenseKey licenseKey2 = this.zzd;
            int length = strZza.length() + 1;
            String name = licenseKey2.getName();
            StringBuilder sb = new StringBuilder(length + String.valueOf(name).length());
            sb.append(strZza);
            sb.append("/");
            sb.append(name);
            String string = sb.toString();
            zzrf zzrfVarZza = zzrk.zza();
            zzrd zzrdVarZza = zzre.zza();
            zzrdVarZza.zza(licenseKey2.getName());
            zzrfVarZza.zzc(zzrdVarZza);
            zzjjo zzjjoVarZzR = zzrfVarZza.zzR();
            Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
            zzily zzilyVar = this.zze.zzl;
            this.zzc = 1;
            objZza = zzilyVar.zza((zzrk) zzjjoVarZzR, string, this);
            if (objZza != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            licenseKey = (LicenseKey) this.zzb;
            zzilr zzilrVar2 = (zzilr) this.zza;
            ResultKt.throwOnFailure(obj);
            zzilrVar = zzilrVar2;
            r16 = 0;
            objZzs = obj;
            str = (String) objZzs;
            if (str != null) {
                String[] strArr = zzilrVar.zzm;
                if (Log.isLoggable(strArr[r16], 6)) {
                    for (String str2 : StringsKt.chunked("Failed to fetch app license from data item", (4063 - strArr[1].length()) - strArr[r16].length())) {
                        String str3 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                        sb2.append(str3);
                        sb2.append(" ");
                        sb2.append(str2);
                        Log.e(strArr[r16], sb2.toString());
                    }
                }
                objZza = Result.INSTANCE.createFailure(Unit.INSTANCE);
            } else {
                String[] strArr2 = zzilrVar.zzm;
                if (Log.isLoggable(strArr2[r16], 4)) {
                    int length2 = (4063 - strArr2[1].length()) - strArr2[r16].length();
                    new StringBuilder(String.valueOf(licenseKey).length() + 20);
                    Objects.toString(licenseKey);
                    for (String str4 : StringsKt.chunked("Fetched license for ".concat(String.valueOf(licenseKey)), length2)) {
                        String str5 = strArr2[1];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                        sb3.append(str5);
                        sb3.append(" ");
                        sb3.append(str4);
                        Log.i(strArr2[r16], sb3.toString());
                    }
                }
                objZza = new LicenseContent(str);
            }
            this.zzf.zzb(Result.m4794boximpl(objZza));
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        objZza = ((Result) obj).getZza();
        zzilrVar = this.zze;
        LicenseKey licenseKey3 = this.zzd;
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZza);
        if (objM4798errorOrNullimpl != null) {
            String[] strArr3 = zzilrVar.zzm;
            if (Log.isLoggable(strArr3[0], 6)) {
                int length3 = (4063 - strArr3[1].length()) - strArr3[0].length();
                new StringBuilder(String.valueOf(licenseKey3).length() + 42);
                Objects.toString(licenseKey3);
                for (String str6 : StringsKt.chunked("Failed to fetch app license data item for ".concat(String.valueOf(licenseKey3)), length3)) {
                    String str7 = strArr3[1];
                    boolean z2 = z;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                    sb4.append(str7);
                    sb4.append(" ");
                    sb4.append(str6);
                    Log.e(strArr3[z2 ? 1 : 0], sb4.toString());
                    z = z2 ? 1 : 0;
                }
            }
        }
        boolean z3 = z;
        if (Result.m4803isSuccessimpl(objZza)) {
            zzbjb zzbjbVar = (zzbjb) objZza;
            String[] strArr4 = zzilrVar.zzm;
            if (Log.isLoggable(strArr4[z3 ? 1 : 0], 4)) {
                int length4 = (4063 - strArr4[1].length()) - strArr4[z3 ? 1 : 0].length();
                new StringBuilder(String.valueOf(licenseKey3).length() + 34);
                Objects.toString(licenseKey3);
                for (String str8 : StringsKt.chunked("Fetched app license data item for ".concat(String.valueOf(licenseKey3)), length4)) {
                    String str9 = strArr4[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                    sb5.append(str9);
                    sb5.append(" ");
                    sb5.append(str8);
                    Log.i(strArr4[z3 ? 1 : 0], sb5.toString());
                }
            }
            this.zza = zzilrVar;
            this.zzb = licenseKey3;
            this.zzc = 2;
            objZzs = zzilrVar.zzs(zzbjbVar, this);
            if (objZzs != coroutine_suspended) {
                licenseKey = licenseKey3;
                r16 = z3;
                str = (String) objZzs;
                if (str != null) {
                }
            }
            return coroutine_suspended;
        }
        this.zzf.zzb(Result.m4794boximpl(objZza));
        return Unit.INSTANCE;
    }
}
