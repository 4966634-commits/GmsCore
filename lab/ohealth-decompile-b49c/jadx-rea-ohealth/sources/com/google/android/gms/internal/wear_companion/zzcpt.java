package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcpt extends SuspendLambda implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzcpu zzc;
    final /* synthetic */ zzjlg zzd;
    final /* synthetic */ zzbpe zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcpt(zzcpu zzcpuVar, zzjlg zzjlgVar, zzbpe zzbpeVar, Continuation continuation) {
        super(2, continuation);
        this.zzc = zzcpuVar;
        this.zzd = zzjlgVar;
        this.zze = zzbpeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcpt(this.zzc, this.zzd, this.zze, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcpt) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x01de, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r0, r3, r18) != r2) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0229, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r0, r4, r18) != r2) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x022b, code lost:
    
        return r2;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        zzbnk zzbnkVarZza;
        zzbnk zzbnkVar;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.zzb;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zzjlg zzjlgVar = this.zzd;
            zzcpu zzcpuVar = this.zzc;
            zzbnkVarZza = zzbnj.zza("ProtoStreamWriter::write");
            try {
                String str = zzcpu.zzf;
                if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                    Iterator<String> it = StringsKt.chunked("write", 4064 - str.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str, it.next());
                    }
                }
                int iZzau = zzjlgVar.zzau();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iZzau + 4);
                Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, "allocate(...)");
                byteBufferAllocate.putInt(iZzau);
                byte[] bArrArray = byteBufferAllocate.array();
                Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
                try {
                    zzjlgVar.zzaL(zzjii.zzz(bArrArray, 4, iZzau));
                    try {
                        String str2 = zzcpu.zzf;
                        if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                            int length = bArrArray.length;
                            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 29 + String.valueOf(zzjlgVar).length());
                            sb.append("processing, length = ");
                            sb.append(length);
                            sb.append(", msg = ");
                            sb.append(zzjlgVar);
                            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                            while (it2.hasNext()) {
                                Log.d(str2, it2.next());
                            }
                        }
                    } catch (IOException e) {
                        zzbnkVarZza.zza();
                        if (!zzcpuVar.zze.get()) {
                            String str3 = zzcpu.zzf;
                            if (Log.isLoggable(str3, 6)) {
                                Iterator<String> it3 = StringsKt.chunked("exception while writing", 4064 - str3.length()).iterator();
                                while (it3.hasNext()) {
                                    Log.e(str3, it3.next(), e);
                                }
                            }
                            CoroutineDispatcher coroutineDispatcher = zzcpuVar.zzc;
                            zzcps zzcpsVar = new zzcps(zzcpuVar, null);
                            this.zza = zzbnkVarZza;
                            this.zzb = 1;
                        }
                        zzbnkVar = zzbnkVarZza;
                    }
                } catch (IOException e2) {
                    String str4 = zzcpu.zzf;
                    if (Log.isLoggable(str4, 6)) {
                        Iterator<String> it4 = StringsKt.chunked("IOException while writing proto message", 4064 - str4.length()).iterator();
                        while (it4.hasNext()) {
                            Log.e(str4, it4.next(), e2);
                        }
                    }
                }
                if (zzcpuVar.zze.get()) {
                    String str5 = zzcpu.zzf;
                    if (Log.isLoggable(str5, 5)) {
                        Iterator<String> it5 = StringsKt.chunked("writer is closed, aborting", 4064 - str5.length()).iterator();
                        while (it5.hasNext()) {
                            Log.w(str5, it5.next());
                        }
                    }
                } else {
                    zzcpuVar.zzb().write(bArrArray);
                    zzcpuVar.zzb().flush();
                    String str6 = zzcpu.zzf;
                    if (zzbne.zza() ? Log.isLoggable(str6, 3) : Log.isLoggable(str6, 4)) {
                        int length2 = bArrArray.length;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(length2).length() + 25 + String.valueOf(zzjlgVar).length());
                        sb2.append("finished, length ");
                        sb2.append(length2);
                        sb2.append(", msg = ");
                        sb2.append(zzjlgVar);
                        Iterator<String> it6 = StringsKt.chunked(sb2.toString(), 4064 - str6.length()).iterator();
                        while (it6.hasNext()) {
                            Log.d(str6, it6.next());
                        }
                    }
                    z = true;
                    zzbnkVarZza.zza();
                    CoroutineDispatcher coroutineDispatcher2 = this.zzc.zzc;
                    zzcpr zzcprVar = new zzcpr(this.zze, z, null);
                    this.zza = null;
                    this.zzb = 2;
                }
            } catch (Throwable th) {
                th = th;
                zzbnkVar = zzbnkVarZza;
                zzbnkVar.zza();
                throw th;
            }
        } else {
            if (i != 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            zzbnkVar = (zzbnk) this.zza;
            try {
                ResultKt.throwOnFailure(obj);
                zzbnkVarZza = zzbnkVar;
            } catch (Throwable th2) {
                th = th2;
                zzbnkVar.zza();
                throw th;
            }
        }
        z = false;
        zzbnkVarZza.zza();
        CoroutineDispatcher coroutineDispatcher22 = this.zzc.zzc;
        zzcpr zzcprVar2 = new zzcpr(this.zze, z, null);
        this.zza = null;
        this.zzb = 2;
    }
}
