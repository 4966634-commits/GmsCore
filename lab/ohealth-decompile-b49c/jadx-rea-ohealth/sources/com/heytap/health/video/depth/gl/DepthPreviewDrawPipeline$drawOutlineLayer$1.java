package com.heytap.health.video.depth.gl;

import com.oplus.aiunit.vision.ym5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class DepthPreviewDrawPipeline$drawOutlineLayer$1 extends FunctionReferenceImpl implements Function3<Integer, Integer, Integer, Unit> {
    public DepthPreviewDrawPipeline$drawOutlineLayer$1(Object obj) {
        super(3, obj, ym5.class, "bindSlotMaskSampler", "bindSlotMaskSampler(III)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3) {
        invoke(num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i, int i2, int i3) {
        ((ym5) this.receiver).b(i, i2, i3);
    }
}
