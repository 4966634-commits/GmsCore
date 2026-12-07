package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.common.collect.HashMultimap;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.DatagramChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.InterruptibleKt;

/* loaded from: classes3.dex */
public final class zzfwd implements Closeable, AutoCloseable {
    public static final zzfwa zza = new zzfwa(null);
    private static final String zzg = zzfwj.zza();
    private final zzfsf zzb;
    private final zzfvw zzc;
    private final HashMap zzd;
    private final HashMultimap zze;
    private final Selector zzf;

    public zzfwd(zzfsf proxyTelemetryLogger) {
        Intrinsics.checkNotNullParameter(proxyTelemetryLogger, "proxyTelemetryLogger");
        this.zzb = proxyTelemetryLogger;
        this.zzc = new zzfvw();
        this.zzd = new HashMap();
        HashMultimap hashMultimapCreate = HashMultimap.create(4, 12);
        Intrinsics.checkNotNullExpressionValue(hashMultimapCreate, "create(...)");
        this.zze = hashMultimapCreate;
        this.zzf = Selector.open();
    }

    private final void zzn(SelectionKey selectionKey) {
        zzfvz zzfvzVar = (zzfvz) this.zzd.get(selectionKey.channel());
        if (zzfvzVar != null) {
            zzo(zzfvzVar);
        }
        selectionKey.cancel();
    }

    private final void zzo(zzfvz zzfvzVar) {
        this.zzc.zzh(zzfvzVar);
        this.zzd.remove(zzfvzVar.zzb());
        this.zze.remove(zzfvzVar.zza(), zzfvzVar);
        zzfvzVar.zzb().keyFor(this.zzf).cancel();
        try {
            zzfvzVar.zzl();
        } catch (IOException unused) {
        }
    }

