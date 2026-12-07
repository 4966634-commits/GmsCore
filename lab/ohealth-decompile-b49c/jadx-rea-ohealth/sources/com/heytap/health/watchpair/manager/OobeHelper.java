package com.heytap.health.watchpair.manager;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watchpair.ability.OobeAbility;
import com.heytap.health.watchpair.manager.OobeHelper;
import com.heytap.health.watchpair.setting.ui.ConnectErrorActivity;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hjd;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k48;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.np4;
import com.oplus.aiunit.vision.p1f;
import com.oplus.aiunit.vision.pn4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.xkd;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u000301-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u0003J\u001d\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u000eJ\u001d\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u000eJ\u001d\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u000eJ\u001d\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u000eJ\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001bJ\u001d\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\"\u0010\u000eJ)\u0010%\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J1\u0010*\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010)\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/heytap/health/watchpair/manager/OobeHelper;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "model", "", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "g", "Lcom/heytap/health/watchpair/manager/OobeHelper$a;", "messageCallback", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Lcom/heytap/health/watchpair/manager/OobeHelper$a;)V", "", DBTableConstants.ECGRecordTable.HAND, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;ILcom/heytap/health/watchpair/manager/OobeHelper$a;)V", "q", TtmlNode.TAG_P, "o", "n", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/np4$a;", "messageListener", "f", "(Lcom/oplus/aiunit/vision/np4$a;)V", CmcdData.STREAMING_FORMAT_SS, Constants.EXTRA_INTENT_ACTION, "", "result", CmcdData.OBJECT_TYPE_MANIFEST, "(IZ)V", "r", "Landroid/app/Activity;", "stackTopActivity", "d", "(Ljava/lang/String;Ljava/lang/String;Landroid/app/Activity;)V", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "messageEvent", "retry", "j", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;ILcom/heytap/health/watchpair/manager/OobeHelper$a;)V", "Lcom/heytap/health/watchpair/manager/OobeHelper$b;", "b", "Lcom/heytap/health/watchpair/manager/OobeHelper$b;", "nodeListener", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "DeviceNotConnectThrowable", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOobeHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OobeHelper.kt\ncom/heytap/health/watchpair/manager/OobeHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n"})
/* loaded from: classes2.dex */
public final class OobeHelper {

