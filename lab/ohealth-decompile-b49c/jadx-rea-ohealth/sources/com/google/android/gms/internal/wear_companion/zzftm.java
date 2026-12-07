package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.oplus.aiunit.vision.lbn;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;

/* loaded from: classes3.dex */
public final class zzftm implements zzfsd {
    public static final zzftf zza = new zzftf(null);
    private static final String[] zzl = zzbni.zza(zzfwj.zza(), "[NetConnMgr]");
    private final Channel zzb;
    private final zzenu zzc;
    private final zzbmy zzd;
    private final zzfwd zze;
    private final ExecutorCoroutineDispatcher zzf;
    private Job zzg;
    private final Channel zzh;
    private final Set zzi;
    private byte[] zzj;
    private zzenr zzk;

    public zzftm(Channel bluetoothEventChannel, zzenu networkStatusMonitor, zzfsf proxyTelemetryLogger) {
        Intrinsics.checkNotNullParameter(bluetoothEventChannel, "bluetoothEventChannel");
        Intrinsics.checkNotNullParameter(networkStatusMonitor, "networkStatusMonitor");
        Intrinsics.checkNotNullParameter(proxyTelemetryLogger, "proxyTelemetryLogger");
        this.zzb = bluetoothEventChannel;
        this.zzc = networkStatusMonitor;
        this.zzd = new zzbmy("Network Status History", 0, true, null, 10, null);
        this.zze = new zzfwd(proxyTelemetryLogger);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new lbn().f("Proxy-hub").b());
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.zzf = ExecutorsKt.from(executorServiceNewSingleThreadExecutor);
        this.zzh = ChannelKt.Channel$default(-1, null, null, 6, null);
        this.zzi = new HashSet();
        this.zzk = zzent.zza;
    }

    public static /* synthetic */ Unit zzj(zzftm zzftmVar, zzenr it) {
        Intrinsics.checkNotNullParameter(it, "it");
        zzftmVar.zzh.mo6364trySendJP2dKIU(it);
        zzftmVar.zze.zzb();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzl() {
        zzenr zzenrVar = (zzenr) ChannelResult.m6383getOrNullimpl(this.zzh.mo6371tryReceivePtdJZtk());
        if (zzenrVar == null) {
            return;
        }
        String[] strArr = zzl;
        if (Log.isLoggable(strArr[0], 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            zzenr zzenrVar2 = this.zzk;
            StringBuilder sb = new StringBuilder(String.valueOf(zzenrVar2).length() + 31 + zzenrVar.toString().length());
            sb.append("handleNetworkStatusChange: ");
            sb.append(zzenrVar2);
            sb.append(" -> ");
            sb.append(zzenrVar);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.i(strArr[0], sb2.toString());
            }
        }
        if (Intrinsics.areEqual(this.zzk, zzenrVar)) {
            return;
        }
        zzb(zzenrVar);
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length2 = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(zzenrVar.toString().length() + 36);
            zzenrVar.toString();
            for (String str3 : StringsKt.chunked("Writing network state to all nodes: ".concat(zzenrVar.toString()), length2)) {
                String str4 = strArr[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb3.append(str4);
                sb3.append(" ");
                sb3.append(str3);
                Log.d(strArr[0], sb3.toString());
            }
        }
        Iterator it = this.zzi.iterator();
        while (it.hasNext()) {
            ((zzfvs) it.next()).zzd(zzfwr.zza.zzb(zzenrVar.zza().zza(), zzenrVar.zzb()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzm(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new zzftk(this, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    private final Object zzn(zzfvs zzfvsVar, byte[] bArr, Continuation continuation) throws IOException {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        zzfwq zzfwqVarZza = zzfwq.zza.zza(byteBufferWrap.get());
        switch (zzfti.zza[zzfwqVarZza.ordinal()]) {
            case 1:
                int i = byteBufferWrap.getInt();
                byte[] bArr2 = new byte[4];
                byteBufferWrap.get(bArr2);
                this.zze.zzg(zzfvsVar, i, bArr2, (char) UShort.m5170constructorimpl(byteBufferWrap.getShort()), (char) UShort.m5170constructorimpl(byteBufferWrap.getShort()));
                break;
            case 2:
                this.zze.zzh(zzfvsVar, byteBufferWrap.getInt());
                Unit unit = Unit.INSTANCE;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                break;
            case 3:
                int i2 = byteBufferWrap.getInt();
                byte[] bArr3 = new byte[(char) UShort.m5170constructorimpl(byteBufferWrap.getShort())];
                byteBufferWrap.get(bArr3);
                if (this.zze.zzi(zzfvsVar, i2, bArr3)) {
                    byte[] bArrArray = ByteBuffer.allocate(5).put(zzfwq.zzg.zza()).putInt(i2).array();
                    Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
                    zzfvsVar.zzd(bArrArray);
                }
                break;
            case 4:
                byte[] host = new byte[4];
                byteBufferWrap.get(host);
                char cM5170constructorimpl = (char) UShort.m5170constructorimpl(byteBufferWrap.getShort());
                int iM5170constructorimpl = (char) UShort.m5170constructorimpl(byteBufferWrap.getShort());
                byte[] payload = new byte[iM5170constructorimpl];
                byteBufferWrap.get(payload);
                if (!this.zze.zzj(zzfvsVar, host, cM5170constructorimpl, payload)) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(payload, "payload");
                    byte[] bArrArray2 = ByteBuffer.allocate(iM5170constructorimpl + 9).put(zzfwq.zzh.zza()).put(host).putShort((short) cM5170constructorimpl).putShort((short) iM5170constructorimpl).put(payload).array();
                    Intrinsics.checkNotNullExpressionValue(bArrArray2, "array(...)");
                    zzfvsVar.zzd(bArrArray2);
                }
                Unit unit2 = Unit.INSTANCE;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                break;
            case 5:
                zzo(zzfvsVar, byteBufferWrap);
                break;
            case 6:
                zzp(zzfvsVar, byteBufferWrap);
                break;
            case 7:
                zzq(zzfvsVar, byteBufferWrap);
                break;
            case 8:
                break;
            default:
                String[] strArr = zzl;
                if (Log.isLoggable(strArr[0], 6)) {
                    int length = (4063 - strArr[1].length()) - strArr[0].length();
                    new StringBuilder(String.valueOf(zzfwqVarZza).length() + 21);
                    zzfwqVarZza.toString();
                    for (String str : StringsKt.chunked("Unknown packet type: ".concat(String.valueOf(zzfwqVarZza)), length)) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.e(strArr[0], sb.toString());
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }

    private final void zzo(zzfvs zzfvsVar, ByteBuffer byteBuffer) throws UnknownHostException {
        byte[] srcHost = new byte[4];
        byteBuffer.get(srcHost);
        char cM5170constructorimpl = (char) UShort.m5170constructorimpl(byteBuffer.getShort());
        byte[] dstHost = new byte[4];
        byteBuffer.get(dstHost);
        char cM5170constructorimpl2 = (char) UShort.m5170constructorimpl(byteBuffer.getShort());
        char cM5170constructorimpl3 = (char) UShort.m5170constructorimpl(byteBuffer.getShort());
        int iM5170constructorimpl = (char) UShort.m5170constructorimpl(byteBuffer.getShort());
        byte[] payload = new byte[iM5170constructorimpl];
        byteBuffer.get(payload);
        String[] strArr = zzl;
        boolean z = false;
        if (Log.isLoggable(strArr[0], 2)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            InetAddress byAddress = InetAddress.getByAddress(srcHost);
            InetAddress byAddress2 = InetAddress.getByAddress(dstHost);
            int length2 = String.valueOf(byAddress).length();
            StringBuilder sb = new StringBuilder(length2 + 10 + String.valueOf(byAddress2).length() + 1 + String.valueOf((int) cM5170constructorimpl2).length() + 1 + String.valueOf((int) cM5170constructorimpl3).length() + 1 + String.valueOf(iM5170constructorimpl).length());
            sb.append("UDPv2 ");
            sb.append(byAddress);
            sb.append(" -> ");
            sb.append(byAddress2);
            sb.append(":");
            sb.append((int) cM5170constructorimpl2);
            sb.append(" ");
            sb.append((int) cM5170constructorimpl3);
            sb.append(" ");
            sb.append(iM5170constructorimpl);
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                boolean z2 = z;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.v(strArr[z2 ? 1 : 0], sb2.toString());
                z = z2 ? 1 : 0;
            }
        }
        if (this.zze.zzk(zzfvsVar, srcHost, cM5170constructorimpl, dstHost, cM5170constructorimpl2, cM5170constructorimpl3, payload)) {
            return;
        }
        Intrinsics.checkNotNullParameter(srcHost, "srcHost");
        Intrinsics.checkNotNullParameter(dstHost, "dstHost");
        Intrinsics.checkNotNullParameter(payload, "payload");
        byte[] bArrArray = ByteBuffer.allocate(iM5170constructorimpl + 15).put(zzfwq.zzp.zza()).put(srcHost).putShort((short) cM5170constructorimpl).put(dstHost).putShort((short) cM5170constructorimpl2).putShort((short) iM5170constructorimpl).put(payload).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        zzfvsVar.zzd(bArrArray);
    }

    private final void zzp(zzfvs zzfvsVar, ByteBuffer byteBuffer) {
        String[] strArr = zzl;
        if (Log.isLoggable(strArr[0], 2)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String strZzb = zzfvsVar.zzb();
            StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + 9);
            sb.append("[B:");
            sb.append(strZzb);
            sb.append("] PING");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.v(strArr[0], sb2.toString());
            }
        }
        byte[] bArrArray = ByteBuffer.allocate(5).put(zzfwq.zzf.zza()).putInt((int) (UInt.m4984constructorimpl(byteBuffer.getInt()) & 4294967295L)).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        zzfvsVar.zzd(bArrArray);
    }

    private final void zzq(zzfvs zzfvsVar, ByteBuffer byteBuffer) {
        String[] strArr = zzl;
        if (Log.isLoggable(strArr[0], 2)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            String strZzb = zzfvsVar.zzb();
            StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + 17);
            sb.append("[B:");
            sb.append(strZzb);
            sb.append("] PULL_REQUEST");
            for (String str : StringsKt.chunked(sb.toString(), length)) {
                String str2 = strArr[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb2.append(str2);
                sb2.append(" ");
                sb2.append(str);
                Log.v(strArr[0], sb2.toString());
            }
        }
        int i = byteBuffer.getInt();
        int i2 = byteBuffer.getInt();
        if (i2 < 0) {
            if (Log.isLoggable(strArr[0], 5)) {
                for (String str3 : StringsKt.chunked("Received a pull request for an invalid length", (4063 - strArr[1].length()) - strArr[0].length())) {
                    String str4 = strArr[1];
                    StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                    sb3.append(str4);
                    sb3.append(" ");
                    sb3.append(str3);
                    Log.w(strArr[0], sb3.toString());
                }
                return;
            }
            return;
        }
        if (Log.isLoggable(strArr[0], 3)) {
            int length2 = (4063 - strArr[1].length()) - strArr[0].length();
            String strZzb2 = zzfvsVar.zzb();
            int length3 = String.valueOf(strZzb2).length();
            StringBuilder sb4 = new StringBuilder(length3 + 20 + String.valueOf(i).length() + 8 + String.valueOf(i2).length());
            sb4.append("[B:");
            sb4.append(strZzb2);
            sb4.append("] Pull data - id ");
            sb4.append(i);
            sb4.append(", bytes ");
            sb4.append(i2);
            for (String str5 : StringsKt.chunked(sb4.toString(), length2)) {
                String str6 = strArr[1];
                StringBuilder sb5 = new StringBuilder(String.valueOf(str6).length() + 1 + String.valueOf(str5).length());
                sb5.append(str6);
                sb5.append(" ");
                sb5.append(str5);
                Log.d(strArr[0], sb5.toString());
            }
        }
        if (this.zzj == null && i2 >= 65535) {
            this.zzj = new byte[65535];
        }
        for (int i3 = 0; i3 < i2; i3 += 65535) {
            int i4 = i2 - i3;
            if (i4 < 65535) {
                zzfvsVar.zzd(zzfwr.zza.zza(i, new byte[i4]));
                return;
            }
            zzfwr zzfwrVar = zzfwr.zza;
            byte[] bArr = this.zzj;
            Intrinsics.checkNotNull(bArr);
            zzfvsVar.zzd(zzfwrVar.zza(i, bArr));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zzr(StreamDisposable streamDisposable, Throwable th) {
        streamDisposable.dispose();
        String[] strArr = zzl;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            for (String str : StringsKt.chunked("event loop complete", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzfsd
    public final void zza() {
        this.zze.zzb();
    }

    public final void zzb(zzenr value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.zzk = value;
        zzbmz.zza(this.zzd, value);
    }

    public final void zzc(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        String[] strArr = zzl;
        if (Log.isLoggable(strArr[0], 3)) {
            for (String str : StringsKt.chunked("start(...)", (4063 - strArr[1].length()) - strArr[0].length())) {
                String str2 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                Log.d(strArr[0], sb.toString());
            }
        }
        ValueStream valueStreamZza = this.zzc.zza();
        final StreamDisposable streamDisposableSubscribe = valueStreamZza.subscribe(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzfth
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzftm.zzj(this.zza, (zzenr) obj);
            }
        });
        zzenr zzenrVar = (zzenr) valueStreamZza.getCurrentValue();
        if (zzenrVar == null) {
            zzenrVar = zzent.zza;
        }
        zzb(zzenrVar);
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(scope, this.zzf, null, new zzftl(this, null), 2, null);
        jobLaunch$default.invokeOnCompletion(new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzftg
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return zzftm.zzr(streamDisposableSubscribe, (Throwable) obj);
            }
        });
        this.zzg = jobLaunch$default;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0063 -> B:34:0x00d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006c -> B:34:0x00d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0083 -> B:34:0x00d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00bd -> B:27:0x00bf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00c7 -> B:34:0x00d9). Please report as a decompilation issue!!! */
    @androidx.annotation.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object zzd(kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.wear_companion.zzftm.zzd(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void zze(zzbnc ipw) throws IOException {
        Intrinsics.checkNotNullParameter(ipw, "ipw");
        ipw.println("=== NetworkConnectionManager ===");
        Job job = this.zzg;
        ipw.println("eventLoopJob: ".concat(String.valueOf(job != null ? zzbmb.zzb(job) : null)));
        int size = this.zzi.size();
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 15);
        sb.append("Tracked nodes: ");
        sb.append(size);
        ipw.println(sb.toString());
        ipw.write(10);
        ipw.zzb(ipw.zza() + 1);
        try {
            this.zzd.zzb(ipw);
            ipw.write(10);
            this.zze.zzl(ipw);
        } finally {
            ipw.zzb(ipw.zza() - 1);
        }
    }
}
