package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.heytap.health.devicemanager.lock.LockDMHashMap;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.np4;
import com.oplus.aiunit.vision.s4c;
import com.oplus.aiunit.vision.sp4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0002',B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J/\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010 \u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b#\u0010$J1\u0010%\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010.\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\b\u0012\u00060+R\u00020\u00000*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R$\u00100\u001a\u0012\u0012\u0004\u0012\u00020\u0011\u0012\b\u0012\u00060/R\u00020\u00000*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010-¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/sp4;", "Lcom/oplus/aiunit/vision/np4;", "<init>", "()V", "Lcom/oplus/aiunit/vision/tq5;", "role", "Lcom/oplus/aiunit/vision/np4$a;", "listener", "", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/aiunit/vision/np4$a;)V", "", CmcdConfiguration.KEY_SESSION_ID, CmcdConfiguration.KEY_CONTENT_ID, "k", "(Lcom/oplus/aiunit/vision/tq5;IILcom/oplus/aiunit/vision/np4$a;)V", "q", "", "arouterPath", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/tq5;ILjava/lang/String;)V", "c", "(Lcom/oplus/aiunit/vision/tq5;IILjava/lang/String;)V", CmcdData.STREAM_TYPE_LIVE, "g", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "message", "", "j", "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", "Lcom/oplus/aiunit/vision/jp4$b;", "result", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/jp4$b;)Z", IDeviceEvent.FLAG_MAC, "n", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", "f", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/jp4$b;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "Lcom/oplus/aiunit/vision/sp4$b;", "b", "Lcom/heytap/health/devicemanager/lock/LockDMHashMap;", "messageListeners", "Lcom/oplus/aiunit/vision/sp4$a;", "messageArouterListeners", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class sp4 implements np4 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "DMMessageMultipleImpl";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final LockDMHashMap<np4.a, b> messageListeners = new LockDMHashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final LockDMHashMap<String, a> messageArouterListeners = new LockDMHashMap<>();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/sp4$a;", "Lcom/oplus/aiunit/vision/s26;", "Lcom/oplus/aiunit/vision/s4c$a;", "", "role", "", "path", "<init>", "(Lcom/oplus/aiunit/vision/sp4;ILjava/lang/String;)V", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "j", "Ljava/lang/String;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends s26 implements s4c.a {

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final String path;
        public final /* synthetic */ sp4 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(sp4 sp4Var, @NotNull int i, String path) {
            super(i);
            Intrinsics.checkNotNullParameter(path, "path");
            this.k = sp4Var;
            this.path = path;
        }

        public static final Unit i(final tq5.c cVar, final String str, final MessageEvent messageEvent, final DMIMessageHandler it) {
            Intrinsics.checkNotNullParameter(it, "it");
            kn4.a("onMessageReceived", it, new Function0() { // from class: com.oplus.aiunit.vision.rp4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return sp4.a.j(it, cVar, str, messageEvent);
                }
            });
            return Unit.INSTANCE;
        }

        public static final Unit j(DMIMessageHandler dMIMessageHandler, tq5.c cVar, String str, MessageEvent messageEvent) {
            dMIMessageHandler.B3(cVar, str, messageEvent);
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.s4c.a
        public void onMessageReceived(@NotNull final String mac, @NotNull final MessageEvent event) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(event, "event");
            final tq5.c cVarC = lo4.managerApi.c(mac);
            if (uq5.a(getRole(), cVarC)) {
                z1 z1Var = z1.a;
                Context contextA = jf8.a();
                Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                z1Var.b(contextA, this.path, new Function1() { // from class: com.oplus.aiunit.vision.qp4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return sp4.a.i(cVarC, mac, event, (DMIMessageHandler) obj);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/sp4$b;", "Lcom/oplus/aiunit/vision/s26;", "Lcom/oplus/aiunit/vision/s4c$a;", "", "role", "Lcom/oplus/aiunit/vision/np4$a;", "listener", "<init>", "(Lcom/oplus/aiunit/vision/sp4;ILcom/oplus/aiunit/vision/np4$a;)V", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "j", "Lcom/oplus/aiunit/vision/np4$a;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends s26 implements s4c.a {

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final np4.a listener;
        public final /* synthetic */ sp4 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(sp4 sp4Var, @NotNull int i, np4.a listener) {
            super(i);
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.k = sp4Var;
            this.listener = listener;
        }

        public static final Unit h(b bVar, tq5.c cVar, String str, MessageEvent messageEvent) {
            bVar.listener.onMessageReceived(cVar, str, messageEvent);
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.s4c.a
        public void onMessageReceived(@NotNull final String mac, @NotNull final MessageEvent event) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(event, "event");
            final tq5.c cVarC = lo4.managerApi.c(mac);
            if (uq5.a(getRole(), cVarC)) {
                kn4.a("onMessageReceived", this.listener, new Function0() { // from class: com.oplus.aiunit.vision.tp4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return sp4.b.h(this.i, cVarC, mac, event);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/oplus/aiunit/vision/sp4$c", "Lcom/oplus/aiunit/vision/s4c$b;", "", "success", "", "code", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZI)V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements s4c.b {
        public final /* synthetic */ jp4.b a;

        public c(jp4.b bVar) {
            this.a = bVar;
        }

        @Override // com.oplus.aiunit.vision.s4c.b
        public void a(boolean success, int code) {
            this.a.a(success, code);
        }
    }

    public static final a d(sp4 sp4Var, tq5 tq5Var, String str) {
        return new a(sp4Var, tq5Var.getValue(), str);
    }

    public static final b e(sp4 sp4Var, tq5 tq5Var, np4.a aVar) {
        return new b(sp4Var, tq5Var.getValue(), aVar);
    }

    public void c(@NotNull final tq5 role, int sid, int cid, @NotNull final String arouterPath) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(arouterPath, "arouterPath");
        yc9.MessageApi.c(sid, cid, (a) t26.a(this.messageArouterListeners, role, arouterPath, new Function0() { // from class: com.oplus.aiunit.vision.op4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return sp4.d(this.i, role, arouterPath);
            }
        }));
    }

    @Override // com.oplus.aiunit.vision.np4
    public boolean f(@NotNull tq5 role, @NotNull String mac, @NotNull MessageEvent message, @Nullable jp4.b result) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(message, "message");
        tq5.c cVarC = lo4.managerApi.c(mac);
        if (role.b(cVarC)) {
            return yc9.MessageApi.d(mac, message, result != null ? new c(result) : null);
        }
        gp4.b(this.TAG, "sendMessage fail,deviceRole:" + cVarC + ",sendRole:" + role + "(" + d7b.a(mac) + "),message:" + message);
        return false;
    }

    public void g(@NotNull tq5 role, int sid, int cid, @NotNull String arouterPath) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(arouterPath, "arouterPath");
        a aVar = (a) t26.b(this.messageArouterListeners, role, arouterPath);
        if (aVar != null) {
            yc9.MessageApi.e(sid, cid, aVar);
        }
    }

    @Override // com.oplus.aiunit.vision.np4
    public void h(@NotNull tq5 role, int sid, @NotNull String arouterPath) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(arouterPath, "arouterPath");
        c(role, sid, -1, arouterPath);
    }

    @Override // com.oplus.aiunit.vision.np4
    public boolean i(@NotNull tq5 role, @NotNull MessageEvent message, @Nullable jp4.b result) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(message, "message");
        return f(role, lo4.managerApi.p(tq5.a.c), message, result);
    }

    @Override // com.oplus.aiunit.vision.np4
    public boolean j(@NotNull tq5 role, @NotNull MessageEvent message) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(message, "message");
        return f(role, lo4.managerApi.p(tq5.a.c), message, null);
    }

    @Override // com.oplus.aiunit.vision.np4
    public void k(@NotNull final tq5 role, int sid, int cid, @NotNull final np4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(listener, "listener");
        yc9.MessageApi.c(sid, cid, (b) t26.a(this.messageListeners, role, listener, new Function0() { // from class: com.oplus.aiunit.vision.pp4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return sp4.e(this.i, role, listener);
            }
        }));
    }

    @Override // com.oplus.aiunit.vision.np4
    public void l(@NotNull tq5 role, int sid, @NotNull String arouterPath) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(arouterPath, "arouterPath");
        g(role, sid, -1, arouterPath);
    }

    @Override // com.oplus.aiunit.vision.np4
    public boolean n(@NotNull tq5 role, @NotNull String mac, @NotNull MessageEvent message) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(message, "message");
        return f(role, mac, message, null);
    }

    @Override // com.oplus.aiunit.vision.np4
    public void p(@NotNull tq5 role, @NotNull np4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(listener, "listener");
        k(role, -1, -1, listener);
    }

    @Override // com.oplus.aiunit.vision.np4
    public void q(@NotNull tq5 role, int sid, int cid, @NotNull np4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(listener, "listener");
        b bVar = (b) t26.b(this.messageListeners, role, listener);
        if (bVar != null) {
            yc9.MessageApi.e(sid, cid, bVar);
        }
    }
}
