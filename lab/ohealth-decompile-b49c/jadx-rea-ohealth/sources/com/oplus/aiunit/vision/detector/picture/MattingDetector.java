package com.oplus.aiunit.vision.detector.picture;

import android.content.Context;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.slot.picture.MattingInputSlot;
import com.oplus.aiunit.vision.slot.picture.MattingOutputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\b\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/MattingDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot;", "Lcom/oplus/aiunit/vision/slot/picture/MattingOutputSlot;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/i78;", "iSlot", "Lcom/oplus/aiunit/vision/j78;", "oSlot", "Lcom/oplus/aiunit/core/FramePackage;", "framePackage", "", "preProcess", "(Lcom/oplus/aiunit/vision/i78;Lcom/oplus/aiunit/vision/j78;Lcom/oplus/aiunit/core/FramePackage;)V", "", "getConfigMemoryPool", "()[I", "createInputSlot", "()Lcom/oplus/aiunit/vision/slot/picture/MattingInputSlot;", "createOutputSlot", "()Lcom/oplus/aiunit/vision/slot/picture/MattingOutputSlot;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class MattingDetector extends FrameDetector<MattingInputSlot, MattingOutputSlot> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MattingDetector(@NotNull Context context) {
        super(context, "image_matting");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.vision.l1
    @NotNull
    public int[] getConfigMemoryPool() {
        return new int[]{4096, 4096, 4096, 4096};
    }

    @Override // com.oplus.aiunit.vision.m1
    public /* bridge */ /* synthetic */ int getProtocol() {
        return super.getProtocol();
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    public final void preProcess(@NotNull i78 iSlot, @NotNull j78 oSlot, @NotNull FramePackage framePackage) {
        Intrinsics.checkNotNullParameter(iSlot, "iSlot");
        Intrinsics.checkNotNullParameter(oSlot, "oSlot");
        Intrinsics.checkNotNullParameter(framePackage, "framePackage");
        FrameUnit frameUnit = iSlot.getFrameUnit(0);
        if (frameUnit != null && frameUnit.isAutoClean()) {
            FrameUnit frameUnitApplyFrameUnit = applyFrameUnit((frameUnit.getFrameSize() * 4) / 3);
            frameUnitApplyFrameUnit.setFlag(1);
            frameUnitApplyFrameUnit.setTag("matting_list");
            oSlot.addFrameUnit(frameUnitApplyFrameUnit);
        }
        super.preProcess(iSlot, oSlot, framePackage);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public MattingInputSlot createInputSlot() {
        return new MattingInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public MattingOutputSlot createOutputSlot() {
        return new MattingOutputSlot(this);
    }
}
