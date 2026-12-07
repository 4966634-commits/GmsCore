package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.rpc.host.IRpcMsgApi;
import com.heytap.health.rpc.host.RpcMsgApiImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/l7h;", "Lcom/oplus/aiunit/vision/vo9;", "Lcom/heytap/health/rpc/host/IRpcMsgApi;", "<init>", "()V", "d", "()Lcom/heytap/health/rpc/host/IRpcMsgApi;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class l7h implements vo9<IRpcMsgApi> {
    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        f2b.o("RpcMsgApiProvider", "RpcMsgApiProvider onDestroy");
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        f2b.o("RpcMsgApiProvider", "RpcMsgApiProvider onCreate");
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public IRpcMsgApi c() {
        f2b.o("RpcMsgApiProvider", "RpcMsgApiProvider get service");
        return RpcMsgApiImpl.INSTANCE;
    }
}
