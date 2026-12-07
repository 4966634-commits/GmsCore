package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes9.dex */
public final class bhj extends b61<dhj, ehj> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bhj(@NotNull Context context, @NotNull String appTag, @NotNull String detectorName) {
        super(context, detectorName, appTag);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appTag, "appTag");
        Intrinsics.checkNotNullParameter(detectorName, "detectorName");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public dhj createInputSlot() {
        o1.f("SmartLayoutDetector", "createInputSlot");
        return new dhj(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public ehj createOutputSlot() {
        o1.f("SmartLayoutDetector", "createOutputSlot");
        return new ehj(this);
    }
}