    private final boolean zzp(SelectionKey selectionKey) throws IOException {
        zzfvz zzfvzVar = (zzfvz) this.zzd.get(selectionKey.channel());
        if (zzfvzVar == null) {
            String str = zzg;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("Received data from a no-longer valid channel", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
            zzn(selectionKey);
            return false;
        }
        if (zzfvzVar.zzg()) {
            int iZzh = zzfvzVar.zzh();
            if (iZzh < 0) {
                zzo(zzfvzVar);
            }
            return iZzh > 0;
        }
        String[] strArrZzc = zzfvzVar.zzc();
        if (Log.isLoggable(strArrZzc[0], 2)) {
            for (String str2 : StringsKt.chunked("Channel pushing back.", (4063 - strArrZzc[1].length()) - strArrZzc[0].length())) {
                String str3 = strArrZzc[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.v(strArrZzc[0], sb.toString());
            }
        }
        this.zze.put(zzfvzVar.zza(), zzfvzVar);
        selectionKey.interestOps(selectionKey.interestOps() & (-2));
        return false;
    }

    private final boolean zzq(SelectionKey selectionKey) {
        zzfvz zzfvzVar = (zzfvz) this.zzd.get(selectionKey.channel());
        if (zzfvzVar == null) {
            String str = zzg;
            if (Log.isLoggable(str, 5)) {
                Iterator<String> it = StringsKt.chunked("[N] Could not find NetworkChannel for selected channel.", 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
            zzn(selectionKey);
            return false;
        }
        if (zzfvzVar.zzi() > 0) {
            if (!zzfvzVar.zzk()) {
                return true;
            }
            selectionKey.cancel();
            zzo(zzfvzVar);
            return true;
        }
        String str2 = zzg;
        if (Log.isLoggable(str2, 2)) {
            Iterator<String> it2 = StringsKt.chunked("[N] No bytes written for channel, losing interest in channel writeability", 4064 - str2.length()).iterator();
            while (it2.hasNext()) {
                Log.v(str2, it2.next());
            }
        }
        selectionKey.interestOps(selectionKey.interestOps() & (-5));
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zzf.close();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zza(Continuation continuation) throws ClosedSelectorException {
        zzfwc zzfwcVar;
        if (continuation instanceof zzfwc) {
            zzfwcVar = (zzfwc) continuation;
            int i = zzfwcVar.zzc;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzfwcVar.zzc = i - Integer.MIN_VALUE;
            } else {
                zzfwcVar = new zzfwc(this, continuation);
            }
        }
        Object obj = zzfwcVar.zza;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = zzfwcVar.zzc;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Function0 function0 = new Function0() { // from class: com.google.android.gms.internal.wear_companion.zzfwb
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return new Integer(this.zza.zzf.select());
                }
            };
            zzfwcVar.zzc = 1;
            if (InterruptibleKt.runInterruptible$default(null, function0, zzfwcVar, 1, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Iterator<SelectionKey> it = this.zzf.selectedKeys().iterator();
        while (it.hasNext()) {
            SelectionKey next = it.next();
            if (next.isValid()) {
                try {
                    if (next.isConnectable()) {
                        Intrinsics.checkNotNull(next);
                        SelectableChannel selectableChannelChannel = next.channel();
                        Intrinsics.checkNotNull(selectableChannelChannel, "null cannot be cast to non-null type java.nio.channels.SocketChannel");
                        if (((SocketChannel) selectableChannelChannel).finishConnect()) {
                            next.interestOps((next.interestOps() & (-9)) | 1);
                        } else {
                            zzn(next);
                        }
                        it.remove();
                    } else if (next.isReadable()) {
                        Intrinsics.checkNotNull(next);
                        if (!zzp(next)) {
                            it.remove();
                        }
                    } else if (next.isWritable()) {
                        Intrinsics.checkNotNull(next);
                        if (!zzq(next)) {
                            it.remove();
                        }
                    } else {
                        it.remove();
                    }
                } catch (IOException e) {
                    String str = zzg;
                    if (Log.isLoggable(str, zzbne.zza() ? 3 : 4)) {
                        Iterator<String> it2 = StringsKt.chunked("[N] IOException while operating socket channels. This is generally expected behaviour.", 4064 - str.length()).iterator();
                        while (it2.hasNext()) {
                            Log.d(str, it2.next(), e);
                        }
                    }
                    Intrinsics.checkNotNull(next);
                    zzn(next);
                }
            } else {
                it.remove();
            }
        }
        return Unit.INSTANCE;
    }

    public final void zzb() {
        this.zzf.wakeup();
    }

    public final void zzc() throws IOException {
        for (SelectionKey selectionKey : this.zzf.keys()) {
            if (selectionKey.channel().isOpen()) {
                Intrinsics.checkNotNull(selectionKey);
                zzn(selectionKey);
            }
        }
    }

    public final void zzd(zzfvs node) {
        Intrinsics.checkNotNullParameter(node, "node");
        this.zzc.zza(node);
    }

    public final void zze(zzfvs node) {
        Intrinsics.checkNotNullParameter(node, "node");
        zzfvw zzfvwVar = this.zzc;
        for (Object obj : zzfvwVar.zzf(node)) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            zzo((zzfvz) obj);
        }
        zzfvwVar.zzb(node);
    }

    public final void zzf(zzfvs node) throws ClosedChannelException {
        Intrinsics.checkNotNullParameter(node, "node");
        Set<zzfvz> setRemoveAll = this.zze.removeAll((Object) node);
        Intrinsics.checkNotNullExpressionValue(setRemoveAll, "removeAll(...)");
        for (zzfvz zzfvzVar : setRemoveAll) {
            try {
                String[] strArrZzc = zzfvzVar.zzc();
                if (Log.isLoggable(strArrZzc[0], 2)) {
                    for (String str : StringsKt.chunked("Channel no longer pushing back.", (4063 - strArrZzc[1].length()) - strArrZzc[0].length())) {
                        String str2 = strArrZzc[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.v(strArrZzc[0], sb.toString());
                    }
                }
                zzfvzVar.zzb().register(this.zzf, 1);
            } catch (ClosedChannelException unused) {
                String[] strArrZzc2 = zzfvzVar.zzc();
                if (Log.isLoggable(strArrZzc2[0], 5)) {
                    for (String str3 : StringsKt.chunked("Attempted to re-register an already closed channel", (4063 - strArrZzc2[1].length()) - strArrZzc2[0].length())) {
                        String str4 = strArrZzc2[1];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                        sb2.append(str4);
                        sb2.append(" ");
                        sb2.append(str3);
                        Log.w(strArrZzc2[0], sb2.toString());
                    }
                }
            }
        }
    }

    public final boolean zzg(zzfvs node, int i, byte[] host, int i2, int i3) throws IOException {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(host, "host");
        try {
            InetSocketAddress dstAddress = new InetSocketAddress(InetAddress.getByAddress(host), i2);
            SocketChannel channel = SocketChannel.open();
            channel.configureBlocking(false);
            channel.connect(dstAddress);
            channel.register(this.zzf, 8);
            zzfvt zzfvtVar = zzfvz.zza;
            Intrinsics.checkNotNull(channel);
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(dstAddress, "dstAddress");
            zzfvz zzfvzVar = new zzfvz(node, channel, zzfvx.zza, i, null, dstAddress, i3, null);
            this.zzc.zzg(zzfvzVar);
            this.zzd.put(channel, zzfvzVar);
            String[] strArrZzc = zzfvzVar.zzc();
            String str = strArrZzc[0];
            if (zzbne.zza() ? Log.isLoggable(str, 3) : Log.isLoggable(str, 4)) {
                for (String str2 : StringsKt.chunked("TCP OPEN", (4063 - strArrZzc[1].length()) - strArrZzc[0].length())) {
                    String str3 = strArrZzc[1];
                    StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                    sb.append(str3);
                    sb.append(" ");
                    sb.append(str2);
                    Log.d(strArrZzc[0], sb.toString());
                }
            }
            zzfsf zzfsfVar = this.zzb;
            InetAddress byAddress = InetAddress.getByAddress(host);
            Intrinsics.checkNotNullExpressionValue(byAddress, "getByAddress(...)");
            zzfsfVar.zza(byAddress, null);
            return true;
        } catch (IOException e) {
            String str4 = zzg;
            if (Log.isLoggable(str4, 5)) {
                String strZzb = node.zzb();
                StringBuilder sb2 = new StringBuilder(String.valueOf(strZzb).length() + 4 + String.valueOf(i).length() + 28);
                sb2.append("[T:");
                sb2.append(strZzb);
                sb2.append(":");
                sb2.append(i);
                sb2.append("] Error opening TCP channel.");
                Iterator<String> it = StringsKt.chunked(sb2.toString(), 4064 - str4.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str4, it.next(), e);
                }
            }
            zzfsf zzfsfVar2 = this.zzb;
            InetAddress byAddress2 = InetAddress.getByAddress(host);
            Intrinsics.checkNotNullExpressionValue(byAddress2, "getByAddress(...)");
            zzfsfVar2.zza(byAddress2, e);
            return false;
        }
    }

    public final void zzh(zzfvs node, int i) {
        Intrinsics.checkNotNullParameter(node, "node");
        zzfvz zzfvzVarZzc = this.zzc.zzc(node, i);
        if (zzfvzVarZzc == null) {
            String str = zzg;
            if (Log.isLoggable(str, 5)) {
                String strZzb = node.zzb();
                StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + 4 + String.valueOf(i).length() + 48);
                sb.append("[T:");
                sb.append(strZzb);
                sb.append(":");
                sb.append(i);
                sb.append("] Can't close channel because channel is missing");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
                return;
            }
            return;
        }
        String[] strArrZzc = zzfvzVarZzc.zzc();
        if (Log.isLoggable(strArrZzc[0], zzbne.zza() ? 3 : 4)) {
            for (String str2 : StringsKt.chunked("TCP CLOSE", (4063 - strArrZzc[1].length()) - strArrZzc[0].length())) {
                String str3 = strArrZzc[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb2.append(str3);
                sb2.append(" ");
                sb2.append(str2);
                Log.d(strArrZzc[0], sb2.toString());
            }
        }
        zzfvzVarZzc.zzj();
        if (zzfvzVarZzc.zzd()) {
            zzo(zzfvzVarZzc);
        }
    }

    public final boolean zzi(zzfvs node, int i, byte[] payload) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(payload, "payload");
        zzfvz zzfvzVarZzc = this.zzc.zzc(node, i);
        if (zzfvzVarZzc == null) {
            String str = zzg;
            if (Log.isLoggable(str, 5)) {
                String strZzb = node.zzb();
                StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + 4 + String.valueOf(i).length() + 44);
                sb.append("[T:");
                sb.append(strZzb);
                sb.append(":");
                sb.append(i);
                sb.append("] Dropping write because channel is missing.");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str.length()).iterator();
                while (it.hasNext()) {
                    Log.w(str, it.next());
                }
            }
            return false;
        }
        String[] strArrZzc = zzfvzVarZzc.zzc();
        if (Log.isLoggable(strArrZzc[0], 2)) {
            int length = (4063 - strArrZzc[1].length()) - strArrZzc[0].length();
            int length2 = payload.length;
            StringBuilder sb2 = new StringBuilder(String.valueOf(length2).length() + 15);
            sb2.append("TCP WRITE len: ");
            sb2.append(length2);
            for (String str2 : StringsKt.chunked(sb2.toString(), length)) {
                String str3 = strArrZzc[1];
                StringBuilder sb3 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb3.append(str3);
                sb3.append(" ");
                sb3.append(str2);
                Log.v(strArrZzc[0], sb3.toString());
            }
        }
        zzfvzVarZzc.zze(payload);
        SelectionKey selectionKeyKeyFor = zzfvzVarZzc.zzb().keyFor(this.zzf);
        if (selectionKeyKeyFor != null && selectionKeyKeyFor.isValid()) {
            selectionKeyKeyFor.interestOps(selectionKeyKeyFor.interestOps() | 4);
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v2 */
    public final boolean zzj(zzfvs btNode, byte[] host, int i, byte[] payload) throws IOException {
        zzfvz zzfvzVarZzd;
        ?? r16;
        Intrinsics.checkNotNullParameter(btNode, "node");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(payload, "payload");
        try {
            try {
                InetSocketAddress dstAddress = new InetSocketAddress(InetAddress.getByAddress(host), i);
                zzfvw zzfvwVar = this.zzc;
                zzfvzVarZzd = zzfvwVar.zzd(btNode, dstAddress);
                if (zzfvzVarZzd == null) {
                    try {
                        DatagramChannel channel = DatagramChannel.open();
                        channel.connect(dstAddress);
                        channel.configureBlocking(false);
                        channel.register(this.zzf, 1);
                        zzfvt zzfvtVar = zzfvz.zza;
                        Intrinsics.checkNotNull(channel);
                        Intrinsics.checkNotNullParameter(btNode, "btNode");
                        Intrinsics.checkNotNullParameter(channel, "channel");
                        Intrinsics.checkNotNullParameter(dstAddress, "dstAddress");
                        r16 = 1;
                        zzfvz zzfvzVar = new zzfvz(btNode, channel, zzfvx.zzb, -1, null, dstAddress, 0, null);
                        try {
                            zzfvwVar.zzg(zzfvzVar);
                            this.zzd.put(channel, zzfvzVar);
                            zzfvzVarZzd = zzfvzVar;
                        } catch (IOException unused) {
                            zzfvzVarZzd = zzfvzVar;
                            if (zzfvzVarZzd != null) {
                                zzo(zzfvzVarZzd);
                            }
                            return false;
                        }
                    } catch (IOException unused2) {
                    }
                } else {
                    r16 = 1;
                }
                String[] strArrZzc = zzfvzVarZzd.zzc();
                if (Log.isLoggable(strArrZzc[0], 2)) {
                    int length = (4063 - strArrZzc[r16].length()) - strArrZzc[0].length();
                    int length2 = payload.length;
                    StringBuilder sb = new StringBuilder(String.valueOf(length2).length() + 19);
                    sb.append("DATAGRAM SEND len: ");
                    sb.append(length2);
                    for (String str : StringsKt.chunked(sb.toString(), length)) {
                        String str2 = strArrZzc[r16];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb2.append(str2);
                        sb2.append(" ");
                        sb2.append(str);
                        Log.v(strArrZzc[0], sb2.toString());
                    }
                }
                zzfvzVarZzd.zzf(payload);
                return r16;
            } catch (IOException unused3) {
                zzfvzVarZzd = null;
            }
        } catch (UnknownHostException unused4) {
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v2 */
    public final boolean zzk(zzfvs btNode, byte[] srcHost, int i, byte[] dstHost, int i2, int i3, byte[] payload) throws IOException {
        zzfvz zzfvzVarZze;
        DatagramChannel channel;
        zzfvz zzfvzVar;
        ?? r16;
        Intrinsics.checkNotNullParameter(btNode, "node");
        Intrinsics.checkNotNullParameter(srcHost, "srcHost");
        Intrinsics.checkNotNullParameter(dstHost, "dstHost");
        Intrinsics.checkNotNullParameter(payload, "payload");
        try {
            try {
                InetSocketAddress srcAddress = new InetSocketAddress(InetAddress.getByAddress(srcHost), i);
                InetSocketAddress dstAddress = new InetSocketAddress(InetAddress.getByAddress(dstHost), i2);
                zzfvw zzfvwVar = this.zzc;
                zzfvzVarZze = zzfvwVar.zze(btNode, srcAddress, dstAddress);
                if (zzfvzVarZze == null) {
                    try {
                        channel = DatagramChannel.open();
                        channel.connect(dstAddress);
                        channel.configureBlocking(false);
                        channel.register(this.zzf, 1);
                        zzfvt zzfvtVar = zzfvz.zza;
                        Intrinsics.checkNotNull(channel);
                        Intrinsics.checkNotNullParameter(btNode, "btNode");
                        Intrinsics.checkNotNullParameter(channel, "channel");
                        Intrinsics.checkNotNullParameter(srcAddress, "srcAddress");
                        Intrinsics.checkNotNullParameter(dstAddress, "dstAddress");
                        r16 = 1;
                        zzfvzVar = new zzfvz(btNode, channel, zzfvx.zzc, -1, srcAddress, dstAddress, i3, null);
                    } catch (IOException unused) {
                    }
                    try {
                        zzfvwVar.zzg(zzfvzVar);
                        this.zzd.put(channel, zzfvzVar);
                        zzfvzVarZze = zzfvzVar;
                    } catch (IOException unused2) {
                        zzfvzVarZze = zzfvzVar;
                        if (zzfvzVarZze != null) {
                            zzo(zzfvzVarZze);
                        }
                        return false;
                    }
                } else {
                    r16 = 1;
                }
                String[] strArrZzc = zzfvzVarZze.zzc();
                if (Log.isLoggable(strArrZzc[0], 2)) {
                    int length = (4063 - strArrZzc[r16].length()) - strArrZzc[0].length();
                    int length2 = payload.length;
                    StringBuilder sb = new StringBuilder(String.valueOf(length2).length() + 22);
                    sb.append("DATAGRAM V2 SEND len: ");
                    sb.append(length2);
                    for (String str : StringsKt.chunked(sb.toString(), length)) {
                        String str2 = strArrZzc[r16];
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb2.append(str2);
                        sb2.append(" ");
                        sb2.append(str);
                        Log.v(strArrZzc[0], sb2.toString());
                    }
                }
                zzfvzVarZze.zzf(payload);
                return r16;
            } catch (UnknownHostException unused3) {
                return false;
            }
        } catch (IOException unused4) {
            zzfvzVarZze = null;
        }
    }

    public final void zzl(zzbnc ipw) {
        Intrinsics.checkNotNullParameter(ipw, "ipw");
        ipw.println("=== NetworkSelector ===");
        ipw.zzb(ipw.zza() + 1);
        try {
            ipw.print("Pushed Back Channels:");
            HashMultimap hashMultimap = this.zze;
            if (hashMultimap.isEmpty()) {
                ipw.println(" none");
            } else {
                ipw.write(10);
                ipw.zzb(ipw.zza() + 1);
                try {
                    Map mapAsMap = hashMultimap.asMap();
                    Intrinsics.checkNotNullExpressionValue(mapAsMap, "asMap(...)");
                    for (Map.Entry entry : mapAsMap.entrySet()) {
                        Object key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                        Object value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                        String strZza = ((zzfvs) key).zza();
                        int size = ((Collection) value).size();
                        StringBuilder sb = new StringBuilder(String.valueOf(strZza).length() + 2 + String.valueOf(size).length());
                        sb.append(strZza);
                        sb.append(": ");
                        sb.append(size);
                        ipw.println(sb.toString());
                    }
                    ipw.zzb(ipw.zza() - 1);
                } finally {
                    ipw.zzb(ipw.zza() - 1);
                }
            }
            ipw.write(10);
            this.zzc.zzi(ipw);
        } catch (Throwable th) {
            throw th;
        }
    }
}
