package com.heytap.health.connect.rawapi.host;

import android.content.Context;
import android.os.RemoteException;
import androidx.core.app.NotificationCompat;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.connect.rawapi.ConnectManager;
import com.heytap.health.connect.rawapi.ExtsKt;
import com.heytap.health.connect.rawapi.IHMessageListener;
import com.heytap.health.connect.rawapi.IResult;
import com.heytap.health.oaf.OafHost;
import com.oplus.aiunit.vision.k13;
import com.oplus.aiunit.vision.r6p;
import com.oplus.aiunit.vision.z4c;
import com.oplus.wearable.linkservice.WearableApiManager;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\"\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u001a\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u000e\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/connect/rawapi/host/H3Message;", "Lcom/heytap/health/connect/rawapi/host/H2Node;", "mContext", "Landroid/content/Context;", "mPkgName", "", "mOlink", "Lcom/oplus/wearable/linkservice/WearableApiManager;", "mOaf", "Lcom/heytap/health/oaf/OafHost;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/wearable/linkservice/WearableApiManager;Lcom/heytap/health/oaf/OafHost;)V", "mSendSeq", "Ljava/util/concurrent/atomic/AtomicInteger;", "TAG", "addMessageListener", "", "listener", "Lcom/heytap/health/connect/rawapi/IHMessageListener;", "removeMessageListener", "sendMessage", "", IDeviceEvent.FLAG_MAC, NotificationCompat.CATEGORY_EVENT, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "result", "Lcom/heytap/health/connect/rawapi/IResult;", "sendMessageActiveDevice", "setSeq", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nH3Message.kt\nKotlin\n*S Kotlin\n*F\n+ 1 H3Message.kt\ncom/heytap/health/connect/rawapi/host/H3Message\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
/* loaded from: classes8.dex */
public abstract class H3Message extends H2Node {

    @NotNull
    private final String TAG;

    @NotNull
    private final AtomicInteger mSendSeq;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H3Message(@NotNull Context mContext, @NotNull String mPkgName, @NotNull WearableApiManager mOlink, @NotNull OafHost mOaf) {
        super(mContext, mPkgName, mOlink, mOaf);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPkgName, "mPkgName");
        Intrinsics.checkNotNullParameter(mOlink, "mOlink");
        Intrinsics.checkNotNullParameter(mOaf, "mOaf");
        this.mSendSeq = new AtomicInteger(1);
        this.TAG = "H3Message";
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void addMessageListener(@NotNull IHMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        k13.i.v(listener);
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public void removeMessageListener(@NotNull IHMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        k13.i.z(listener);
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public boolean sendMessage(@NotNull String mac, @NotNull MessageEvent event, @Nullable IResult result) {
        MessageEvent messageEventB;
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(event, "event");
        setSeq(event);
        if (event.getCacheOption() == 1 && (messageEventB = z4c.a.b(mac, event)) != null) {
            k13.i.w(mac, messageEventB, false);
            return true;
        }
        if (event.getCacheOption() == 16) {
            z4c.a.e(mac, event);
        }
        if (!ConnectManager.a.E(mac)) {
            return getMOaf().k.sendMessage(mac, event, ExtsKt.c(result));
        }
        if (event.getServiceId() != 1 || event.getCommandId() != 7 || getNodeByMac(mac) == null || !isStubModule() || !isCurrentConnected()) {
            return getMOlink().u().sendMessage(getMPkgName(), mac, event, ExtsKt.b(result));
        }
        r6p.b(this.TAG, "filter 0107!!!");
        return true;
    }

    @Override // com.heytap.health.connect.rawapi.IHeytap
    public boolean sendMessageActiveDevice(@NotNull MessageEvent event, @Nullable IResult result) throws RemoteException {
        Intrinsics.checkNotNullParameter(event, "event");
        String activeNodeId = getActiveNodeId();
        setSeq(event);
        if (activeNodeId != null) {
            return sendMessage(activeNodeId, event, result);
        }
        if (result != null) {
            result.onResult(false, "activeNodeId is null", null);
        }
        return false;
    }

    public final void setSeq(@NotNull MessageEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getSequence() == 0) {
            event.setSequence(this.mSendSeq.getAndIncrement());
        }
    }
}
