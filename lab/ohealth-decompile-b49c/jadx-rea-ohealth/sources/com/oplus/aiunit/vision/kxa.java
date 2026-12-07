package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes7.dex */
public final class kxa extends c61<ga1, rc1> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kxa(@NotNull Context context, @NotNull String appTag, @NotNull String detectorName) {
        super(context, detectorName, appTag);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appTag, "appTag");
        Intrinsics.checkNotNullParameter(detectorName, "detectorName");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public lxa createInputSlot() {
        o1.a("LivephotoMattingDetector", "createInputSlot");
        return new lxa(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public mxa createOutputSlot() {
        o1.a("LivephotoMattingDetector", "createOutputSlot");
        return new mxa(this);
    }
}
