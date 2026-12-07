package com.google.android.gms.internal.wear_companion;

import android.annotation.SuppressLint;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.wearable.ConsentClient;
import com.google.android.gms.wearable.ConsentInfo;
import com.google.android.libraries.wear.common.result.Result;
import com.oplus.aiunit.vision.nkm;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@SuppressLint({"RestrictedApi", "GmsCoreFirstPartyApiChecker"})
/* loaded from: classes3.dex */
public final class zzcvo implements zzcwp {
    private static final zzcve zza = new zzcve(null);
    private static final String zze;
    private final ConsentClient zzb;
    private final PackageManager zzc;
    private final zzfyj zzd;
    private final zzdrl zzf;

    static {
        String strZzb = zzbne.zzb("ConsentManager");
        zzbni.zzb(strZzb);
        zze = strZzb;
    }

    public zzcvo(ConsentClient consentClient, zzdrl featureFlags, PackageManager packageManager, zzfyj rowLe) {
        Intrinsics.checkNotNullParameter(consentClient, "consentClient");
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        Intrinsics.checkNotNullParameter(packageManager, "packageManager");
        Intrinsics.checkNotNullParameter(rowLe, "rowLe");
        this.zzb = consentClient;
        this.zzf = featureFlags;
        this.zzc = packageManager;
        this.zzd = rowLe;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcwp
    @Deprecated(message = "Use getConsentStatusWatch", replaceWith = @ReplaceWith(expression = "getConsentStatusWatch(peerId)", imports = {}))
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Continuation continuation) {
        zzcvg zzcvgVar;
        Object objZzc;
        if (continuation instanceof zzcvg) {
            zzcvgVar = (zzcvg) continuation;
            int i = zzcvgVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcvgVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcvgVar = new zzcvg(this, continuation);
            }
        }
        Object obj = zzcvgVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcvgVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<ConsentInfo> consentStatus = this.zzb.getConsentStatus();
            Intrinsics.checkNotNullExpressionValue(consentStatus, "getConsentStatus(...)");
            zzcvgVar.zzc = 1;
            objZzc = zzbiy.zzc(consentStatus, zzcvgVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        return objZzc == null ? Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required.")) : objZzc;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzb(String str, Continuation continuation) {
        zzcvh zzcvhVar;
        nkm<ConsentInfo> consentStatus;
        Object objZzc;
        if (continuation instanceof zzcvh) {
            zzcvhVar = (zzcvh) continuation;
            int i = zzcvhVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcvhVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcvhVar = new zzcvh(this, continuation);
            }
        }
        Object obj = zzcvhVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcvhVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (zzcpw.zza(this.zzc, 241600000L)) {
                consentStatus = this.zzb.getConsentStatusForWatch(str);
            } else {
                String str2 = zze;
                if (Log.isLoggable(str2, 4)) {
                    Iterator<String> it = StringsKt.chunked("GMS on phone does not support ConsentsPerWatch defaulting to global consents", 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str2, it.next());
                    }
                }
                consentStatus = this.zzb.getConsentStatus();
            }
            Intrinsics.checkNotNull(consentStatus);
            zzcvhVar.zzc = 1;
            objZzc = zzbiy.zzc(consentStatus, zzcvhVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        return objZzc == null ? Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required.")) : objZzc;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzc(ConsentClient.OnConsentChangedListener onConsentChangedListener, Continuation continuation) {
        zzcvf zzcvfVar;
        if (continuation instanceof zzcvf) {
            zzcvfVar = (zzcvf) continuation;
            int i = zzcvfVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcvfVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcvfVar = new zzcvf(this, continuation);
            }
        }
        Object obj = zzcvfVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcvfVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        nkm<Void> nkmVarAddListener = this.zzb.addListener(onConsentChangedListener);
        Intrinsics.checkNotNullExpressionValue(nkmVarAddListener, "addListener(...)");
        zzcvfVar.zzc = 1;
        Object objZzb = zzbiy.zzb(nkmVarAddListener, zzcvfVar);
        return objZzb == coroutine_suspended ? coroutine_suspended : objZzb;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzd(ConsentClient.OnConsentChangedListener onConsentChangedListener, Continuation continuation) {
        zzcvn zzcvnVar;
        Object objZzc;
        if (continuation instanceof zzcvn) {
            zzcvnVar = (zzcvn) continuation;
            int i = zzcvnVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcvnVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcvnVar = new zzcvn(this, continuation);
            }
        }
        Object obj = zzcvnVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcvnVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            nkm<Boolean> nkmVarRemoveListener = this.zzb.removeListener(onConsentChangedListener);
            Intrinsics.checkNotNullExpressionValue(nkmVarRemoveListener, "removeListener(...)");
            zzcvnVar.zzc = 1;
            objZzc = zzbiy.zzc(nkmVarRemoveListener, zzcvnVar);
            if (objZzc == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objZzc = ((Result) obj).getZza();
        }
        return objZzc == null ? Result.INSTANCE.createFailure(new IllegalStateException("Received a null result when a value was required.")) : objZzc;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zze(String str, String str2, boolean z, Continuation continuation) {
        zzcvj zzcvjVar;
        if (continuation instanceof zzcvj) {
            zzcvjVar = (zzcvj) continuation;
            int i = zzcvjVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcvjVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcvjVar = new zzcvj(this, continuation);
            }
        }
        Object obj = zzcvjVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcvjVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        nkm<Void> nkmVarRecordAccount = (str2 == null || str2.length() == 0) ? this.zzb.recordAccount(str, z) : this.zzb.recordAccountSupervised(str, str2, z);
        Intrinsics.checkNotNull(nkmVarRecordAccount);
        zzcvjVar.zzc = 1;
        Object objZzb = zzbiy.zzb(nkmVarRecordAccount, zzcvjVar);
        return objZzb == coroutine_suspended ? coroutine_suspended : objZzb;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzf(String str, String str2, boolean z, Continuation continuation) {
        zzcvk zzcvkVar;
        if (continuation instanceof zzcvk) {
            zzcvkVar = (zzcvk) continuation;
            int i = zzcvkVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcvkVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcvkVar = new zzcvk(this, continuation);
            }
        }
        Object obj = zzcvkVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcvkVar.zzc;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        nkm<Void> nkmVarRecordConsentUntetheredSupervisedAccountTransfer = zzcpw.zza(this.zzc, 242800000L) ? this.zzb.recordConsentUntetheredSupervisedAccountTransfer(str, str2, z) : this.zzb.recordAccount(str, z);
        Intrinsics.checkNotNull(nkmVarRecordConsentUntetheredSupervisedAccountTransfer);
        zzcvkVar.zzc = 1;
        Object objZzb = zzbiy.zzb(nkmVarRecordConsentUntetheredSupervisedAccountTransfer, zzcvkVar);
        return objZzb == coroutine_suspended ? coroutine_suspended : objZzb;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcwp
    @Deprecated(message = "Use recordOptInForWatch")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzg(String str, int i, boolean z, Continuation continuation) {
        zzcvl zzcvlVar;
        if (continuation instanceof zzcvl) {
            zzcvlVar = (zzcvl) continuation;
            int i2 = zzcvlVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzcvlVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzcvlVar = new zzcvl(this, continuation);
            }
        }
        Object obj = zzcvlVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzcvlVar.zzc;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        nkm<Void> nkmVarRecordOptIn = this.zzb.recordOptIn(str, i, z);
        Intrinsics.checkNotNullExpressionValue(nkmVarRecordOptIn, "recordOptIn(...)");
        zzcvlVar.zzc = 1;
        Object objZzb = zzbiy.zzb(nkmVarRecordOptIn, zzcvlVar);
        return objZzb == coroutine_suspended ? coroutine_suspended : objZzb;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzh(int i, boolean z, String str, Continuation continuation) {
        zzcvm zzcvmVar;
        nkm<Void> nkmVarRecordOptIn;
        if (continuation instanceof zzcvm) {
            zzcvmVar = (zzcvm) continuation;
            int i2 = zzcvmVar.zzc;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzcvmVar.zzc = i2 - Integer.MIN_VALUE;
            } else {
                zzcvmVar = new zzcvm(this, continuation);
            }
        }
        Object obj = zzcvmVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzcvmVar.zzc;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Result) obj).getZza();
        }
        ResultKt.throwOnFailure(obj);
        if (zzcpw.zza(this.zzc, 241600000L)) {
            nkmVarRecordOptIn = this.zzb.recordOptInForWatch(i, z, str);
        } else {
            String str2 = zze;
            if (Log.isLoggable(str2, 4)) {
                Iterator<String> it = StringsKt.chunked("GMS on phone does not support ConsentsPerWatch defaulting to global consents", 4064 - str2.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str2, it.next());
                }
            }
            nkmVarRecordOptIn = this.zzb.recordOptIn("", i, z);
        }
        Intrinsics.checkNotNull(nkmVarRecordOptIn);
        zzcvmVar.zzc = 1;
        Object objZzb = zzbiy.zzb(nkmVarRecordOptIn, zzcvmVar);
        return objZzb == coroutine_suspended ? coroutine_suspended : objZzb;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.google.android.gms.internal.wear_companion.zzcwp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzi(String str, Continuation continuation) {
        zzcvi zzcviVar;
        Object objZzb;
        if (continuation instanceof zzcvi) {
            zzcviVar = (zzcvi) continuation;
            int i = zzcviVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzcviVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzcviVar = new zzcvi(this, continuation);
            }
        }
        Object obj = zzcviVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzcviVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.zzd.zza()) {
                String str2 = zze;
                if (Log.isLoggable(str2, 4)) {
                    Iterator<String> it = StringsKt.chunked("ConsentsPerWatch feature is not enabled", 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.i(str2, it.next());
                    }
                }
                return Result.INSTANCE.createFailure(new IllegalStateException("ConsentsPerWatch feature not enabled"));
            }
            if (!zzcpw.zza(this.zzc, 241600000L)) {
                String str3 = zze;
                if (Log.isLoggable(str3, 5)) {
                    Iterator<String> it2 = StringsKt.chunked("GMS doesn't support ConsentsPerWatch", 4064 - str3.length()).iterator();
                    while (it2.hasNext()) {
                        Log.w(str3, it2.next());
                    }
                }
                return Result.INSTANCE.createFailure(new UnsupportedOperationException("GMS doesn't support ConsentsPerWatch"));
            }
            nkm<Void> nkmVarMigrateToConsentsPerWatch = this.zzb.migrateToConsentsPerWatch(str);
            Intrinsics.checkNotNullExpressionValue(nkmVarMigrateToConsentsPerWatch, "migrateToConsentsPerWatch(...)");
            zzcviVar.zzd = str;
            zzcviVar.zzc = 1;
            objZzb = zzbiy.zzb(nkmVarMigrateToConsentsPerWatch, zzcviVar);
            if (objZzb == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = zzcviVar.zzd;
            ResultKt.throwOnFailure(obj);
            objZzb = ((Result) obj).getZza();
        }
        Object objM4798errorOrNullimpl = Result.m4798errorOrNullimpl(objZzb);
        if (objM4798errorOrNullimpl == null) {
            String str4 = zze;
            if (Log.isLoggable(str4, 4)) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 46);
                sb.append("Successfully migrated ");
                sb.append(str);
                sb.append(" to use ConsentsPerWatch");
                Iterator<String> it3 = StringsKt.chunked(sb.toString(), 4064 - str4.length()).iterator();
                while (it3.hasNext()) {
                    Log.i(str4, it3.next());
                }
            }
            return Unit.INSTANCE;
        }
        Exception exc = (Exception) objM4798errorOrNullimpl;
        String str5 = zze;
        if (Log.isLoggable(str5, 6)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 42);
            sb2.append("Failed to migrate ");
            sb2.append(str);
            sb2.append(" to use ConsentsPerWatch");
            Iterator<String> it4 = StringsKt.chunked(sb2.toString(), 4064 - str5.length()).iterator();
            while (it4.hasNext()) {
                Log.e(str5, it4.next(), exc);
            }
        }
        return Result.INSTANCE.createFailure(exc);
    }
}
