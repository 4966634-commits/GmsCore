package com.heytap.sports.cast.watch.lifecycle;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.sport.cast.SportCastQueryMode;
import com.heytap.sports.cast.manager.SportNotifyManager;
import com.heytap.sports.cast.watch.lifecycle.SportSwitchManager;
import com.heytap.sports.cast.watch.lifecycle.a;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.huc;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.t2k;
import com.oplus.aiunit.vision.yc9;
import com.oplus.aiunit.vision.zzj;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0002(,\b\u0007\u0018\u0000 42\u00020\u0001:\u0002\u001e\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u001f\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/heytap/sports/cast/watch/lifecycle/SportSwitchManager;", "", "<init>", "()V", "", "r", "x", "y", "u", "", "mode", "t", "(I)V", "", "nowSwitch", "o", "(Z)V", "w", "n", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "connected", "q", "(Lcom/oplus/wearable/linkservice/sdk/Node;Z)V", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/wearable/linkservice/sdk/Node;)Z", "Lcom/oplus/aiunit/vision/t2k;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/t2k;", "mainScope", "b", "Z", "wasDisconnected", "Lio/reactivex/rxjava3/disposables/a;", "c", "Lio/reactivex/rxjava3/disposables/a;", "queryModeRefreshDisposable", "d", "I", "queryModeRefreshGeneration", "com/heytap/sports/cast/watch/lifecycle/SportSwitchManager$e", "e", "Lcom/heytap/sports/cast/watch/lifecycle/SportSwitchManager$e;", "nodeListener", "com/heytap/sports/cast/watch/lifecycle/SportSwitchManager$actionReceiver$1", "f", "Lcom/heytap/sports/cast/watch/lifecycle/SportSwitchManager$actionReceiver$1;", "actionReceiver", "Landroid/content/Context;", TtmlNode.TAG_P, "()Landroid/content/Context;", "context", "g", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportSwitchManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportSwitchManager.kt\ncom/heytap/sports/cast/watch/lifecycle/SportSwitchManager\n*L\n1#1,233:1\n110#1,2:234\n110#1,2:236\n110#1,2:238\n110#1,2:240\n*S KotlinDebug\n*F\n+ 1 SportSwitchManager.kt\ncom/heytap/sports/cast/watch/lifecycle/SportSwitchManager\n*L\n51#1:234,2\n61#1:236,2\n147#1:238,2\n82#1:240,2\n*E\n"})
/* loaded from: classes7.dex */
public final class SportSwitchManager {
    public static final int h = 8;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean wasDisconnected;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public io.reactivex.rxjava3.disposables.a queryModeRefreshDisposable;

    /* renamed from: d, reason: from kotlin metadata */
    public int queryModeRefreshGeneration;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final t2k mainScope = new t2k(null, 1, null);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final e nodeListener = new e();

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final SportSwitchManager$actionReceiver$1 actionReceiver = new BroadcastReceiver() { // from class: com.heytap.sports.cast.watch.lifecycle.SportSwitchManager$actionReceiver$1

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSportSwitchManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportSwitchManager.kt\ncom/heytap/sports/cast/watch/lifecycle/SportSwitchManager$runOnMain$1\n+ 2 SportSwitchManager.kt\ncom/heytap/sports/cast/watch/lifecycle/SportSwitchManager$actionReceiver$1\n*L\n1#1,233:1\n185#2:234\n*E\n"})
        public static final class a implements Function0<Unit> {
            public final /* synthetic */ SportSwitchManager i;
            public final /* synthetic */ int j;

            public a(SportSwitchManager sportSwitchManager, int i) {
                this.i = sportSwitchManager;
                this.j = i;
            }

            public final void a() {
                this.i.t(this.j);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                a();
                return Unit.INSTANCE;
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context ctx, Intent intent) {
            String action;
            if (intent == null || (action = intent.getAction()) == null) {
                return;
            }
            f2b.o("SportSwitchManager", "onReceive action:" + action);
            if (Intrinsics.areEqual(action, "com.heytap.sports.ACTION_CAST_SCREEN_CLOUD_SWITCH")) {
                this.a.x();
            } else if (Intrinsics.areEqual(action, "com.heytap.health.action.sport_fluid_cloud_changed")) {
                int intExtra = intent.getIntExtra("mode", SportCastQueryMode.EACH_INQUIRY.getValue());
                SportSwitchManager sportSwitchManager = this.a;
                sportSwitchManager.mainScope.c(new a(sportSwitchManager, intExtra));
            }
        }
    };

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003R(\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/heytap/sports/cast/watch/lifecycle/SportSwitchManager$b;", "", "<init>", "()V", "", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/manager/SportNotifyManager;", "value", "b", "Lcom/heytap/sports/cast/manager/SportNotifyManager;", "()Lcom/heytap/sports/cast/manager/SportNotifyManager;", "instance", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: b, reason: from kotlin metadata */
        @Nullable
        public static volatile SportNotifyManager instance;

        @NotNull
        public static final b a = new b();
        public static final int c = 8;

        public final synchronized void a() {
            try {
                SportNotifyManager sportNotifyManager = instance;
                if (sportNotifyManager != null) {
                    sportNotifyManager.F1();
                }
                instance = null;
                f2b.o("SportNotifyManagerHolder", "SportNotifyManager destroyed");
            } catch (Throwable th) {
                throw th;
            }
        }

        @Nullable
        public final SportNotifyManager b() {
            return instance;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final synchronized void c() {
            if (instance != null) {
                f2b.v("SportNotifyManagerHolder", "already init");
                return;
            }
            f2b.o("SportNotifyManagerHolder", "SportNotifyManager init");
            SportNotifyManager sportNotifyManager = new SportNotifyManager(null, 1, 0 == true ? 1 : 0);
            instance = sportNotifyManager;
            a.Companion companion = a.INSTANCE;
            boolean zC = companion.c(false);
            String strD = companion.d(zC);
            Bundle EMPTY = Bundle.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            sportNotifyManager.o2(strD, EMPTY);
            f2b.o("SportNotifyManagerHolder", "seeded mainAppForeground=" + zC + " from store");
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportSwitchManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportSwitchManager.kt\ncom/heytap/sports/cast/watch/lifecycle/SportSwitchManager$runOnMain$1\n+ 2 SportSwitchManager.kt\ncom/heytap/sports/cast/watch/lifecycle/SportSwitchManager\n*L\n1#1,233:1\n148#2,17:234\n*E\n"})
    public static final class c implements Function0<Unit> {
        public final /* synthetic */ Node j;
        public final /* synthetic */ boolean k;

        public c(Node node, boolean z) {
            this.j = node;
            this.k = z;
        }

        public final void a() {
            if (SportSwitchManager.this.s(this.j)) {
                f2b.o("SportSwitchManager", "notifyConnectionState: connected=" + this.k);
                if (!this.k) {
                    SportSwitchManager.this.wasDisconnected = true;
                    return;
                }
                boolean z = SportSwitchManager.this.wasDisconnected;
                SportSwitchManager.this.wasDisconnected = false;
                f2b.o("SportSwitchManager", z ? "device reconnected" : "device connected (first/cold-start)");
                SportSwitchManager.this.u();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportSwitchManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportSwitchManager.kt\ncom/heytap/sports/cast/watch/lifecycle/SportSwitchManager$runOnMain$1\n+ 2 SportSwitchManager.kt\ncom/heytap/sports/cast/watch/lifecycle/SportSwitchManager\n*L\n1#1,233:1\n52#2,6:234\n*E\n"})
    public static final class d implements Function0<Unit> {
        public d() {
        }

        public final void a() {
            f2b.o("SportSwitchManager", "init");
            zzj.a.k();
            SportSwitchManager.this.w();
            SportSwitchManager.this.n();
            SportSwitchManager.this.y();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/heytap/sports/cast/watch/lifecycle/SportSwitchManager$e", "Lcom/oplus/aiunit/vision/huc$a;", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "", "onPeerConnected", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "onPeerDisconnected", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class e implements huc.a {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.huc.a
        public void onPeerConnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            SportSwitchManager.this.q(node, true);
        }

        @Override // com.oplus.aiunit.vision.huc.a
        public void onPeerDisconnected(Node node) {
            Intrinsics.checkNotNullParameter(node, "node");
            SportSwitchManager.this.q(node, false);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportSwitchManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportSwitchManager.kt\ncom/heytap/sports/cast/watch/lifecycle/SportSwitchManager$runOnMain$1\n+ 2 SportSwitchManager.kt\ncom/heytap/sports/cast/watch/lifecycle/SportSwitchManager\n*L\n1#1,233:1\n83#2,9:234\n*E\n"})
    public static final class f implements Function0<Unit> {
        public final /* synthetic */ int i;
        public final /* synthetic */ SportSwitchManager j;

        public f(int i, SportSwitchManager sportSwitchManager) {
            this.i = i;
            this.j = sportSwitchManager;
        }

        public final void a() {
            if (this.i == this.j.queryModeRefreshGeneration) {
                f2b.o("SportSwitchManager", "query mode refreshed " + com.heytap.health.sport.cast.a.a.f());
                return;
            }
            f2b.o("SportSwitchManager", "refresh query mode: stale ignored gen=" + this.i + " current=" + this.j.queryModeRefreshGeneration);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportSwitchManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportSwitchManager.kt\ncom/heytap/sports/cast/watch/lifecycle/SportSwitchManager$runOnMain$1\n+ 2 SportSwitchManager.kt\ncom/heytap/sports/cast/watch/lifecycle/SportSwitchManager\n*L\n1#1,233:1\n62#2,2:234\n*E\n"})
    public static final class g implements Function0<Unit> {
        public g() {
        }

        public final void a() {
            SportSwitchManager.this.y();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    public static final Unit v(SportSwitchManager sportSwitchManager, int i) {
        sportSwitchManager.mainScope.c(new f(i, sportSwitchManager));
        return Unit.INSTANCE;
    }

    public final void n() {
        f2b.o("SportSwitchManager", "addDeviceConnectListener");
        yc9.NodeApi.d(this.nodeListener);
    }

    public final void o(boolean nowSwitch) {
        b bVar = b.a;
        SportNotifyManager sportNotifyManagerB = bVar.b();
        f2b.o("SportSwitchManager", "changeState nowSwitch:" + nowSwitch + ", is already init:" + (sportNotifyManagerB != null));
        if (nowSwitch) {
            if (sportNotifyManagerB == null) {
                bVar.c();
            }
        } else if (sportNotifyManagerB != null) {
            bVar.a();
        }
    }

    public final Context p() {
        Context contextA = jf8.a();
        Intrinsics.checkNotNull(contextA);
        return contextA;
    }

    public final void q(Node node, boolean connected) {
        this.mainScope.c(new c(node, connected));
    }

    public final void r() {
        this.mainScope.c(new d());
    }

    public final boolean s(Node node) {
        huc hucVar = yc9.NodeApi;
        String activeNodeId = hucVar.getActiveNodeId();
        if (Intrinsics.areEqual(node.getNodeId(), activeNodeId)) {
            return true;
        }
        Node nodeByMac = hucVar.getNodeByMac(activeNodeId);
        return Intrinsics.areEqual(nodeByMac != null ? nodeByMac.getNodeId() : null, node.getNodeId());
    }

    public final void t(int mode) {
        io.reactivex.rxjava3.disposables.a aVar = this.queryModeRefreshDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.queryModeRefreshDisposable = null;
        this.queryModeRefreshGeneration++;
        com.heytap.health.sport.cast.a.a.p(mode);
        f2b.o("SportSwitchManager", "onQueryModeChanged: mode=" + mode + " resolved=" + SportCastQueryMode.INSTANCE.a(mode));
    }

    public final void u() {
        io.reactivex.rxjava3.disposables.a aVar = this.queryModeRefreshDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        final int i = this.queryModeRefreshGeneration + 1;
        this.queryModeRefreshGeneration = i;
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        String mac = userDeviceInfoH != null ? userDeviceInfoH.getMac() : null;
        if (mac == null || mac.length() == 0) {
            f2b.o("SportSwitchManager", "refresh query mode: no active device, keep mirror and owner");
        } else {
            this.queryModeRefreshDisposable = com.heytap.health.sport.cast.a.a.k(mac, new Function0() { // from class: com.oplus.aiunit.vision.nvk
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportSwitchManager.v(this.i, i);
                }
            });
        }
    }

    public final void w() {
        f2b.o("SportSwitchManager", "registerReceiver");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.sports.ACTION_CAST_SCREEN_CLOUD_SWITCH");
        intentFilter.addAction("com.heytap.health.action.sport_fluid_cloud_changed");
        orf.a(p(), this.actionReceiver, intentFilter, 4);
    }

    public final void x() {
        this.mainScope.c(new g());
    }

    public final void y() {
        f2b.o("SportSwitchManager", "start with protocol capability gate");
        o(true);
        u();
    }
}
