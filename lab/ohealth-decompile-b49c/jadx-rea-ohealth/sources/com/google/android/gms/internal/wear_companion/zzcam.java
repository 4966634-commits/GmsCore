package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.gms.wearable.Asset;
import com.google.android.libraries.wear.companion.bugreport.BugReport;
import java.io.File;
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
final class zzcam extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzel zzc;
    final /* synthetic */ zzcas zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcam(zzel zzelVar, zzcas zzcasVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzelVar;
        this.zzd = zzcasVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcam(this.zzc, this.zzd, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcam) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00be  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzcam zzcamVar;
        File file;
        String[] strArr;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzel zzelVar = this.zzc;
            if (zzelVar.zzd() && zzelVar.zzf()) {
                zzcas zzcasVar = this.zzd;
                File file2 = new File(zzcasVar.zzG(), "wearable-".concat(String.valueOf(zzelVar.zzb())));
                Asset assetZze = zzelVar.zze();
                Intrinsics.checkNotNullExpressionValue(assetZze, "getBugReportAsset(...)");
                this.zzb = 1;
                zzcamVar = this;
                obj = zzcasVar.zzK(file2, assetZze, true, true, zzcamVar);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            String[] strArr2 = zzcas.zzy;
            if (Log.isLoggable(strArr2[0], 5)) {
                int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                boolean zZzd = zzelVar.zzd();
                boolean zZzf = zzelVar.zzf();
                StringBuilder sb = new StringBuilder(String.valueOf(zZzd).length() + 72 + String.valueOf(zZzf).length() + 1);
                sb.append("Response lacking of assets, ignoring. Has bug report: ");
                sb.append(zZzd);
                sb.append(", has screenshot: ");
                sb.append(zZzf);
                sb.append(".");
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.w(strArr2[0], sb2.toString());
                }
            }
            return zzcas.zzF(this.zzd, zzey.zza);
        }
        if (i != 1) {
            file = (File) this.zza;
            ResultKt.throwOnFailure(obj);
            zzcamVar = this;
            File file3 = (File) obj;
            if (file == null && file3 != null) {
                zzcas zzcasVar2 = zzcamVar.zzd;
                zzcasVar2.zzp.zzb(new BugReport(zzcasVar2.zzN(file), file, file3));
                return zzcas.zzF(zzcasVar2, zzey.zzc);
            }
            strArr = zzcas.zzy;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str3 : StringsKt.chunked("Extract bugreport or screenshot failed.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str4 = strArr[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(str3);
                    Log.w(strArr[0], sb3.toString());
                }
            }
            return zzcas.zzF(zzcamVar.zzd, zzey.zza);
        }
        ResultKt.throwOnFailure(obj);
        zzcamVar = this;
        zzcas zzcasVar3 = zzcamVar.zzd;
        zzel zzelVar2 = zzcamVar.zzc;
        File file4 = (File) obj;
        File file5 = new File(zzcasVar3.zzG(), "wearable-".concat(String.valueOf(zzelVar2.zzc())));
        Asset assetZzg = zzelVar2.zzg();
        Intrinsics.checkNotNullExpressionValue(assetZzg, "getScreenshotAsset(...)");
        zzcamVar.zza = file4;
        zzcamVar.zzb = 2;
        Object objZzK = zzcasVar3.zzK(file5, assetZzg, true, false, zzcamVar);
        if (objZzK != coroutine_suspended) {
            file = file4;
            obj = objZzK;
            File file32 = (File) obj;
            if (file == null) {
            }
            strArr = zzcas.zzy;
            if (Log.isLoggable(strArr[0], 5)) {
            }
            return zzcas.zzF(zzcamVar.zzd, zzey.zza);
        }
        return coroutine_suspended;
    }
}
