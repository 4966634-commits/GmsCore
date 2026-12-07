package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.CallSuper;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.manager.IDeviceManager;
import com.heytap.health.devicemanagerimpl.host.business.DeviceAppListBusiness;
import com.heytap.health.devicemanagerimpl.host.business.OobeBusiness;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.io.PrintWriter;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0015\u0010\u0012J'\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010!\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0010\u0010 \u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010\u001fH\u0017¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b0\u00101J\u000f\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b9\u0010:J\u000f\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b<\u0010=R\u001a\u0010A\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b0\u0010>\u001a\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010C\u001a\u0004\bD\u0010ER\"\u0010K\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010\u000eR\"\u0010Q\u001a\u00020\b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bH\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lcom/oplus/aiunit/vision/s41;", "", "", "tag", "<init>", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "Lcom/heytap/health/devicemanager/manager/IDeviceManager;", "manager", TtmlNode.TAG_P, "(Landroid/content/Context;Lcom/heytap/health/devicemanager/manager/IDeviceManager;)Lcom/oplus/aiunit/vision/s41;", "", "x", "(Landroid/content/Context;)V", "Lcom/oplus/wearable/linkservice/sdk/Node;", "node", "v", "(Lcom/oplus/wearable/linkservice/sdk/Node;)V", "t", CmcdData.STREAMING_FORMAT_SS, "u", "Lcom/oplus/aiunit/vision/tq5$c;", "role", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_EVENT, "w", "(Lcom/oplus/aiunit/vision/tq5$c;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "Ljava/io/PrintWriter;", "writer", "", "param", "k", "(Ljava/io/PrintWriter;[Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/tq5;", "j", "()Lcom/oplus/aiunit/vision/tq5;", "Lcom/oplus/aiunit/vision/d6e;", "f", "()Lcom/oplus/aiunit/vision/d6e;", "Lcom/heytap/health/devicemanagerimpl/host/business/OobeBusiness;", "e", "()Lcom/heytap/health/devicemanagerimpl/host/business/OobeBusiness;", "Lcom/oplus/aiunit/vision/jj1;", "b", "()Lcom/oplus/aiunit/vision/jj1;", "Lcom/oplus/aiunit/vision/r4f;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/oplus/aiunit/vision/r4f;", "Lcom/oplus/aiunit/vision/r26;", "c", "()Lcom/oplus/aiunit/vision/r26;", "Lcom/oplus/aiunit/vision/h8e;", "g", "()Lcom/oplus/aiunit/vision/h8e;", "Lcom/heytap/health/devicemanagerimpl/host/business/DeviceAppListBusiness;", "d", "()Lcom/heytap/health/devicemanagerimpl/host/business/DeviceAppListBusiness;", "Lcom/oplus/aiunit/vision/mfe;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/mfe;", "Ljava/lang/String;", "o", "()Ljava/lang/String;", "TAG", "Ljava/util/concurrent/Executor;", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/util/concurrent/Executor;", "mDispatchThread", "Landroid/content/Context;", CmcdData.STREAM_TYPE_LIVE, "()Landroid/content/Context;", "y", "mContext", "Lcom/heytap/health/devicemanager/manager/IDeviceManager;", "n", "()Lcom/heytap/health/devicemanager/manager/IDeviceManager;", "z", "(Lcom/heytap/health/devicemanager/manager/IDeviceManager;)V", "mManager", "device_manager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/BaseBusiness\n+ 2 BaseBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/BaseBusinessKt\n*L\n1#1,93:1\n88#2,5:94\n88#2,5:99\n88#2,5:104\n88#2,5:109\n88#2,5:114\n88#2,5:119\n88#2,5:124\n88#2,5:129\n*S KotlinDebug\n*F\n+ 1 BaseBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/BaseBusiness\n*L\n77#1:94,5\n78#1:99,5\n79#1:104,5\n80#1:109,5\n81#1:114,5\n82#1:119,5\n83#1:124,5\n84#1:129,5\n*E\n"})
/* loaded from: classes10.dex */
public abstract class s41 {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy mDispatchThread;

    /* renamed from: k, reason: from kotlin metadata */
    public Context mContext;

    /* renamed from: l, reason: from kotlin metadata */
    public IDeviceManager mManager;

    public s41(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.TAG = "BS_" + tag;
        this.mDispatchThread = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.r41
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return s41.r(this.i);
            }
        });
    }

    public static final ExecutorService r(s41 s41Var) {
        return iw8.e(s41Var.TAG);
    }

    @Nullable
    public final jj1 b() {
        if (!(this instanceof jj1)) {
            this = null;
        }
        return (jj1) this;
    }

    @Nullable
    public final r26 c() {
        if (!(this instanceof r26)) {
            this = null;
        }
        return (r26) this;
    }

    @Nullable
    public final DeviceAppListBusiness d() {
        if (!(this instanceof DeviceAppListBusiness)) {
            this = null;
        }
        return (DeviceAppListBusiness) this;
    }

    @Nullable
    public final OobeBusiness e() {
        if (!(this instanceof OobeBusiness)) {
            this = null;
        }
        return (OobeBusiness) this;
    }

    @Nullable
    public final d6e f() {
        if (!(this instanceof d6e)) {
            this = null;
        }
        return (d6e) this;
    }

    @Nullable
    public final h8e g() {
        if (!(this instanceof h8e)) {
            this = null;
        }
        return (h8e) this;
    }

    @Nullable
    public final mfe h() {
        if (!(this instanceof mfe)) {
            this = null;
        }
        return (mfe) this;
    }

    @Nullable
    public final r4f i() {
        if (!(this instanceof r4f)) {
            this = null;
        }
        return (r4f) this;
    }

    @NotNull
    public tq5 j() {
        return tq5.c.b.d;
    }

    @CallSuper
    public void k(@Nullable PrintWriter writer, @Nullable String[] param) {
    }

    @NotNull
    public final Context l() {
        Context context = this.mContext;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContext");
        return null;
    }

    @NotNull
    public final Executor m() {
        Object value = this.mDispatchThread.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Executor) value;
    }

    @NotNull
    public final IDeviceManager n() {
        IDeviceManager iDeviceManager = this.mManager;
        if (iDeviceManager != null) {
            return iDeviceManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mManager");
        return null;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    @NotNull
    public s41 p(@NotNull Context context, @NotNull IDeviceManager manager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(manager, "manager");
        y(context);
        z(manager);
        return this;
    }

    @CallSuper
    public void s(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        gp4.a(this.TAG, "onDeviceBondConnected " + d7b.a(node.getNodeId()));
    }

    @CallSuper
    public void t(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        gp4.a(this.TAG, "onDeviceConnect " + d7b.a(node.getNodeId()));
    }

    @CallSuper
    public void u(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        gp4.a(this.TAG, "onDeviceDisconnec " + d7b.a(node.getNodeId()));
    }

    @CallSuper
    public void v(@NotNull Node node) {
        Intrinsics.checkNotNullParameter(node, "node");
        gp4.a(this.TAG, "onDevicePreConnected " + d7b.a(node.getNodeId()));
    }

    @CallSuper
    public void w(@NotNull tq5.c role, @NotNull String mac, @NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void x(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void y(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.mContext = context;
    }

    public final void z(@NotNull IDeviceManager iDeviceManager) {
        Intrinsics.checkNotNullParameter(iDeviceManager, "<set-?>");
        this.mManager = iDeviceManager;
    }
}
