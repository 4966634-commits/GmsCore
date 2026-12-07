package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.IOException;
import java.io.InputStream;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* loaded from: classes3.dex */
final class zzbsi extends SuspendLambda implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    int zzd;
    int zze;
    final /* synthetic */ InputStream zzf;
    final /* synthetic */ Channel zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbsi(InputStream inputStream, Channel channel, Continuation continuation) {
        super(2, continuation);
        this.zzf = inputStream;
        this.zzg = channel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new zzbsi(this.zzf, this.zzg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbsi) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x01b9, code lost:
    
        if (r0.send(r3, r17) == r2) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009d A[Catch: IOException -> 0x0041, TRY_ENTER, TryCatch #2 {IOException -> 0x0041, blocks: (B:12:0x003c, B:34:0x00bf, B:31:0x009d, B:35:0x00d1, B:37:0x00db, B:40:0x00e6, B:41:0x0120, B:43:0x0126, B:38:0x00e0), top: B:69:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d1 A[Catch: IOException -> 0x0041, TryCatch #2 {IOException -> 0x0041, blocks: (B:12:0x003c, B:34:0x00bf, B:31:0x009d, B:35:0x00d1, B:37:0x00db, B:40:0x00e6, B:41:0x0120, B:43:0x0126, B:38:0x00e0), top: B:69:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0156 A[Catch: Exception -> 0x01a3, TryCatch #3 {Exception -> 0x01a3, blocks: (B:9:0x0029, B:49:0x014b, B:51:0x0156, B:52:0x0190, B:54:0x0196, B:55:0x01a0, B:46:0x0132), top: B:65:0x0012 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00bb -> B:34:0x00bf). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws IOException {
        Ref.IntRef intRef;
        Ref.IntRef intRef2;
        Ref.IntRef intRef3;
        byte[] bArr;
        int i;
        Ref.IntRef intRef4;
        Channel channel;
        com.google.android.libraries.wear.companion.accounts.internal.zzn zznVar;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.zze;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef5 = new Ref.IntRef();
            intRef = new Ref.IntRef();
            byte[] bArr2 = new byte[1024];
            try {
                String str2 = zzbsj.zzc;
                if (zzbne.zza() ? Log.isLoggable(str2, 3) : Log.isLoggable(str2, 4)) {
                    Iterator<String> it = StringsKt.chunked(TtmlNode.START, 4064 - str2.length()).iterator();
                    while (it.hasNext()) {
                        Log.d(str2, it.next());
                    }
                }
                bArr = bArr2;
                i = this.zzf.read(bArr2);
                intRef4 = intRef5;
                if (i >= 0) {
                }
            } catch (IOException e) {
                e = e;
                intRef2 = intRef5;
                intRef3 = intRef;
                channel = this.zzg;
                zznVar = new com.google.android.libraries.wear.companion.accounts.internal.zzn(com.google.android.libraries.wear.companion.accounts.internal.zzl.zzb);
                this.zza = intRef2;
                this.zzb = intRef3;
                this.zzc = e;
                this.zze = 2;
                if (channel.send(zznVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = zzbsj.zzc;
                if (Log.isLoggable(str, 6)) {
                }
                return Unit.INSTANCE;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                e = (IOException) this.zzc;
                intRef3 = (Ref.IntRef) this.zzb;
                intRef2 = (Ref.IntRef) this.zza;
                ResultKt.throwOnFailure(obj);
                str = zzbsj.zzc;
                if (Log.isLoggable(str, 6)) {
                    int i3 = intRef2.element;
                    int i4 = intRef3.element;
                    StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 34 + String.valueOf(i4).length());
                    sb.append("exception, so far: reads ");
                    sb.append(i3);
                    sb.append(", length ");
                    sb.append(i4);
                    Iterator<String> it2 = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                    while (it2.hasNext()) {
                        Log.e(str, it2.next(), e);
                    }
                }
                return Unit.INSTANCE;
            }
            i = this.zzd;
            bArr = (byte[]) this.zzc;
            intRef = (Ref.IntRef) this.zzb;
            intRef4 = (Ref.IntRef) this.zza;
            try {
                ResultKt.throwOnFailure(obj);
                intRef.element += i;
                intRef4.element++;
                i = this.zzf.read(bArr);
            } catch (IOException e2) {
                e = e2;
                intRef3 = intRef;
                intRef2 = intRef4;
                channel = this.zzg;
                zznVar = new com.google.android.libraries.wear.companion.accounts.internal.zzn(com.google.android.libraries.wear.companion.accounts.internal.zzl.zzb);
                this.zza = intRef2;
                this.zzb = intRef3;
                this.zzc = e;
                this.zze = 2;
                if (channel.send(zznVar, this) == coroutine_suspended) {
                }
                str = zzbsj.zzc;
                if (Log.isLoggable(str, 6)) {
                }
                return Unit.INSTANCE;
            }
            if (i >= 0) {
                Channel channel2 = this.zzg;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                com.google.android.libraries.wear.companion.accounts.internal.zzm zzmVar = new com.google.android.libraries.wear.companion.accounts.internal.zzm(bArrCopyOf);
                this.zza = intRef4;
                this.zzb = intRef;
                this.zzc = bArr;
                this.zzd = i;
                this.zze = 1;
                if (channel2.send(zzmVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                intRef.element += i;
                intRef4.element++;
                i = this.zzf.read(bArr);
                if (i >= 0) {
                    String str3 = zzbsj.zzc;
                    if (zzbne.zza() ? Log.isLoggable(str3, 3) : Log.isLoggable(str3, 4)) {
                        int i5 = intRef4.element;
                        int i6 = intRef.element;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i5).length() + 23 + String.valueOf(i6).length());
                        sb2.append("finish, reads ");
                        sb2.append(i5);
                        sb2.append(", length ");
                        sb2.append(i6);
                        Iterator<String> it3 = StringsKt.chunked(sb2.toString(), 4064 - str3.length()).iterator();
                        while (it3.hasNext()) {
                            Log.d(str3, it3.next());
                        }
                    }
                    Channel channel3 = this.zzg;
                    com.google.android.libraries.wear.companion.accounts.internal.zzn zznVar2 = new com.google.android.libraries.wear.companion.accounts.internal.zzn(com.google.android.libraries.wear.companion.accounts.internal.zzl.zzc);
                    this.zza = null;
                    this.zzb = null;
                    this.zzc = null;
                    this.zze = 3;
                }
            }
        }
    }
}
