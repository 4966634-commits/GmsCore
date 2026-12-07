package com.oplus.aiunit.vision.detector.picture;

import android.content.Context;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.slot.picture.ImplicitWaterMaskInputSlot;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/detector/picture/ImplicitWaterMaskDetector;", "Lcom/oplus/aiunit/core/base/FrameDetector;", "Lcom/oplus/aiunit/vision/slot/picture/ImplicitWaterMaskInputSlot;", "Lcom/oplus/aiunit/vision/j78;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/i78;", "iSlot", "oSlot", "Lcom/oplus/aiunit/core/FramePackage;", "framePackage", "", "preProcess", "(Lcom/oplus/aiunit/vision/i78;Lcom/oplus/aiunit/vision/j78;Lcom/oplus/aiunit/core/FramePackage;)V", "createInputSlot", "()Lcom/oplus/aiunit/vision/slot/picture/ImplicitWaterMaskInputSlot;", "createOutputSlot", "()Lcom/oplus/aiunit/vision/j78;", "inputSlot", "outputSlot", "Lcom/oplus/aiunit/core/protocol/common/ErrorCode;", "process", "(Lcom/oplus/aiunit/vision/slot/picture/ImplicitWaterMaskInputSlot;Lcom/oplus/aiunit/vision/j78;)Lcom/oplus/aiunit/core/protocol/common/ErrorCode;", "", "getConfigMemoryPool", "()[I", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class ImplicitWaterMaskDetector extends FrameDetector<ImplicitWaterMaskInputSlot, j78> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImplicitWaterMaskDetector(@NotNull Context context) {
        super(context, "implicit_water_mask");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public j78 createOutputSlot() {
        return new j78(this);
    }

    @Override // com.oplus.aiunit.vision.l1
    @NotNull
    public int[] getConfigMemoryPool() {
        return new int[]{1024, 1024, ConfigPackage.FRAME_SIZE_4, ConfigPackage.FRAME_SIZE_4, 8192, 8192};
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
            frameUnitApplyFrameUnit.setTag("result");
            oSlot.addFrameUnit(frameUnitApplyFrameUnit);
        }
        super.preProcess(iSlot, oSlot, framePackage);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public ImplicitWaterMaskInputSlot createInputSlot() {
        return new ImplicitWaterMaskInputSlot(this);
    }

    @Override // com.oplus.aiunit.core.base.FrameDetector
    @NotNull
    public ErrorCode process(@NotNull ImplicitWaterMaskInputSlot inputSlot, @NotNull j78 outputSlot) {
        Intrinsics.checkNotNullParameter(inputSlot, "inputSlot");
        Intrinsics.checkNotNullParameter(outputSlot, "outputSlot");
        ErrorCode errorCodeProcess = super.process((ImplicitWaterMaskDetector) inputSlot, (ImplicitWaterMaskInputSlot) outputSlot);
        if (outputSlot.getOutputBitmap() != null) {
            outputSlot.getOutputBitmap().setColorSpace(inputSlot.getInputColorSpace());
        }
        Intrinsics.checkNotNull(errorCodeProcess);
        return errorCodeProcess;
    }
}
