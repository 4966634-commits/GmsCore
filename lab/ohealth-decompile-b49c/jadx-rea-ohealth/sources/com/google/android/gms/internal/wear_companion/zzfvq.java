package com.google.android.gms.internal.wear_companion;

import android.os.SystemClock;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.InterruptibleKt;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
final class zzfvq extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzc = 0;
    int zza;
    final /* synthetic */ zzfvs zzb;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfvq(zzfvs zzfvsVar, Continuation continuation) {
        super(2, continuation);
        this.zzb = zzfvsVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfvq zzfvqVar = new zzfvq(this.zzb, continuation);
        zzfvqVar.zzd = obj;
        return zzfvqVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfvq) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0104, code lost:
    
        if (r7.send(r9, r20) != r2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0128, code lost:
    
        if (r7 == r2) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0277, code lost:
    
        if (r3.zzq(r0, r20) != r2) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e7 A[Catch: all -> 0x01cc, Exception -> 0x01cf, TryCatch #6 {Exception -> 0x01cf, all -> 0x01cc, blocks: (B:41:0x012a, B:43:0x013d, B:30:0x00e1, B:32:0x00e7, B:34:0x00f3, B:36:0x0106, B:39:0x0118, B:21:0x005d, B:23:0x0065, B:26:0x0070, B:27:0x00a9, B:29:0x00af, B:24:0x006a), top: B:97:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01f1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0128 -> B:41:0x012a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        char c;
        int i2;
        int i3;
        CoroutineScope coroutineScope;
        Object objRunInterruptible$default;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.zza;
        int i5 = 2;
        int i6 = 1;
        try {
            try {
                try {
                } catch (Exception e) {
                    e = e;
                    i2 = 1;
                    c = 0;
                }
                if (i4 == 0) {
                    ResultKt.throwOnFailure(obj);
                    coroutineScope = (CoroutineScope) this.zzd;
                    String[] strArr = this.zzb.zzj;
                    c = 0;
                    try {
                        String str = strArr[0];
                        if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                            int length = (4063 - strArr[1].length()) - strArr[0].length();
                            String name = Thread.currentThread().getName();
                            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 32);
                            sb.append("Bluetooth write loop started on ");
                            sb.append(name);
                            for (String str2 : StringsKt.chunked(sb.toString(), length)) {
                                String str3 = strArr[1];
                                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                                sb2.append(str3);
                                sb2.append(" ");
                                sb2.append(str2);
                                Log.d(strArr[0], sb2.toString());
                            }
                        }
                        if (!CoroutineScopeKt.isActive(coroutineScope)) {
                        }
                    } catch (Exception e2) {
                        e = e2;
                        i2 = i6;
                        zzfvs zzfvsVar = this.zzb;
                        this.zzd = null;
                        i3 = 3;
                        this.zza = 3;
                    } catch (Throwable th) {
                        th = th;
                        i = i6;
                        String[] strArr2 = this.zzb.zzj;
                        String str4 = strArr2[c];
                        if (zzbne.zza() ? Log.isLoggable(str4, 3) : Log.isLoggable(str4, 4)) {
                            for (String str5 : StringsKt.chunked("Bluetooth write loop ended on ".concat(String.valueOf(Thread.currentThread().getName())), (4063 - strArr2[i].length()) - strArr2[c].length())) {
                                String str6 = strArr2[i];
                                StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                                sb3.append(str6);
                                sb3.append(" ");
                                sb3.append(str5);
                                Log.d(strArr2[c], sb3.toString());
                            }
                        }
                        throw th;
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            ResultKt.throwOnFailure(obj);
                            i3 = 3;
                            i2 = 1;
                            c = 0;
                            String[] strArr3 = this.zzb.zzj;
                            String str7 = strArr3[c];
                            if (zzbne.zza() ? Log.isLoggable(str7, i3) : Log.isLoggable(str7, 4)) {
                                for (String str8 : StringsKt.chunked("Bluetooth write loop ended on ".concat(String.valueOf(Thread.currentThread().getName())), (4063 - strArr3[i2].length()) - strArr3[c].length())) {
                                    String str9 = strArr3[i2];
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(str9).length() + 1 + String.valueOf(str8).length());
                                    sb4.append(str9);
                                    sb4.append(" ");
                                    sb4.append(str8);
                                    Log.d(strArr3[c], sb4.toString());
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        coroutineScope = (CoroutineScope) this.zzd;
                        ResultKt.throwOnFailure(obj);
                        objRunInterruptible$default = obj;
                        c = 0;
                        Intrinsics.checkNotNull(objRunInterruptible$default);
                        byte[] bArr = (byte[]) objRunInterruptible$default;
                        zzfvs zzfvsVar2 = this.zzb;
                        String[] strArr4 = zzfvsVar2.zzj;
                        if (Log.isLoggable(strArr4[c], i5)) {
                            try {
                                int length2 = (4063 - strArr4[i6].length()) - strArr4[c].length();
                                zzfwq zzfwqVarZza = zzfwq.zza.zza(bArr[c]);
                                int length3 = bArr.length;
                                StringBuilder sb5 = new StringBuilder(String.valueOf(zzfwqVarZza).length() + 27 + String.valueOf(length3).length() + 1);
                                sb5.append("Writing [");
                                sb5.append(zzfwqVarZza);
                                sb5.append("] packet of size [");
                                sb5.append(length3);
                                sb5.append("]");
                                for (String str10 : StringsKt.chunked(sb5.toString(), length2)) {
                                    String str11 = strArr4[i2];
                                    StringBuilder sb6 = new StringBuilder(String.valueOf(str11).length() + 1 + String.valueOf(str10).length());
                                    sb6.append(str11);
                                    sb6.append(" ");
                                    sb6.append(str10);
                                    Log.v(strArr4[c], sb6.toString());
                                }
                            } catch (Exception e3) {
                                e = e3;
                                zzfvs zzfvsVar3 = this.zzb;
                                this.zzd = null;
                                i3 = 3;
                                this.zza = 3;
                            }
                            i2 = i6;
                        } else {
                            i2 = i6;
                        }
                        zzfvsVar2.zzd.write(bArr);
                        zzfvsVar2.zzh.zza().zzb(SystemClock.elapsedRealtime(), bArr.length);
                        i6 = i2;
                        i5 = 2;
                        if (!CoroutineScopeKt.isActive(coroutineScope)) {
                            zzfvs zzfvsVar4 = this.zzb;
                            if (zzfvsVar4.zzc().isEmpty()) {
                                SendChannel sendChannel = zzfvsVar4.zze;
                                zzfve zzfveVar = new zzfve(zzfvsVar4);
                                this.zzd = coroutineScope;
                                this.zza = i6;
                            } else {
                                final zzfvs zzfvsVar5 = this.zzb;
                                Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfvp
                                    @Override // kotlin.jvm.functions.Function0
                                    public final /* synthetic */ Object invoke() {
                                        return (byte[]) zzfvsVar5.zzc().take();
                                    }
                                };
                                this.zzd = coroutineScope;
                                this.zza = i5;
                                objRunInterruptible$default = InterruptibleKt.runInterruptible$default(null, function0, this, i6, null);
                            }
                            return coroutine_suspended;
                        }
                        int i7 = i6;
                        String[] strArr5 = this.zzb.zzj;
                        if (Log.isLoggable(strArr5[c], zzbne.zza() ? 3 : 4)) {
                            for (String str12 : StringsKt.chunked("Bluetooth write loop ended on ".concat(String.valueOf(Thread.currentThread().getName())), (4063 - strArr5[i7].length()) - strArr5[c].length())) {
                                String str13 = strArr5[i7];
                                StringBuilder sb7 = new StringBuilder(String.valueOf(str13).length() + 1 + String.valueOf(str12).length());
                                sb7.append(str13);
                                sb7.append(" ");
                                sb7.append(str12);
                                Log.d(strArr5[c], sb7.toString());
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    coroutineScope = (CoroutineScope) this.zzd;
                    ResultKt.throwOnFailure(obj);
                    c = 0;
                    this.zzb.zzg.zza();
                    final zzfvs zzfvsVar52 = this.zzb;
                    Function0 function02 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfvp
                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Object invoke() {
                            return (byte[]) zzfvsVar52.zzc().take();
                        }
                    };
                    this.zzd = coroutineScope;
                    this.zza = i5;
                    objRunInterruptible$default = InterruptibleKt.runInterruptible$default(null, function02, this, i6, null);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            i = 1;
            c = 0;
        }
    }
}