    @NotNull
    public static final OobeHelper a = new OobeHelper();

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static b nodeListener;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watchpair/manager/OobeHelper$DeviceNotConnectThrowable;", "", IDeviceEvent.FLAG_MAC, "", "<init>", "(Ljava/lang/String;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DeviceNotConnectThrowable extends Throwable {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeviceNotConnectThrowable(@NotNull String mac) {
            super("device " + d7b.a(mac) + " not connect");
            Intrinsics.checkNotNullParameter(mac, "mac");
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchpair/manager/OobeHelper$a;", "Lcom/oplus/aiunit/vision/kp4;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Lcom/heytap/health/devicemanager/client/call/DMCallException;", "throwable", "b", "(Lcom/heytap/health/devicemanager/client/call/DMCallException;)V", "e", "", "g", "(Ljava/lang/Throwable;)V", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a implements kp4 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Handler handler = new Handler(Looper.getMainLooper());

        public static final void f(a aVar, DMCallException dMCallException) {
            aVar.g(dMCallException);
        }

        public static final void h(a aVar, String str, MessageEvent messageEvent) {
            aVar.e(str, messageEvent);
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(@NotNull final String mac, @NotNull final MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
            this.handler.post(new Runnable() { // from class: com.oplus.aiunit.vision.vjd
                @Override // java.lang.Runnable
                public final void run() {
                    OobeHelper.a.h(this.i, mac, response);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(@NotNull final DMCallException throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            gp4.b("OobeHelper", "message callback error:" + throwable.getMessage());
            this.handler.post(new Runnable() { // from class: com.oplus.aiunit.vision.ujd
                @Override // java.lang.Runnable
                public final void run() {
                    OobeHelper.a.f(this.i, throwable);
                }
            });
        }

        public abstract void e(@NotNull String mac, @NotNull MessageEvent response);

        public abstract void g(@NotNull Throwable throwable);
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\"\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0012\u0010\u0011R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watchpair/manager/OobeHelper$b;", "Lcom/oplus/aiunit/vision/wp4$a;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", "e", "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/tq5$c;", "role", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/tq5$c;Lcom/oplus/wearable/linkservice/sdk/Node;)V", "b", "c", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "d", "Ljava/lang/String;", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b implements wp4.a {

        /* renamed from: a, reason: from kotlin metadata */
        @Nullable
        public String mac;

        @Override // com.oplus.aiunit.vision.wp4.a
        public void a(@NotNull tq5.c role, @NotNull Node node) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(node, "node");
            if (Intrinsics.areEqual(node.getNodeId(), this.mac)) {
                c(node);
                return;
            }
            gp4.b("OobeHelper", "onPeerConnected not curr set mac,node:" + d7b.a(node.getNodeId()) + ",mac:" + d7b.a(this.mac) + " ");
        }

        @Override // com.oplus.aiunit.vision.wp4.a
        public void b(@NotNull tq5.c role, @NotNull Node node) {
            Intrinsics.checkNotNullParameter(role, "role");
            Intrinsics.checkNotNullParameter(node, "node");
            if (Intrinsics.areEqual(node.getNodeId(), this.mac)) {
                d(node);
                return;
            }
            gp4.b("OobeHelper", "onPeerDisconnected not curr set mac,node:" + d7b.a(node.getNodeId()) + ",mac:" + d7b.a(this.mac) + " ");
        }

        public abstract void c(@NotNull Node node);

        public abstract void d(@NotNull Node node);

        public final void e(@NotNull String mac) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            this.mac = mac;
            gp4.a("OobeHelper", "setCurrMac:" + d7b.a(mac));
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/health/watchpair/manager/OobeHelper$c", "Lcom/heytap/health/watchpair/manager/OobeHelper$b;", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "c", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "d", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOobeHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OobeHelper.kt\ncom/heytap/health/watchpair/manager/OobeHelper$initConnectListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,334:1\n1#2:335\n*E\n"})
    public static final class c extends b {
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public c(String str, String str2) {
            this.b = str;
            this.c = str2;
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.b
        public void c(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.b
        public void d(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            Activity activityL = bt.j().l();
            boolean zAreEqual = activityL != null ? Intrinsics.areEqual(ConnectErrorActivity.class.getSimpleName(), activityL.getClass().getSimpleName()) : false;
            int iB = g5d.b(jf8.a(), this.b);
            boolean z = zAreEqual || 60 == iB;
            boolean zF = g5d.f();
            gp4.a("OobeHelper", "onDisconnected stackTopActivity:" + activityL + ",currentState:" + iB + ",hasEnterOOBE:" + zF);
            if (z || !zF) {
                return;
            }
            OobeHelper.a.d(this.b, this.c, activityL);
        }
    }

    public static final boolean e(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.S5();
    }

    public static /* synthetic */ void k(OobeHelper oobeHelper, String str, MessageEvent messageEvent, int i, a aVar, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        oobeHelper.j(str, messageEvent, i, aVar);
    }

    public final void c(@NotNull String mac, @NotNull String model) {
        b bVar;
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
        if (nodeListener == null) {
            c cVar = new c(mac, model);
            nodeListener = cVar;
            cVar.e(mac);
            gp4.d("OobeHelper", "addListener");
            wp4 wp4Var = lo4.deviceMultiple.nodeApi;
            tq5.a aVar = tq5.a.c;
            b bVar2 = nodeListener;
            Intrinsics.checkNotNull(bVar2);
            wp4Var.i(aVar, bVar2);
            if (!lo4.managerApi.isConnected(mac) && (bVar = nodeListener) != null) {
                bVar.b(tq5.c.b.d, new Node(mac));
            }
        }
        b bVar3 = nodeListener;
        if (bVar3 != null) {
            bVar3.e(mac);
        }
    }

    public final void d(String mac, String model, Activity stackTopActivity) {
        if (k48.k().l()) {
            if (lo4.managerApi.getBoundDeviceInfoByMac(mac) == null) {
                gp4.b("OobeHelper", "jumpConnectError boundDeviceInfoByMac " + d7b.a(mac) + " is null");
                return;
            }
            Intent intent = new Intent(jf8.a(), (Class<?>) ConnectErrorActivity.class);
            intent.setFlags(335544320);
            jf8.a().startActivity(intent);
            gp4.d("OobeHelper", "jump ConnectErrorActivity,model:" + model);
            if (((Boolean) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.tjd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(OobeHelper.e((DeviceModel) obj));
                }
            })).booleanValue() || stackTopActivity == null || !OobeAbility.INSTANCE.d().values().contains(stackTopActivity.getClass())) {
                return;
            }
            stackTopActivity.finish();
            return;
        }
        gp4.b("OobeHelper", "jumpConnectError curr app is foreground!!!");
        hjd.c().b();
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (stackTopActivity != null && userDeviceInfoH != null) {
            String model2 = userDeviceInfoH.getModel();
            Intrinsics.checkNotNullExpressionValue(model2, "getModel(...)");
            String mac2 = userDeviceInfoH.getMac();
            Intrinsics.checkNotNullExpressionValue(mac2, "getMac(...)");
            xkd.t(stackTopActivity, model2, mac2, false, false, 0L, null, 120, null);
            return;
        }
        gp4.b("OobeHelper", "abortSetup error,stackTopActivity is null(" + (stackTopActivity == null) + "),deviceInfo is null(" + (userDeviceInfoH == null) + ")");
    }

    public final void f(@NotNull np4.a messageListener) {
        Intrinsics.checkNotNullParameter(messageListener, "messageListener");
        lo4.deviceMultiple.messageApi.k(tq5.a.c, 11, 10, messageListener);
    }

    public final void g() {
        b bVar = nodeListener;
        if (bVar == null) {
            gp4.b("OobeHelper", "removeConnectListener is null");
            return;
        }
        gp4.d("OobeHelper", "releaseConnectListener");
        lo4.deviceMultiple.nodeApi.g(tq5.a.c, bVar);
        nodeListener = null;
    }

    public final void h(@NotNull String mac, @NotNull a messageCallback) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(messageCallback, "messageCallback");
        MessageEvent messageEventB = p1f.b(0);
        Intrinsics.checkNotNullExpressionValue(messageEventB, "connectMessage(...)");
        k(this, mac, messageEventB, 0, messageCallback, 4, null);
    }

    public final void i(@NotNull String mac, int hand, @NotNull a messageCallback) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(messageCallback, "messageCallback");
        MessageEvent messageEventG = p1f.g(hand);
        Intrinsics.checkNotNullExpressionValue(messageEventG, "handSend(...)");
        j(mac, messageEventG, 3, messageCallback);
    }

    public final void j(String mac, MessageEvent messageEvent, int retry, a messageCallback) {
        if (lo4.managerApi.isConnected(mac)) {
            pn4.j(lo4.deviceMultiple.callApi, tq5.a.c, mac, messageEvent, messageCallback, null, 0L, retry, 48, null);
        } else {
            messageCallback.g(new DeviceNotConnectThrowable(mac));
        }
    }

    public final void l(@NotNull String mac, @NotNull a messageCallback) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(messageCallback, "messageCallback");
        MessageEvent messageEventA = p1f.a();
        Intrinsics.checkNotNullExpressionValue(messageEventA, "ReceivedSetPasswordEnd(...)");
        j(mac, messageEventA, 3, messageCallback);
    }

