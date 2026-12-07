package com.oplus.aiunit.aikit.base.aisdk.common;

import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.c61;
import com.oplus.aiunit.vision.f7a;
import com.oplus.aiunit.vision.ga1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.rc1;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes7.dex */
public final class BaseClient$processSynEvent$1$run$messenger$1 extends IAIMessenger.Stub {
    public final /* synthetic */ f7a $callback;
    public final /* synthetic */ String $methods;
    public final /* synthetic */ Object $request;
    public final /* synthetic */ BaseClient<ga1, rc1, c61<Object, Object>> this$0;

    public BaseClient$processSynEvent$1$run$messenger$1(BaseClient<ga1, rc1, c61<Object, Object>> baseClient, Object obj, f7a f7aVar, String str) {
        this.this$0 = baseClient;
        this.$request = obj;
        this.$callback = f7aVar;
        this.$methods = str;
    }

    @Override // com.oplus.aiunit.core.callback.IAIMessenger
    public int send(@Nullable FramePackage framePackage) {
        Unit unit;
        if (framePackage != null) {
            this.this$0.i(this.$request, framePackage, this.$callback, this.$methods);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit != null) {
            return ErrorCode.kErrorNone.value();
        }
        o1.c(this.this$0.getTAG(), "IAIMessenger framePackage null");
        throw new IllegalStateException("IAIMessenger framePackage null");
    }
}
