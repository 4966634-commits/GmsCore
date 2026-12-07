package com.google.android.gms.internal.wear_companion;

import android.os.SystemClock;
import android.util.Log;
import com.oplus.aiunit.vision.qxe;
import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
final class zzfvn extends SuspendLambda implements Function2 {
    public static final /* synthetic */ int zzg = 0;
    Object zza;
    Object zzb;
    int zzc;
    int zzd;
    int zze;
    final /* synthetic */ zzfvs zzf;
    private /* synthetic */ Object zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfvn(zzfvs zzfvsVar, Continuation continuation) {
        super(2, continuation);
        this.zzf = zzfvsVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzfvn zzfvnVar = new zzfvn(this.zzf, continuation);
        zzfvnVar.zzh = obj;
        return zzfvnVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfvn) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0112, code lost:
    
        if (r8 != r2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x031c, code lost:
    
        if (r3.zzq(r0, r19) != r2) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f9 A[Catch: all -> 0x0265, Exception -> 0x026a, TryCatch #0 {all -> 0x0265, blocks: (B:6:0x001a, B:9:0x0031, B:62:0x0226, B:64:0x0234, B:59:0x020c, B:32:0x00f3, B:34:0x00f9, B:36:0x0114, B:38:0x011c, B:40:0x012a, B:43:0x0135, B:44:0x014e, B:46:0x0154, B:47:0x0186, B:41:0x012f, B:58:0x01ff, B:12:0x0042, B:15:0x0052, B:17:0x0060, B:22:0x008e, B:23:0x00a5, B:25:0x00ab, B:31:0x00e9, B:18:0x0065), top: B:110:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0234 A[Catch: all -> 0x0265, Exception -> 0x026a, TRY_LEAVE, TryCatch #0 {all -> 0x0265, blocks: (B:6:0x001a, B:9:0x0031, B:62:0x0226, B:64:0x0234, B:59:0x020c, B:32:0x00f3, B:34:0x00f9, B:36:0x0114, B:38:0x011c, B:40:0x012a, B:43:0x0135, B:44:0x014e, B:46:0x0154, B:47:0x0186, B:41:0x012f, B:58:0x01ff, B:12:0x0042, B:15:0x0052, B:17:0x0060, B:22:0x008e, B:23:0x00a5, B:25:0x00ab, B:31:0x00e9, B:18:0x0065), top: B:110:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x026f A[Catch: all -> 0x025f, Exception -> 0x0262, TRY_LEAVE, TryCatch #4 {Exception -> 0x0262, blocks: (B:66:0x023e, B:75:0x026f), top: B:112:0x023e }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x028d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0222 -> B:62:0x0226). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i;
        String str;
        int i2;
        CoroutineScope coroutineScope;
        final Ref.IntRef intRef;
        Object objZza;
        Ref.IntRef intRef2;
        Ref.IntRef intRef3;
        CoroutineScope coroutineScope2;
        int i3;
        int i4;
        Object objZzr;
        Number number;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.zze;
        int i6 = 2;
        Object obj2 = null;
        int i7 = 4;
        int i8 = 1;
        try {
            try {
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope3 = (CoroutineScope) this.zzh;
            String[] strArr = this.zzf.zzj;
            String str2 = strArr[0];
            if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                try {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    String name = Thread.currentThread().getName();
                    i2 = 0;
                    StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 31);
                    sb.append("Bluetooth read loop started on ");
                    sb.append(name);
                    for (String str3 : StringsKt.chunked(sb.toString(), length)) {
                        String str4 = strArr[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb2.append(str4);
                        sb2.append(" ");
                        sb2.append(str3);
                        Log.d(strArr[0], sb2.toString());
                    }
                } catch (Exception e2) {
                    e = e2;
                    i = i8;
                    zzfvs zzfvsVar = this.zzf;
                    this.zzh = null;
                    this.zza = null;
                    this.zzb = null;
                    this.zze = 3;
                } catch (Throwable th2) {
                    th = th2;
                    i = 1;
                    String[] strArr2 = this.zzf.zzj;
                    str = strArr2[0];
                    if (!zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    }
                    throw th;
                }
            } else {
                i2 = 0;
            }
            coroutineScope = coroutineScope3;
            intRef = new Ref.IntRef();
            if (CoroutineScopeKt.isActive(coroutineScope)) {
            }
        } else if (i5 == 1) {
            intRef = (Ref.IntRef) this.zza;
            coroutineScope = (CoroutineScope) this.zzh;
            ResultKt.throwOnFailure(obj);
            i2 = 0;
            objZza = obj;
            int iIntValue = ((Number) objZza).intValue();
            if (iIntValue < 0) {
                zzfvs zzfvsVar2 = this.zzf;
                String[] strArr3 = zzfvsVar2.zzj;
                String str5 = strArr3[i2];
                if (zzbne.zza() ? Log.isLoggable(str5, 3) : Log.isLoggable(str5, i7)) {
                    for (String str6 : StringsKt.chunked("Reached end of stream. Finishing.", (4063 - strArr3[i8].length()) - strArr3[i2].length())) {
                        String str7 = strArr3[i8];
                        StringBuilder sb3 = new StringBuilder(String.valueOf(str7).length() + i8 + String.valueOf(str6).length());
                        sb3.append(str7);
                        sb3.append(" ");
                        sb3.append(str6);
                        Log.d(strArr3[i2], sb3.toString());
                    }
                }
                Unit unit = Unit.INSTANCE;
                String[] strArr4 = zzfvsVar2.zzj;
                String str8 = strArr4[i2];
                if (zzbne.zza() ? Log.isLoggable(str8, 3) : Log.isLoggable(str8, i7)) {
                    for (String str9 : StringsKt.chunked("Bluetooth read loop ended on ".concat(String.valueOf(Thread.currentThread().getName())), (4063 - strArr4[i8].length()) - strArr4[i2].length())) {
                        String str10 = strArr4[i8];
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str10).length() + i8 + String.valueOf(str9).length());
                        sb4.append(str10);
                        sb4.append(" ");
                        sb4.append(str9);
                        Log.d(strArr4[i2], sb4.toString());
                    }
                }
                return unit;
            }
            int i9 = iIntValue + intRef.element;
            intRef2 = new Ref.IntRef();
            intRef3 = intRef;
            coroutineScope2 = coroutineScope;
            i3 = i9;
            i4 = i2;
            zzfvs zzfvsVar3 = this.zzf;
            byte[] bArr = zzfvsVar3.zzm;
            this.zzh = coroutineScope2;
            this.zza = intRef3;
            this.zzb = intRef2;
            this.zzc = i3;
            this.zzd = i4;
            this.zze = i6;
            objZzr = zzfvsVar3.zzr(bArr, i4, i3, this);
            if (objZzr == coroutine_suspended) {
            }
            number = (Number) objZzr;
            intRef2.element = number.intValue();
            if (number.intValue() > 0) {
            }
        } else {
            if (i5 != 2) {
                ResultKt.throwOnFailure(obj);
                i = 1;
                String[] strArr5 = this.zzf.zzj;
                String str11 = strArr5[0];
                if (zzbne.zza() ? Log.isLoggable(str11, 3) : Log.isLoggable(str11, 4)) {
                    for (String str12 : StringsKt.chunked("Bluetooth read loop ended on ".concat(String.valueOf(Thread.currentThread().getName())), (4063 - strArr5[i].length()) - strArr5[0].length())) {
                        String str13 = strArr5[i];
                        StringBuilder sb5 = new StringBuilder(String.valueOf(str13).length() + 1 + String.valueOf(str12).length());
                        sb5.append(str13);
                        sb5.append(" ");
                        sb5.append(str12);
                        Log.d(strArr5[0], sb5.toString());
                    }
                }
                return Unit.INSTANCE;
            }
            i4 = this.zzd;
            i3 = this.zzc;
            intRef2 = (Ref.IntRef) this.zzb;
            intRef3 = (Ref.IntRef) this.zza;
            coroutineScope2 = (CoroutineScope) this.zzh;
            ResultKt.throwOnFailure(obj);
            i2 = 0;
            objZzr = obj;
            number = (Number) objZzr;
            intRef2.element = number.intValue();
            if (number.intValue() > 0) {
                try {
                    try {
                        zzfvs zzfvsVar4 = this.zzf;
                        qxe.a(zzfvsVar4.zzo, zzfvh.zza, zzfvh.zzc);
                        int i10 = intRef2.element;
                        i4 += i10;
                        i3 -= i10;
                        zzfvsVar4.zzh.zzb().zzb(SystemClock.elapsedRealtime(), intRef2.element);
                        i8 = i;
                        i6 = 2;
                        zzfvs zzfvsVar32 = this.zzf;
                        byte[] bArr2 = zzfvsVar32.zzm;
                        this.zzh = coroutineScope2;
                        this.zza = intRef3;
                        this.zzb = intRef2;
                        this.zzc = i3;
                        this.zzd = i4;
                        this.zze = i6;
                        objZzr = zzfvsVar32.zzr(bArr2, i4, i3, this);
                    } catch (Exception e3) {
                        e = e3;
                        zzfvs zzfvsVar5 = this.zzf;
                        this.zzh = null;
                        this.zza = null;
                        this.zzb = null;
                        this.zze = 3;
                    }
                    if (objZzr == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    number = (Number) objZzr;
                    intRef2.element = number.intValue();
                    if (number.intValue() > 0) {
                        int i11 = i8;
                        zzfvs zzfvsVar6 = this.zzf;
                        System.arraycopy(zzfvsVar6.zzm, i4, zzfvsVar6.zzm, i2, i3);
                        intRef3.element = i3;
                        intRef = intRef3;
                        coroutineScope = coroutineScope2;
                        i8 = i11;
                        i6 = 2;
                        obj2 = null;
                        i7 = 4;
                        i2 = 0;
                        if (CoroutineScopeKt.isActive(coroutineScope)) {
                            int i12 = i8;
                            String[] strArr6 = this.zzf.zzj;
                            String str14 = strArr6[0];
                            if (zzbne.zza() ? Log.isLoggable(str14, 3) : Log.isLoggable(str14, 4)) {
                                for (String str15 : StringsKt.chunked("Bluetooth read loop ended on ".concat(String.valueOf(Thread.currentThread().getName())), (4063 - strArr6[i12].length()) - strArr6[0].length())) {
                                    String str16 = strArr6[i12];
                                    StringBuilder sb6 = new StringBuilder(String.valueOf(str16).length() + 1 + String.valueOf(str15).length());
                                    sb6.append(str16);
                                    sb6.append(" ");
                                    sb6.append(str15);
                                    Log.d(strArr6[0], sb6.toString());
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        final zzfvs zzfvsVar7 = this.zzf;
                        InputStream inputStream = zzfvsVar7.zzc;
                        Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfvm
                            @Override // kotlin.jvm.functions.Function0
                            public final /* synthetic */ Object invoke() {
                                zzfvs zzfvsVar8 = zzfvsVar7;
                                InputStream inputStream2 = zzfvsVar8.zzc;
                                byte[] bArr3 = zzfvsVar8.zzm;
                                Ref.IntRef intRef4 = intRef;
                                return new Integer(inputStream2.read(bArr3, intRef4.element, zzfvsVar8.zzl - intRef4.element));
                            }
                        };
                        this.zzh = coroutineScope;
                        this.zza = intRef;
                        this.zzb = obj2;
                        this.zze = i8;
                        objZza = zzbmb.zza(inputStream, EmptyCoroutineContext.INSTANCE, function0, this);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    String[] strArr22 = this.zzf.zzj;
                    str = strArr22[0];
                    if (!zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                        for (String str17 : StringsKt.chunked("Bluetooth read loop ended on ".concat(String.valueOf(Thread.currentThread().getName())), (4063 - strArr22[i].length()) - strArr22[0].length())) {
                            String str18 = strArr22[i];
                            StringBuilder sb7 = new StringBuilder(String.valueOf(str18).length() + 1 + String.valueOf(str17).length());
                            sb7.append(str18);
                            sb7.append(" ");
                            sb7.append(str17);
                            Log.d(strArr22[0], sb7.toString());
                        }
                    }
                    throw th;
                }
                i = i8;
            }
        }
    }
}
