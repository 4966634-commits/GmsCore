package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.h2h;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001\u0019\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u001c\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u0003J\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\nJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R0\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u0014j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0006`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/z4c;", "", "<init>", "()V", "", "macAddress", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "messageEvent", "", "f", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", NotificationCompat.CATEGORY_EVENT, "b", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "d", "e", "requestEvent", "Lcom/oplus/aiunit/vision/z4c$a;", "c", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)Lcom/oplus/aiunit/vision/z4c$a;", "Ljava/util/HashMap;", "Lcom/oplus/aiunit/vision/j5c;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "mReceiveCache", "com/oplus/aiunit/vision/z4c$c", "Lcom/oplus/aiunit/vision/z4c$c;", "mTimeOutHandler", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class z4c {

    @NotNull
    public static final z4c a = new z4c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final HashMap<j5c, MessageEvent> mReceiveCache = new HashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final c mTimeOutHandler = new c(pvc.a.a());

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/z4c$a;", "", "Lcom/oplus/aiunit/vision/h2h;", "responseType", "", "timeout", "<init>", "(Lcom/oplus/aiunit/vision/h2h;J)V", "b", "()J", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/h2h;", "()Lcom/oplus/aiunit/vision/h2h;", "J", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.z4c$a, reason: from toString */
    public static final /* data */ class MesCacheOption {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final h2h responseType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long timeout;

        public MesCacheOption(@NotNull h2h responseType, long j) {
            Intrinsics.checkNotNullParameter(responseType, "responseType");
            this.responseType = responseType;
            this.timeout = j;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final h2h getResponseType() {
            return this.responseType;
        }

        public final long b() {
            long j = this.timeout;
            return j != 0 ? j : TimeUnit.DAYS.toMillis(1L);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MesCacheOption)) {
                return false;
            }
            MesCacheOption mesCacheOption = (MesCacheOption) other;
            return Intrinsics.areEqual(this.responseType, mesCacheOption.responseType) && this.timeout == mesCacheOption.timeout;
        }

        public int hashCode() {
            return (this.responseType.hashCode() * 31) + Long.hashCode(this.timeout);
        }

        @NotNull
        public String toString() {
            return "MesCacheOption(responseType=" + this.responseType + ", timeout=" + this.timeout + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/z4c$b;", "", "Lcom/oplus/aiunit/vision/j5c;", "identify", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "messageEvent", "<init>", "(Lcom/oplus/aiunit/vision/j5c;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/j5c;", "()Lcom/oplus/aiunit/vision/j5c;", "b", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "()Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.z4c$b, reason: from toString */
    public static final /* data */ class MsgCache {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final j5c identify;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MessageEvent messageEvent;

        public MsgCache(@NotNull j5c identify, @NotNull MessageEvent messageEvent) {
            Intrinsics.checkNotNullParameter(identify, "identify");
            Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
            this.identify = identify;
            this.messageEvent = messageEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final j5c getIdentify() {
            return this.identify;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final MessageEvent getMessageEvent() {
            return this.messageEvent;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(MsgCache.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.connect.rawapi.host.MessageCache.MsgCache");
            return Intrinsics.areEqual(this.identify, ((MsgCache) other).identify);
        }

        public int hashCode() {
            return this.identify.hashCode();
        }

        @NotNull
        public String toString() {
            return "MsgCache(identify=" + this.identify + ", messageEvent=" + this.messageEvent + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/z4c$c", "Landroid/os/Handler;", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)V", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends Handler {
        public c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            Object obj = msg.obj;
            if (msg.what == 1 && (obj instanceof MsgCache)) {
                synchronized (z4c.mReceiveCache) {
                    z4c.mReceiveCache.remove(((MsgCache) obj).getIdentify());
                    f2b.o("MessageCache", "tryCache: removed " + ((MsgCache) obj).getMessageEvent());
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
    }

    @Nullable
    public final MessageEvent b(@NotNull String macAddress, @NotNull MessageEvent event) {
        MessageEvent messageEvent;
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(event, "event");
        MesCacheOption mesCacheOptionC = c(event);
        if (mesCacheOptionC == null) {
            return null;
        }
        j5c j5cVarA = k5c.a(event, macAddress, mesCacheOptionC.getResponseType());
        HashMap<j5c, MessageEvent> map = mReceiveCache;
        synchronized (map) {
            messageEvent = map.get(j5cVarA);
        }
        if (messageEvent == null) {
            return null;
        }
        r6p.d("MessageCache", "getResponseCache: rtn " + messageEvent);
        return messageEvent;
    }

    public final MesCacheOption c(MessageEvent requestEvent) {
        if (requestEvent.getServiceId() == 1 && requestEvent.getCommandId() == 7) {
            return new MesCacheOption(h2h.c.a, 60000L);
        }
        return null;
    }

    public final void d() {
        HashMap<j5c, MessageEvent> map = mReceiveCache;
        synchronized (map) {
            map.clear();
            mTimeOutHandler.removeCallbacksAndMessages(null);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void e(@NotNull String macAddress, @NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (c(messageEvent) == null) {
            return;
        }
        j5c j5cVarB = k5c.b(messageEvent, macAddress);
        MsgCache msgCache = new MsgCache(j5cVarB, messageEvent);
        HashMap<j5c, MessageEvent> map = mReceiveCache;
        synchronized (map) {
            mTimeOutHandler.removeMessages(1, msgCache);
            map.remove(j5cVarB);
            f2b.o("MessageCache", "removeEvent: cached " + messageEvent);
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void f(@NotNull String macAddress, @NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(macAddress, "macAddress");
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        MesCacheOption mesCacheOptionC = c(messageEvent);
        if (mesCacheOptionC == null) {
            return;
        }
        j5c j5cVarB = k5c.b(messageEvent, macAddress);
        MsgCache msgCache = new MsgCache(j5cVarB, messageEvent);
        HashMap<j5c, MessageEvent> map = mReceiveCache;
        synchronized (map) {
            c cVar = mTimeOutHandler;
            cVar.removeMessages(1, msgCache);
            Message messageObtainMessage = cVar.obtainMessage(1, msgCache);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            cVar.sendMessageDelayed(messageObtainMessage, mesCacheOptionC.b());
            map.put(j5cVarB, messageEvent);
            f2b.o("MessageCache", "tryCache: cached " + messageEvent);
            Unit unit = Unit.INSTANCE;
        }
    }
}
