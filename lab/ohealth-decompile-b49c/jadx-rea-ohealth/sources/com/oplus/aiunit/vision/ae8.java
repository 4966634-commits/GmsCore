package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.render.VideoOrientation;
import com.oplus.aiunit.vision.ye8;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u0000 >2\u00020\u0001:\u0001:B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJI\u0010\u0017\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018JI\u0010\u0019\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0018JM\u0010\u001d\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ?\u0010\u001f\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 JI\u0010!\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b!\u0010\u0018J9\u0010\"\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#J9\u0010$\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b$\u0010#J9\u0010%\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b%\u0010#J9\u0010&\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b&\u0010'JO\u0010)\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010,JG\u0010.\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\u001aH\u0002¢\u0006\u0004\b.\u0010/J?\u00100\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u0002032\u0006\u00102\u001a\u00020\u0002H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u0002032\u0006\u00102\u001a\u00020\u0002H\u0002¢\u0006\u0004\b6\u00105J\u0017\u00107\u001a\u0002032\u0006\u00102\u001a\u00020\u0002H\u0002¢\u0006\u0004\b7\u00105J\u0017\u00108\u001a\u0002032\u0006\u00102\u001a\u00020\u0002H\u0002¢\u0006\u0004\b8\u00105J\u0017\u00109\u001a\u0002032\u0006\u00102\u001a\u00020\u0002H\u0002¢\u0006\u0004\b9\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010=¨\u0006?"}, d2 = {"Lcom/oplus/aiunit/vision/ae8;", "", "Lcom/oplus/aiunit/vision/ee8;", "programs", "Ljava/nio/FloatBuffer;", "vertexBuffer", "uvBuffer", "<init>", "(Lcom/oplus/aiunit/vision/ee8;Ljava/nio/FloatBuffer;Ljava/nio/FloatBuffer;)V", "Lcom/oplus/aiunit/vision/xd8;", "gpu", "Lcom/oplus/aiunit/vision/ye8$a;", "state", "", "sampleMatrix", "", "viewWidthPx", "viewHeightPx", "Lcom/oplus/aiunit/vision/azd;", "ringPreview", "", "maskOutsideVideoAlpha", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/xd8;Lcom/oplus/aiunit/vision/ye8$a;[FIILcom/oplus/aiunit/vision/azd;F)V", "j", "", "clipToBackgroundSlotMask", "drawStroke", "q", "(Lcom/oplus/aiunit/vision/xd8;Lcom/oplus/aiunit/vision/ye8$a;[FIILcom/oplus/aiunit/vision/azd;ZZ)V", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/xd8;Lcom/oplus/aiunit/vision/ye8$a;[FIILcom/oplus/aiunit/vision/azd;)V", "c", "e", "(Lcom/oplus/aiunit/vision/xd8;Lcom/oplus/aiunit/vision/ye8$a;[FLcom/oplus/aiunit/vision/azd;F)V", "f", CmcdData.STREAMING_FORMAT_HLS, "o", "(Lcom/oplus/aiunit/vision/xd8;Lcom/oplus/aiunit/vision/ye8$a;[FLcom/oplus/aiunit/vision/azd;Z)V", "verticalSplit", "k", "(Lcom/oplus/aiunit/vision/xd8;Lcom/oplus/aiunit/vision/ye8$a;[FIIILcom/oplus/aiunit/vision/azd;Z)V", "w", "(Lcom/oplus/aiunit/vision/ye8$a;)I", "skipSlotOutside", "g", "(Lcom/oplus/aiunit/vision/xd8;Lcom/oplus/aiunit/vision/ye8$a;[FILcom/oplus/aiunit/vision/azd;FZ)V", "n", "(Lcom/oplus/aiunit/vision/xd8;Lcom/oplus/aiunit/vision/ye8$a;[FILcom/oplus/aiunit/vision/azd;Z)V", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/ce8;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/oplus/aiunit/vision/ee8;)Lcom/oplus/aiunit/vision/ce8;", "t", "v", "r", "u", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/ee8;", "b", "Ljava/nio/FloatBuffer;", "d", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ae8 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ee8 programs;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer vertexBuffer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer uvBuffer;

    public ae8(@NotNull ee8 programs, @NotNull FloatBuffer vertexBuffer, @NotNull FloatBuffer uvBuffer) {
        Intrinsics.checkNotNullParameter(programs, "programs");
        Intrinsics.checkNotNullParameter(vertexBuffer, "vertexBuffer");
        Intrinsics.checkNotNullParameter(uvBuffer, "uvBuffer");
        this.programs = programs;
        this.vertexBuffer = vertexBuffer;
        this.uvBuffer = uvBuffer;
    }

    public static final Unit d(ae8 ae8Var, ye8.SlotState slotState, GlOverlayGpuSlot glOverlayGpuSlot, float[] fArr, int i, int i2, float f, azd azdVar) {
        GLES20.glUniform1i(ae8Var.programs.getMaskedOutlineTexHandle(), 0);
        be8.a.a(ae8Var.r(ae8Var.programs), slotState.getTextureWindow(), glOverlayGpuSlot.getSurfaceTexMatrix(), slotState.getContainerRotationDegrees(), fArr, true);
        ae8Var.programs.a(slotState.getOutlineParams(), i, i2);
        GLES20.glUniform1f(ae8Var.programs.getMaskedOutlineAlphaHandle(), RangesKt.coerceIn(slotState.getAlpha(), 0.0f, 1.0f));
        wd8 wd8Var = wd8.a;
        wd8.g(wd8Var, glOverlayGpuSlot.getBgMaskTexId(), glOverlayGpuSlot.getFgMaskTexId(), ae8Var.programs.getMaskedOutlineSlotMaskHandle(), ae8Var.programs.getMaskedOutlineSlotFgMaskHandle(), ae8Var.programs.getMaskedOutlineSlotMaskModeHandle(), ae8Var.programs.getMaskedOutlineSlotFgMaskModeHandle(), false, false, 192, null);
        wd8Var.a(ae8Var.programs.getMaskedOutlineMaskOutsideHandles(), f, false, slotState.getOpaqueInsideSlotMask());
        wd8Var.c(ae8Var.programs.getMaskedOutlineRingPreviewHandles(), azdVar, 33987);
        wd8Var.b(ae8Var.programs.getMaskedOutlinePosHandle(), ae8Var.programs.getMaskedOutlineUvHandle(), ae8Var.vertexBuffer, ae8Var.uvBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        wd8Var.n(ae8Var.programs.getMaskedOutlinePosHandle(), ae8Var.programs.getMaskedOutlineUvHandle());
        return Unit.INSTANCE;
    }

    public static final Unit l(ae8 ae8Var, ye8.SlotState slotState, GlOverlayGpuSlot glOverlayGpuSlot, float[] fArr, int i, int i2, int i3, boolean z) {
        GLES20.glUniform1i(ae8Var.programs.getMaskedSplitOutlineLayerTexHandle(), 0);
        be8.a.a(ae8Var.u(ae8Var.programs), slotState.getTextureWindow(), glOverlayGpuSlot.getSurfaceTexMatrix(), slotState.getContainerRotationDegrees(), fArr, true);
        GLES20.glUniform1i(ae8Var.programs.getMaskedSplitOutlineLayerVerticalHalvesHandle(), i);
        ae8Var.programs.b(slotState.getOutlineParams(), i2, i3, ae8Var.programs.getMaskedSplitOutlineLayerThresholdHandle(), ae8Var.programs.getMaskedSplitOutlineLayerSoftnessHandle(), ae8Var.programs.getMaskedSplitOutlineLayerMorphRadiusHandle(), ae8Var.programs.getMaskedSplitOutlineLayerMorphSignHandle(), ae8Var.programs.getMaskedSplitOutlineLayerColorHandle());
        GLES20.glUniform1f(ae8Var.programs.getMaskedSplitOutlineLayerAlphaHandle(), RangesKt.coerceIn(slotState.getAlpha(), 0.0f, 1.0f));
        if (ae8Var.programs.getMaskedSplitOutlineLayerBgSlotMaskHandle() >= 0) {
            GLES20.glUniform1f(ae8Var.programs.getMaskedSplitOutlineLayerBgSlotMaskHandle(), z ? 1.0f : 0.0f);
        }
        wd8 wd8Var = wd8.a;
        wd8Var.f(glOverlayGpuSlot.getBgMaskTexId(), glOverlayGpuSlot.getFgMaskTexId(), ae8Var.programs.getMaskedSplitOutlineLayerSlotMaskHandle(), ae8Var.programs.getMaskedSplitOutlineLayerSlotFgMaskHandle(), ae8Var.programs.getMaskedSplitOutlineLayerSlotMaskModeHandle(), ae8Var.programs.getMaskedSplitOutlineLayerSlotFgMaskModeHandle(), z, !z);
        wd8Var.b(ae8Var.programs.getMaskedSplitOutlineLayerPosHandle(), ae8Var.programs.getMaskedSplitOutlineLayerUvHandle(), ae8Var.vertexBuffer, ae8Var.uvBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        wd8Var.n(ae8Var.programs.getMaskedSplitOutlineLayerPosHandle(), ae8Var.programs.getMaskedSplitOutlineLayerUvHandle());
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void p(ae8 ae8Var, GlOverlayGpuSlot glOverlayGpuSlot, ye8.SlotState slotState, float[] fArr, azd azdVar, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            azdVar = azd.INSTANCE.a();
        }
        azd azdVar2 = azdVar;
        if ((i & 16) != 0) {
            z = false;
        }
        ae8Var.o(glOverlayGpuSlot, slotState, fArr, azdVar2, z);
    }

    public final void c(@NotNull final GlOverlayGpuSlot gpu, @NotNull final ye8.SlotState state, @NotNull final float[] sampleMatrix, final int viewWidthPx, final int viewHeightPx, @NotNull final azd ringPreview, final float maskOutsideVideoAlpha) {
        Intrinsics.checkNotNullParameter(gpu, "gpu");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sampleMatrix, "sampleMatrix");
        Intrinsics.checkNotNullParameter(ringPreview, "ringPreview");
        if (gpu.getOesTextureId() == 0) {
            return;
        }
        GLES20.glUseProgram(this.programs.getMaskedOutlineProgram());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, gpu.getOesTextureId());
        exd.a.b(state.getOutlineParams().getSoftness(), new Function0() { // from class: com.oplus.aiunit.vision.zd8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ae8.d(this.i, state, gpu, sampleMatrix, viewWidthPx, viewHeightPx, maskOutsideVideoAlpha, ringPreview);
            }
        });
        GLES20.glBindTexture(36197, 0);
    }

    public final void e(@NotNull GlOverlayGpuSlot gpu, @NotNull ye8.SlotState state, @NotNull float[] sampleMatrix, @NotNull azd ringPreview, float maskOutsideVideoAlpha) {
        Intrinsics.checkNotNullParameter(gpu, "gpu");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sampleMatrix, "sampleMatrix");
        Intrinsics.checkNotNullParameter(ringPreview, "ringPreview");
        if (gpu.getOesTextureId() == 0) {
            return;
        }
        GLES20.glUseProgram(this.programs.getMaskedPlainProgram());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, gpu.getOesTextureId());
        GLES20.glUniform1i(this.programs.getMaskedPlainTexHandle(), 0);
        be8.a.a(s(this.programs), state.getTextureWindow(), gpu.getSurfaceTexMatrix(), state.getContainerRotationDegrees(), sampleMatrix, true);
        GLES20.glUniform1f(this.programs.getMaskedPlainAlphaHandle(), RangesKt.coerceIn(state.getAlpha(), 0.0f, 1.0f));
        wd8 wd8Var = wd8.a;
        wd8.g(wd8Var, gpu.getBgMaskTexId(), gpu.getFgMaskTexId(), this.programs.getMaskedPlainSlotMaskHandle(), this.programs.getMaskedPlainSlotFgMaskHandle(), this.programs.getMaskedPlainSlotMaskModeHandle(), this.programs.getMaskedPlainSlotFgMaskModeHandle(), false, false, 192, null);
        wd8Var.a(this.programs.getMaskedPlainMaskOutsideHandles(), maskOutsideVideoAlpha, false, state.getOpaqueInsideSlotMask());
        wd8Var.c(this.programs.getMaskedPlainRingPreviewHandles(), ringPreview, 33987);
        wd8Var.b(this.programs.getMaskedPlainPosHandle(), this.programs.getMaskedPlainUvHandle(), this.vertexBuffer, this.uvBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        wd8Var.n(this.programs.getMaskedPlainPosHandle(), this.programs.getMaskedPlainUvHandle());
        GLES20.glBindTexture(36197, 0);
    }

    public final void f(@NotNull GlOverlayGpuSlot gpu, @NotNull ye8.SlotState state, @NotNull float[] sampleMatrix, @NotNull azd ringPreview, float maskOutsideVideoAlpha) {
        Intrinsics.checkNotNullParameter(gpu, "gpu");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sampleMatrix, "sampleMatrix");
        Intrinsics.checkNotNullParameter(ringPreview, "ringPreview");
        h(gpu, state, sampleMatrix, ringPreview, maskOutsideVideoAlpha);
        p(this, gpu, state, sampleMatrix, ringPreview, false, 16, null);
    }

    public final void g(GlOverlayGpuSlot gpu, ye8.SlotState state, float[] sampleMatrix, int verticalSplit, azd ringPreview, float maskOutsideVideoAlpha, boolean skipSlotOutside) {
        if (gpu.getBgMaskTexId() == 0) {
            return;
        }
        GLES20.glUseProgram(this.programs.getMaskedSplitBgProgram());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, gpu.getOesTextureId());
        GLES20.glUniform1i(this.programs.getMaskedSplitBgTexHandle(), 0);
        be8.a.a(t(this.programs), state.getTextureWindow(), gpu.getSurfaceTexMatrix(), state.getContainerRotationDegrees(), sampleMatrix, true);
        GLES20.glUniform1i(this.programs.getMaskedSplitBgVerticalHalvesHandle(), verticalSplit);
        GLES20.glUniform1f(this.programs.getMaskedSplitBgAlphaHandle(), RangesKt.coerceIn(state.getAlpha(), 0.0f, 1.0f));
        wd8 wd8Var = wd8.a;
        wd8Var.f(gpu.getBgMaskTexId(), gpu.getFgMaskTexId(), this.programs.getMaskedSplitBgSlotMaskHandle(), this.programs.getMaskedSplitBgSlotFgMaskHandle(), this.programs.getMaskedSplitBgSlotMaskModeHandle(), this.programs.getMaskedSplitBgSlotFgMaskModeHandle(), true, false);
        wd8Var.a(this.programs.getMaskedSplitBgMaskOutsideHandles(), maskOutsideVideoAlpha, skipSlotOutside, state.getOpaqueInsideSlotMask());
        wd8Var.c(this.programs.getMaskedSplitBgRingPreviewHandles(), ringPreview, 33987);
        wd8Var.b(this.programs.getMaskedSplitBgPosHandle(), this.programs.getMaskedSplitBgUvHandle(), this.vertexBuffer, this.uvBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        wd8Var.n(this.programs.getMaskedSplitBgPosHandle(), this.programs.getMaskedSplitBgUvHandle());
        GLES20.glBindTexture(36197, 0);
    }

    public final void h(@NotNull GlOverlayGpuSlot gpu, @NotNull ye8.SlotState state, @NotNull float[] sampleMatrix, @NotNull azd ringPreview, float maskOutsideVideoAlpha) {
        Intrinsics.checkNotNullParameter(gpu, "gpu");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sampleMatrix, "sampleMatrix");
        Intrinsics.checkNotNullParameter(ringPreview, "ringPreview");
        if (gpu.getOesTextureId() == 0) {
            return;
        }
        g(gpu, state, sampleMatrix, w(state), ringPreview, maskOutsideVideoAlpha, false);
    }

    public final void i(@NotNull GlOverlayGpuSlot gpu, @NotNull ye8.SlotState state, @NotNull float[] sampleMatrix, int viewWidthPx, int viewHeightPx, @NotNull azd ringPreview, float maskOutsideVideoAlpha) {
        Intrinsics.checkNotNullParameter(gpu, "gpu");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sampleMatrix, "sampleMatrix");
        Intrinsics.checkNotNullParameter(ringPreview, "ringPreview");
        j(gpu, state, sampleMatrix, viewWidthPx, viewHeightPx, ringPreview, maskOutsideVideoAlpha);
        m(gpu, state, sampleMatrix, viewWidthPx, viewHeightPx, ringPreview);
    }

    public final void j(@NotNull GlOverlayGpuSlot gpu, @NotNull ye8.SlotState state, @NotNull float[] sampleMatrix, int viewWidthPx, int viewHeightPx, @NotNull azd ringPreview, float maskOutsideVideoAlpha) {
        Intrinsics.checkNotNullParameter(gpu, "gpu");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sampleMatrix, "sampleMatrix");
        Intrinsics.checkNotNullParameter(ringPreview, "ringPreview");
        c(gpu, state, sampleMatrix, viewWidthPx, viewHeightPx, ringPreview, maskOutsideVideoAlpha);
        g(gpu, state, sampleMatrix, w(state), ringPreview, maskOutsideVideoAlpha, true);
    }

    public final void k(final GlOverlayGpuSlot gpu, final ye8.SlotState state, final float[] sampleMatrix, final int verticalSplit, final int viewWidthPx, final int viewHeightPx, azd ringPreview, final boolean clipToBackgroundSlotMask) {
        if (gpu.getOesTextureId() == 0 || this.programs.getMaskedSplitOutlineLayerProgram() == 0) {
            return;
        }
        GLES20.glUseProgram(this.programs.getMaskedSplitOutlineLayerProgram());
        wd8.a.c(this.programs.getMaskedSplitOutlineLayerRingHandles(), ringPreview, 33987);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, gpu.getOesTextureId());
        exd.a.b(state.getOutlineParams().getSoftness(), new Function0() { // from class: com.oplus.aiunit.vision.yd8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ae8.l(this.i, state, gpu, sampleMatrix, verticalSplit, viewWidthPx, viewHeightPx, clipToBackgroundSlotMask);
            }
        });
        GLES20.glBindTexture(36197, 0);
    }

    public final void m(@NotNull GlOverlayGpuSlot gpu, @NotNull ye8.SlotState state, @NotNull float[] sampleMatrix, int viewWidthPx, int viewHeightPx, @NotNull azd ringPreview) {
        Intrinsics.checkNotNullParameter(gpu, "gpu");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sampleMatrix, "sampleMatrix");
        Intrinsics.checkNotNullParameter(ringPreview, "ringPreview");
        int iW = w(state);
        n(gpu, state, sampleMatrix, iW, ringPreview, false);
        k(gpu, state, sampleMatrix, iW, viewWidthPx, viewHeightPx, ringPreview, false);
    }

    public final void n(GlOverlayGpuSlot gpu, ye8.SlotState state, float[] sampleMatrix, int verticalSplit, azd ringPreview, boolean clipToBackgroundSlotMask) {
        GLES20.glUseProgram(this.programs.getMaskedSplitProgram());
        wd8 wd8Var = wd8.a;
        wd8Var.c(this.programs.getMaskedSplitRingHandles(), ringPreview, 33987);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, gpu.getOesTextureId());
        GLES20.glUniform1i(this.programs.getMaskedSplitTexHandle(), 0);
        be8.a.a(v(this.programs), state.getTextureWindow(), gpu.getSurfaceTexMatrix(), state.getContainerRotationDegrees(), sampleMatrix, true);
        GLES20.glUniform1i(this.programs.getMaskedSplitVerticalHalvesHandle(), verticalSplit);
        GLES20.glUniform1f(this.programs.getMaskedSplitThresholdHandle(), state.getMaskThreshold());
        GLES20.glUniform1f(this.programs.getMaskedSplitSoftnessHandle(), state.getMaskSoftness());
        GLES20.glUniform1f(this.programs.getMaskedSplitAlphaHandle(), RangesKt.coerceIn(state.getAlpha(), 0.0f, 1.0f));
        Pair<Float, Float> pairG = VideoOrientation.a.g(state.getVideoWidth(), state.getVideoHeight(), state.getUnappliedRotationDegrees(), state.getContainerRotationDegrees());
        GLES20.glUniform2f(this.programs.getMaskedSplitContentTexelHandle(), pairG.component1().floatValue(), pairG.component2().floatValue());
        GLES20.glUniform1f(this.programs.getMaskedSplitPortraitBgSlotMaskHandle(), clipToBackgroundSlotMask ? 1.0f : 0.0f);
        wd8Var.f(gpu.getBgMaskTexId(), gpu.getFgMaskTexId(), this.programs.getMaskedSplitSlotMaskHandle(), this.programs.getMaskedSplitSlotFgMaskHandle(), this.programs.getMaskedSplitSlotMaskModeHandle(), this.programs.getMaskedSplitSlotFgMaskModeHandle(), clipToBackgroundSlotMask, !clipToBackgroundSlotMask);
        wd8Var.b(this.programs.getMaskedSplitPosHandle(), this.programs.getMaskedSplitUvHandle(), this.vertexBuffer, this.uvBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        wd8Var.n(this.programs.getMaskedSplitPosHandle(), this.programs.getMaskedSplitUvHandle());
        GLES20.glBindTexture(36197, 0);
    }

    public final void o(@NotNull GlOverlayGpuSlot gpu, @NotNull ye8.SlotState state, @NotNull float[] sampleMatrix, @NotNull azd ringPreview, boolean clipToBackgroundSlotMask) {
        Intrinsics.checkNotNullParameter(gpu, "gpu");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sampleMatrix, "sampleMatrix");
        Intrinsics.checkNotNullParameter(ringPreview, "ringPreview");
        if (gpu.getOesTextureId() == 0) {
            return;
        }
        n(gpu, state, sampleMatrix, w(state), ringPreview, clipToBackgroundSlotMask);
    }

    public final void q(@NotNull GlOverlayGpuSlot gpu, @NotNull ye8.SlotState state, @NotNull float[] sampleMatrix, int viewWidthPx, int viewHeightPx, @NotNull azd ringPreview, boolean clipToBackgroundSlotMask, boolean drawStroke) {
        Intrinsics.checkNotNullParameter(gpu, "gpu");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sampleMatrix, "sampleMatrix");
        Intrinsics.checkNotNullParameter(ringPreview, "ringPreview");
        o(gpu, state, sampleMatrix, ringPreview, clipToBackgroundSlotMask);
        if (drawStroke) {
            k(gpu, state, sampleMatrix, w(state), viewWidthPx, viewHeightPx, ringPreview, clipToBackgroundSlotMask);
        }
    }

    public final GlOverlayMaskedTextureWindowHandles r(ee8 p) {
        return new GlOverlayMaskedTextureWindowHandles(p.getMaskedOutlineTextureWindowModeHandle(), p.getMaskedOutlineVisibleHandle(), p.getMaskedOutlinePanHandle(), p.getMaskedOutlineTexMatrixHandle(), p.getMaskedOutlineRotationHandle(), p.getMaskedOutlineSampleMatrixHandle());
    }

    public final GlOverlayMaskedTextureWindowHandles s(ee8 p) {
        return new GlOverlayMaskedTextureWindowHandles(p.getMaskedPlainTextureWindowModeHandle(), p.getMaskedPlainVisibleHandle(), p.getMaskedPlainPanHandle(), p.getMaskedPlainTexMatrixHandle(), p.getMaskedPlainRotationHandle(), p.getMaskedPlainSampleMatrixHandle());
    }

    public final GlOverlayMaskedTextureWindowHandles t(ee8 p) {
        return new GlOverlayMaskedTextureWindowHandles(p.getMaskedSplitBgTextureWindowModeHandle(), p.getMaskedSplitBgVisibleHandle(), p.getMaskedSplitBgPanHandle(), p.getMaskedSplitBgTexMatrixHandle(), p.getMaskedSplitBgRotationHandle(), p.getMaskedSplitBgSampleMatrixHandle());
    }

    public final GlOverlayMaskedTextureWindowHandles u(ee8 p) {
        return new GlOverlayMaskedTextureWindowHandles(p.getMaskedSplitOutlineLayerTextureWindowModeHandle(), p.getMaskedSplitOutlineLayerVisibleHandle(), p.getMaskedSplitOutlineLayerPanHandle(), p.getMaskedSplitOutlineLayerTexMatrixHandle(), p.getMaskedSplitOutlineLayerRotationHandle(), p.getMaskedSplitOutlineLayerSampleMatrixHandle());
    }

    public final GlOverlayMaskedTextureWindowHandles v(ee8 p) {
        return new GlOverlayMaskedTextureWindowHandles(p.getMaskedSplitTextureWindowModeHandle(), p.getMaskedSplitVisibleHandle(), p.getMaskedSplitPanHandle(), p.getMaskedSplitTexMatrixHandle(), p.getMaskedSplitRotationHandle(), p.getMaskedSplitSampleMatrixHandle());
    }

    public final int w(ye8.SlotState state) {
        return il5.a.n(state.getContainerRotationDegrees()) ? 1 : 0;
    }
}
