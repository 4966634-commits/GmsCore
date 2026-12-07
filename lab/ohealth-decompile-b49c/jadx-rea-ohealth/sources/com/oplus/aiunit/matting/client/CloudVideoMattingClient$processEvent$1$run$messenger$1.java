package com.oplus.aiunit.matting.client;

import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.vision.ib3;
import com.oplus.aiunit.vision.jb3;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes5.dex */
public final class CloudVideoMattingClient$processEvent$1$run$messenger$1 extends IAIMessenger.Stub {
    public final /* synthetic */ ib3 this$0;
    public final /* synthetic */ jb3 this$1;

    public CloudVideoMattingClient$processEvent$1$run$messenger$1(ib3 ib3Var, jb3 jb3Var) {
    }

    @Override // com.oplus.aiunit.core.callback.IAIMessenger
    public int send(@Nullable FramePackage framePackage) {
        if (framePackage == null) {
            throw new IllegalStateException("IAIMessenger framePackage null");
        }
        throw null;
    }
}
