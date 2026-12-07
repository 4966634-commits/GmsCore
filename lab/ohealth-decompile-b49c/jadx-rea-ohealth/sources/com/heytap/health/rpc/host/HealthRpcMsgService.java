package com.heytap.health.rpc.host;

import android.os.Binder;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.rpc.AbsRpcMsgService;
import com.heytap.health.rpc.RpcMsg;
import com.heytap.health.rpc.host.c;
import com.oplus.aiunit.vision.f2b;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/rpc/host/HealthRpcMsgService;", "Lcom/heytap/health/rpc/AbsRpcMsgService;", "<init>", "()V", "Lcom/heytap/health/rpc/RpcMsg;", NotificationCompat.CATEGORY_MESSAGE, "", "b", "(Lcom/heytap/health/rpc/RpcMsg;)V", "", "callingUid", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Z", "c", "(I)I", "lib_rpc_host_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class HealthRpcMsgService extends AbsRpcMsgService {
    @Override // com.heytap.health.rpc.AbsRpcMsgService
    public boolean a(int callingUid) {
        String[] packagesForUid = getPackageManager().getPackagesForUid(callingUid);
        if (packagesForUid == null) {
            f2b.g("RpcLog", "Calling packages is null");
            return false;
        }
        Iterator it = ArrayIteratorKt.iterator(packagesForUid);
        while (it.hasNext()) {
            String str = (String) it.next();
            f2b.o("RpcLog", "Calling package name=" + str);
            c.Companion companion = c.INSTANCE;
            Intrinsics.checkNotNull(str);
            if (companion.a(this, str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.heytap.health.rpc.AbsRpcMsgService
    public void b(@NotNull RpcMsg msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int iC = c(Binder.getCallingUid());
        if (iC != 0) {
            d.a.f(iC, msg);
        } else {
            f2b.g("RpcLog", "Unknown msg, appId not found");
        }
    }

    public final int c(int callingUid) {
        String[] packagesForUid = getPackageManager().getPackagesForUid(callingUid);
        if (packagesForUid != null) {
            if (!(packagesForUid.length == 0)) {
                return c.INSTANCE.d(packagesForUid);
            }
        }
        return 0;
    }
}
