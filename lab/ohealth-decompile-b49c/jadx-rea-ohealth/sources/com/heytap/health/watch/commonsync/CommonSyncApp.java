package com.heytap.health.watch.commonsync;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.app.NotificationCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.heytap.health.watch.commonsync.CommonSyncApp;
import com.heytap.health.watch.commonsync.messagehandler.timehandler.TimeSyncWorker;
import com.heytap.health.watch.commonsync.service.CommonSyncMainApi;
import com.heytap.health.watch.commonsync.service.CommonSyncTransportApi;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.bvn;
import com.oplus.aiunit.vision.cdn;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fdn;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.p75;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.tx5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003¨\u0006\f"}, d2 = {"Lcom/heytap/health/watch/commonsync/CommonSyncApp;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", "d", "e", "f", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CommonSyncApp {

    @NotNull
    public static final CommonSyncApp a = new CommonSyncApp();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements a04 {
        public static final a<T> i = new a<>();

        public final void a(boolean z) {
            TimeSyncWorker.INSTANCE.b(z);
        }

        @Override // com.oplus.aiunit.vision.a04
        public /* bridge */ /* synthetic */ void accept(Object obj) {
            a(((Boolean) obj).booleanValue());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public static final b<T> i = new b<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            f2b.g("CommonSyncApp", "[initInMain] --> " + error.getMessage());
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/watch/commonsync/CommonSyncApp$c", "Lcom/oplus/aiunit/vision/jp4$a;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "", "onMessageReceived", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements jp4.a {
        @Override // com.oplus.aiunit.vision.jp4.a
        public void onMessageReceived(String mac, MessageEvent event) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(event, "event");
            bvn.a.j(mac, event);
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/heytap/health/watch/commonsync/CommonSyncApp$d", "Lcom/oplus/aiunit/vision/tx5;", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "list", "", "q", "(Ljava/util/List;)V", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements tx5 {
        @Override // com.oplus.aiunit.vision.tx5
        public void q(List<? extends UserDeviceInfo> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            f2b.o("CommonSyncApp", "initInTransport: " + list.size());
            CommonSyncMainApi.INSTANCE.b(list.isEmpty() ^ true);
        }
    }

    @JvmStatic
    @SuppressLint({"CheckResult"})
    public static final void b(@Nullable final Context context) {
        f2b.o("CommonSyncApp", "initInMain");
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.fj3
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                CommonSyncApp.c(context, addVar);
            }
        }).s(300L, TimeUnit.SECONDS).D0(pz8.a()).h0(pz8.a()).b(a.i, b.i);
    }

    public static final void c(Context context, add emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        a.e(context);
        List<UserDeviceInfo> boundDeviceInfos = lo4.managerApi.getBoundDeviceInfos();
        f2b.v("CommonSyncApp", "[initInMain] --> " + boundDeviceInfos.size());
        emitter.onNext(Boolean.valueOf(boundDeviceInfos.isEmpty() ^ true));
        emitter.onComplete();
    }

    @JvmStatic
    public static final void d() {
        f2b.o("CommonSyncApp", "initInTransport");
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.c(30, "/user_event/control");
        d26Var.messageApi.e(1, -1, new c());
        a.f();
        lo4.managerApi.e(new d());
    }

    public final void e(Context context) {
        f2b.o("CommonSyncApp", "[registerReceiver] --> register oobe receiver");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.op.smartwear.native.time.RECEIVER");
        intentFilter.addAction("pair_success_action");
        Intrinsics.checkNotNull(context);
        LocalBroadcastManager.getInstance(context).registerReceiver(new BroadcastReceiver() { // from class: com.heytap.health.watch.commonsync.CommonSyncApp$registerMainReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (intent != null) {
                    String action = intent.getAction();
                    f2b.o("CommonSyncApp", "[onReceive] --> action=" + action);
                    if (Intrinsics.areEqual("com.op.smartwear.native.time.RECEIVER", action)) {
                        CommonSyncTransportApi.INSTANCE.g(false, 0);
                        return;
                    }
                    if (Intrinsics.areEqual("pair_success_action", action)) {
                        cdn cdnVarA = fdn.a(lo4.managerApi.getCurrentConnectId());
                        boolean zR1 = cdnVarA.r1();
                        String model = DeviceUtilsKt.i(cdnVarA).getModel();
                        if (zR1) {
                            CommonSyncTransportApi.INSTANCE.f();
                        }
                        f2b.o("CommonSyncApp", "[onReceive] --> pair_success , deviceMode=" + model + " ,Language=" + zR1);
                    }
                }
            }
        }, intentFilter);
    }

    public final void f() {
        f2b.o("CommonSyncApp", "[registerReceiver] --> register time change receiver");
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.heytap.health.watch.commonsync.CommonSyncApp$registerTransportReceiver$receiver$1

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class a<T> implements a04 {
                public final /* synthetic */ Intent i;

                public a(Intent intent) {
                    this.i = intent;
                }

                @Override // com.oplus.aiunit.vision.a04
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final void accept(Boolean it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    String action = this.i.getAction();
                    p75.c("CommonSyncApp", "onReceive() action = " + action);
                    if (Intrinsics.areEqual("android.intent.action.TIME_SET", action)) {
                        CommonSyncTransportApi.INSTANCE.d();
                    } else if (Intrinsics.areEqual("android.intent.action.TIMEZONE_CHANGED", action)) {
                        CommonSyncTransportApi.INSTANCE.e();
                    } else if (Intrinsics.areEqual("android.intent.action.LOCALE_CHANGED", action)) {
                        CommonSyncTransportApi.INSTANCE.f();
                    }
                }
            }

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class b<T> implements a04 {
                public static final b<T> i = new b<>();

                @Override // com.oplus.aiunit.vision.a04
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final void accept(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    f2b.g("CommonSyncApp", "onReceive: SCREEN EVENT");
                }
            }

            @Override // android.content.BroadcastReceiver
            @SuppressLint({"CheckResult"})
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                ocd.d0(Boolean.TRUE).D0(pz8.b("CommonSyncApp")).h0(pz8.b("CommonSyncApp")).b(new a(intent), b.i);
            }
        };
        IntentFilter intentFilter = new IntentFilter("android.intent.action.LOCALE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        orf.a(contextA, broadcastReceiver, intentFilter, 2);
    }
}