    public final void m(int action, boolean result) {
        gp4.a("OobeHelper", "sendReceiverToEveryWhere :action=" + action + ",result=" + result);
        Intent intent = new Intent();
        intent.putExtra("native_sync_result", result);
        intent.putExtra("server_action_detail", action);
        intent.setAction("com.op.smartwear.public.wearable.RECEIVER");
        LocalBroadcastManager.getInstance(jf8.a()).sendBroadcast(intent);
    }

    public final void n(@NotNull String mac, @NotNull a messageCallback) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(messageCallback, "messageCallback");
        MessageEvent messageEventM = p1f.m();
        Intrinsics.checkNotNullExpressionValue(messageEventM, "startSetPassword(...)");
        j(mac, messageEventM, 2, messageCallback);
    }

    public final void o(@NotNull String mac, @NotNull a messageCallback) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(messageCallback, "messageCallback");
        MessageEvent messageEventD = p1f.d();
        Intrinsics.checkNotNullExpressionValue(messageEventD, "finishSyncSuccessMessage(...)");
        k(this, mac, messageEventD, 0, messageCallback, 4, null);
    }

    public final void p(@NotNull String mac, @NotNull a messageCallback) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(messageCallback, "messageCallback");
        ConnectErrorActivity.R();
        MessageEvent messageEventC = p1f.c(true);
        Intrinsics.checkNotNullExpressionValue(messageEventC, "endSyncSuccessMessage(...)");
        k(this, mac, messageEventC, 0, messageCallback, 4, null);
    }

    public final void q(@NotNull String mac, @NotNull a messageCallback) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(messageCallback, "messageCallback");
        MessageEvent messageEventN = p1f.n();
        Intrinsics.checkNotNullExpressionValue(messageEventN, "startSyncMessage(...)");
        k(this, mac, messageEventN, 0, messageCallback, 4, null);
    }

    public final void r(@NotNull String mac, @NotNull a messageCallback) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(messageCallback, "messageCallback");
        MessageEvent messageEventK = p1f.k();
        Intrinsics.checkNotNullExpressionValue(messageEventK, "sendTransferSuccess(...)");
        k(this, mac, messageEventK, 0, messageCallback, 4, null);
    }

    public final void s(@NotNull np4.a messageListener) {
        Intrinsics.checkNotNullParameter(messageListener, "messageListener");
        lo4.deviceMultiple.messageApi.q(tq5.a.c, 11, 10, messageListener);
    }
}
