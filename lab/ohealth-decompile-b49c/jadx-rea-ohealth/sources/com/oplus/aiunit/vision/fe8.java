package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.render.VideoOrientation;
import com.oplus.aiunit.vision.ye8;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/fe8;", "", "Lcom/oplus/aiunit/vision/ee8;", "programs", "Ljava/nio/FloatBuffer;", "vertexBuffer", "uvBuffer", "<init>", "(Lcom/oplus/aiunit/vision/ee8;Ljava/nio/FloatBuffer;Ljava/nio/FloatBuffer;)V", "Lcom/oplus/aiunit/vision/xd8;", "gpu", "Lcom/oplus/aiunit/vision/ye8$a;", "state", "", "sampleMatrix", "", "ringActive", "ringBBounds", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xd8;Lcom/oplus/aiunit/vision/ye8$a;[FZ[F)V", "Lcom/oplus/aiunit/vision/ee8;", "b", "Ljava/nio/FloatBuffer;", "c", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class fe8 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ee8 programs;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer vertexBuffer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer uvBuffer;

    public fe8(@NotNull ee8 programs, @NotNull FloatBuffer vertexBuffer, @NotNull FloatBuffer uvBuffer) {
        Intrinsics.checkNotNullParameter(programs, "programs");
        Intrinsics.checkNotNullParameter(vertexBuffer, "vertexBuffer");
        Intrinsics.checkNotNullParameter(uvBuffer, "uvBuffer");
        this.programs = programs;
        this.vertexBuffer = vertexBuffer;
        this.uvBuffer = uvBuffer;
    }

    public final void a(@NotNull GlOverlayGpuSlot gpu, @NotNull ye8.SlotState state, @NotNull float[] sampleMatrix, boolean ringActive, @NotNull float[] ringBBounds) {
        Intrinsics.checkNotNullParameter(gpu, "gpu");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sampleMatrix, "sampleMatrix");
        Intrinsics.checkNotNullParameter(ringBBounds, "ringBBounds");
        if (gpu.getOesTextureId() == 0) {
            return;
        }
        GLES20.glUseProgram(this.programs.getSplitProgram());
        wd8 wd8Var = wd8.a;
        wd8Var.d(this.programs.getSplitRingHandles(), ringActive, ringBBounds);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, gpu.getOesTextureId());
        GLES20.glUniform1i(this.programs.getSplitTexHandle(), 0);
        GLES20.glUniformMatrix4fv(this.programs.getSplitSampleMatrixHandle(), 1, false, sampleMatrix, 0);
        GLES20.glUniform1i(this.programs.getSplitVerticalHalvesHandle(), il5.a.n(state.getContainerRotationDegrees()) ? 1 : 0);
        GLES20.glUniform1f(this.programs.getSplitThresholdHandle(), state.getMaskThreshold());
        GLES20.glUniform1f(this.programs.getSplitSoftnessHandle(), state.getMaskSoftness());
        GLES20.glUniform1f(this.programs.getSplitAlphaHandle(), RangesKt.coerceIn(state.getAlpha(), 0.0f, 1.0f));
        Pair<Float, Float> pairG = VideoOrientation.a.g(state.getVideoWidth(), state.getVideoHeight(), state.getUnappliedRotationDegrees(), state.getContainerRotationDegrees());
        GLES20.glUniform2f(this.programs.getSplitContentTexelHandle(), pairG.component1().floatValue(), pairG.component2().floatValue());
        wd8Var.b(this.programs.getSplitPosHandle(), this.programs.getSplitUvHandle(), this.vertexBuffer, this.uvBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        wd8Var.n(this.programs.getSplitPosHandle(), this.programs.getSplitUvHandle());
        GLES20.glBindTexture(36197, 0);
    }
}
