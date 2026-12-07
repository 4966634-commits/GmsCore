package com.heytap.health.devicemanager.client.impl.multiple;

import com.oplus.aiunit.vision.tq5;
import com.oplus.aiunit.vision.wp4;
import com.oplus.wearable.linkservice.sdk.Node;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class DMNodeMultipleImpl$NodeListenerWrapper$onPeerDisconnected$1$1 extends FunctionReferenceImpl implements Function2<tq5.c, Node, Unit> {
    public DMNodeMultipleImpl$NodeListenerWrapper$onPeerDisconnected$1$1(Object obj) {
        super(2, obj, wp4.a.class, "onPeerDisconnected", "onPeerDisconnected(Lcom/heytap/health/devicemanager/client/role/DeviceBasegetRole$DeviceRole;Lcom/oplus/wearable/linkservice/sdk/Node;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(tq5.c cVar, Node node) {
        invoke2(cVar, node);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(tq5.c p0, Node p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((wp4.a) this.receiver).b(p0, p1);
    }
}
