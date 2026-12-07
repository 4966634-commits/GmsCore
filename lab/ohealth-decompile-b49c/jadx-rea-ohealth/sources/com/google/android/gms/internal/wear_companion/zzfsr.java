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
final class zzfsr extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    int zzd;
    final /* synthetic */ zzftd zze;
    final /* synthetic */ BluetoothServerSocket zzf;
    final /* synthetic */ SendChannel zzg;
    private /* synthetic */ Object zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfsr(zzftd zzftdVar, BluetoothServerSocket bluetoothServerSocket, SendChannel sendChannel, Continuation continuation) {
        super(2, continuation);
        this.zze = zzftdVar;
        this.zzf = bluetoothServerSocket;
        this.zzg = sendChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfsr zzfsrVar = new zzfsr(this.zze, this.zzf, this.zzg, continuation);
        zzfsrVar.zzh = obj;
        return zzfsrVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfsr) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:16|94|18|(1:20)|(4:22|(0)(0)|(0)|35)|40) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0149, code lost:
    
        if (r7.send(r8, r18) != r2) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0167, code lost:
    
        r7 = com.google.android.gms.internal.wear_companion.zzftd.zzu;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0171, code lost:
    
        if (android.util.Log.isLoggable(r7[r16], 6) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0173, code lost:
    
        r8 = kotlin.text.StringsKt.chunked("Exception while trying to accept l2cap socket. Giving up.", (4063 - r7[1].length()) - r7[r16].length()).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0192, code lost:
    
        r9 = r8.next();
        r14 = r7[1];
        android.util.Log.e(r7[r16], com.google.android.gms.internal.wear_companion.zzfsh.zzc(java.lang.String.valueOf(r14).length(), true, r9, " ", r14), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01b0, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.isActive(r13) == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01b3, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01b4, code lost:
    
        r7 = com.google.android.gms.internal.wear_companion.zzftd.zzu;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01bf, code lost:
    
        if (android.util.Log.isLoggable(r7[r16], 5) != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01c1, code lost:
    
        r8 = kotlin.text.StringsKt.chunked("Exception while trying to accept l2cap socket on. Retrying...", (4063 - r7[1].length()) - r7[r16].length()).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01e0, code lost:
    
        r9 = r8.next();
        r14 = r7[1];
        android.util.Log.w(r7[r16], com.google.android.gms.internal.wear_companion.zzfsh.zzc(java.lang.String.valueOf(r14).length(), true, r9, " ", r14), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062 A[Catch: all -> 0x0154, IOException -> 0x0158, TRY_ENTER, TRY_LEAVE, TryCatch #1 {IOException -> 0x0158, blocks: (B:6:0x001f, B:16:0x0062, B:10:0x0036), top: B:96:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b1 A[Catch: all -> 0x00b6, IOException -> 0x00b9, TryCatch #0 {IOException -> 0x00b9, blocks: (B:18:0x0074, B:20:0x009e, B:22:0x00a3, B:24:0x00b1, B:31:0x00c2, B:32:0x00fa, B:34:0x0100, B:35:0x011a, B:29:0x00bc), top: B:94:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc A[Catch: all -> 0x00b6, IOException -> 0x00b9, TryCatch #0 {IOException -> 0x00b9, blocks: (B:18:0x0074, B:20:0x009e, B:22:0x00a3, B:24:0x00b1, B:31:0x00c2, B:32:0x00fa, B:34:0x0100, B:35:0x011a, B:29:0x00bc), top: B:94:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c2 A[Catch: all -> 0x00b6, IOException -> 0x00b9, TryCatch #0 {IOException -> 0x00b9, blocks: (B:18:0x0074, B:20:0x009e, B:22:0x00a3, B:24:0x00b1, B:31:0x00c2, B:32:0x00fa, B:34:0x0100, B:35:0x011a, B:29:0x00bc), top: B:94:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0167 A[Catch: all -> 0x00b6, TryCatch #4 {all -> 0x00b6, blocks: (B:18:0x0074, B:20:0x009e, B:22:0x00a3, B:24:0x00b1, B:31:0x00c2, B:32:0x00fa, B:34:0x0100, B:35:0x011a, B:29:0x00bc, B:45:0x015b, B:47:0x0167, B:49:0x0173, B:50:0x018c, B:52:0x0192, B:53:0x01ac, B:56:0x01b3, B:57:0x01b4, B:59:0x01c1, B:60:0x01da, B:62:0x01e0), top: B:94:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01b4 A[Catch: all -> 0x00b6, TryCatch #4 {all -> 0x00b6, blocks: (B:18:0x0074, B:20:0x009e, B:22:0x00a3, B:24:0x00b1, B:31:0x00c2, B:32:0x00fa, B:34:0x0100, B:35:0x011a, B:29:0x00bc, B:45:0x015b, B:47:0x0167, B:49:0x0173, B:50:0x018c, B:52:0x0192, B:53:0x01ac, B:56:0x01b3, B:57:0x01b4, B:59:0x01c1, B:60:0x01da, B:62:0x01e0), top: B:94:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01fa  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x014c -> B:14:0x005c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        char c;
        Throwable th;
        CoroutineScope coroutineScope;
        int psm;
        Object result;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzd;
        int i2 = 4;
        int i3 = 3;
        try {
            try {
            } catch (IOException e) {
                e = e;
                c = 0;
                if (!this.zze.zzs.zzb()) {
                }
                i2 = 4;
                i3 = 3;
                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                }
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.zzh;
                zzftd zzftdVar = this.zze;
                zzftdVar.zzs.zza();
                psm = this.zzf.getPsm();
                zzftdVar.zzg.zzc(psm);
            } else if (i != 1) {
                psm = this.zzc;
                coroutineScope = (CoroutineScope) this.zzh;
                ResultKt.throwOnFailure(obj);
            } else {
                psm = this.zzc;
                coroutineScope = (CoroutineScope) this.zzh;
                ResultKt.throwOnFailure(obj);
                result = obj;
                c = 0;
                BluetoothSocket bluetoothSocket = (BluetoothSocket) result;
                String[] strArr = zzftd.zzu;
                str = strArr[c];
                if (!zzbne.zza() ? Log.isLoggable(str, i3) : Log.isLoggable(str, i2)) {
                    int length = (4063 - strArr[1].length()) - strArr[c].length();
                    String address = bluetoothSocket.getRemoteDevice().getAddress();
                    StringBuilder sb = new StringBuilder(String.valueOf(address).length() + 23);
                    sb.append("l2cap socket accepted: ");
                    sb.append(address);
                    for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                        String str3 = strArr[1];
                        Log.d(strArr[c], zzfsh.zzc(String.valueOf(str3).length(), true, str2, " ", str3));
                    }
                }
                SendChannel sendChannel = this.zzg;
                StringBuilder sb2 = new StringBuilder(String.valueOf(psm).length() + 6);
                sb2.append("l2cap:");
                sb2.append(psm);
                zzfsh zzfshVar = new zzfsh(bluetoothSocket, sb2.toString());
                this.zzh = coroutineScope;
                this.zza = null;
                this.zzb = null;
                this.zzc = psm;
                this.zzd = 2;
            }
            if (!CoroutineScopeKt.isActive(coroutineScope)) {
                try {
                    this.zze.zzg.zzb();
                    this.zzf.close();
                } catch (IOException e2) {
                    String[] strArr2 = zzftd.zzu;
                    if (Log.isLoggable(strArr2[0], zzbne.zza() ? 3 : 4)) {
                        for (String str4 : StringsKt.chunked("Error closing l2cap server socket.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                            String str5 = strArr2[1];
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 1 + String.valueOf(str4).length());
                            sb3.append(str5);
                            sb3.append(" ");
                            sb3.append(str4);
                            Log.d(strArr2[0], sb3.toString(), e2);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            try {
                BluetoothServerSocket bluetoothServerSocket = this.zzf;
                zzftd zzftdVar2 = this.zze;
                this.zzh = coroutineScope;
                this.zza = bluetoothServerSocket;
                this.zzb = zzftdVar2;
                this.zzc = psm;
                this.zzd = 1;
                CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                cancellableContinuationImpl.invokeOnCancellation(new zzfsp(bluetoothServerSocket, zzftdVar2));
                BluetoothSocket bluetoothSocketAccept = bluetoothServerSocket.accept();
                Intrinsics.checkNotNullExpressionValue(bluetoothSocketAccept, "accept(...)");
                cancellableContinuationImpl.resume((CancellableContinuationImpl) bluetoothSocketAccept, (Function1<? super Throwable, Unit>) zzfsq.zza);
                result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result != coroutine_suspended) {
                    BluetoothSocket bluetoothSocket2 = (BluetoothSocket) result;
                    String[] strArr3 = zzftd.zzu;
                    str = strArr3[c];
                    if (!zzbne.zza() ? Log.isLoggable(str, i3) : Log.isLoggable(str, i2)) {
                    }
                    SendChannel sendChannel2 = this.zzg;
                    StringBuilder sb22 = new StringBuilder(String.valueOf(psm).length() + 6);
                    sb22.append("l2cap:");
                    sb22.append(psm);
                    zzfsh zzfshVar2 = new zzfsh(bluetoothSocket2, sb22.toString());
                    this.zzh = coroutineScope;
                    this.zza = null;
                    this.zzb = null;
                    this.zzc = psm;
                    this.zzd = 2;
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                th = th;
                try {
                    this.zze.zzg.zzb();
                    this.zzf.close();
                    throw th;
                } catch (IOException e3) {
                    String[] strArr4 = zzftd.zzu;
                    if (!Log.isLoggable(strArr4[c], zzbne.zza() ? 3 : 4)) {
                        throw th;
                    }
                    for (String str6 : StringsKt.chunked("Error closing l2cap server socket.", (4063 - strArr4[1].length()) - strArr4[c].length())) {
                        String str7 = strArr4[1];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str7).length() + 1 + String.valueOf(str6).length());
                        sb4.append(str7);
                        sb4.append(" ");
                        sb4.append(str6);
                        Log.d(strArr4[c], sb4.toString(), e3);
                    }
                    throw th;
                }
            }
            c = 0;
        } catch (Throwable th3) {
            th = th3;
            c = 0;
            th = th;
            this.zze.zzg.zzb();
            this.zzf.close();
            throw th;
        }
    }
}
