package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes3.dex */
final class zzcpo extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    Object zze;
    Object zzf;
    int zzg;
    int zzh;
    final /* synthetic */ zzcpp zzi;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcpo(zzcpp zzcppVar, Continuation continuation) {
        super(2, continuation);
        this.zzi = zzcppVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzcpo(this.zzi, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcpo) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0171, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r3, r4, r23) == r2) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5 A[Catch: all -> 0x00ea, IOException -> 0x00ec, TRY_ENTER, TryCatch #3 {all -> 0x00ea, blocks: (B:36:0x00d6, B:33:0x00b5, B:43:0x00fa, B:45:0x0104, B:46:0x013e, B:48:0x0144, B:50:0x014e, B:57:0x0180, B:21:0x006a, B:22:0x0078, B:24:0x0082, B:25:0x0092, B:27:0x0098, B:30:0x00a5), top: B:70:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fa A[Catch: all -> 0x00ea, IOException -> 0x00ec, TryCatch #3 {all -> 0x00ea, blocks: (B:36:0x00d6, B:33:0x00b5, B:43:0x00fa, B:45:0x0104, B:46:0x013e, B:48:0x0144, B:50:0x014e, B:57:0x0180, B:21:0x006a, B:22:0x0078, B:24:0x0082, B:25:0x0092, B:27:0x0098, B:30:0x00a5), top: B:70:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00d2 -> B:71:0x00d6). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        zzcpp zzcppVar;
        zzbnk zzbnkVarZza;
        zzbnk zzbnkVar;
        IOException iOException;
        zzbnk zzbnkVar2;
        Ref.IntRef intRef;
        Ref.IntRef intRef2;
        byte[] bArr;
        int i;
        Ref.IntRef intRef3;
        Ref.IntRef intRef4;
        zzbnk zzbnkVar3;
        CoroutineDispatcher coroutineDispatcher;
        zzcpm zzcpmVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.zzh;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            zzcppVar = this.zzi;
            zzbnkVarZza = zzbnj.zza("ProtoStreamReader::read");
            try {
                Ref.IntRef intRef5 = new Ref.IntRef();
                Ref.IntRef intRef6 = new Ref.IntRef();
                byte[] bArr2 = new byte[1024];
                try {
                    String str = zzcpp.zzk;
                    if (Log.isLoggable(str, 4)) {
                        Iterator<String> it = StringsKt.chunked(TtmlNode.START, 4064 - str.length()).iterator();
                        while (it.hasNext()) {
                            Log.i(str, it.next());
                        }
                    }
                    bArr = bArr2;
                    i = zzcppVar.zzb().read(bArr2);
                    intRef3 = intRef5;
                    intRef4 = intRef6;
                    zzbnkVar3 = zzbnkVarZza;
                    if (i >= 0) {
                    }
                } catch (IOException e) {
                    iOException = e;
                    zzbnkVar2 = zzbnkVarZza;
                    intRef = intRef6;
                    intRef2 = intRef5;
                    zzcpp zzcppVar2 = zzcppVar;
                    zzbnkVar2.zza();
                    coroutineDispatcher = zzcppVar2.zzd;
                    zzcpmVar = new zzcpm(zzcppVar2, iOException, intRef2, intRef, null);
                    this.zza = zzbnkVarZza;
                    this.zzb = null;
                    this.zzc = null;
                    this.zzd = null;
                    this.zze = null;
                    this.zzf = null;
                    this.zzh = 2;
                    if (BuildersKt.withContext(coroutineDispatcher, zzcpmVar, this) != coroutine_suspended) {
                        zzbnkVar = zzbnkVarZza;
                        Unit unit = Unit.INSTANCE;
                        zzbnkVar.zza();
                        return unit;
                    }
                    return coroutine_suspended;
                }
                return coroutine_suspended;
            } catch (Throwable th) {
                th = th;
                zzbnkVar = zzbnkVarZza;
                zzbnkVar.zza();
                throw th;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            zzbnkVar = (zzbnk) this.zza;
            try {
                ResultKt.throwOnFailure(obj);
                Unit unit2 = Unit.INSTANCE;
                zzbnkVar.zza();
                return unit2;
            } catch (Throwable th2) {
                th = th2;
                zzbnkVar.zza();
                throw th;
            }
        }
        i = this.zzg;
        byte[] bArr3 = (byte[]) this.zzf;
        Ref.IntRef intRef7 = (Ref.IntRef) this.zze;
        Ref.IntRef intRef8 = (Ref.IntRef) this.zzd;
        zzbnkVar2 = (zzbnk) this.zzc;
        zzbnk zzbnkVar4 = (zzbnk) this.zzb;
        zzcppVar = (zzcpp) this.zza;
        try {
            ResultKt.throwOnFailure(obj);
            bArr = bArr3;
            zzbnkVarZza = zzbnkVar4;
            zzbnkVar3 = zzbnkVar2;
            intRef3 = intRef8;
            intRef4 = intRef7;
            try {
                intRef4.element += i;
                intRef3.element++;
                i = zzcppVar.zzb().read(bArr);
                if (i >= 0) {
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
                    Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    this.zza = zzcppVar;
                    this.zzb = zzbnkVarZza;
                    this.zzc = zzbnkVar3;
                    this.zzd = intRef3;
                    this.zze = intRef4;
                    this.zzf = bArr;
                    this.zzg = i;
                    this.zzh = 1;
                    if (zzcppVar.zzl(bArrCopyOf, this) == coroutine_suspended) {
                    }
                    intRef4.element += i;
                    intRef3.element++;
                    i = zzcppVar.zzb().read(bArr);
                    if (i >= 0) {
                        String str2 = zzcpp.zzk;
                        if (Log.isLoggable(str2, 4)) {
                            int i3 = intRef3.element;
                            int i4 = intRef4.element;
                            StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 23 + String.valueOf(i4).length());
                            sb.append("finish, reads ");
                            sb.append(i3);
                            sb.append(", length ");
                            sb.append(i4);
                            Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str2.length()).iterator();
                            while (it2.hasNext()) {
                                Log.i(str2, it2.next());
                            }
                        }
                        Unit unit3 = Unit.INSTANCE;
                        zzbnkVarZza.zza();
                        zzcpp zzcppVar3 = this.zzi;
                        CoroutineDispatcher coroutineDispatcher2 = zzcppVar3.zzd;
                        zzcpn zzcpnVar = new zzcpn(zzcppVar3, null);
                        this.zza = null;
                        this.zzb = null;
                        this.zzc = null;
                        this.zzd = null;
                        this.zze = null;
                        this.zzf = null;
                        this.zzh = 3;
                    }
                }
            } catch (IOException e2) {
                iOException = e2;
                intRef = intRef4;
                intRef2 = intRef3;
                zzbnkVar2 = zzbnkVar3;
                zzcpp zzcppVar22 = zzcppVar;
                zzbnkVar2.zza();
                coroutineDispatcher = zzcppVar22.zzd;
                zzcpmVar = new zzcpm(zzcppVar22, iOException, intRef2, intRef, null);
                this.zza = zzbnkVarZza;
                this.zzb = null;
                this.zzc = null;
                this.zzd = null;
                this.zze = null;
                this.zzf = null;
                this.zzh = 2;
                if (BuildersKt.withContext(coroutineDispatcher, zzcpmVar, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        } catch (IOException e3) {
            iOException = e3;
            intRef = intRef7;
            intRef2 = intRef8;
            zzbnkVarZza = zzbnkVar4;
            zzcpp zzcppVar222 = zzcppVar;
            zzbnkVar2.zza();
            coroutineDispatcher = zzcppVar222.zzd;
            zzcpmVar = new zzcpm(zzcppVar222, iOException, intRef2, intRef, null);
            this.zza = zzbnkVarZza;
            this.zzb = null;
            this.zzc = null;
            this.zzd = null;
            this.zze = null;
            this.zzf = null;
            this.zzh = 2;
            if (BuildersKt.withContext(coroutineDispatcher, zzcpmVar, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            zzbnkVar = zzbnkVar4;
            zzbnkVar.zza();
            throw th;
        }
        return coroutine_suspended;
    }
}
