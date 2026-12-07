package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import java.nio.Buffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006JA\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0014\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017JC\u0010\u0018\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0013J/\u0010\u0019\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0015J7\u0010\u001f\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/za7;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/za7$a;", "d", "()Lcom/oplus/aiunit/vision/za7$a;", "Lcom/oplus/aiunit/vision/qa7;", "state", "", "program", "imageTexId", "", "alpha", "", "applySlotMask", "fillViewport", "", "f", "(Lcom/oplus/aiunit/vision/qa7;IIFZZ)V", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/qa7;IIF)V", "e", "(Lcom/oplus/aiunit/vision/qa7;I)V", "b", "c", DBIndicatorStat.UNIT, "", "name", "texId", "placeholderTexId", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(IILjava/lang/String;II)V", "", "[F", "identityTexMatrix", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class za7 {

    @NotNull
    public static final za7 a = new za7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final float[] identityTexMatrix = new float[16];

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/za7$a;", "", "", "bgProgram", "fgProgram", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "b", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.za7$a, reason: from toString */
    public static final /* data */ class Programs {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int bgProgram;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int fgProgram;

        public Programs(int i, int i2) {
            this.bgProgram = i;
            this.fgProgram = i2;
        }

        /* renamed from: a, reason: from getter */
        public final int getBgProgram() {
            return this.bgProgram;
        }

        /* renamed from: b, reason: from getter */
        public final int getFgProgram() {
            return this.fgProgram;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Programs)) {
                return false;
            }
            Programs programs = (Programs) other;
            return this.bgProgram == programs.bgProgram && this.fgProgram == programs.fgProgram;
        }

        public int hashCode() {
            return (Integer.hashCode(this.bgProgram) * 31) + Integer.hashCode(this.fgProgram);
        }

        @NotNull
        public String toString() {
            return "Programs(bgProgram=" + this.bgProgram + ", fgProgram=" + this.fgProgram + ")";
        }
    }

    public static /* synthetic */ void g(za7 za7Var, qa7 qa7Var, int i, int i2, float f, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i3 & 32) != 0) {
            z2 = false;
        }
        za7Var.f(qa7Var, i, i2, f, z3, z2);
    }

    public final void a(int program, int unit, String name, int texId, int placeholderTexId) {
        int iA = ya7.a(texId, placeholderTexId);
        if (iA == 0) {
            return;
        }
        GLES20.glActiveTexture(unit);
        GLES20.glBindTexture(3553, iA);
        GLES20.glUniform1i(GLES20.glGetUniformLocation(program, name), unit - 33984);
        GLES20.glActiveTexture(33984);
    }

    public final void b(qa7 state, int program, int imageTexId, float alpha, boolean applySlotMask, boolean fillViewport) {
        boolean z = applySlotMask && state.getUserMaskEffectEnabled() && state.getBgSlotMaskTexId() != 0;
        boolean zA = bn5.a(z, state.getFgSlotMaskTexId(), state.getCutoutEnabled(), state.getDepthEffectEnabled(), state.getStaticBgPortraitVideoHybrid());
        GLES20.glUniform1f(GLES20.glGetUniformLocation(program, "uGreenCutout"), state.getCutoutEnabled() ? 1.0f : 0.0f);
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(program, "uCutoutColor");
        if (iGlGetUniformLocation >= 0) {
            GLES20.glUniform3f(iGlGetUniformLocation, state.getCutoutColorRgb()[0], state.getCutoutColorRgb()[1], state.getCutoutColorRgb()[2]);
        }
        GLES20.glUniform1f(GLES20.glGetUniformLocation(program, "uSlotMaskMode"), z ? 1.0f : 0.0f);
        GLES20.glUniform1f(GLES20.glGetUniformLocation(program, "uSlotFgMaskMode"), zA ? 1.0f : 0.0f);
        GLES20.glUniform1f(GLES20.glGetUniformLocation(program, "uAlpha"), RangesKt.coerceIn(alpha, 0.0f, 1.0f));
        GLES20.glUniform3f(GLES20.glGetUniformLocation(program, "uMaskOutsideColor"), 0.5f, 0.5f, 0.5f);
        GLES20.glUniform1f(GLES20.glGetUniformLocation(program, "uOpaqueMaskOutside"), 0.0f);
        a(program, 33985, "uSlotMask", state.getBgSlotMaskTexId(), state.getPlaceholderMaskTexId());
        a(program, 33986, "uSlotFgMask", state.getFgSlotMaskTexId(), state.getPlaceholderMaskTexId());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, imageTexId);
        GLES20.glUniform1i(GLES20.glGetUniformLocation(program, "uTexture"), 0);
        GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(program, "uTexMatrix"), 1, false, identityTexMatrix, 0);
        if (fillViewport) {
            GLES20.glUniform2f(GLES20.glGetUniformLocation(program, "uVisible"), 1.0f, 1.0f);
            GLES20.glUniform2f(GLES20.glGetUniformLocation(program, "uPan"), 0.0f, 0.0f);
            GLES20.glUniform1i(GLES20.glGetUniformLocation(program, "uRotation"), 0);
        } else {
            GLES20.glUniform2f(GLES20.glGetUniformLocation(program, "uVisible"), state.getVisibleWidth(), state.getVisibleHeight());
            GLES20.glUniform2f(GLES20.glGetUniformLocation(program, "uPan"), state.getPanX(), state.getPanY());
            GLES20.glUniform1i(GLES20.glGetUniformLocation(program, "uRotation"), state.getRotationDegrees());
        }
    }

    public final void c(qa7 state, int program, int imageTexId, float alpha) {
        boolean depthEffectEnabled = state.getDepthEffectEnabled();
        boolean zE = bn5.e(depthEffectEnabled, state.getCutoutEnabled(), state.getUserMaskEffectEnabled());
        boolean zD = bn5.d(depthEffectEnabled, state.getCutoutEnabled(), state.getUserMaskEffectEnabled(), state.getBgSlotMaskTexId(), state.getFgSlotMaskTexId());
        int bgSlotMaskTexId = zE ? state.getBgSlotMaskTexId() : state.getFgSlotMaskTexId();
        boolean zF = bn5.f(depthEffectEnabled, state.getCutoutEnabled());
        GLES20.glUniform1f(GLES20.glGetUniformLocation(program, "uAlpha"), RangesKt.coerceIn(alpha, 0.0f, 1.0f));
        a(program, 33985, "uSlotMask", bgSlotMaskTexId, state.getPlaceholderMaskTexId());
        a(program, 33986, "uSlotBgMask", state.getBgSlotMaskTexId(), state.getPlaceholderMaskTexId());
        GLES20.glUniform1f(GLES20.glGetUniformLocation(program, "uSlotBgMaskMode"), zF ? 1.0f : 0.0f);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, imageTexId);
        GLES20.glUniform1i(GLES20.glGetUniformLocation(program, "uTexture"), 0);
        GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(program, "uTexMatrix"), 1, false, identityTexMatrix, 0);
        GLES20.glUniform2f(GLES20.glGetUniformLocation(program, "uVisible"), state.getVisibleWidth(), state.getVisibleHeight());
        GLES20.glUniform2f(GLES20.glGetUniformLocation(program, "uPan"), state.getPanX(), state.getPanY());
        GLES20.glUniform1i(GLES20.glGetUniformLocation(program, "uRotation"), state.getRotationDegrees());
        GLES20.glUniform1f(GLES20.glGetUniformLocation(program, "uSlotMaskMode"), zD ? 1.0f : 0.0f);
        GLES20.glUniform2f(GLES20.glGetUniformLocation(program, "uCenter"), 0.0f, 0.0f);
        GLES20.glUniform2f(GLES20.glGetUniformLocation(program, "uScale"), 1.0f, 1.0f);
    }

    @NotNull
    public final Programs d() {
        Matrix.setIdentityM(identityTexMatrix, 0);
        na7 na7Var = na7.a;
        rl5 rl5Var = rl5.a;
        return new Programs(na7.f(na7Var, "\n            attribute vec4 aPosition;\n            attribute vec4 aTexCoord;\n            varying vec2 vDisplayCoord;\n            void main() {\n                gl_Position = aPosition;\n                vDisplayCoord = aTexCoord.xy;\n            }\n        ", rl5Var.h(), null, 4, null), na7.f(na7Var, "\n            attribute vec4 aPosition;\n            uniform vec2 uCenter;\n            uniform vec2 uScale;\n            varying vec2 vDisplayCoord;\n            void main() {\n                vec2 transformed = aPosition.xy * uScale + uCenter;\n                gl_Position = vec4(transformed, 0.0, 1.0);\n                // slot 蒙版与预览坑位同系，须随景深顶点变换映射到屏幕 0..1\n                vDisplayCoord = vec2(\n                    transformed.x * 0.5 + 0.5,\n                    1.0 - (transformed.y * 0.5 + 0.5)\n                );\n            }\n        ", rl5Var.i(), null, 4, null));
    }

    public final void e(qa7 state, int program) {
        int i;
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(program, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(program, "aTexCoord");
        if (iGlGetAttribLocation >= 0) {
            state.getVertexBuffer().position(0);
            GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
            GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) state.getVertexBuffer());
        }
        if (iGlGetAttribLocation2 >= 0) {
            state.getUvBuffer().position(0);
            GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
            i = iGlGetAttribLocation2;
            GLES20.glVertexAttribPointer(i, 2, 5126, false, 0, (Buffer) state.getUvBuffer());
        } else {
            i = iGlGetAttribLocation2;
        }
        GLES20.glDrawArrays(5, 0, 4);
        if (iGlGetAttribLocation >= 0) {
            GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        }
        if (i >= 0) {
            GLES20.glDisableVertexAttribArray(i);
        }
    }

    public final void f(@NotNull qa7 state, int program, int imageTexId, float alpha, boolean applySlotMask, boolean fillViewport) {
        Intrinsics.checkNotNullParameter(state, "state");
        GLES20.glUseProgram(program);
        b(state, program, imageTexId, alpha, applySlotMask, fillViewport);
        e(state, program);
    }

    public final void h(@NotNull qa7 state, int program, int imageTexId, float alpha) {
        Intrinsics.checkNotNullParameter(state, "state");
        GLES20.glUseProgram(program);
        c(state, program, imageTexId, alpha);
        e(state, program);
    }
}
