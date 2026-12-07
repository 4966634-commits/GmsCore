package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.IHeytap;
import com.heytap.health.connect.rawapi.util.IResultExtKt;
import com.oplus.aiunit.vision.s4c;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010 \u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/x4c;", "Lcom/oplus/aiunit/vision/s4c;", "<init>", "()V", "Lcom/oplus/aiunit/vision/s4c$a;", "listener", "", "f", "(Lcom/oplus/aiunit/vision/s4c$a;)V", "", CmcdConfiguration.KEY_SESSION_ID, CmcdConfiguration.KEY_CONTENT_ID, "c", "(IILcom/oplus/aiunit/vision/s4c$a;)V", "e", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "message", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", "b", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", "Lcom/oplus/aiunit/vision/s4c$b;", "result", "d", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/s4c$b;)Z", "Lcom/oplus/aiunit/vision/wma;", "Lcom/oplus/aiunit/vision/wma;", "getLCbManager", "()Lcom/oplus/aiunit/vision/wma;", "lCbManager", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class x4c implements s4c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final wma lCbManager = wma.INSTANCE.a();

    public static final boolean j(String str, MessageEvent messageEvent, IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.sendMessage(str, messageEvent, null);
    }

    public static final boolean k(MessageEvent messageEvent, IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.sendMessageActiveDevice(messageEvent, null);
    }

    public static final boolean l(String str, MessageEvent messageEvent, s4c.b bVar, IHeytap iHeytap) {
        Intrinsics.checkNotNullParameter(iHeytap, "iHeytap");
        return iHeytap.sendMessage(str, messageEvent, IResultExtKt.a(bVar));
    }

    @Override // com.oplus.aiunit.vision.s4c
    public boolean a(@NotNull final String mac, @NotNull final MessageEvent message) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(message, "message");
        return ((Boolean) this.lCbManager.k("sendMessage1", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.u4c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(x4c.j(mac, message, (IHeytap) obj));
            }
        })).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.s4c
    public boolean b(@NotNull final MessageEvent message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return ((Boolean) this.lCbManager.k("sendMessage2", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.v4c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(x4c.k(message, (IHeytap) obj));
            }
        })).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.s4c
    public void c(int sid, int cid, @NotNull s4c.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.lCbManager.G0(sid, cid, null, listener);
    }

    @Override // com.oplus.aiunit.vision.s4c
    public boolean d(@NotNull final String mac, @NotNull final MessageEvent message, @Nullable final s4c.b result) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(message, "message");
        return ((Boolean) this.lCbManager.k("sendMessage3", Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.t4c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(x4c.l(mac, message, result, (IHeytap) obj));
            }
        })).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.s4c
    public void e(int sid, int cid, @NotNull s4c.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.lCbManager.L0(sid, cid, null, listener);
    }

    @Override // com.oplus.aiunit.vision.s4c
    public void f(@NotNull s4c.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.lCbManager.G0(-1, -1, null, listener);
    }
}
