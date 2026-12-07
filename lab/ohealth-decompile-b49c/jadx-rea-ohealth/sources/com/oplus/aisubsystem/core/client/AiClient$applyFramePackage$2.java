package com.oplus.aisubsystem.core.client;

import com.oplus.aisubsystem.sdk.common.utils.SDKLog;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.callback.IProcessCallback;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/oplus/aisubsystem/core/client/AiClient$applyFramePackage$2", "Lcom/oplus/aiunit/core/callback/IProcessCallback$Stub;", "", "name", "()Ljava/lang/String;", "Lcom/oplus/aiunit/core/ParamPackage;", "paramPackage", "", "onCallback", "(Lcom/oplus/aiunit/core/ParamPackage;)I", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class AiClient$applyFramePackage$2 extends IProcessCallback.Stub {
    final /* synthetic */ AiClient this$0;

    public AiClient$applyFramePackage$2(AiClient aiClient) {
    }

    @Override // com.oplus.aiunit.core.callback.IProcessCallback
    @NotNull
    public String name() {
        return "process_cancel_callback";
    }

    @Override // com.oplus.aiunit.core.callback.IProcessCallback
    public int onCallback(@Nullable ParamPackage paramPackage) {
        boolean z = AiClient.f(null).get();
        SDKLog.b("AiClient", "process cancelling: " + (z ? 1 : 0));
        if (paramPackage == null) {
            return 0;
        }
        paramPackage.setParam("package::process_cancelling", Integer.valueOf(z ? 1 : 0));
        return 0;
    }
}
