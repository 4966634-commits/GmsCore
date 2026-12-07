package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.qxe;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.channels.SendChannel;

/* loaded from: classes3.dex */
public final class zzfvs {
    public static final zzfvg zza = new zzfvg(null);
    private final String zzb;
    private final InputStream zzc;
    private final OutputStream zzd;
    private final SendChannel zze;
    private final SendChannel zzf;
    private final zzfsd zzg;
    private final zzfwe zzh;
    private final String zzi;
    private final String[] zzj;
    private final HashMap zzk;
    private final int zzl;
    private final byte[] zzm;
    private final AtomicBoolean zzn;
    private final AtomicReference zzo;
    private final LinkedBlockingQueue zzp;

    @VisibleForTesting
    public zzfvs(String nodeId, InputStream inputStream, OutputStream outputStream, SendChannel bluetoothEventChannel, SendChannel bluetoothDisconnectChannel, zzfsd networkConnectionManager, int i, zzfwe stats) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        Intrinsics.checkNotNullParameter(bluetoothEventChannel, "bluetoothEventChannel");
        Intrinsics.checkNotNullParameter(bluetoothDisconnectChannel, "bluetoothDisconnectChannel");
        Intrinsics.checkNotNullParameter(networkConnectionManager, "networkConnectionManager");
        Intrinsics.checkNotNullParameter(stats, "stats");
        this.zzb = nodeId;
        this.zzc = inputStream;
        this.zzd = outputStream;
        this.zze = bluetoothEventChannel;
        this.zzf = bluetoothDisconnectChannel;
        this.zzg = networkConnectionManager;
        this.zzh = stats;
        String strZza = zzbna.zza(this);
        StringBuilder sb = new StringBuilder(String.valueOf(nodeId).length() + 1 + String.valueOf(strZza).length());
        sb.append(nodeId);
        sb.append("@");
        sb.append(strZza);
        String string = sb.toString();
        this.zzi = string;
        String strZza2 = zzfwj.zza();
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 9);
        sb2.append("[BTNode:");
        sb2.append(string);
        sb2.append("]");
        this.zzj = zzbni.zza(strZza2, sb2.toString());
        this.zzk = new HashMap();
        this.zzl = 65567;
        this.zzm = new byte[65567];
        this.zzn = new AtomicBoolean(true);
        this.zzo = new AtomicReference(zzfvh.zza);
        this.zzp = new LinkedBlockingQueue(5000);
    }

    private final int zzA(int i) {
        if (i < 5) {
            return 0;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 3)) {
            for (String str : StringsKt.chunked("Processing Ack Message", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str3 : StringsKt.chunked("Received spurious ack packet from sysproxy", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str4 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.w(strArr[0], sb2.toString());
            }
        }
        return 5;
    }

    private final int zzB(int i) {
        if (i < 6) {
            return 0;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 3)) {
            for (String str : StringsKt.chunked("Processing Active Network State Message", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str3 : StringsKt.chunked("Received spurious network state packet from sysproxy", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str4 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.w(strArr[0], sb2.toString());
            }
        }
        return 6;
    }

    private final int zzC(byte[] bArr, int i, int i2) {
        if (i2 < 9) {
            return 0;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 2)) {
            for (String str : StringsKt.chunked("Processing Datagram Failure Message", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.v(strArr[0], sb.toString());
            }
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        int iM5170constructorimpl = ((char) UShort.m5170constructorimpl(byteBufferWrap.getShort(i + 7))) + '\t';
        if (i2 < iM5170constructorimpl) {
            return 0;
        }
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str3 : StringsKt.chunked("Received spurious datagram failure packet from sysproxy", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str4 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.w(strArr[0], sb2.toString());
            }
        }
        return iM5170constructorimpl;
    }

    private final int zzD(byte[] bArr, int i, int i2) {
        if (i2 < 7) {
            return 0;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 3)) {
            for (String str : StringsKt.chunked("Processing Pull Data Message", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        int iM5170constructorimpl = ((char) UShort.m5170constructorimpl(byteBufferWrap.getShort(i + 5))) + 7;
        if (i2 < iM5170constructorimpl) {
            return 0;
        }
        if (Log.isLoggable(strArr[0], 5)) {
            for (String str3 : StringsKt.chunked("Received spurious pull data packet from sysproxy", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str4 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.w(strArr[0], sb2.toString());
            }
        }
        return iM5170constructorimpl;
    }

    private final int zzE(byte[] bArr, int i, int i2) {
        if (i2 < 9) {
            return 0;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 3)) {
            for (String str : StringsKt.chunked("Processing Push Request Message", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        byteBufferWrap.get();
        int i3 = byteBufferWrap.getInt();
        int i4 = byteBufferWrap.getInt();
        if (Log.isLoggable(strArr[0], 3)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i3).length() + 31 + String.valueOf(i4).length());
            sb2.append("Push Request - Id: ");
            sb2.append(i3);
            sb2.append("  NumBytes: ");
            sb2.append(i4);
            for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                String str4 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.d(strArr[0], sb3.toString());
            }
        }
        this.zzk.put(Integer.valueOf(i3), new zzfvi(i3, i4));
        return 9;
    }

    private final int zzF(byte[] bArr, int i, int i2) {
        if (i2 < 7) {
            return 0;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 3)) {
            for (String str : StringsKt.chunked("Processing Push Data Message", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        byteBufferWrap.get();
        int i3 = byteBufferWrap.getInt();
        char cM5170constructorimpl = (char) UShort.m5170constructorimpl(byteBufferWrap.getShort());
        if (Log.isLoggable(strArr[0], 3)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i3).length() + 26 + String.valueOf((int) cM5170constructorimpl).length());
            sb2.append("Push Data - Id: ");
            sb2.append(i3);
            sb2.append("  Length: ");
            sb2.append((int) cM5170constructorimpl);
            for (String str3 : StringsKt.chunked(sb2.toString(), length)) {
                String str4 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.d(strArr[0], sb3.toString());
            }
        }
        int i4 = cM5170constructorimpl + 7;
        if (i2 < i4) {
            return 0;
        }
        HashMap map = this.zzk;
        zzfvi zzfviVar = (zzfvi) map.get(Integer.valueOf(i3));
        if (zzfviVar != null) {
            if (Log.isLoggable(strArr[0], 3)) {
                int length2 = (4063 - strArr[1].length()) - strArr[0].length();
                StringBuilder sb4 = new StringBuilder(String.valueOf(i3).length() + 40 + String.valueOf((int) cM5170constructorimpl).length());
                sb4.append("Received push data packet id ");
                sb4.append(i3);
                sb4.append(" of length ");
                sb4.append((int) cM5170constructorimpl);
                for (String str5 : StringsKt.chunked(sb4.toString(), length2)) {
                    String str6 = strArr[1];
                    StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb5.append(str6);
                    sb5.append(" ");
                    sb5.append(str5);
                    Log.d(strArr[0], sb5.toString());
                }
            }
            zzfviVar.zze(zzfviVar.zzd() + cM5170constructorimpl);
            if (zzfviVar.zzd() >= zzfviVar.zzb()) {
                if (Log.isLoggable(strArr[0], 3)) {
                    int length3 = (4063 - strArr[1].length()) - strArr[0].length();
                    long jCurrentTimeMillis = System.currentTimeMillis() - zzfviVar.zzc();
                    float fZzb = zzfviVar.zzb();
                    int iZza = zzfviVar.zza();
                    int iZzd = zzfviVar.zzd();
                    int iZzb = zzfviVar.zzb();
                    float f = (fZzb / 1024.0f) / (jCurrentTimeMillis / 1000.0f);
                    StringBuilder sb6 = new StringBuilder(String.valueOf(iZza).length() + 42 + String.valueOf(iZzd).length() + 1 + String.valueOf(iZzb).length() + 29 + String.valueOf(f).length() + 5);
                    sb6.append("Push complete for id ");
                    sb6.append(iZza);
                    sb6.append(", received/expected: ");
                    sb6.append(iZzd);
                    sb6.append("/");
                    sb6.append(iZzb);
                    sb6.append(" bytes; approximate rx rate: ");
                    sb6.append(f);
                    sb6.append(" kB/s");
                    for (String str7 : StringsKt.chunked(sb6.toString(), length3)) {
                        String str8 = strArr[1];
                        StringBuilder sb7 = new StringBuilder(String.valueOf(str8).length() + 1 + String.valueOf(str7).length());
                        sb7.append(str8);
                        sb7.append(" ");
                        sb7.append(str7);
                        Log.d(strArr[0], sb7.toString());
                    }
                }
                map.remove(Integer.valueOf(zzfviVar.zza()));
            }
        } else if (Log.isLoggable(strArr[0], 5)) {
            int length4 = (4063 - strArr[1].length()) - strArr[0].length();
            StringBuilder sb8 = new StringBuilder(String.valueOf(i3).length() + 36 + String.valueOf((int) cM5170constructorimpl).length() + 8);
            sb8.append("Received push data for invalid id ");
            sb8.append(i3);
            sb8.append(" (");
            sb8.append((int) cM5170constructorimpl);
            sb8.append(" bytes).");
            for (String str9 : StringsKt.chunked(sb8.toString(), length4)) {
                String str10 = strArr[1];
                StringBuilder sb9 = new StringBuilder(String.valueOf(str10).length() + 1 + String.valueOf(str9).length());
                sb9.append(str10);
                sb9.append(" ");
                sb9.append(str9);
                Log.w(strArr[0], sb9.toString());
            }
        }
        return i4;
    }

    private final int zzG(byte[] bArr, int i, int i2) {
        if (i2 >= 7) {
            int i3 = ByteBuffer.wrap(bArr, i, i2).getInt(i + 1);
            int iM5170constructorimpl = ((char) UShort.m5170constructorimpl(ByteBuffer.wrap(bArr, i, i2).getShort(i + 5))) + 7;
            if (i2 >= iM5170constructorimpl) {
                String[] strArr = this.zzj;
                if (Log.isLoggable(strArr[0], 4)) {
                    for (String str : StringsKt.chunked(zzfva.zzh((byte) 22, i3, "Processing Handshake: "), (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.i(strArr[0], sb.toString());
                    }
                }
                if (!qxe.a(this.zzo, zzfvh.zza, zzfvh.zzb)) {
                    throw new IllegalStateException("Check failed.");
                }
                byte[] bArrArray = ByteBuffer.allocate(7).put(zzfwq.zzr.zza()).putInt(5).array();
                Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
                zzd(bArrArray);
                return iM5170constructorimpl;
            }
        }
        return 0;
    }

    private final int zzH(byte[] bArr, int i, int i2) {
        if (i2 < 7) {
            return 0;
        }
        int i3 = ByteBuffer.wrap(bArr, i, i2).getInt(i + 1);
        int iM5170constructorimpl = ((char) UShort.m5170constructorimpl(ByteBuffer.wrap(bArr, i, i2).getShort(i + 5))) + 7;
        if (i2 < iM5170constructorimpl) {
            return 0;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 4)) {
            for (String str : StringsKt.chunked(zzfva.zzh((byte) 16, i3, "Handshake Done: "), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.i(strArr[0], sb.toString());
            }
        }
        if (qxe.a(this.zzo, zzfvh.zzb, zzfvh.zzc)) {
            return iM5170constructorimpl;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c5, code lost:
    
        if (r13.send(r12, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzq(Exception exc, Continuation continuation) throws IOException {
        zzfvk zzfvkVar;
        zzfvc zzfvcVar;
        if (continuation instanceof zzfvk) {
            zzfvkVar = (zzfvk) continuation;
            int i = zzfvkVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfvkVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzfvkVar = new zzfvk(this, continuation);
            }
        }
        Object obj = zzfvkVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfvkVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.zzn.compareAndSet(true, false)) {
                return Unit.INSTANCE;
            }
            String[] strArr = this.zzj;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Bluetooth connection interrupted", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString(), exc);
                }
            }
            zzfvcVar = new zzfvc(this);
            SendChannel sendChannel = this.zze;
            zzfvkVar.zzd = zzfvcVar;
            zzfvkVar.zzc = 1;
            if (sendChannel.send(zzfvcVar, zzfvkVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LinkedBlockingQueue linkedBlockingQueue = this.zzp;
            linkedBlockingQueue.clear();
            linkedBlockingQueue.offer(new byte[0]);
            this.zzc.close();
            this.zzg.zza();
            return Unit.INSTANCE;
        }
        zzfvcVar = zzfvkVar.zzd;
        ResultKt.throwOnFailure(obj);
        SendChannel sendChannel2 = this.zzf;
        zzfvkVar.zzd = null;
        zzfvkVar.zzc = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzr(byte[] bArr, int i, int i2, Continuation continuation) throws IOException {
        zzfvl zzfvlVar;
        byte[] bArrZzs;
        if (continuation instanceof zzfvl) {
            zzfvlVar = (zzfvl) continuation;
            int i3 = zzfvlVar.zzc;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zzfvlVar.zzc = i3 - Integer.MIN_VALUE;
            } else {
                zzfvlVar = new zzfvl(this, continuation);
            }
        }
        Object obj = zzfvlVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = zzfvlVar.zzc;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (i2 <= 0) {
                return Boxing.boxInt(0);
            }
            zzfwq zzfwqVarZza = zzfwq.zza.zza(bArr[i]);
            String[] strArr = this.zzj;
            if (Log.isLoggable(strArr[0], 2)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                int length2 = String.valueOf(i).length();
                StringBuilder sb = new StringBuilder(length2 + 17 + String.valueOf(i2).length() + 7 + String.valueOf(zzfwqVarZza).length());
                sb.append("processMessage: ");
                sb.append(i);
                sb.append(":");
                sb.append(i2);
                sb.append(" type: ");
                sb.append(zzfwqVarZza);
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.v(strArr[0], sb2.toString());
                }
            }
            switch (zzfvj.zza[zzfwqVarZza.ordinal()]) {
                case 1:
                    bArrZzs = zzs(bArr, i, i2);
                    if (bArrZzs == null) {
                        return Boxing.boxInt(0);
                    }
                    break;
                case 2:
                    bArrZzs = zzt(bArr, i, i2);
                    if (bArrZzs == null) {
                        return Boxing.boxInt(0);
                    }
                    break;
                case 3:
                    bArrZzs = zzu(bArr, i, i2);
                    if (bArrZzs == null) {
                        return Boxing.boxInt(0);
                    }
                    break;
                case 4:
                    bArrZzs = zzv(bArr, i, i2);
                    if (bArrZzs == null) {
                        return Boxing.boxInt(0);
                    }
                    break;
                case 5:
                    bArrZzs = zzw(bArr, i, i2);
                    if (bArrZzs == null) {
                        return Boxing.boxInt(0);
                    }
                    break;
                case 6:
                    bArrZzs = zzx(bArr, i, i2);
                    if (bArrZzs == null) {
                        return Boxing.boxInt(0);
                    }
                    break;
                case 7:
                    bArrZzs = zzy(bArr, i, i2);
                    if (bArrZzs == null) {
                        return Boxing.boxInt(0);
                    }
                    break;
                case 8:
                    bArrZzs = zzz(bArr, i, i2);
                    if (bArrZzs == null) {
                        return Boxing.boxInt(0);
                    }
                    break;
                case 9:
                    return Boxing.boxInt(zzA(i2));
                case 10:
                    return Boxing.boxInt(zzB(i2));
                case 11:
                    return Boxing.boxInt(zzC(bArr, i, i2));
                case 12:
                    return Boxing.boxInt(zzD(bArr, i, i2));
                case 13:
                    return Boxing.boxInt(zzE(bArr, i, i2));
                case 14:
                    return Boxing.boxInt(zzF(bArr, i, i2));
                case 15:
                    return Boxing.boxInt(zzG(bArr, i, i2));
                case 16:
                    return Boxing.boxInt(zzH(bArr, i, i2));
                default:
                    if (Log.isLoggable(strArr[0], 5)) {
                        int length3 = (4063 - strArr[1].length()) - strArr[0].length();
                        byte b = bArr[i];
                        StringBuilder sb3 = new StringBuilder(String.valueOf((int) b).length() + 27);
                        sb3.append("Unrecognized message type: ");
                        sb3.append((int) b);
                        for (String str3 : StringsKt.chunked(sb3.toString(), length3)) {
                            String str4 = strArr[1];
                            StringBuilder sb4 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                            sb4.append(str4);
                            sb4.append(" ");
                            sb4.append(str3);
                            Log.w(strArr[0], sb4.toString());
                        }
                    }
                    byte b2 = bArr[i];
                    String str5 = this.zzb;
                    StringBuilder sb5 = new StringBuilder(String.valueOf((int) b2).length() + 40 + String.valueOf(str5).length());
                    sb5.append("Unrecognized message type [");
                    sb5.append((int) b2);
                    sb5.append("] from node: ");
                    sb5.append(str5);
                    throw new IOException(sb5.toString());
            }
            SendChannel sendChannel = this.zze;
            zzfvd zzfvdVar = new zzfvd(this, bArrZzs);
            zzfvlVar.zzd = bArrZzs;
            zzfvlVar.zzc = 1;
            if (sendChannel.send(zzfvdVar, zzfvlVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bArrZzs = zzfvlVar.zzd;
            ResultKt.throwOnFailure(obj);
        }
        this.zzg.zza();
        return Boxing.boxInt(bArrZzs.length);
    }

    private final byte[] zzs(byte[] bArr, int i, int i2) {
        if (i2 < 13) {
            return null;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 2)) {
            for (String str : StringsKt.chunked("Processing Open Message", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.v(strArr[0], sb.toString());
            }
        }
        byte[] bArr2 = new byte[13];
        ByteBuffer.wrap(bArr, i, i2).get(bArr2);
        return bArr2;
    }

    private final byte[] zzt(byte[] bArr, int i, int i2) {
        if (i2 < 5) {
            return null;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 2)) {
            for (String str : StringsKt.chunked("Processing Close Message", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.v(strArr[0], sb.toString());
            }
        }
        byte[] bArr2 = new byte[5];
        ByteBuffer.wrap(bArr, i, i2).get(bArr2);
        return bArr2;
    }

    private final byte[] zzu(byte[] bArr, int i, int i2) {
        if (i2 < 7) {
            return null;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 2)) {
            for (String str : StringsKt.chunked("Processing Write Message", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.v(strArr[0], sb.toString());
            }
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        char cM5170constructorimpl = (char) UShort.m5170constructorimpl(byteBufferWrap.getShort(i + 5));
        int i3 = cM5170constructorimpl + 7;
        if (i2 < i3) {
            if (Log.isLoggable(strArr[0], 2)) {
                for (String str3 : StringsKt.chunked(zzfva.zzh((byte) 45, cM5170constructorimpl, "Write Message waiting for payload of length: "), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str4 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.v(strArr[0], sb2.toString());
                }
            }
            return null;
        }
        byte[] bArr2 = new byte[i3];
        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr, i, i2);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap2, "wrap(...)");
        byteBufferWrap2.get(bArr2, 0, i3);
        if (Log.isLoggable(strArr[0], 2)) {
            for (String str5 : StringsKt.chunked(zzfva.zzh((byte) 24, i3, "Got Write Message size: "), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str6 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb3.append(str6);
                sb3.append(" ");
                sb3.append(str5);
                Log.v(strArr[0], sb3.toString());
            }
        }
        return bArr2;
    }

    private final byte[] zzv(byte[] bArr, int i, int i2) {
        if (i2 < 9) {
            return null;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 2)) {
            for (String str : StringsKt.chunked("Processing Datagram Message", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.v(strArr[0], sb.toString());
            }
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        char cM5170constructorimpl = (char) UShort.m5170constructorimpl(byteBufferWrap.getShort(i + 7));
        int i3 = cM5170constructorimpl + '\t';
        if (i2 >= i3) {
            byte[] bArr2 = new byte[i3];
            ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr, i, i2);
            Intrinsics.checkNotNullExpressionValue(byteBufferWrap2, "wrap(...)");
            byteBufferWrap2.get(bArr2, 0, i3);
            return bArr2;
        }
        if (!Log.isLoggable(strArr[0], 2)) {
            return null;
        }
        for (String str3 : StringsKt.chunked(zzfva.zzh((byte) 48, cM5170constructorimpl, "Datagram Message waiting for payload of length: "), (4063 - strArr[1].length()) - strArr[0].length())) {
            String str4 = strArr[1];
            StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
            sb2.append(str4);
            sb2.append(" ");
            sb2.append(str3);
            Log.v(strArr[0], sb2.toString());
        }
        return null;
    }

    private final byte[] zzw(byte[] bArr, int i, int i2) {
        if (i2 < 17) {
            String[] strArr = this.zzj;
            if (!Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                return null;
            }
            for (String str : StringsKt.chunked(zzfva.zzh((byte) 47, i2, "UdpV2Datagram: waiting for rest of the header: "), (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
            return null;
        }
        char cM5170constructorimpl = (char) UShort.m5170constructorimpl(ByteBuffer.wrap(bArr, i, i2).getShort(i + 15));
        int i3 = cM5170constructorimpl + 17;
        if (i2 < i3) {
            String[] strArr2 = this.zzj;
            if (!Log.isLoggable(strArr2[0], 2)) {
                return null;
            }
            for (String str3 : StringsKt.chunked(zzfva.zzh((byte) 46, cM5170constructorimpl, "UdpV2Datagram: waiting for payload of length: "), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.v(strArr2[0], sb2.toString());
            }
            return null;
        }
        String[] strArr3 = this.zzj;
        if (Log.isLoggable(strArr3[0], 2)) {
            for (String str5 : StringsKt.chunked(zzfva.zzh((byte) 25, cM5170constructorimpl, "processUdpV2Datagram len:"), (4063 - strArr3[1].length()) - strArr3[0].length())) {
                String str6 = strArr3[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb3.append(str6);
                sb3.append(" ");
                sb3.append(str5);
                Log.v(strArr3[0], sb3.toString());
            }
        }
        byte[] bArr2 = new byte[i3];
        ByteBuffer.wrap(bArr, i, i2).get(bArr2, 0, i3);
        return bArr2;
    }

    private final byte[] zzx(byte[] bArr, int i, int i2) {
        if (i2 < 5) {
            return null;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 3)) {
            for (String str : StringsKt.chunked("Processing Ping Message", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        byte[] bArr2 = new byte[5];
        ByteBuffer.wrap(bArr, i, i2).get(bArr2);
        return bArr2;
    }

    private final byte[] zzy(byte[] bArr, int i, int i2) {
        if (i2 < 9) {
            return null;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 3)) {
            for (String str : StringsKt.chunked("Processing Pull Request Message", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        byte[] bArr2 = new byte[9];
        ByteBuffer.wrap(bArr, i, i2).get(bArr2);
        return bArr2;
    }

    private final byte[] zzz(byte[] bArr, int i, int i2) {
        if (i2 < 5) {
            return null;
        }
        String[] strArr = this.zzj;
        if (Log.isLoggable(strArr[0], 3)) {
            for (String str : StringsKt.chunked("Processing Package Name Message", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        int iM5170constructorimpl = ((char) UShort.m5170constructorimpl(byteBufferWrap.getShort(i + 3))) + 5;
        if (i2 < iM5170constructorimpl) {
            return null;
        }
        byte[] bArr2 = new byte[iM5170constructorimpl];
        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr, i, i2);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap2, "wrap(...)");
        byteBufferWrap2.get(bArr2, 0, iM5170constructorimpl);
        return bArr2;
    }

    public final String toString() {
        return this.zzj[1];
    }

    public final String zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zzi;
    }

    public final LinkedBlockingQueue zzc() {
        return this.zzp;
    }

    public final void zzd(byte[] packet) {
        Intrinsics.checkNotNullParameter(packet, "packet");
        if (this.zzn.get()) {
            LinkedBlockingQueue linkedBlockingQueue = this.zzp;
            if (linkedBlockingQueue.offer(packet)) {
                return;
            }
            String[] strArr = this.zzj;
            if (Log.isLoggable(strArr[0], 6)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                int size = linkedBlockingQueue.size();
                StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 50);
                sb.append("Write queue is full, but it should never be. Size ");
                sb.append(size);
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.e(strArr[0], sb2.toString());
                }
            }
            int size2 = linkedBlockingQueue.size();
            StringBuilder sb3 = new StringBuilder(String.valueOf(size2).length() + 28);
            sb3.append("Write queue is full at size ");
            sb3.append(size2);
            throw new RuntimeException(sb3.toString());
        }
    }

    public final boolean zze() {
        return this.zzp.size() < 50;
    }
}
