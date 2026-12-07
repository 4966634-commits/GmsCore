package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.task.ThreadUtils;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0003R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/bvn;", "", "<init>", "()V", "", "nodeId", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "j", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", "syncType", "r", "(I)V", CmcdData.STREAMING_FORMAT_SS, "q", "Lcom/oplus/aiunit/vision/fq7;", "b", "Lkotlin/Lazy;", "g", "()Lcom/oplus/aiunit/vision/fq7;", "mFindPhoneHandler", "Lcom/oplus/aiunit/vision/qdn;", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/qdn;", "mTimeFormatHandler", "Lcom/oplus/aiunit/vision/xqa;", "d", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/xqa;", "mLanguageHandler", "Lcom/oplus/aiunit/vision/up4$a;", "e", "Lcom/oplus/aiunit/vision/up4$a;", "mConnectListener", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class bvn {

    @NotNull
    public static final bvn a = new bvn();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mFindPhoneHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vun
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return bvn.n();
        }
    });

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mTimeFormatHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wun
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return bvn.p();
        }
    });

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mLanguageHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xun
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return bvn.o();
        }
    });

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static up4.a mConnectListener = new a();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/bvn$a", "Lcom/oplus/aiunit/vision/up4$a;", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements up4.a {
        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerConnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            sdn sdnVarA = tdn.a();
            if (sdnVarA != null) {
                sdnVarA.i();
            }
            bvn bvnVar = bvn.a;
            bvnVar.s();
            bvnVar.q();
        }

        @Override // com.oplus.aiunit.vision.up4.a
        public void onPeerDisconnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
        }
    }

    static {
        lo4.devicePrimary.nodeApi.h(mConnectListener);
    }

    public static final void k() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        a.g().a();
    }

    public static final void l() throws IllegalArgumentException {
        a.g().b();
    }

    public static final void m() {
        a.g().c();
    }

    public static final fq7 n() {
        return new fq7(jf8.a());
    }

    public static final xqa o() {
        return new xqa(jf8.a());
    }

    public static final qdn p() {
        return new qdn(jf8.a());
    }

    public final fq7 g() {
        return (fq7) mFindPhoneHandler.getValue();
    }

    public final xqa h() {
        return (xqa) mLanguageHandler.getValue();
    }

    public final qdn i() {
        return (qdn) mTimeFormatHandler.getValue();
    }

    public final synchronized void j(@Nullable String nodeId, @NotNull MessageEvent event) {
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            int commandId = event.getCommandId();
            p75.a("SyncMessageManager", "handleMessage commandId: " + commandId);
            if (commandId == 5) {
                sdn sdnVarA = tdn.a();
                if (sdnVarA != null) {
                    sdnVarA.c(event, commandId);
                }
            } else if (commandId == 6) {
                sdn sdnVarA2 = tdn.a();
                if (sdnVarA2 != null) {
                    sdnVarA2.f(1);
                }
            } else if (commandId == 15) {
                ThreadUtils.doInBackground("CommonSync", new Runnable() { // from class: com.oplus.aiunit.vision.yun
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                        bvn.k();
                    }
                });
            } else if (commandId == 76) {
                new q43().b(event);
            } else if (commandId == 128) {
                sdn sdnVarA3 = tdn.a();
                if (sdnVarA3 != null) {
                    sdnVarA3.d(event);
                }
            } else if (commandId == 135) {
                sdn sdnVarA4 = tdn.a();
                if (sdnVarA4 != null) {
                    sdnVarA4.b();
                }
            } else if (commandId != 173) {
                switch (commandId) {
                    case 112:
                        ThreadUtils.doInBackground("CommonSync", new Runnable() { // from class: com.oplus.aiunit.vision.zun
                            @Override // java.lang.Runnable
                            public final void run() throws IllegalArgumentException {
                                bvn.l();
                            }
                        });
                        break;
                    case 113:
                        ThreadUtils.doInBackground("CommonSync", new Runnable() { // from class: com.oplus.aiunit.vision.avn
                            @Override // java.lang.Runnable
                            public final void run() {
                                bvn.m();
                            }
                        });
                        break;
                    case 114:
                        sdn sdnVarA5 = tdn.a();
                        if (sdnVarA5 != null) {
                            sdnVarA5.a();
                            break;
                        }
                        break;
                }
            } else {
                h().a();
            }
        } finally {
        }
    }

    public final void q() {
        h().b();
    }

    public final void r(int syncType) {
        f2b.o("SyncMessageManager", "[onTimeChanged] --> syncType=" + syncType);
        sdn sdnVarA = tdn.a();
        if (sdnVarA != null) {
            sdnVarA.f(syncType);
        }
        s();
    }

    public final void s() {
        i().a();
    }
}
