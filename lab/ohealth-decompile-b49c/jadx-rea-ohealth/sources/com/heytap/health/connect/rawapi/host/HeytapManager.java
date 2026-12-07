package com.heytap.health.connect.rawapi.host;

import android.content.Context;
import com.heytap.health.connect.rawapi.ConnectManager;
import com.heytap.health.connect.rawapi.OafListenersKt;
import com.heytap.health.connect.rawapi.OlinkListener;
import com.heytap.health.oaf.OafHost;
import com.oplus.aiunit.vision.slf;
import com.oplus.wearable.linkservice.WearableApiManager;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003J\u0006\u0010\u0012\u001a\u00020\u0010R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/connect/rawapi/host/HeytapManager;", "Lcom/heytap/health/connect/rawapi/host/H5Type;", "mContext", "Landroid/content/Context;", "mPkgName", "", "mOlink", "Lcom/oplus/wearable/linkservice/WearableApiManager;", "mOaf", "Lcom/heytap/health/oaf/OafHost;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/oplus/wearable/linkservice/WearableApiManager;Lcom/heytap/health/oaf/OafHost;)V", "TAG", "getTAG", "()Ljava/lang/String;", "init", "", "context", "release", "lib_heytapconnect_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class HeytapManager extends H5Type {

    @NotNull
    private final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeytapManager(@NotNull Context mContext, @NotNull String mPkgName, @NotNull WearableApiManager mOlink, @NotNull OafHost mOaf) {
        super(mContext, mPkgName, mOlink, mOaf);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mPkgName, "mPkgName");
        Intrinsics.checkNotNullParameter(mOlink, "mOlink");
        Intrinsics.checkNotNullParameter(mOaf, "mOaf");
        this.TAG = "HeytapManager";
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    public final void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<Node> bondNodes = getMOlink().u().getBondNodes(getMPkgName());
        List<Node> bondedNodes = getMOaf().k.getBondedNodes();
        getMOlink().u().addListener(getMPkgName(), OlinkListener.INSTANCE);
        getMOaf().l().addFileListener(OafListenersKt.a());
        getMOaf().l().addMessageListener(OafListenersKt.b());
        getMOaf().l().addNodeListener(OafListenersKt.c());
        getMOaf().l().addRunModeListener(OafListenersKt.d());
        ConnectManager connectManager = ConnectManager.a;
        Intrinsics.checkNotNull(bondNodes);
        connectManager.z(bondNodes);
        Intrinsics.checkNotNull(bondedNodes);
        connectManager.z(bondedNodes);
        connectManager.A(context);
        slf.a.a(context);
    }

    public final void release() {
    }
}
