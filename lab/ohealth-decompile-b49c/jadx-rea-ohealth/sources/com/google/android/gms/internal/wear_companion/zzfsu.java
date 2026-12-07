package com.google.android.gms.internal.wear_companion;

import android.bluetooth.BluetoothServerSocket;
import android.bluetooth.BluetoothSocket;
import android.util.Log;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
final class zzfsu extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzftd zzd;
    final /* synthetic */ SendChannel zze;
    final /* synthetic */ String zzf;
    final /* synthetic */ BluetoothServerSocket zzg;
    private /* synthetic */ Object zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfsu(zzftd zzftdVar, SendChannel sendChannel, String str, BluetoothServerSocket bluetoothServerSocket, Continuation continuation) {
        super(2, continuation);
        this.zzd = zzftdVar;
        this.zze = sendChannel;
        this.zzf = str;
        this.zzg = bluetoothServerSocket;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfsu zzfsuVar = new zzfsu(this.zzd, this.zze, this.zzf, this.zzg, continuation);
        zzfsuVar.zzh = obj;
        return zzfsuVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfsu) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:16|17|120|18|(1:20)(1:23)|(4:116|25|(6:28|29|114|30|135|26)|134)(1:34)|33|35|(1:37)|(4:39|(0)(0)|(0)|56)|61) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0091, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0092, code lost:
    
        r20 = r3;
        r19 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01cc, code lost:
    
        if (r3.send(r7, r21) != r2) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c A[Catch: all -> 0x01db, IOException -> 0x01df, TRY_ENTER, TRY_LEAVE, TryCatch #5 {IOException -> 0x01df, blocks: (B:6:0x0021, B:16:0x005c, B:10:0x003a), top: B:123:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0130 A[Catch: all -> 0x0136, IOException -> 0x0139, TryCatch #0 {IOException -> 0x0139, blocks: (B:30:0x00eb, B:35:0x0103, B:37:0x011b, B:39:0x0120, B:41:0x0130, B:48:0x0145, B:49:0x018e, B:51:0x0194, B:46:0x013e), top: B:114:0x00eb }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013e A[Catch: all -> 0x0136, IOException -> 0x0139, TryCatch #0 {IOException -> 0x0139, blocks: (B:30:0x00eb, B:35:0x0103, B:37:0x011b, B:39:0x0120, B:41:0x0130, B:48:0x0145, B:49:0x018e, B:51:0x0194, B:46:0x013e), top: B:114:0x00eb }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0145 A[Catch: all -> 0x0136, IOException -> 0x0139, TryCatch #0 {IOException -> 0x0139, blocks: (B:30:0x00eb, B:35:0x0103, B:37:0x011b, B:39:0x0120, B:41:0x0130, B:48:0x0145, B:49:0x018e, B:51:0x0194, B:46:0x013e), top: B:114:0x00eb }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f0 A[Catch: all -> 0x0136, TRY_ENTER, TryCatch #3 {all -> 0x0136, blocks: (B:18:0x006a, B:20:0x008c, B:25:0x009f, B:26:0x00d1, B:28:0x00d7, B:30:0x00eb, B:66:0x01e2, B:69:0x01f0, B:71:0x01ff, B:72:0x0234, B:74:0x023a, B:75:0x0255, B:78:0x025d, B:79:0x025e, B:81:0x026d, B:82:0x02a2, B:84:0x02a8, B:35:0x0103, B:37:0x011b, B:39:0x0120, B:41:0x0130, B:48:0x0145, B:49:0x018e, B:51:0x0194, B:53:0x01a3, B:56:0x01b5, B:46:0x013e, B:23:0x0098), top: B:120:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x025e A[Catch: all -> 0x0136, TryCatch #3 {all -> 0x0136, blocks: (B:18:0x006a, B:20:0x008c, B:25:0x009f, B:26:0x00d1, B:28:0x00d7, B:30:0x00eb, B:66:0x01e2, B:69:0x01f0, B:71:0x01ff, B:72:0x0234, B:74:0x023a, B:75:0x0255, B:78:0x025d, B:79:0x025e, B:81:0x026d, B:82:0x02a2, B:84:0x02a8, B:35:0x0103, B:37:0x011b, B:39:0x0120, B:41:0x0130, B:48:0x0145, B:49:0x018e, B:51:0x0194, B:53:0x01a3, B:56:0x01b5, B:46:0x013e, B:23:0x0098), top: B:120:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02c3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01cf -> B:14:0x0056). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        char c;
        String str;
        String str2;
        Throwable th;
        CoroutineScope coroutineScope;
        Object result;
        String str3;
        BluetoothServerSocket bluetoothServerSocket;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzc;
        String str4 = " on ";
        String str5 = "rfcomm socket accept on ";
        int i2 = 3;
        int i3 = 1;
        try {
            try {
            } catch (IOException e) {
                e = e;
                str = str4;
                str2 = str5;
                c = 0;
                if (this.zzd.zzs.zzb()) {
                }
                str5 = str2;
                str4 = str;
                i2 = 3;
                i3 = 1;
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                }
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.zzh;
                this.zzd.zzs.zza();
            } else if (i != 1) {
                coroutineScope = (CoroutineScope) this.zzh;
                ResultKt.throwOnFailure(obj);
            } else {
                coroutineScope = (CoroutineScope) this.zzh;
                ResultKt.throwOnFailure(obj);
                result = obj;
                str2 = "rfcomm socket accept on ";
                c = 0;
                BluetoothSocket bluetoothSocket = (BluetoothSocket) result;
                String[] strArr = zzftd.zzu;
                String str6 = this.zzf;
                str3 = strArr[c];
                if (!zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                    int length = (4063 - strArr[1].length()) - strArr[c].length();
                    String address = bluetoothSocket.getRemoteDevice().getAddress();
                    StringBuilder sb = new StringBuilder(String.valueOf(address).length() + 28 + String.valueOf(str6).length());
                    sb.append("rfcomm socket accepted: ");
                    sb.append(address);
                    sb.append(str4);
                    sb.append(str6);
                    for (String str7 : StringsKt.chunked(sb.toString(), length)) {
                        String str8 = strArr[1];
                        str = str4;
                        try {
                        } catch (IOException e2) {
                            e = e2;
                            if (this.zzd.zzs.zzb()) {
                            }
                            str5 = str2;
                            str4 = str;
                            i2 = 3;
                            i3 = 1;
                            if (CoroutineScopeKt.isActive(coroutineScope)) {
                            }
                        }
                        Log.d(strArr[c], zzfsh.zzc(String.valueOf(str8).length(), true, str7, " ", str8));
                        str4 = str;
                    }
                }
                str = str4;
                SendChannel sendChannel = this.zze;
                zzfsh zzfshVar = new zzfsh(bluetoothSocket, str6);
                this.zzh = coroutineScope;
                this.zza = null;
                this.zzb = null;
                this.zzc = 2;
            }
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                try {
                    this.zzg.close();
                } catch (IOException e3) {
                    String str9 = this.zzf;
                    String[] strArr2 = zzftd.zzu;
                    String str10 = strArr2[0];
                    if (zzbne.zza() ? Log.isLoggable(str10, 3) : Log.isLoggable(str10, 4)) {
                        for (String str11 : StringsKt.chunked("Error closing rfcomm server socket on ".concat(String.valueOf(str9)), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                            String str12 = strArr2[1];
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                            sb2.append(str12);
                            sb2.append(" ");
                            sb2.append(str11);
                            Log.d(strArr2[0], sb2.toString(), e3);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            try {
                BluetoothServerSocket bluetoothServerSocket2 = this.zzg;
                String str13 = this.zzf;
                this.zzh = coroutineScope;
                this.zza = bluetoothServerSocket2;
                this.zzb = str13;
                this.zzc = i3;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), i3);
                cancellableContinuationImpl.initCancellability();
                cancellableContinuationImpl.invokeOnCancellation(new zzfss(bluetoothServerSocket2));
                String[] strArr3 = zzftd.zzu;
                int i4 = i3;
                String str14 = strArr3[0];
                if (zzbne.zza() ? Log.isLoggable(str14, i2) : Log.isLoggable(str14, 4)) {
                    try {
                    } catch (IOException e4) {
                        e = e4;
                        str2 = str5;
                    }
                    int length2 = (4063 - strArr3[i4].length()) - strArr3[0].length();
                    bluetoothServerSocket = bluetoothServerSocket2;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str13).length() + 24);
                    sb3.append(str5);
                    sb3.append(str13);
                    for (String str15 : StringsKt.chunked(sb3.toString(), length2)) {
                        String str16 = strArr3[i4];
                        str2 = str5;
                        try {
                        } catch (IOException e5) {
                            e = e5;
                            str = str4;
                            if (this.zzd.zzs.zzb()) {
                                String[] strArr4 = zzftd.zzu;
                                String str17 = this.zzf;
                                if (Log.isLoggable(strArr4[c], 6)) {
                                    int length3 = (4063 - strArr4[1].length()) - strArr4[c].length();
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(str17).length() + 62);
                                    sb4.append("Exception while trying to accept rfcomm socket on ");
                                    sb4.append(str17);
                                    sb4.append(". Giving up.");
                                    for (String str18 : StringsKt.chunked(sb4.toString(), length3)) {
                                        String str19 = strArr4[1];
                                        Log.e(strArr4[c], zzfsh.zzc(String.valueOf(str19).length(), true, str18, " ", str19), e);
                                    }
                                }
                                if (CoroutineScopeKt.isActive(coroutineScope)) {
                                    throw e;
                                }
                            } else {
                                String[] strArr5 = zzftd.zzu;
                                String str20 = this.zzf;
                                if (Log.isLoggable(strArr5[c], 5)) {
                                    int length4 = (4063 - strArr5[1].length()) - strArr5[c].length();
                                    StringBuilder sb5 = new StringBuilder(String.valueOf(str20).length() + 63);
                                    sb5.append("Exception while trying to accept rfcomm socket on ");
                                    sb5.append(str20);
                                    sb5.append(". Retrying...");
                                    for (String str21 : StringsKt.chunked(sb5.toString(), length4)) {
                                        String str22 = strArr5[1];
                                        Log.w(strArr5[c], zzfsh.zzc(String.valueOf(str22).length(), true, str21, " ", str22), e);
                                    }
                                }
                            }
                            str5 = str2;
                            str4 = str;
                            i2 = 3;
                            i3 = 1;
                            if (CoroutineScopeKt.isActive(coroutineScope)) {
                            }
                        }
                        Log.d(strArr3[0], zzfsh.zzc(String.valueOf(str16).length(), i4, str15, " ", str16));
                        str5 = str2;
                        i4 = 1;
                    }
                } else {
                    bluetoothServerSocket = bluetoothServerSocket2;
                }
                str2 = str5;
                BluetoothSocket bluetoothSocketAccept = bluetoothServerSocket.accept();
                Intrinsics.checkNotNullExpressionValue(bluetoothSocketAccept, "accept(...)");
                cancellableContinuationImpl.resume((CancellableContinuationImpl) bluetoothSocketAccept, (Function1<? super Throwable, Unit>) zzfst.zza);
                result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result != coroutine_suspended) {
                    BluetoothSocket bluetoothSocket2 = (BluetoothSocket) result;
                    String[] strArr6 = zzftd.zzu;
                    String str62 = this.zzf;
                    str3 = strArr6[c];
                    if (!zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                    }
                    str = str4;
                    SendChannel sendChannel2 = this.zze;
                    zzfsh zzfshVar2 = new zzfsh(bluetoothSocket2, str62);
                    this.zzh = coroutineScope;
                    this.zza = null;
                    this.zzb = null;
                    this.zzc = 2;
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                th = th;
                try {
                    this.zzg.close();
                    throw th;
                } catch (IOException e6) {
                    String str23 = this.zzf;
                    String[] strArr7 = zzftd.zzu;
                    String str24 = strArr7[c];
                    if (!(zzbne.zza() ? Log.isLoggable(str24, 3) : Log.isLoggable(str24, 4))) {
                        throw th;
                    }
                    for (String str25 : StringsKt.chunked("Error closing rfcomm server socket on ".concat(String.valueOf(str23)), (4063 - strArr7[1].length()) - strArr7[c].length())) {
                        String str26 = strArr7[1];
                        StringBuilder sb6 = new StringBuilder(String.valueOf(str26).length() + 1 + String.valueOf(str25).length());
                        sb6.append(str26);
                        sb6.append(" ");
                        sb6.append(str25);
                        Log.d(strArr7[c], sb6.toString(), e6);
                    }
                    throw th;
                }
            }
            c = 0;
        } catch (Throwable th3) {
            th = th3;
            c = 0;
            th = th;
            this.zzg.close();
            throw th;
        }
    }
}
