package com.heytap.health.devicemanager.client.impl.multiple;

import com.oplus.aiunit.vision.do4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.yn7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class DMFileMultipleImpl$FileTransferListenerWrapper$onTransferRequested$1$1 extends FunctionReferenceImpl implements Function3<tq5.c, String, yn7, Unit> {
    public DMFileMultipleImpl$FileTransferListenerWrapper$onTransferRequested$1$1(Object obj) {
        super(3, obj, do4.a.class, "onTransferRequested", "onTransferRequested(Lcom/heytap/health/devicemanager/client/role/DeviceBasegetRole$DeviceRole;Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/FileTaskInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(tq5.c cVar, String str, yn7 yn7Var) {
        invoke2(cVar, str, yn7Var);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(tq5.c p0, String p1, yn7 p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((do4.a) this.receiver).b(p0, p1, p2);
    }
}
