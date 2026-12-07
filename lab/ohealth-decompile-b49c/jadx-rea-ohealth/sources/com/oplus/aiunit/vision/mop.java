package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import androidx.camera.core.RetryPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.np4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042<\u0010\u000e\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\u0004\b\u000f\u0010\u0010J]\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042<\u0010\u000e\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J]\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042<\u0010\u000e\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/mop;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Lkotlin/Function2;", "", "Lcom/heytap/health/watch/watchface/proto/Proto$WfEntity;", "Lkotlin/ParameterName;", "name", "entity", "watchKey", "", "callback", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "k", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "f", "Landroid/os/Handler;", "b", "Lkotlin/Lazy;", "d", "()Landroid/os/Handler;", "mMainHandler", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class mop {

    @NotNull
    public static final mop a = new mop();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mMainHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.kop
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return mop.e();
        }
    });
    public static final int c = 8;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/vision/mop$a", "Lcom/oplus/aiunit/vision/np4$a;", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "", "currentMac", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements np4.a {
        public final /* synthetic */ AtomicBoolean i;
        public final /* synthetic */ String j;
        public final /* synthetic */ Ref.ObjectRef<List<Proto.WfEntity>> k;
        public final /* synthetic */ Ref.BooleanRef l;
        public final /* synthetic */ Ref.BooleanRef m;
        public final /* synthetic */ Ref.ObjectRef<String> n;
        public final /* synthetic */ Function2<List<Proto.WfEntity>, String, Unit> o;
        public final /* synthetic */ Ref.ObjectRef<np4.a> p;
        public final /* synthetic */ tq5.c q;

        /* JADX WARN: Multi-variable type inference failed */
        public a(AtomicBoolean atomicBoolean, String str, Ref.ObjectRef<List<Proto.WfEntity>> objectRef, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.ObjectRef<String> objectRef2, Function2<? super List<Proto.WfEntity>, ? super String, Unit> function2, Ref.ObjectRef<np4.a> objectRef3, tq5.c cVar) {
            this.i = atomicBoolean;
            this.j = str;
            this.k = objectRef;
            this.l = booleanRef;
            this.m = booleanRef2;
            this.n = objectRef2;
            this.o = function2;
            this.p = objectRef3;
            this.q = cVar;
        }

        /* JADX WARN: Type inference failed for: r10v10, types: [T, java.lang.Object, java.util.List] */
        @Override // com.oplus.aiunit.vision.np4.a
        public void onMessageReceived(tq5.c role, String currentMac, MessageEvent event) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(currentMac, "currentMac");
            Intrinsics.checkNotNullParameter(event, "event");
            if (this.i.get() || !Intrinsics.areEqual(currentMac, this.j)) {
                return;
            }
            Proto.WatchFaceMessage watchFaceMessageA = m5c.a(event);
            Ref.ObjectRef<List<Proto.WfEntity>> objectRef = this.k;
            ?? watchFacesList = watchFaceMessageA.getEnhanceBody().getSyncEventMsg().getWatchFacesList();
            Intrinsics.checkNotNullExpressionValue(watchFacesList, "getWatchFacesList(...)");
            objectRef.element = watchFacesList;
            Ref.BooleanRef booleanRef = this.l;
            booleanRef.element = true;
            mop.j(booleanRef, this.m, this.k, this.n, this.i, this.j, this.o, this.p, this.q);
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/mop$b", "Lcom/oplus/aiunit/vision/kp4;", "", "currentMac", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements kp4 {
        public final /* synthetic */ AtomicBoolean a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Ref.ObjectRef<String> c;
        public final /* synthetic */ Ref.BooleanRef d;
        public final /* synthetic */ Ref.BooleanRef e;
        public final /* synthetic */ Ref.ObjectRef<List<Proto.WfEntity>> f;
        public final /* synthetic */ Function2<List<Proto.WfEntity>, String, Unit> g;
        public final /* synthetic */ Ref.ObjectRef<np4.a> h;
        public final /* synthetic */ tq5.c i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(AtomicBoolean atomicBoolean, String str, Ref.ObjectRef<String> objectRef, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.ObjectRef<List<Proto.WfEntity>> objectRef2, Function2<? super List<Proto.WfEntity>, ? super String, Unit> function2, Ref.ObjectRef<np4.a> objectRef3, tq5.c cVar) {
            this.a = atomicBoolean;
            this.b = str;
            this.c = objectRef;
            this.d = booleanRef;
            this.e = booleanRef2;
            this.f = objectRef2;
            this.g = function2;
            this.h = objectRef3;
            this.i = cVar;
        }

        /* JADX WARN: Type inference failed for: r11v5, types: [T, java.lang.Object, java.lang.String] */
        @Override // com.oplus.aiunit.vision.kp4
        public void a(String currentMac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(currentMac, "currentMac");
            Intrinsics.checkNotNullParameter(response, "response");
            if (this.a.get() || !Intrinsics.areEqual(currentMac, this.b)) {
                return;
            }
            Proto.WatchFaceMessage watchFaceMessageA = m5c.a(response);
            Ref.ObjectRef<String> objectRef = this.c;
            ?? secretKey = watchFaceMessageA.getEnhanceBody().getDeviceInfo().getSecretKey();
            Intrinsics.checkNotNullExpressionValue(secretKey, "getSecretKey(...)");
            objectRef.element = secretKey;
            Ref.BooleanRef booleanRef = this.d;
            booleanRef.element = true;
            mop.j(this.e, booleanRef, this.f, this.c, this.a, this.b, this.g, this.h, this.i);
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            if (this.a.get()) {
                return;
            }
            hnp.b("WfNfcSyncRequestHelper", "v1 request device info failed:" + throwable.getMessage());
            Ref.BooleanRef booleanRef = this.d;
            booleanRef.element = true;
            Ref.ObjectRef<String> objectRef = this.c;
            objectRef.element = "";
            mop.j(this.e, booleanRef, this.f, objectRef, this.a, this.b, this.g, this.h, this.i);
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/oplus/aiunit/vision/mop$c", "Lcom/oplus/aiunit/vision/kp4;", "", "currentMac", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements kp4 {
        public final /* synthetic */ String a;
        public final /* synthetic */ Function2<List<Proto.WfEntity>, String, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, Function2<? super List<Proto.WfEntity>, ? super String, Unit> function2) {
            this.a = str;
            this.b = function2;
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(String currentMac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(currentMac, "currentMac");
            Intrinsics.checkNotNullParameter(response, "response");
            if (Intrinsics.areEqual(currentMac, this.a)) {
                Proto.WatchFaceMessage watchFaceMessageA = m5c.a(response);
                Function2<List<Proto.WfEntity>, String, Unit> function2 = this.b;
                List<Proto.WfEntity> watchFacesList = watchFaceMessageA.getEnhanceBody().getSyncEventMsg().getWatchFacesList();
                Intrinsics.checkNotNullExpressionValue(watchFacesList, "getWatchFacesList(...)");
                function2.invoke(watchFacesList, "");
            }
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            hnp.b("WfNfcSyncRequestHelper", "v2 request sync failed:" + throwable.getMessage());
            this.b.invoke(CollectionsKt.emptyList(), "");
        }
    }

    public static final Handler e() {
        return new Handler(Looper.getMainLooper());
    }

    public static final void g(AtomicBoolean atomicBoolean, String str, Function2<? super List<Proto.WfEntity>, ? super String, Unit> function2, Ref.ObjectRef<np4.a> objectRef, tq5.c cVar, List<Proto.WfEntity> list, String str2) {
        if (atomicBoolean.compareAndSet(false, true)) {
            a.d().removeCallbacksAndMessages(str);
            i(objectRef, cVar);
            function2.invoke(list, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(AtomicBoolean atomicBoolean, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, String str, Function2 function2, Ref.ObjectRef objectRef3, tq5.c cVar) {
        if (atomicBoolean.get()) {
            return;
        }
        hnp.g("WfNfcSyncRequestHelper", "request timeout, syncReady=" + booleanRef.element + ", deviceInfoReady=" + booleanRef2.element);
        g(atomicBoolean, str, function2, objectRef3, cVar, booleanRef.element ? (List) objectRef.element : CollectionsKt.emptyList(), booleanRef2.element ? (String) objectRef2.element : "");
    }

    public static final void i(Ref.ObjectRef<np4.a> objectRef, tq5.c cVar) {
        np4.a aVar = objectRef.element;
        if (aVar != null) {
            lo4.deviceMultiple.messageApi.q(cVar, 13, 3, aVar);
        }
    }

    public static final void j(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.ObjectRef<List<Proto.WfEntity>> objectRef, Ref.ObjectRef<String> objectRef2, AtomicBoolean atomicBoolean, String str, Function2<? super List<Proto.WfEntity>, ? super String, Unit> function2, Ref.ObjectRef<np4.a> objectRef3, tq5.c cVar) {
        if (booleanRef.element && booleanRef2.element) {
            g(atomicBoolean, str, function2, objectRef3, cVar, objectRef.element, objectRef2.element);
        }
    }

    public final Handler d() {
        return (Handler) mMainHandler.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.oplus.aiunit.vision.mop$a, com.oplus.aiunit.vision.np4$a] */
    public final void f(final tq5.c role, final String mac, final Function2<? super List<Proto.WfEntity>, ? super String, Unit> callback) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CollectionsKt.emptyList();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "";
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        ?? aVar = new a(atomicBoolean, mac, objectRef, booleanRef2, booleanRef, objectRef2, callback, objectRef3, role);
        objectRef3.element = aVar;
        lo4.deviceMultiple.messageApi.k(role, 13, 3, aVar);
        d().postAtTime(new Runnable() { // from class: com.oplus.aiunit.vision.lop
            @Override // java.lang.Runnable
            public final void run() {
                mop.h(atomicBoolean, booleanRef2, booleanRef, objectRef, objectRef2, mac, callback, objectRef3, role);
            }
        }, mac, System.currentTimeMillis() + RetryPolicy.DEFAULT_RETRY_TIMEOUT_IN_MILLIS);
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(2, Proto.MessageEnhanceBody.newBuilder().setSyncMode(Proto.SyncMode.newBuilder().setForceSync(1).setIsClearHealth(2).build()).build());
        lo4.deviceMultiple.callApi.i(role, mac, new MessageEvent(13, watchFaceMessageB.getHeader().getCommandId(), watchFaceMessageB.toByteArray()), new b(atomicBoolean, mac, objectRef2, booleanRef, booleanRef2, objectRef, callback, objectRef3, role), new kq4.b(13, 1), 30000L, 0);
    }

    public final void k(tq5.c role, String mac, Function2<? super List<Proto.WfEntity>, ? super String, Unit> callback) {
        Proto.WatchFaceMessage watchFaceMessageB = rvo.b(2, Proto.MessageEnhanceBody.newBuilder().setSyncMode(Proto.SyncMode.newBuilder().setForceSync(1).setIsClearHealth(2).build()).build());
        lo4.deviceMultiple.callApi.i(role, mac, new MessageEvent(13, watchFaceMessageB.getHeader().getCommandId(), watchFaceMessageB.toByteArray()), new c(mac, callback), new kq4.b(13, 3), 30000L, 0);
    }

    public final void l(@NotNull String mac, @NotNull Function2<? super List<Proto.WfEntity>, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(callback, "callback");
        tq5.c cVarM = lo4.managerApi.m();
        boolean zA2 = tkp.a(mac).A2();
        hnp.d("WfNfcSyncRequestHelper", "requestWatchFaceListAndWatchKey isNewAssembleType " + zA2);
        if (zA2) {
            k(cVarM, mac, callback);
        } else {
            f(cVarM, mac, callback);
        }
    }
}
