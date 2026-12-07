package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcaw extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ Map zzd;
    final /* synthetic */ zzcaz zze;
    final /* synthetic */ String zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcaw(Map map, zzcaz zzcazVar, String str, Continuation continuation) {
        super(2, continuation);
        this.zzd = map;
        this.zze = zzcazVar;
        this.zzf = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcaw(this.zzd, this.zze, this.zzf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcaw) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:5:0x0016, B:16:0x0058, B:18:0x0064, B:13:0x0043, B:21:0x0071, B:22:0x00a1, B:24:0x00a7, B:19:0x006a), top: B:34:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:5:0x0016, B:16:0x0058, B:18:0x0064, B:13:0x0043, B:21:0x0071, B:22:0x00a1, B:24:0x00a7, B:19:0x006a), top: B:34:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:5:0x0016, B:16:0x0058, B:18:0x0064, B:13:0x0043, B:21:0x0071, B:22:0x00a1, B:24:0x00a7, B:19:0x006a), top: B:34:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x013f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0055 -> B:16:0x0058). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.zzc != 0) {
            String str = (String) this.zzb;
            it = (Iterator) this.zza;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e) {
                String[] strArr = zzcaz.zzh;
                if (Log.isLoggable(strArr[0], 6)) {
                    for (String str2 : StringsKt.chunked("Failed to send file: ".concat(String.valueOf(str)), (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str3 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                        sb.append(str3);
                        sb.append(" ");
                        sb.append(str2);
                        Log.e(strArr[0], sb.toString(), e);
                    }
                }
            }
            String[] strArr2 = zzcaz.zzh;
            String str4 = strArr2[0];
            if (!zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                int length = (4063 - strArr2[1].length()) - strArr2[0].length();
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 24);
                sb2.append("Successfully sent file: ");
                sb2.append(str);
                for (String str5 : StringsKt.chunked(sb2.toString(), length)) {
                    String str6 = strArr2[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.d(strArr2[0], sb3.toString());
                }
            }
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                str = (String) entry.getKey();
                File file = (File) entry.getValue();
                zzcaz zzcazVar = this.zze;
                String str7 = this.zzf;
                String strZzc = zzcazVar.zzc(str);
                this.zza = it;
                this.zzb = str;
                this.zzc = 1;
                if (zzcazVar.zzh(str7, strZzc, file, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                String[] strArr22 = zzcaz.zzh;
                String str42 = strArr22[0];
                if (!zzbne.zza() ? Log.isLoggable(str42, 3) : Log.isLoggable(str42, 4)) {
                }
                if (it.hasNext()) {
                    return Unit.INSTANCE;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            it = this.zzd.entrySet().iterator();
            if (it.hasNext()) {
            }
        }
    }
}
