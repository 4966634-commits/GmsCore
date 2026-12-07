package com.oplus.aiunit.vision.detector.picture;

import android.content.Context;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.slot.picture.SkyReplaceInputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/SkyReplaceDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/vision/slot/picture/SkyReplaceInputSlot;", "Lcom/oplus/aiunit/vision/j78;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/i78;", "iSlot", "oSlot", "Lcom/oplus/aiunit/core/FramePackage;", "framePackage", "", "preProcess", "(Lcom/oplus/aiunit/vision/i78;Lcom/oplus/aiunit/vision/j78;Lcom/oplus/aiunit/core/FramePackage;)V", "createInputSlot", "()Lcom/oplus/aiunit/vision/slot/picture/SkyReplaceInputSlot;", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SkyReplaceDetector extends FrameDetector<SkyReplaceInputSlot, j78> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkyReplaceDetector(@NotNull Context context) {
        super(context, "sky_replace");
        Intrinsics.checkNotNullParameter(context, "context");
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
            FrameUnit frameUnitApplyFrameUnit = applyFrameUnit(frameUnit.getFrameSize());
            frameUnitApplyFrameUnit.setFlag(1);
            oSlot.addFrameUnit(frameUnitApplyFrameUnit);
        }
        super.preProcess(iSlot, oSlot, framePackage);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public SkyReplaceInputSlot createInputSlot() {
        return new SkyReplaceInputSlot(this);
    }
}
