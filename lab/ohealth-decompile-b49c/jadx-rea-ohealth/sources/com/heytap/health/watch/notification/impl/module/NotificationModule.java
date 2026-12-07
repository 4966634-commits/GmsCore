package com.heytap.health.watch.notification.impl.module;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.service.notification.StatusBarNotification;
import android.util.ArraySet;
import androidx.annotation.RequiresApi;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device_data_sync.data_sync.IDeviceWearStatusService;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.heytap.health.watch.notification.impl.module.NotificationModule;
import com.heytap.health.watch.notification.impl.quickreply.QuickReplySyncHelper;
import com.heytap.health.watch.notification.impl.transceiver.NotificationTransceiverManager;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.a1d;
import com.oplus.aiunit.vision.b7p;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i38;
import com.oplus.aiunit.vision.i8e;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.mvc;
import com.oplus.aiunit.vision.mxc;
import com.oplus.aiunit.vision.np4;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.p06;
import com.oplus.aiunit.vision.qyc;
import com.oplus.aiunit.vision.ryc;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.tx5;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wp4;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\tJ\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u0017\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/heytap/health/watch/notification/impl/module/NotificationModule;", "", "<init>", "()V", "", CmcdData.STREAMING_FORMAT_SS, "Ljava/lang/Runnable;", "runnable", "n", "(Ljava/lang/Runnable;)V", "Landroid/service/notification/StatusBarNotification;", "sbn", "z", "(Landroid/service/notification/StatusBarNotification;)V", "j", "", "packageName", "k", "(Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/concurrent/ExecutorService;", "b", "Lkotlin/Lazy;", TtmlNode.TAG_P, "()Ljava/util/concurrent/ExecutorService;", "mExecutor", "", "c", "J", "mThreadId", "Ljava/util/concurrent/atomic/AtomicBoolean;", "d", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mTransportInited", "", "e", "I", "r", "()I", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(I)V", "wearStatus", "Lcom/oplus/aiunit/vision/i38;", "f", "q", "()Lcom/oplus/aiunit/vision/i38;", "mFluidManager", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class NotificationModule {

    /* renamed from: c, reason: from kotlin metadata */
    public static long mThreadId;

    @NotNull
    public static final NotificationModule a = new NotificationModule();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mExecutor = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.azc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationModule.x();
        }
    });

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean mTransportInited = new AtomicBoolean(false);

    /* renamed from: e, reason: from kotlin metadata */
    public static volatile int wearStatus = 1;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mFluidManager = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bzc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return NotificationModule.y();
        }
    });

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/heytap/health/watch/notification/impl/module/NotificationModule$a", "Lcom/oplus/aiunit/vision/tx5;", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "list", "", "q", "(Ljava/util/List;)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements tx5 {
        public final /* synthetic */ IDeviceWearStatusService i;
        public final /* synthetic */ d j;

        public a(IDeviceWearStatusService iDeviceWearStatusService, d dVar) {
            this.i = iDeviceWearStatusService;
            this.j = dVar;
        }

        @Override // com.oplus.aiunit.vision.tx5
        public void q(List<? extends UserDeviceInfo> list) throws SecurityException {
            Intrinsics.checkNotNullParameter(list, "list");
            f2b.o("NTF_Module", "notifyUpdateDeviceInfo: " + list.size());
            Context contextA = jf8.a();
            if (list.isEmpty()) {
                IDeviceWearStatusService iDeviceWearStatusService = this.i;
                if (iDeviceWearStatusService != null) {
                    iDeviceWearStatusService.o2(this.j);
                }
                NotificationListenerUtil.Companion companion = NotificationListenerUtil.INSTANCE;
                Intrinsics.checkNotNull(contextA);
                companion.y(contextA);
                return;
            }
            NotificationListenerUtil.Companion companion2 = NotificationListenerUtil.INSTANCE;
            Intrinsics.checkNotNull(contextA);
            companion2.v(contextA);
            IDeviceWearStatusService iDeviceWearStatusService2 = this.i;
            if (iDeviceWearStatusService2 != null) {
                iDeviceWearStatusService2.d4(this.j);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/watch/notification/impl/module/NotificationModule$b", "Lcom/oplus/aiunit/vision/i8e;", "", XmlReader.VALUE_ENABLE, "", "onChange", "(Z)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements i8e {
        public static final void b(boolean z) {
            f2b.o("NTF_Module", "onChange: parent = " + z);
            qyc.a.m(lo4.managerApi.getCurrActiveMac(), z);
        }

        @Override // com.oplus.aiunit.vision.i8e
        public void onChange(final boolean enable) {
            NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.hzc
                @Override // java.lang.Runnable
                public final void run() {
                    NotificationModule.b.b(enable);
                }
            });
        }
    }

    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/heytap/health/watch/notification/impl/module/NotificationModule$c", "Lcom/oplus/aiunit/vision/wp4$b;", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "Lcom/oplus/aiunit/vision/mvc;", "nodeStatus", "", "onNodeStatusChanged", "(Lcom/oplus/aiunit/vision/tq5$c;Lcom/oplus/wearable/linkservice/sdk/Node;Lcom/oplus/aiunit/vision/mvc;)V", "Landroid/util/ArraySet;", "interests", "Lcom/oplus/aiunit/vision/tq5;", "getInterestingStatus", "(Landroid/util/ArraySet;)Lcom/oplus/aiunit/vision/tq5;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements wp4.b {
        public static final void b(mvc mvcVar, Node node) {
            f2b.o("NTF_Module", "onNodeStatusChanged: " + mvcVar);
            if (mvcVar == mvc.j.e) {
                qyc.a.b();
                ryc.Companion aVar = ryc.INSTANCE;
                String nodeId = node.getNodeId();
                Intrinsics.checkNotNullExpressionValue(nodeId, "getNodeId(...)");
                aVar.a(nodeId);
                a1d.a.a();
            }
        }

        @Override // com.oplus.aiunit.vision.wp4.b
        public tq5 getInterestingStatus(ArraySet<mvc> interests) {
            Intrinsics.checkNotNullParameter(interests, "interests");
            interests.add(mvc.j.e);
            return tq5.a.c;
        }

        @Override // com.oplus.aiunit.vision.wp4.b
        public void onNodeStatusChanged(tq5.c role, final Node node, final mvc nodeStatus) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(node, "node");
            Intrinsics.checkNotNullParameter(nodeStatus, "nodeStatus");
            NotificationModule.a.n(new Runnable() { // from class: com.oplus.aiunit.vision.izc
                @Override // java.lang.Runnable
                public final void run() {
                    NotificationModule.c.b(nodeStatus, node);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/watch/notification/impl/module/NotificationModule$d", "Lcom/oplus/aiunit/vision/b7p;", "", IDeviceEvent.FLAG_MAC, "", "status", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;I)V", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements b7p {
        @Override // com.oplus.aiunit.vision.b7p
        public void a(String mac, int status) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            if (Intrinsics.areEqual(lo4.managerApi.p(tq5.a.c), mac)) {
                f2b.o("NTF_Module", "onWearingStatusChanged:" + d7b.a(mac) + zzfjs.zzaO + status);
                NotificationModule.a.A(status);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public e(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final void l(String str) {
        a.q().h(str);
    }

    public static final void o(Runnable runnable) {
        a.m(runnable);
    }

    @JvmStatic
    public static final void s() {
        if (mTransportInited.compareAndSet(false, true)) {
            a.n(new Runnable() { // from class: com.oplus.aiunit.vision.zyc
                @Override // java.lang.Runnable
                public final void run() {
                    NotificationModule.t();
                }
            });
        } else {
            f2b.v("NTF_Module", "initInTransport: already inited, skip duplicate register");
        }
    }

    public static final void t() {
        long id = Thread.currentThread().getId();
        mThreadId = id;
        f2b.o("NTF_Module", "initInTransport: threadId=" + id);
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.heytap.health.watch.notification.impl.whitelist.a.a.y();
        QuickReplySyncHelper.j.f();
        p06 p06Var = lo4.deviceMultiple;
        np4 np4Var = p06Var.messageApi;
        tq5.a aVar = tq5.a.c;
        np4Var.l(aVar, 2, "/ntf/TransceiverManager");
        p06Var.messageApi.h(aVar, 2, "/ntf/TransceiverManager");
        com.heytap.health.watch.notification.a.a.h(mxc.a);
        d dVar = new d();
        Object objNavigation = u1.c().a("/wearing/watch/DeviceWearStatusService").navigation();
        lo4.managerApi.e(new a(objNavigation instanceof IDeviceWearStatusService ? (IDeviceWearStatusService) objNavigation : null, dVar));
        lo4.businessApi.l(new b());
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ezc
            @Override // java.lang.Runnable
            public final void run() {
                NotificationModule.u();
            }
        });
        p06Var.nodeApi.f(new c());
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        orf.a(contextA, new BroadcastReceiver() { // from class: com.heytap.health.watch.notification.impl.module.NotificationModule$initInTransport$1$receiver$1

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class a<T> implements a04 {
                public final /* synthetic */ Intent i;

                public a(Intent intent) {
                    this.i = intent;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void c() throws PackageManager.NameNotFoundException {
                    com.heytap.health.watch.notification.impl.whitelist.a.a.z();
                }

                @Override // com.oplus.aiunit.vision.a04
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public final void accept(Boolean it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    String action = this.i.getAction();
                    if (action != null && action.hashCode() == -19011148 && action.equals("android.intent.action.LOCALE_CHANGED")) {
                        f2b.o("NTF_Module", "onReceive: LOCALE_CHANGED");
                        NotificationModule.a.n(
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x002d: INVOKE 
                              (wrap:com.heytap.health.watch.notification.impl.module.NotificationModule:0x0026: SGET  A[WRAPPED] com.heytap.health.watch.notification.impl.module.NotificationModule.a com.heytap.health.watch.notification.impl.module.NotificationModule)
                              (wrap:java.lang.Runnable:0x002a: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: com.oplus.aiunit.vision.jzc.<init>():void type: CONSTRUCTOR)
                             VIRTUAL call: com.heytap.health.watch.notification.impl.module.NotificationModule.n(java.lang.Runnable):void A[MD:(java.lang.Runnable):void (m)] in method: com.heytap.health.watch.notification.impl.module.NotificationModule$initInTransport$1$receiver$1.a.b(java.lang.Boolean):void, file: classes2.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.oplus.aiunit.vision.jzc, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                            	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                            	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                            	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 23 more
                            */
                        /*
                            this = this;
                            java.lang.String r0 = "it"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                            android.content.Intent r1 = r1.i
                            java.lang.String r1 = r1.getAction()
                            if (r1 == 0) goto L30
                            int r2 = r1.hashCode()
                            r0 = -19011148(0xfffffffffedde9b4, float:-1.4748642E38)
                            if (r2 == r0) goto L17
                            goto L30
                        L17:
                            java.lang.String r2 = "android.intent.action.LOCALE_CHANGED"
                            boolean r1 = r1.equals(r2)
                            if (r1 == 0) goto L30
                            java.lang.String r1 = "NTF_Module"
                            java.lang.String r2 = "onReceive: LOCALE_CHANGED"
                            com.oplus.aiunit.vision.f2b.o(r1, r2)
                            com.heytap.health.watch.notification.impl.module.NotificationModule r1 = com.heytap.health.watch.notification.impl.module.NotificationModule.a
                            com.oplus.aiunit.vision.jzc r2 = new com.oplus.aiunit.vision.jzc
                            r2.<init>()
                            r1.n(r2)
                        L30:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.watch.notification.impl.module.NotificationModule$initInTransport$1$receiver$1.a.accept(java.lang.Boolean):void");
                    }
                }

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                public static final class b<T> implements a04 {
                    public static final b<T> i = new b<>();

                    @Override // com.oplus.aiunit.vision.a04
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final void accept(Throwable it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        f2b.g("NTF_Module", "onReceive: SCREEN EVENT");
                    }
                }

                @Override // android.content.BroadcastReceiver
                @SuppressLint({"CheckResult"})
                public void onReceive(Context context, Intent intent) {
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    ocd.d0(Boolean.TRUE).D0(mqh.d()).h0(mqh.d()).b(new a(intent), b.i);
                }
            }, new IntentFilter("android.intent.action.LOCALE_CHANGED"), 2);
            f2b.o("NTF_Module", "initInTransport: cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
        }

        public static final void u() {
            lo4.deviceMultiple.nodeApi.j(tq5.a.c).observeForever(new e(new Function1() { // from class: com.oplus.aiunit.vision.fzc
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NotificationModule.v((OobeStatusBean) obj);
                }
            }));
        }

        public static final Unit v(final OobeStatusBean oobeStatusBean) {
            a.n(new Runnable() { // from class: com.oplus.aiunit.vision.gzc
                @Override // java.lang.Runnable
                public final void run() throws SecurityException {
                    NotificationModule.w(oobeStatusBean);
                }
            });
            return Unit.INSTANCE;
        }

        public static final void w(OobeStatusBean oobeStatusBean) throws SecurityException {
            f2b.o("NTF_Module", "oobeStatusChanged: " + oobeStatusBean);
            if (!oobeStatusBean.isConnect()) {
                qyc.a.b();
                a1d.a.a();
                return;
            }
            if (oobeStatusBean.isOobeFinish()) {
                a.i();
                mxc mxcVar = mxc.a;
                String mac = oobeStatusBean.getMac();
                Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
                mxcVar.G(mac);
                NotificationTransceiverManager.Companion companion = NotificationTransceiverManager.INSTANCE;
                String mac2 = oobeStatusBean.getMac();
                Intrinsics.checkNotNullExpressionValue(mac2, "getMac(...)");
                companion.b(mac2);
                qyc.a.l();
                com.heytap.health.watch.notification.impl.whitelist.a.a.w();
                mxcVar.F();
                ryc.INSTANCE.d();
            }
        }

        public static final ExecutorService x() {
            return iw8.d("NTF_Module");
        }

        public static final i38 y() {
            return new i38();
        }

        public final void A(int i) {
            wearStatus = i;
        }

        public final void i() throws SecurityException {
            NotificationListenerUtil.Companion companion = NotificationListenerUtil.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            companion.v(contextA);
        }

        public final void j(@NotNull StatusBarNotification sbn) {
            Intrinsics.checkNotNullParameter(sbn, "sbn");
            q().g(HealthNotificationBean.INSTANCE.a(sbn));
        }

        public final void k(@NotNull final String packageName) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            n(new Runnable() { // from class: com.oplus.aiunit.vision.czc
                @Override // java.lang.Runnable
                public final void run() {
                    NotificationModule.l(packageName);
                }
            });
        }

        public final void m(Runnable runnable) {
            try {
                runnable.run();
            } catch (Exception e2) {
                f2b.g("NTF_Module", "execute: " + e2.getMessage());
            }
        }

        public final void n(@NotNull final Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            if (mThreadId == Thread.currentThread().getId()) {
                m(runnable);
            } else {
                p().execute(new Runnable() { // from class: com.oplus.aiunit.vision.dzc
                    @Override // java.lang.Runnable
                    public final void run() {
                        NotificationModule.o(runnable);
                    }
                });
            }
        }

        public final ExecutorService p() {
            Object value = mExecutor.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (ExecutorService) value;
        }

        @NotNull
        public final i38 q() {
            return (i38) mFluidManager.getValue();
        }

        public final int r() {
            return wearStatus;
        }

        @RequiresApi(36)
        public final void z(@NotNull StatusBarNotification sbn) {
            Intrinsics.checkNotNullParameter(sbn, "sbn");
            q().n(sbn);
        }
    }
