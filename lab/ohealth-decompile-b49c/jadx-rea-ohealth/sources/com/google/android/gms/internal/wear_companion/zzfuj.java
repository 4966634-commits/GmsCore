package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.companion.watch.ConnectionState;
import com.google.android.libraries.wear.companion.watch.Watch;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowCollector;

/* loaded from: classes3.dex */
final class zzfuj implements FlowCollector {
    final /* synthetic */ zzfut zza;
    final /* synthetic */ Watch zzb;
    final /* synthetic */ String zzc;

    public zzfuj(zzfut zzfutVar, Watch watch, String str) {
        this.zza = zzfutVar;
        this.zzb = watch;
        this.zzc = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cd, code lost:
    
        if (r12.zzw(r11, r0) == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01c5, code lost:
    
        if (r12.zzx(r11, r0) == r1) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(ConnectionState connectionState, Continuation continuation) {
        zzfui zzfuiVar;
        if (continuation instanceof zzfui) {
            zzfuiVar = (zzfui) continuation;
            int i = zzfuiVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfuiVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzfuiVar = new zzfui(this, continuation);
            }
        }
        Object objZzy = zzfuiVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfuiVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objZzy);
            if (connectionState == ConnectionState.BLUETOOTH) {
                zzfut zzfutVar = this.zza;
                Watch watch = this.zzb;
                zzfuiVar.zzc = 1;
                objZzy = zzfutVar.zzy(watch, zzfuiVar);
                if (objZzy != coroutine_suspended) {
                    if (((Boolean) objZzy).booleanValue()) {
                    }
                    return Unit.INSTANCE;
                }
            } else {
                String[] strArr = zzfut.zzn;
                String str = strArr[0];
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    new StringBuilder(String.valueOf(connectionState).length() + 37);
                    Objects.toString(connectionState);
                    for (String str2 : StringsKt.chunked("Watch disconnected. connectionState: ".concat(String.valueOf(connectionState)), length)) {
                        String str3 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                        sb.append(str3);
                        sb.append(" ");
                        sb.append(str2);
                        Log.d(strArr[0], sb.toString());
                    }
                }
                zzfut zzfutVar2 = this.zza;
                Watch watch2 = this.zzb;
                zzfuiVar.zzc = 3;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZzy);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objZzy);
        if (((Boolean) objZzy).booleanValue()) {
            String[] strArr2 = zzfut.zzn;
            String str4 = strArr2[0];
            if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                for (String str5 : StringsKt.chunked("Non-BLE watch connected", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str6 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb2.append(str6);
                    sb2.append(" ");
                    sb2.append(str5);
                    Log.d(strArr2[0], sb2.toString());
                }
            }
        } else {
            String[] strArr3 = zzfut.zzn;
            String str7 = strArr3[0];
            if (zzbne.zza() ? Log.isLoggable(str7, 3) : Log.isLoggable(str7, 4)) {
                for (String str8 : StringsKt.chunked("BLE watch connected", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str9 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                    sb3.append(str9);
                    sb3.append(" ");
                    sb3.append(str8);
                    Log.d(strArr3[0], sb3.toString());
                }
            }
            zzfut zzfutVar3 = this.zza;
            String str10 = this.zzc;
            zzfuiVar.zzc = 2;
        }
        return Unit.INSTANCE;
    }
}
