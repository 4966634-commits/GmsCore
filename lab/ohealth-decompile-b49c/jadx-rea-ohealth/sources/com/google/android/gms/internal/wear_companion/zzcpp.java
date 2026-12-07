package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.android.libraries.wear.common.stream.ValueStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes3.dex */
public final class zzcpp implements zzcoy, Closeable, AutoCloseable {
    public static final zzcpj zza = new zzcpj(null);
    private static final String zzk;
    private final zzcox zzb;
    private final InputStream zzc;
    private final CoroutineDispatcher zzd;
    private final CoroutineDispatcher zze;
    private final ByteBuffer zzf;
    private ByteBuffer zzg;
    private Integer zzh;
    private final AtomicBoolean zzi;
    private final zzbpg zzj;
    private final zzcph zzl;

    static {
        String strZzb = zzbne.zzb("ProtoStreamReader");
        zzbni.zzb(strZzb);
        zzk = strZzb;
    }

    public zzcpp(zzcox parser, InputStream stream, zzcph errorCallback, CoroutineDispatcher mainDispatcher, CoroutineDispatcher blockingDispatcher) {
        Intrinsics.checkNotNullParameter(parser, "parser");
        Intrinsics.checkNotNullParameter(stream, "stream");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(blockingDispatcher, "blockingDispatcher");
        this.zzb = parser;
        this.zzc = stream;
        this.zzl = errorCallback;
        this.zzd = mainDispatcher;
        this.zze = blockingDispatcher;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, "allocate(...)");
        this.zzf = byteBufferAllocate;
        this.zzi = new AtomicBoolean(false);
        this.zzj = new zzbpg(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0106, code lost:
    
        r2 = r10.zzd;
        r6 = new com.google.android.gms.internal.wear_companion.zzcpl(r10, null);
        r0.zze = r11;
        r0.zza = r12;
        r0.zzd = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0117, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r2, r6, r0) != r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0119, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0117 -> B:42:0x011a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzl(byte[] bArr, Continuation continuation) {
        zzcpk zzcpkVar;
        int i;
        int length;
        if (continuation instanceof zzcpk) {
            zzcpkVar = (zzcpk) continuation;
            int i2 = zzcpkVar.zzd;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzcpkVar.zzd = i2 - Integer.MIN_VALUE;
            } else {
                zzcpkVar = new zzcpk(this, continuation);
            }
        }
        Object obj = zzcpkVar.zzb;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = zzcpkVar.zzd;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            i = 0;
            while (true) {
                length = bArr.length;
                if (i >= length) {
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = zzcpkVar.zza;
            byte[] bArr2 = zzcpkVar.zze;
            try {
                ResultKt.throwOnFailure(obj);
                i = i4;
                bArr = bArr2;
                this.zzh = null;
                this.zzg = null;
                while (true) {
                    length = bArr.length;
                    if (i >= length) {
                        return Unit.INSTANCE;
                    }
                    if (this.zzh == null) {
                        ByteBuffer byteBuffer = this.zzf;
                        int iMin = Math.min(length - i, 4 - byteBuffer.position());
                        byteBuffer.put(bArr, i, iMin);
                        i += iMin;
                        if (byteBuffer.position() == 4) {
                            this.zzh = Boxing.boxInt(byteBuffer.getInt(0));
                            String str = zzk;
                            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                                Integer num = this.zzh;
                                StringBuilder sb = new StringBuilder(String.valueOf(num).length() + 14);
                                sb.append("Reading ");
                                sb.append(num);
                                sb.append(" bytes");
                                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                                while (it.hasNext()) {
                                    Log.d(str, it.next());
                                }
                            }
                            byteBuffer.rewind();
                            Integer num2 = this.zzh;
                            Intrinsics.checkNotNull(num2);
                            this.zzg = ByteBuffer.allocate(num2.intValue());
                        }
                    }
                    if (this.zzg != null) {
                        int length2 = bArr.length - i;
                        Integer num3 = this.zzh;
                        Intrinsics.checkNotNull(num3);
                        int iIntValue = num3.intValue();
                        ByteBuffer byteBuffer2 = this.zzg;
                        Intrinsics.checkNotNull(byteBuffer2);
                        int iMin2 = Math.min(length2, iIntValue - byteBuffer2.position());
                        ByteBuffer byteBuffer3 = this.zzg;
                        Intrinsics.checkNotNull(byteBuffer3);
                        byteBuffer3.put(bArr, i, iMin2);
                        i += iMin2;
                        ByteBuffer byteBuffer4 = this.zzg;
                        Intrinsics.checkNotNull(byteBuffer4);
                        int iPosition = byteBuffer4.position();
                        Integer num4 = this.zzh;
                        if (num4 != null && iPosition == num4.intValue()) {
                            break;
                        }
                    }
                }
            } catch (IOException e) {
                throw new IllegalStateException("malformed stream", e);
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcoy, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.zzi.compareAndSet(false, true)) {
            String str = zzk;
            if (Log.isLoggable(str, 4)) {
                Iterator<String> it = StringsKt.chunked("close", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.i(str, it.next());
                }
            }
            this.zzc.close();
            return;
        }
        String str2 = zzk;
        if (Log.isLoggable(str2, 5)) {
            Iterator<String> it2 = StringsKt.chunked("already closed", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.w(str2, it2.next());
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcoy
    public final ValueStream zza() {
        if (this.zzi.get()) {
            throw new IllegalStateException("Attempting to read when the reader is closed");
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(this.zze), null, null, new zzcpo(this, null), 3, null);
        return this.zzj.zzc();
    }

    @VisibleForTesting
    public final InputStream zzb() {
        return this.zzc;
    }
}
