package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import com.opos.process.bridge.client.BaseProviderClient;
import com.opos.process.bridge.provider.BridgeDispatchException;
import com.opos.process.bridge.provider.BridgeExecuteException;

/* loaded from: classes2.dex */
public final class t5f extends BaseProviderClient implements u5f {
    public t5f(Context context, Bundle bundle) {
        super(context, null, bundle);
        this.defaultAuthorities = new String[]{"com.heytap.htms.hlog.query_provider"};
    }

    @Override // com.oplus.aiunit.vision.u5f
    public final Bundle c(Bundle bundle) throws BridgeExecuteException, BridgeDispatchException {
        checkMainThread();
        Object objCallForResult = callForResult(this.mContext, "com.heytap.msp.hlog.kit.ipc.server.QueryProviderModule", this.mTargetIdentify, 2, bundle);
        checkNullResultType(objCallForResult, Bundle.class);
        if (objCallForResult == null || (objCallForResult instanceof Bundle)) {
            return (Bundle) objCallForResult;
        }
        throw new BridgeExecuteException("return value is not match:" + objCallForResult, 102004);
    }

    @Override // com.oplus.aiunit.vision.u5f
    public final Bundle e(Bundle bundle) throws BridgeExecuteException, BridgeDispatchException {
        checkMainThread();
        Object objCallForResult = callForResult(this.mContext, "com.heytap.msp.hlog.kit.ipc.server.QueryProviderModule", this.mTargetIdentify, 1, bundle);
        checkNullResultType(objCallForResult, Bundle.class);
        if (objCallForResult == null || (objCallForResult instanceof Bundle)) {
            return (Bundle) objCallForResult;
        }
        throw new BridgeExecuteException("return value is not match:" + objCallForResult, 102004);
    }

    @Override // com.oplus.aiunit.vision.u5f
    public final Bundle f(Bundle bundle) throws BridgeExecuteException, BridgeDispatchException {
        checkMainThread();
        Object objCallForResult = callForResult(this.mContext, "com.heytap.msp.hlog.kit.ipc.server.QueryProviderModule", this.mTargetIdentify, 4, bundle);
        checkNullResultType(objCallForResult, Bundle.class);
        if (objCallForResult == null || (objCallForResult instanceof Bundle)) {
            return (Bundle) objCallForResult;
        }
        throw new BridgeExecuteException("return value is not match:" + objCallForResult, 102004);
    }

    @Override // com.opos.process.bridge.client.BaseProviderClient
    public String getTargetClass() {
        return "com.heytap.msp.hlog.kit.ipc.componet.main.QueryProvider";
    }
}
