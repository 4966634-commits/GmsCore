package com.oplus.aiunit.vision.detector.picture;

import android.content.Context;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.vision.slot.picture.ScoreOutputSlot;
import com.oplus.aiunit.vision.ym1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0004\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/AestheticsDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/vision/ym1;", "Lcom/oplus/aiunit/vision/slot/picture/ScoreOutputSlot;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "createInputSlot", "()Lcom/oplus/aiunit/vision/ym1;", "createOutputSlot", "()Lcom/oplus/aiunit/vision/slot/picture/ScoreOutputSlot;", "", "getConfigMemoryPool", "()[I", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class AestheticsDetector extends FrameDetector<ym1, ScoreOutputSlot> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AestheticsDetector(@NotNull Context context) {
        super(context, "image_aesthetics");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.l1
    @NotNull
    public int[] getConfigMemoryPool() {
        return new int[]{1024, 1024};
    }

    @Override // com.oplus.aiunit.vision.m1
    public /* bridge */ /* synthetic */ int getProtocol() {
        return super.getProtocol();
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public ym1 createInputSlot() {
        return new ym1(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public ScoreOutputSlot createOutputSlot() {
        return new ScoreOutputSlot(this);
    }
}
