package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.stream.SingleValueStream;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.ActorScope;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes3.dex */
final class zzice extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzicq zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzice(zzicq zzicqVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzicqVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        zzice zziceVar = new zzice(this.zzc, continuation);
        zziceVar.zzd = obj;
        return zziceVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzice) create((ActorScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:23|(1:121)|24|(1:26)(1:28)|(6:30|31|107|32|(2:35|33)|125)|37|113|38|(1:40)|41|(9:43|44|(1:46)(1:47)|(3:49|(3:52|53|50)|127)|61|62|63|64|(7:66|(4:68|(3:70|(6:73|74|115|75|129|71)|128)|78|(1:80))(2:81|(3:83|84|(2:87|(2:90|88)))(2:85|(0)))|109|91|92|19|(0)))) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:30|31|107|32|(2:35|33)|125) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0415, code lost:
    
        r2.zzc().complete(null);
        r12 = null;
        r2 = r13;
        r5 = r17;
        r14 = 1;
        r4 = r21;
        r10 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0079, code lost:
    
        r2.zzc().complete(null);
        r12 = null;
        r2 = r13;
        r5 = r17;
        r14 = 1;
        r4 = r21;
        r10 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0110, code lost:
    
        r21 = r4;
        r17 = r5;
        r11 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01d3, code lost:
    
        r13 = r2;
        r2 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01e7, code lost:
    
        r9 = kotlin.text.StringsKt.chunked(com.google.android.gms.internal.wear_companion.zzibz.zza(com.heytap.accessory.constant.FastPairConstants.MESSAGE_TYPE_NETWORK_CONNECT_PROVIDER, r2.zza(), r5), (4063 - r8[1].length()) - r8[r16].length()).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0210, code lost:
    
        r10 = r9.next();
        r11 = r8[1];
        r14 = new java.lang.StringBuilder((java.lang.String.valueOf(r11).length() + 1) + java.lang.String.valueOf(r10).length());
        r14.append(r11);
        r14.append(" ");
        r14.append(r10);
        android.util.Log.e(r8[r16], r14.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x038d, code lost:
    
        r13 = r2;
        r2 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x03a1, code lost:
    
        r5 = (4063 - r4[1].length()) - r4[r16].length();
        r8 = r2.zza();
        r12 = new java.lang.StringBuilder(java.lang.String.valueOf(r8).length() + 40);
        r12.append("Job cancelled while processing request: ");
        r12.append(r8);
        r5 = kotlin.text.StringsKt.chunked(r12.toString(), r5).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x03df, code lost:
    
        r8 = r5.next();
        r9 = r4[1];
        r10 = new java.lang.StringBuilder((java.lang.String.valueOf(r9).length() + 1) + java.lang.String.valueOf(r8).length());
        r10.append(r9);
        r10.append(" ");
        r10.append(r8);
        android.util.Log.e(r4[r16], r10.toString());
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0085 A[PHI: r2 r4 r5 r10 r11 r12 r13 r14 r16
  0x0085: PHI (r2v14 kotlinx.coroutines.channels.ChannelIterator) = (r2v18 kotlinx.coroutines.channels.ChannelIterator), (r2v26 kotlinx.coroutines.channels.ChannelIterator) binds: [B:20:0x0083, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r4v21 java.lang.String) = (r4v22 java.lang.String), (r4v0 java.lang.String) binds: [B:20:0x0083, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r5v33 java.lang.String) = (r5v34 java.lang.String), (r5v0 java.lang.String) binds: [B:20:0x0083, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r10v35 int) = (r10v45 int), (r10v0 int) binds: [B:20:0x0083, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r11v32 int) = (r11v39 int), (r11v0 int) binds: [B:20:0x0083, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r12v25 kotlinx.coroutines.Job) = (r12v30 kotlinx.coroutines.Job), (r12v0 kotlinx.coroutines.Job) binds: [B:20:0x0083, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r13v9 java.lang.Object) = (r13v17 java.lang.Object), (r13v19 java.lang.Object) binds: [B:20:0x0083, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r14v18 int) = (r14v23 int), (r14v0 int) binds: [B:20:0x0083, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]
  0x0085: PHI (r16v9 char) = (r16v10 char), (r16v13 char) binds: [B:20:0x0083, B:17:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0166 A[Catch: IllegalStateException -> 0x01d8, TryCatch #5 {IllegalStateException -> 0x01d8, blocks: (B:44:0x0158, B:46:0x0166, B:49:0x0173, B:50:0x0196, B:52:0x019c, B:47:0x016c, B:15:0x0056), top: B:117:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016c A[Catch: IllegalStateException -> 0x01d8, TryCatch #5 {IllegalStateException -> 0x01d8, blocks: (B:44:0x0158, B:46:0x0166, B:49:0x0173, B:50:0x0196, B:52:0x019c, B:47:0x016c, B:15:0x0056), top: B:117:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0173 A[Catch: IllegalStateException -> 0x01d8, TryCatch #5 {IllegalStateException -> 0x01d8, blocks: (B:44:0x0158, B:46:0x0166, B:49:0x0173, B:50:0x0196, B:52:0x019c, B:47:0x016c, B:15:0x0056), top: B:117:0x0056 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01e7 A[Catch: CancellationException -> 0x02db, TryCatch #2 {CancellationException -> 0x02db, blocks: (B:61:0x0245, B:64:0x0258, B:66:0x025e, B:68:0x0262, B:70:0x0271, B:71:0x0294, B:73:0x029a, B:55:0x01d8, B:57:0x01e7, B:58:0x020a, B:60:0x0210), top: B:111:0x01d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x025e A[Catch: CancellationException -> 0x02db, PHI: r2 r4 r5 r8 r13 r16
  0x025e: PHI (r2v6 com.google.android.gms.internal.wear_companion.zzica) = 
  (r2v34 com.google.android.gms.internal.wear_companion.zzica)
  (r2v35 com.google.android.gms.internal.wear_companion.zzica)
 binds: [B:65:0x025c, B:13:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x025e: PHI (r4v5 java.lang.String) = (r4v15 java.lang.String), (r4v0 java.lang.String) binds: [B:65:0x025c, B:13:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x025e: PHI (r5v5 java.lang.String) = (r5v21 java.lang.String), (r5v0 java.lang.String) binds: [B:65:0x025c, B:13:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x025e: PHI (r8v3 java.lang.Object) = (r8v6 java.lang.Object), (r8v39 java.lang.Object) binds: [B:65:0x025c, B:13:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x025e: PHI (r13v5 kotlinx.coroutines.channels.ChannelIterator) = (r13v6 kotlinx.coroutines.channels.ChannelIterator), (r13v23 kotlinx.coroutines.channels.ChannelIterator) binds: [B:65:0x025c, B:13:0x0048] A[DONT_GENERATE, DONT_INLINE]
  0x025e: PHI (r16v5 char) = (r16v6 char), (r16v15 char) binds: [B:65:0x025c, B:13:0x0048] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x02db, blocks: (B:61:0x0245, B:64:0x0258, B:66:0x025e, B:68:0x0262, B:70:0x0271, B:71:0x0294, B:73:0x029a, B:55:0x01d8, B:57:0x01e7, B:58:0x020a, B:60:0x0210), top: B:111:0x01d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0262 A[Catch: CancellationException -> 0x02db, TryCatch #2 {CancellationException -> 0x02db, blocks: (B:61:0x0245, B:64:0x0258, B:66:0x025e, B:68:0x0262, B:70:0x0271, B:71:0x0294, B:73:0x029a, B:55:0x01d8, B:57:0x01e7, B:58:0x020a, B:60:0x0210), top: B:111:0x01d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02fa A[Catch: CancellationException -> 0x02d8, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x02d8, blocks: (B:75:0x02bc, B:78:0x02e0, B:81:0x02fa), top: B:115:0x02bc }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x031b A[Catch: CancellationException -> 0x0392, TryCatch #1 {CancellationException -> 0x0392, blocks: (B:91:0x037b, B:84:0x030d, B:87:0x031b, B:88:0x033e, B:90:0x0344, B:85:0x0313), top: B:109:0x037b }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03a1  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v28, types: [com.google.android.gms.internal.wear_companion.zzica] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.google.android.gms.internal.wear_companion.zzica] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x02f7 -> B:109:0x037b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x0342 -> B:109:0x037b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        char c;
        ChannelIterator channelIterator;
        Object objM6363withTimeoutOrNullKLykuaI;
        zzasm zzasmVar;
        String str3;
        String[] strArr;
        ChannelIterator it;
        Object objHasNext;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        zzica zzicaVar = this.zzb;
        String str4 = "Timed out waiting for response from GMS channel: ";
        String str5 = "Tried to write to a closed channel: ";
        int i = 4;
        int i2 = 3;
        Job job = null;
        int i3 = 1;
        try {
        } catch (CancellationException unused) {
            str = str4;
            str2 = str5;
            strArr = this.zzc.zzg;
            if (Log.isLoggable(strArr[c], 6)) {
            }
            this.zzd = it;
            this.zza = job;
            this.zzb = i3;
            objHasNext = it.hasNext(this);
            if (objHasNext != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (zzicaVar == 0) {
            c = 0;
            ResultKt.throwOnFailure(obj);
            it = ((ActorScope) this.zzd).getChannel().iterator();
            this.zzd = it;
            this.zza = job;
            this.zzb = i3;
            objHasNext = it.hasNext(this);
            if (objHasNext != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (zzicaVar != 1) {
            if (zzicaVar == 2) {
                c = 0;
                zzicaVar = (zzica) this.zza;
                channelIterator = (ChannelIterator) this.zzd;
                try {
                    ResultKt.throwOnFailure(obj);
                    zzicaVar = zzicaVar;
                } catch (IllegalStateException unused2) {
                    try {
                        String[] strArr2 = this.zzc.zzg;
                        if (Log.isLoggable(strArr2[c], 6)) {
                        }
                    } catch (CancellationException unused3) {
                        str = str4;
                        str2 = str5;
                        i2 = 3;
                        strArr = this.zzc.zzg;
                        if (Log.isLoggable(strArr[c], 6)) {
                        }
                        this.zzd = it;
                        this.zza = job;
                        this.zzb = i3;
                        objHasNext = it.hasNext(this);
                        if (objHasNext != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                    long j = zzicq.zzx;
                    zzicd zzicdVar = new zzicd(this.zzc, null);
                    this.zzd = channelIterator;
                    this.zza = zzicaVar;
                    i2 = 3;
                    this.zzb = 3;
                    objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j, zzicdVar, this);
                    zzicaVar = zzicaVar;
                    if (objM6363withTimeoutOrNullKLykuaI != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                String[] strArr3 = this.zzc.zzg;
                str3 = strArr3[c];
                if (!zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                }
                long j2 = zzicq.zzx;
                zzicd zzicdVar2 = new zzicd(this.zzc, null);
                this.zzd = channelIterator;
                this.zza = zzicaVar;
                i2 = 3;
                this.zzb = 3;
                objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j2, zzicdVar2, this);
                zzicaVar = zzicaVar;
                if (objM6363withTimeoutOrNullKLykuaI != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (zzicaVar == 3) {
                c = 0;
                zzica zzicaVar2 = (zzica) this.zza;
                channelIterator = (ChannelIterator) this.zzd;
                ResultKt.throwOnFailure(obj);
                objM6363withTimeoutOrNullKLykuaI = obj;
                zzicaVar = zzicaVar2;
                zzasmVar = (zzasm) objM6363withTimeoutOrNullKLykuaI;
                if (zzasmVar != null) {
                }
                zzicaVar.zzc().complete(zzasmVar);
                it = channelIterator;
                str5 = str2;
                str4 = str;
                i = 4;
                job = null;
                i3 = 1;
                this.zzd = it;
                this.zza = job;
                this.zzb = i3;
                objHasNext = it.hasNext(this);
                if (objHasNext != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            zzicaVar = (zzica) this.zza;
            c = 0;
            channelIterator = (ChannelIterator) this.zzd;
            ResultKt.throwOnFailure(obj);
            str = "Timed out waiting for response from GMS channel: ";
            str2 = "Tried to write to a closed channel: ";
            zzasmVar = null;
            try {
            } catch (CancellationException unused4) {
                strArr = this.zzc.zzg;
                if (Log.isLoggable(strArr[c], 6)) {
                }
                this.zzd = it;
                this.zza = job;
                this.zzb = i3;
                objHasNext = it.hasNext(this);
                if (objHasNext != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            zzicaVar.zzc().complete(zzasmVar);
            it = channelIterator;
            str5 = str2;
            str4 = str;
            i = 4;
            job = null;
            i3 = 1;
            this.zzd = it;
            this.zza = job;
            this.zzb = i3;
            objHasNext = it.hasNext(this);
            if (objHasNext != coroutine_suspended) {
                if (((Boolean) objHasNext).booleanValue()) {
                    return Unit.INSTANCE;
                }
                zzica zzicaVar3 = (zzica) it.next();
                try {
                } catch (CancellationException unused5) {
                    str = str4;
                    str2 = str5;
                }
                zzicq zzicqVar = this.zzc;
                String[] strArr4 = zzicqVar.zzg;
                String str6 = strArr4[c];
                if (zzbne.zza() ? Log.isLoggable(str6, i2) : Log.isLoggable(str6, i)) {
                    for (String str7 : StringsKt.chunked(zzibz.zza((byte) 31, zzicaVar3.zza(), "Processing message in channel: "), (4063 - strArr4[i3].length()) - strArr4[c].length())) {
                        String str8 = strArr4[i3];
                        StringBuilder sb = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                        sb.append(str8);
                        sb.append(" ");
                        sb.append(str7);
                        Log.d(strArr4[c], sb.toString());
                        job = null;
                        i3 = 1;
                    }
                }
                Job job2 = job;
                zzicqVar.zzj = CompletableDeferredKt.CompletableDeferred$default(job2, i3, job2);
                zzaqy zzaqyVarZzh = zzaqz.zzh();
                zzaqyVarZzh.zza(zzicaVar3.zzb());
                zzjjo zzjjoVarZzR = zzaqyVarZzh.zzR();
                Intrinsics.checkNotNullExpressionValue(zzjjoVarZzR, "build(...)");
                zzaqz zzaqzVar = (zzaqz) zzjjoVarZzR;
                zzcoz zzcozVar = zzicqVar.zzr;
                if (zzcozVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("protoWriter");
                    zzcozVar = null;
                }
                SingleValueStream singleValueStreamZza = zzcozVar.zza(zzaqzVar);
                this.zzd = it;
                this.zza = zzicaVar3;
                this.zzb = 2;
                if (singleValueStreamZza.await(this) != coroutine_suspended) {
                    channelIterator = it;
                    zzicaVar = zzicaVar3;
                    String[] strArr32 = this.zzc.zzg;
                    str3 = strArr32[c];
                    if (!zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                        for (String str9 : StringsKt.chunked(zzibz.zza((byte) 32, zzicaVar.zza(), "Done writing into proto writer: "), (4063 - strArr32[1].length()) - strArr32[c].length())) {
                            String str10 = strArr32[1];
                            StringBuilder sb2 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                            sb2.append(str10);
                            sb2.append(" ");
                            sb2.append(str9);
                            Log.d(strArr32[c], sb2.toString());
                        }
                    }
                    long j22 = zzicq.zzx;
                    zzicd zzicdVar22 = new zzicd(this.zzc, null);
                    this.zzd = channelIterator;
                    this.zza = zzicaVar;
                    i2 = 3;
                    this.zzb = 3;
                    objM6363withTimeoutOrNullKLykuaI = TimeoutKt.m6363withTimeoutOrNullKLykuaI(j22, zzicdVar22, this);
                    zzicaVar = zzicaVar;
                    if (objM6363withTimeoutOrNullKLykuaI != coroutine_suspended) {
                        zzasmVar = (zzasm) objM6363withTimeoutOrNullKLykuaI;
                        if (zzasmVar != null) {
                            zzicq zzicqVar2 = this.zzc;
                            String[] strArr5 = zzicqVar2.zzg;
                            if (Log.isLoggable(strArr5[c], 6)) {
                                for (String str11 : StringsKt.chunked(zzibz.zza((byte) 49, zzicaVar.zza(), str4), (4063 - strArr5[1].length()) - strArr5[c].length())) {
                                    String str12 = strArr5[1];
                                    str = str4;
                                    str2 = str5;
                                    try {
                                    } catch (CancellationException unused6) {
                                        i2 = 3;
                                        strArr = this.zzc.zzg;
                                        if (Log.isLoggable(strArr[c], 6)) {
                                        }
                                        this.zzd = it;
                                        this.zza = job;
                                        this.zzb = i3;
                                        objHasNext = it.hasNext(this);
                                        if (objHasNext != coroutine_suspended) {
                                        }
                                        return coroutine_suspended;
                                    }
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(str12).length() + 1 + String.valueOf(str11).length());
                                    sb3.append(str12);
                                    sb3.append(" ");
                                    sb3.append(str11);
                                    Log.e(strArr5[c], sb3.toString());
                                    str5 = str2;
                                    str4 = str;
                                }
                            }
                            str = str4;
                            str2 = str5;
                            MutableSharedFlow mutableSharedFlowZzh = zzicqVar2.zzh();
                            zziaz zziazVar = zziaz.zzb;
                            this.zzd = channelIterator;
                            this.zza = zzicaVar;
                            this.zzb = 4;
                            if (mutableSharedFlowZzh.emit(zziazVar, this) != coroutine_suspended) {
                                i2 = 3;
                            }
                        } else {
                            str = str4;
                            str2 = str5;
                            String[] strArr6 = this.zzc.zzg;
                            String str13 = strArr6[c];
                            if (zzbne.zza()) {
                                i2 = 3;
                                if (Log.isLoggable(str13, 3)) {
                                    for (String str14 : StringsKt.chunked(zzibz.zza((byte) 24, zzicaVar.zza(), "Completing response for "), (4063 - strArr6[1].length()) - strArr6[c].length())) {
                                        String str15 = strArr6[1];
                                        StringBuilder sb4 = new StringBuilder(String.valueOf(str15).length() + 1 + String.valueOf(str14).length());
                                        sb4.append(str15);
                                        sb4.append(" ");
                                        sb4.append(str14);
                                        Log.d(strArr6[c], sb4.toString());
                                    }
                                }
                            } else {
                                i2 = 3;
                                if (Log.isLoggable(str13, 4)) {
                                }
                            }
                        }
                        zzicaVar.zzc().complete(zzasmVar);
                        it = channelIterator;
                        str5 = str2;
                        str4 = str;
                        i = 4;
                        job = null;
                        i3 = 1;
                        this.zzd = it;
                        this.zza = job;
                        this.zzb = i3;
                        objHasNext = it.hasNext(this);
                        if (objHasNext != coroutine_suspended) {
                        }
                    }
                }
            }
            return coroutine_suspended;
        }
        c = 0;
        it = (ChannelIterator) this.zzd;
        ResultKt.throwOnFailure(obj);
        objHasNext = obj;
        if (((Boolean) objHasNext).booleanValue()) {
        }
    }
}
