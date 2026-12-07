package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.impl.arouter.DMIMessageHandler;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.mp4;
import com.oplus.aiunit.vision.np4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u001a\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010 \u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\"\u0010#J \u0010'\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020&H\u0097\u0001¢\u0006\u0004\b'\u0010(J(\u0010)\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096\u0001¢\u0006\u0004\b)\u0010*J(\u0010+\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0096\u0001¢\u0006\u0004\b+\u0010*J0\u0010,\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020&H\u0096\u0001¢\u0006\u0004\b,\u0010-J0\u0010.\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020&H\u0096\u0001¢\u0006\u0004\b.\u0010-J \u0010/\u001a\u00020\u00192\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u0017H\u0096\u0001¢\u0006\u0004\b/\u00100J(\u00101\u001a\u00020\u00192\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017H\u0096\u0001¢\u0006\u0004\b1\u00102J*\u00103\u001a\u00020\u00192\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0096\u0001¢\u0006\u0004\b3\u00104J2\u00105\u001a\u00020\u00192\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0096\u0001¢\u0006\u0004\b5\u00106¨\u00067"}, d2 = {"Lcom/oplus/aiunit/vision/mp4;", "Lcom/oplus/aiunit/vision/jp4;", "Lcom/oplus/aiunit/vision/np4;", "<init>", "()V", "Lcom/oplus/aiunit/vision/jp4$a;", "listener", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/jp4$a;)V", "", CmcdConfiguration.KEY_SESSION_ID, CmcdConfiguration.KEY_CONTENT_ID, "e", "(IILcom/oplus/aiunit/vision/jp4$a;)V", "r", "", "arouterPath", "c", "(ILjava/lang/String;)V", "o", "(IILjava/lang/String;)V", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "message", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", "b", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", "Lcom/oplus/aiunit/vision/jp4$b;", "result", "g", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/jp4$b;)Z", "d", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/jp4$b;)Z", "Lcom/oplus/aiunit/vision/tq5;", "role", "Lcom/oplus/aiunit/vision/np4$a;", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/aiunit/vision/np4$a;)V", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/tq5;ILjava/lang/String;)V", CmcdData.STREAM_TYPE_LIVE, "k", "(Lcom/oplus/aiunit/vision/tq5;IILcom/oplus/aiunit/vision/np4$a;)V", "q", "j", "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", "n", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/tq5;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/jp4$b;)Z", "f", "(Lcom/oplus/aiunit/vision/tq5;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;Lcom/oplus/aiunit/vision/jp4$b;)Z", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class mp4 implements jp4, np4 {
    public final /* synthetic */ np4 a = lo4.deviceMultiple.messageApi;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/mp4$a;", "Lcom/oplus/aiunit/vision/np4$a;", "", CmcdConfiguration.KEY_SESSION_ID, CmcdConfiguration.KEY_CONTENT_ID, "", "path", "<init>", "(Lcom/oplus/aiunit/vision/mp4;IILjava/lang/String;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "role", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "j", "k", "Ljava/lang/String;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a implements np4.a {

        /* renamed from: i, reason: from kotlin metadata */
        public final int sid;

        /* renamed from: j, reason: from kotlin metadata */
        public final int cid;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final String path;
        public final /* synthetic */ mp4 l;

        public a(mp4 mp4Var, int i, @NotNull int i2, String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.l = mp4Var;
            this.sid = i;
            this.cid = i2;
            this.path = path;
        }

        public static final Unit b(String str, MessageEvent messageEvent, DMIMessageHandler it) {
            Intrinsics.checkNotNullParameter(it, "it");
            it.e4(str, messageEvent);
            return Unit.INSTANCE;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(a.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.impl.primart.DMMessageImpl.ArouterMessageListenerWrapper");
            a aVar = (a) other;
            return this.sid == aVar.sid && this.cid == aVar.cid && Intrinsics.areEqual(this.path, aVar.path);
        }

        public int hashCode() {
            return (((this.sid * 31) + this.cid) * 31) + this.path.hashCode();
        }

        @Override // com.oplus.aiunit.vision.np4.a
        public void onMessageReceived(@NotNull tq5.c role, @NotNull final String mac, @NotNull final MessageEvent event) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(event, "event");
            z1 z1Var = z1.a;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            z1Var.b(contextA, this.path, new Function1() { // from class: com.oplus.aiunit.vision.lp4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return mp4.a.b(mac, event, (DMIMessageHandler) obj);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/mp4$b;", "Lcom/oplus/aiunit/vision/np4$a;", "", CmcdConfiguration.KEY_SESSION_ID, CmcdConfiguration.KEY_CONTENT_ID, "Lcom/oplus/aiunit/vision/jp4$a;", "listener", "<init>", "(IILcom/oplus/aiunit/vision/jp4$a;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "toString", "()Ljava/lang/String;", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "j", "k", "Lcom/oplus/aiunit/vision/jp4$a;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements np4.a {

        /* renamed from: i, reason: from kotlin metadata */
        public final int sid;

        /* renamed from: j, reason: from kotlin metadata */
        public final int cid;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final jp4.a listener;

        public b(int i, int i2, @NotNull jp4.a listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.sid = i;
            this.cid = i2;
            this.listener = listener;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(b.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.devicemanager.client.impl.primart.DMMessageImpl.MessageListenerWrapper");
            b bVar = (b) other;
            return this.sid == bVar.sid && this.cid == bVar.cid && Intrinsics.areEqual(this.listener, bVar.listener);
        }

        public int hashCode() {
            return (((this.sid * 31) + this.cid) * 31) + this.listener.hashCode();
        }

        @Override // com.oplus.aiunit.vision.np4.a
        public void onMessageReceived(@NotNull tq5.c role, @NotNull String mac, @NotNull MessageEvent event) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(event, "event");
            this.listener.onMessageReceived(mac, event);
        }

        @NotNull
        public String toString() {
            return "(" + this.sid + "." + this.cid + Consistents.CONTACT_DOS + this.listener + ")";
        }

        public /* synthetic */ b(int i, int i2, jp4.a aVar, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? -1 : i, (i3 & 2) != 0 ? -1 : i2, aVar);
        }
    }

    @Override // com.oplus.aiunit.vision.jp4
    public boolean a(@NotNull String mac, @NotNull MessageEvent message) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(message, "message");
        return n(tq5.c.b.d, mac, message);
    }

    @Override // com.oplus.aiunit.vision.jp4
    public boolean b(@NotNull MessageEvent message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return j(tq5.c.b.d, message);
    }

    @Override // com.oplus.aiunit.vision.jp4
    public void c(int sid, @NotNull String arouterPath) {
        Intrinsics.checkNotNullParameter(arouterPath, "arouterPath");
        o(sid, -1, arouterPath);
    }

    @Override // com.oplus.aiunit.vision.jp4
    public boolean d(@NotNull MessageEvent message, @Nullable jp4.b result) {
        Intrinsics.checkNotNullParameter(message, "message");
        return i(tq5.c.b.d, message, result);
    }

    @Override // com.oplus.aiunit.vision.jp4
    public void e(int sid, int cid, @NotNull jp4.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        k(tq5.c.b.d, sid, cid, new b(sid, cid, listener));
    }

    @Override // com.oplus.aiunit.vision.np4
    public boolean f(@NotNull tq5 role, @NotNull String mac, @NotNull MessageEvent message, @Nullable jp4.b result) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(message, "message");
        return this.a.f(role, mac, message, result);
    }

    @Override // com.oplus.aiunit.vision.jp4
    public boolean g(@NotNull String mac, @NotNull MessageEvent message, @Nullable jp4.b result) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(message, "message");
        return f(tq5.c.b.d, mac, message, result);
    }

    @Override // com.oplus.aiunit.vision.np4
    public void h(@NotNull tq5 role, int sid, @NotNull String arouterPath) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(arouterPath, "arouterPath");
        this.a.h(role, sid, arouterPath);
    }

    @Override // com.oplus.aiunit.vision.np4
    public boolean i(@NotNull tq5 role, @NotNull MessageEvent message, @Nullable jp4.b result) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(message, "message");
        return this.a.i(role, message, result);
    }

    @Override // com.oplus.aiunit.vision.np4
    public boolean j(@NotNull tq5 role, @NotNull MessageEvent message) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(message, "message");
        return this.a.j(role, message);
    }

    @Override // com.oplus.aiunit.vision.np4
    public void k(@NotNull tq5 role, int sid, int cid, @NotNull np4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.k(role, sid, cid, listener);
    }

    @Override // com.oplus.aiunit.vision.np4
    public void l(@NotNull tq5 role, int sid, @NotNull String arouterPath) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(arouterPath, "arouterPath");
        this.a.l(role, sid, arouterPath);
    }

    @Override // com.oplus.aiunit.vision.jp4
    public void m(@NotNull jp4.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        p(tq5.c.b.d, new b(0, 0, listener, 3, null));
    }

    @Override // com.oplus.aiunit.vision.np4
    public boolean n(@NotNull tq5 role, @NotNull String mac, @NotNull MessageEvent message) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(message, "message");
        return this.a.n(role, mac, message);
    }

    @Override // com.oplus.aiunit.vision.jp4
    public void o(int sid, int cid, @NotNull String arouterPath) {
        Intrinsics.checkNotNullParameter(arouterPath, "arouterPath");
        k(tq5.c.b.d, sid, cid, new a(this, sid, cid, arouterPath));
    }

    @Override // com.oplus.aiunit.vision.np4
    @Deprecated(message = "please addMessageListener method")
    public void p(@NotNull tq5 role, @NotNull np4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.p(role, listener);
    }

    @Override // com.oplus.aiunit.vision.np4
    public void q(@NotNull tq5 role, int sid, int cid, @NotNull np4.a listener) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.q(role, sid, cid, listener);
    }

    @Override // com.oplus.aiunit.vision.jp4
    public void r(int sid, int cid, @NotNull jp4.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        q(tq5.c.b.d, sid, cid, new b(sid, cid, listener));
    }
}
