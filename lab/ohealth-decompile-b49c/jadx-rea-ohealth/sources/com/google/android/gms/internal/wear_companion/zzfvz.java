package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.DatagramChannel;
import java.nio.channels.InterruptibleChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.WritableByteChannel;
import java.util.LinkedList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzfvz {
    public static final zzfvt zza = new zzfvt(null);
    private static final ByteBuffer zzl;
    private static final ByteBuffer zzm;
    private final zzfvs zzb;
    private final SelectableChannel zzc;
    private final zzfvx zzd;
    private final int zze;
    private final InetSocketAddress zzf;
    private final InetSocketAddress zzg;
    private final int zzh;
    private final String[] zzi;
    private boolean zzj;
    private final LinkedList zzk;

    static {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4096);
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocate, "allocate(...)");
        zzl = byteBufferAllocate;
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(65536);
        Intrinsics.checkNotNullExpressionValue(byteBufferAllocate2, "allocate(...)");
        zzm = byteBufferAllocate2;
    }

    public /* synthetic */ zzfvz(zzfvs zzfvsVar, SelectableChannel selectableChannel, zzfvx zzfvxVar, int i, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String[] strArrZza;
        this.zzb = zzfvsVar;
        this.zzc = selectableChannel;
        this.zzd = zzfvxVar;
        this.zze = i;
        this.zzf = inetSocketAddress;
        this.zzg = inetSocketAddress2;
        this.zzh = i2;
        int i3 = zzfvy.zza[zzfvxVar.ordinal()];
        if (i3 == 1) {
            String strZza = zzfwj.zza();
            String strZzb = zzfvsVar.zzb();
            StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + 4 + String.valueOf(i).length() + 1);
            sb.append("[T:");
            sb.append(strZzb);
            sb.append(":");
            sb.append(i);
            sb.append("]");
            strArrZza = zzbni.zza(strZza, sb.toString());
        } else if (i3 == 2) {
            String strZza2 = zzfwj.zza();
            String strZzb2 = zzfvsVar.zzb();
            StringBuilder sb2 = new StringBuilder(String.valueOf(strZzb2).length() + 4 + inetSocketAddress2.toString().length() + 1);
            sb2.append("[U:");
            sb2.append(strZzb2);
            sb2.append(":");
            sb2.append(inetSocketAddress2);
            sb2.append("]");
            strArrZza = zzbni.zza(strZza2, sb2.toString());
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            String strZza3 = zzfwj.zza();
            String strZzb3 = zzfvsVar.zzb();
            StringBuilder sb3 = new StringBuilder(String.valueOf(strZzb3).length() + 5 + String.valueOf(inetSocketAddress).length() + 1 + inetSocketAddress2.toString().length() + 1);
            sb3.append("[U2:");
            sb3.append(strZzb3);
            sb3.append(":");
            sb3.append(inetSocketAddress);
            sb3.append(":");
            sb3.append(inetSocketAddress2);
            sb3.append("]");
            strArrZza = zzbni.zza(strZza3, sb3.toString());
        }
        this.zzi = strArrZza;
        this.zzk = new LinkedList();
    }

    public final String toString() {
        if (this.zzd != zzfvx.zza) {
            InetSocketAddress inetSocketAddress = this.zzg;
            int size = this.zzk.size();
            StringBuilder sb = new StringBuilder(inetSocketAddress.toString().length() + 16 + String.valueOf(size).length() + 1);
            sb.append("[U:");
            sb.append(inetSocketAddress);
            sb.append("] WriteBufSz[");
            sb.append(size);
            sb.append("]");
            return sb.toString();
        }
        int i = this.zze;
        InetSocketAddress inetSocketAddress2 = this.zzg;
        int size2 = this.zzk.size();
        int length = String.valueOf(i).length();
        StringBuilder sb2 = new StringBuilder(length + 5 + inetSocketAddress2.toString().length() + 12 + String.valueOf(size2).length() + 1);
        sb2.append("[T:");
        sb2.append(i);
        sb2.append("] ");
        sb2.append(inetSocketAddress2);
        sb2.append(" WriteBufSz[");
        sb2.append(size2);
        sb2.append("]");
        return sb2.toString();
    }

    public final zzfvs zza() {
        return this.zzb;
    }

    public final SelectableChannel zzb() {
        return this.zzc;
    }

    public final String[] zzc() {
        return this.zzi;
    }

    public final boolean zzd() {
        return this.zzk.isEmpty();
    }

    public final void zze(byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (this.zzj) {
            String[] strArr = this.zzi;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Attempted write after close.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
                return;
            }
            return;
        }
        if (zzfvx.zza != this.zzd) {
            String[] strArr2 = this.zzi;
            if (Log.isLoggable(strArr2[0], 5)) {
                for (String str3 : StringsKt.chunked("Attempted TCP write on a UDP channel!", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.w(strArr2[0], sb2.toString());
                }
                return;
            }
            return;
        }
        String[] strArr3 = this.zzi;
        if (Log.isLoggable(strArr3[0], 2)) {
            int length = (4063 - strArr3[1].length()) - strArr3[0].length();
            int length2 = payload.length;
            StringBuilder sb3 = new StringBuilder(String.valueOf(length2).length() + 31);
            sb3.append("Enqueuing TCP write of length: ");
            sb3.append(length2);
            for (String str5 : StringsKt.chunked(sb3.toString(), length)) {
                String str6 = strArr3[1];
                StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb4.append(str6);
                sb4.append(" ");
                sb4.append(str5);
                Log.v(strArr3[0], sb4.toString());
            }
        }
        this.zzk.add(ByteBuffer.wrap(payload));
    }

    public final void zzf(byte[] payload) throws IOException {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (this.zzj) {
            String[] strArr = this.zzi;
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str : StringsKt.chunked("Attempted write after close.", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.w(strArr[0], sb.toString());
                }
                return;
            }
            return;
        }
        zzfvx zzfvxVar = this.zzd;
        if (zzfvx.zzb != zzfvxVar && zzfvx.zzc != zzfvxVar) {
            String[] strArr2 = this.zzi;
            if (Log.isLoggable(strArr2[0], 5)) {
                for (String str3 : StringsKt.chunked("Attempted Datagram write on a TCP channel!", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.w(strArr2[0], sb2.toString());
                }
                return;
            }
            return;
        }
        String[] strArr3 = this.zzi;
        if (Log.isLoggable(strArr3[0], 2)) {
            int length = (4063 - strArr3[1].length()) - strArr3[0].length();
            int length2 = payload.length;
            StringBuilder sb3 = new StringBuilder(String.valueOf(length2).length() + 36);
            sb3.append("Enqueuing Datagram write of length: ");
            sb3.append(length2);
            for (String str5 : StringsKt.chunked(sb3.toString(), length)) {
                String str6 = strArr3[1];
                StringBuilder sb4 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb4.append(str6);
                sb4.append(" ");
                sb4.append(str5);
                Log.v(strArr3[0], sb4.toString());
            }
        }
        SelectableChannel selectableChannel = this.zzc;
        Intrinsics.checkNotNull(selectableChannel, "null cannot be cast to non-null type java.nio.channels.DatagramChannel");
        ((DatagramChannel) selectableChannel).send(ByteBuffer.wrap(payload), this.zzg);
    }

    public final boolean zzg() {
        return this.zzb.zze();
    }

    public final int zzh() throws IOException {
        int i;
        InetSocketAddress inetSocketAddress;
        int i2 = zzfvy.zza[this.zzd.ordinal()];
        if (i2 == 1) {
            InterruptibleChannel interruptibleChannel = this.zzc;
            Intrinsics.checkNotNull(interruptibleChannel, "null cannot be cast to non-null type java.nio.channels.ByteChannel");
            ByteBuffer payload = zzl;
            payload.clear();
            i = ((ByteChannel) interruptibleChannel).read(payload);
            if (i > 0) {
                payload.flip();
                zzfvs zzfvsVar = this.zzb;
                int i3 = this.zze;
                Intrinsics.checkNotNullParameter(payload, "payload");
                if (payload.remaining() > 65535) {
                    throw new IllegalStateException("Check failed.");
                }
                byte[] bArrArray = ByteBuffer.allocate(payload.remaining() + 7).put(zzfwq.zzd.zza()).putInt(i3).putShort((short) payload.remaining()).put(payload).array();
                Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
                zzfvsVar.zzd(bArrArray);
            }
        } else if (i2 == 2) {
            SelectableChannel selectableChannel = this.zzc;
            Intrinsics.checkNotNull(selectableChannel, "null cannot be cast to non-null type java.nio.channels.DatagramChannel");
            ByteBuffer payload2 = zzm;
            payload2.clear();
            i = ((DatagramChannel) selectableChannel).read(payload2);
            if (i > 0) {
                payload2.flip();
                zzfvs zzfvsVar2 = this.zzb;
                InetSocketAddress inetSocketAddress2 = this.zzg;
                InetAddress address = inetSocketAddress2.getAddress();
                Intrinsics.checkNotNull(address);
                byte[] host = address.getAddress();
                Intrinsics.checkNotNullExpressionValue(host, "getAddress(...)");
                int port = inetSocketAddress2.getPort();
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(payload2, "payload");
                if (port > 65535) {
                    throw new IllegalStateException("Check failed.");
                }
                if (payload2.remaining() > 65535) {
                    throw new IllegalStateException("Check failed.");
                }
                byte[] bArrArray2 = ByteBuffer.allocate(payload2.remaining() + 9).put(zzfwq.zze.zza()).put(host).putShort((short) port).putShort((short) payload2.remaining()).put(payload2).array();
                Intrinsics.checkNotNullExpressionValue(bArrArray2, "array(...)");
                zzfvsVar2.zzd(bArrArray2);
            }
        } else {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            SelectableChannel selectableChannel2 = this.zzc;
            Intrinsics.checkNotNull(selectableChannel2, "null cannot be cast to non-null type java.nio.channels.DatagramChannel");
            ByteBuffer payload3 = zzm;
            payload3.clear();
            i = ((DatagramChannel) selectableChannel2).read(payload3);
            if (i > 0 && (inetSocketAddress = this.zzf) != null) {
                payload3.flip();
                zzfvs zzfvsVar3 = this.zzb;
                InetAddress address2 = inetSocketAddress.getAddress();
                Intrinsics.checkNotNull(address2);
                byte[] srcHost = address2.getAddress();
                Intrinsics.checkNotNullExpressionValue(srcHost, "getAddress(...)");
                InetSocketAddress inetSocketAddress3 = this.zzg;
                int port2 = inetSocketAddress.getPort();
                InetAddress address3 = inetSocketAddress3.getAddress();
                Intrinsics.checkNotNull(address3);
                byte[] dstHost = address3.getAddress();
                Intrinsics.checkNotNullExpressionValue(dstHost, "getAddress(...)");
                int i4 = this.zzh;
                int port3 = inetSocketAddress3.getPort();
                Intrinsics.checkNotNullParameter(srcHost, "srcHost");
                Intrinsics.checkNotNullParameter(dstHost, "dstHost");
                Intrinsics.checkNotNullParameter(payload3, "payload");
                if (port2 > 65535) {
                    throw new IllegalStateException("Check failed.");
                }
                if (port3 > 65535) {
                    throw new IllegalStateException("Check failed.");
                }
                if (payload3.remaining() > 65535) {
                    throw new IllegalStateException("Check failed.");
                }
                byte[] bArrArray3 = ByteBuffer.allocate(payload3.remaining() + 17).put(zzfwq.zzo.zza()).put(srcHost).putShort((short) port2).put(dstHost).putShort((short) port3).putShort((short) i4).putShort((short) payload3.remaining()).put(payload3).array();
                Intrinsics.checkNotNullExpressionValue(bArrArray3, "array(...)");
                zzfvsVar3.zzd(bArrArray3);
            }
        }
        if (i > 0) {
            String[] strArr = this.zzi;
            if (Log.isLoggable(strArr[0], 2)) {
                for (String str : StringsKt.chunked(zzfva.zzh((byte) 37, i, "Forwarded bytes from stream to node: "), (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str2 = strArr[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb.append(str2);
                    sb.append(" ");
                    sb.append(str);
                    Log.v(strArr[0], sb.toString());
                }
            }
        } else if (i == 0) {
            String[] strArr2 = this.zzi;
            if (Log.isLoggable(strArr2[0], 2)) {
                for (String str3 : StringsKt.chunked("Read a 0-byte packet, dropping.", (4063 - strArr2[1].length()) - strArr2[0].length())) {
                    String str4 = strArr2[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb2.append(str4);
                    sb2.append(" ");
                    sb2.append(str3);
                    Log.v(strArr2[0], sb2.toString());
                }
            }
        } else {
            String[] strArr3 = this.zzi;
            if (Log.isLoggable(strArr3[0], 2)) {
                for (String str5 : StringsKt.chunked("Channel has reached end of stream.", (4063 - strArr3[1].length()) - strArr3[0].length())) {
                    String str6 = strArr3[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                    sb3.append(str6);
                    sb3.append(" ");
                    sb3.append(str5);
                    Log.v(strArr3[0], sb3.toString());
                }
            }
        }
        return i;
    }

    public final int zzi() {
        InterruptibleChannel interruptibleChannel = this.zzc;
        Intrinsics.checkNotNull(interruptibleChannel, "null cannot be cast to non-null type java.nio.channels.WritableByteChannel");
        WritableByteChannel writableByteChannel = (WritableByteChannel) interruptibleChannel;
        int iWrite = 0;
        ByteBuffer byteBuffer = null;
        while (true) {
            LinkedList linkedList = this.zzk;
            ByteBuffer byteBuffer2 = (ByteBuffer) linkedList.peek();
            ByteBuffer byteBuffer3 = byteBuffer2 != null ? byteBuffer2 : null;
            if (byteBuffer2 != null) {
                byteBuffer = byteBuffer2;
            }
            if (byteBuffer3 == null) {
                break;
            }
            String[] strArr = this.zzi;
            if (Log.isLoggable(strArr[0], 2)) {
                int length = (4063 - strArr[1].length()) - strArr[0].length();
                int iCapacity = byteBuffer.capacity();
                int iRemaining = byteBuffer.remaining();
                StringBuilder sb = new StringBuilder(String.valueOf(iCapacity).length() + 44 + String.valueOf(iRemaining).length());
                sb.append("Current write buffer - length: ");
                sb.append(iCapacity);
                sb.append(", remaining: ");
                sb.append(iRemaining);
                for (String str : StringsKt.chunked(sb.toString(), length)) {
                    String str2 = strArr[1];
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                    sb2.append(str2);
                    sb2.append(" ");
                    sb2.append(str);
                    Log.v(strArr[0], sb2.toString());
                }
            }
            iWrite += writableByteChannel.write(byteBuffer);
            if (byteBuffer.hasRemaining()) {
                break;
            }
        }
        String[] strArr2 = this.zzi;
        if (Log.isLoggable(strArr2[0], 2)) {
            for (String str3 : StringsKt.chunked(zzfva.zzh((byte) 15, iWrite, "Bytes written: "), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.v(strArr2[0], sb3.toString());
            }
        }
        return iWrite;
    }

    public final void zzj() {
        String[] strArr = this.zzi;
        if (Log.isLoggable(strArr[0], 2)) {
            for (String str : StringsKt.chunked("Channel closed by BT node.", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.v(strArr[0], sb.toString());
            }
        }
        this.zzj = true;
    }

    public final boolean zzk() {
        return this.zzj && this.zzk.isEmpty();
    }

    public final void zzl() throws IOException {
        if (zzfvx.zza == this.zzd && !this.zzj) {
            zzfvs zzfvsVar = this.zzb;
            byte[] bArrArray = ByteBuffer.allocate(5).put(zzfwq.zzc.zza()).putInt(this.zze).array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            zzfvsVar.zzd(bArrArray);
        }
        this.zzc.close();
    }
}
