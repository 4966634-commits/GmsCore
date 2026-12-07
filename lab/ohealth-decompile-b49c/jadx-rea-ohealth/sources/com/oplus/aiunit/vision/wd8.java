package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.Data;
import com.heytap.accessory.constant.Constants;
import com.oplus.aiunit.vision.ee8;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019JE\u0010\"\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#JQ\u0010-\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020\t2\b\b\u0002\u0010+\u001a\u00020*2\b\b\u0002\u0010,\u001a\u00020*¢\u0006\u0004\b-\u0010.J'\u00103\u001a\u00020\u00152\b\u00100\u001a\u0004\u0018\u00010/2\u0006\u00101\u001a\u00020*2\u0006\u00102\u001a\u00020\u0004¢\u0006\u0004\b3\u00104J'\u00109\u001a\u00020\u00152\b\u00100\u001a\u0004\u0018\u0001052\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\t¢\u0006\u0004\b9\u0010:J1\u0010?\u001a\u00020\u00152\b\u00100\u001a\u0004\u0018\u00010;2\u0006\u0010<\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020*2\b\b\u0002\u0010>\u001a\u00020*¢\u0006\u0004\b?\u0010@J\u0015\u0010C\u001a\u00020\u00152\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u001f\u0010G\u001a\u00020\t2\u0006\u0010E\u001a\u00020\t2\u0006\u0010F\u001a\u00020\fH\u0002¢\u0006\u0004\bG\u0010HJ'\u0010K\u001a\u00020\u00152\u0006\u0010I\u001a\u00020\t2\u0006\u0010J\u001a\u00020\t2\u0006\u00108\u001a\u00020\tH\u0002¢\u0006\u0004\bK\u0010L¨\u0006M"}, d2 = {"Lcom/oplus/aiunit/vision/wd8;", "", "<init>", "()V", "", "values", "Ljava/nio/FloatBuffer;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "([F)Ljava/nio/FloatBuffer;", "", CmcdData.STREAMING_FORMAT_HLS, "()I", "", "vertex", "fragment", "j", "(Ljava/lang/String;Ljava/lang/String;)I", "posHandle", "uvHandle", "vertexBuffer", "uvBuffer", "", "b", "(IILjava/nio/FloatBuffer;Ljava/nio/FloatBuffer;)V", "n", "(II)V", "Landroid/graphics/Matrix;", "hostMatrix", "", "childW", "childH", "viewW", "viewH", "ndcCorners", "k", "(Landroid/graphics/Matrix;FFII[FLjava/nio/FloatBuffer;)V", "bgMaskTexId", "fgMaskTexId", "slotMaskHandle", "slotFgMaskHandle", "slotMaskModeHandle", "slotFgMaskModeHandle", "", "enableBgMask", "enableFgMask", "f", "(IIIIIIZZ)V", "Lcom/oplus/aiunit/vision/ee8$b;", "handles", "ringActive", "ringBBounds", "d", "(Lcom/oplus/aiunit/vision/ee8$b;Z[F)V", "Lcom/oplus/aiunit/vision/ee8$c;", "Lcom/oplus/aiunit/vision/azd;", Constants.EXTRA_PARAMS, "textureUnit", "c", "(Lcom/oplus/aiunit/vision/ee8$c;Lcom/oplus/aiunit/vision/azd;I)V", "Lcom/oplus/aiunit/vision/ee8$a;", "maskOutsideVideoAlpha", "skipSlotOutside", "opaqueInsideSlotMask", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ee8$a;FZZ)V", "Lcom/oplus/aiunit/vision/xd8;", "slot", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/xd8;)V", "type", "code", CmcdData.STREAM_TYPE_LIVE, "(ILjava/lang/String;)I", "samplerHandle", "textureId", "e", "(III)V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class wd8 {

    @NotNull
    public static final wd8 a = new wd8();

    public static /* synthetic */ void g(wd8 wd8Var, int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, int i7, Object obj) {
        if ((i7 & 64) != 0) {
            z = true;
        }
        if ((i7 & 128) != 0) {
            z2 = true;
        }
        wd8Var.f(i, i2, i3, i4, i5, i6, z, z2);
    }

    public final void a(@Nullable ee8.OverlayMaskOutsideHandles handles, float maskOutsideVideoAlpha, boolean skipSlotOutside, boolean opaqueInsideSlotMask) {
        if (handles == null) {
            return;
        }
        float fCoerceIn = RangesKt.coerceIn(maskOutsideVideoAlpha, 0.0f, 1.0f);
        if (handles.getVideoAlpha() >= 0) {
            GLES20.glUniform1f(handles.getVideoAlpha(), fCoerceIn);
        }
        if (handles.getOpaque() >= 0) {
            GLES20.glUniform1f(handles.getOpaque(), fCoerceIn > 0.004f ? 1.0f : 0.0f);
        }
        if (handles.getSkipOutside() >= 0) {
            GLES20.glUniform1f(handles.getSkipOutside(), skipSlotOutside ? 1.0f : 0.0f);
        }
        if (handles.getOpaqueInside() >= 0) {
            GLES20.glUniform1f(handles.getOpaqueInside(), opaqueInsideSlotMask ? 1.0f : 0.0f);
        }
    }

    public final void b(int posHandle, int uvHandle, @NotNull FloatBuffer vertexBuffer, @NotNull FloatBuffer uvBuffer) {
        Intrinsics.checkNotNullParameter(vertexBuffer, "vertexBuffer");
        Intrinsics.checkNotNullParameter(uvBuffer, "uvBuffer");
        vertexBuffer.position(0);
        GLES20.glEnableVertexAttribArray(posHandle);
        GLES20.glVertexAttribPointer(posHandle, 2, 5126, false, 0, (Buffer) vertexBuffer);
        uvBuffer.position(0);
        GLES20.glEnableVertexAttribArray(uvHandle);
        GLES20.glVertexAttribPointer(uvHandle, 2, 5126, false, 0, (Buffer) uvBuffer);
    }

    public final void c(@Nullable ee8.OverlayRingPreviewHandles handles, @NotNull azd params, int textureUnit) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (handles == null) {
            return;
        }
        if (!params.getActive()) {
            GLES20.glUniform1i(handles.getActive(), 0);
            e(handles.getShapeMask(), params.getPlaceholderMaskTexId(), textureUnit);
            return;
        }
        GLES20.glUniform1i(handles.getActive(), 1);
        GLES20.glUniform4f(handles.getBBounds(), params.getBBounds()[0], params.getBBounds()[1], params.getBBounds()[2], params.getBBounds()[3]);
        GLES20.glUniform1f(handles.getAlpha(), RangesKt.coerceIn(params.getAlpha(), 0.0f, 1.0f));
        GLES20.glUniform2f(handles.getContentCenterPx(), params.getContentCenterXPx(), params.getContentCenterYPx());
        GLES20.glUniform2f(handles.getContentSizePx(), params.getContentWidthPx(), params.getContentHeightPx());
        GLES20.glUniform1i(handles.getShapeMode(), params.getShapeMode());
        GLES20.glUniform1f(handles.getCornerRadius(), RangesKt.coerceAtLeast(params.getCornerRadiusPx(), 0.0f));
        e(handles.getShapeMask(), params.getShapeMaskTexId() != 0 ? params.getShapeMaskTexId() : params.getPlaceholderMaskTexId(), textureUnit);
    }

    public final void d(@Nullable ee8.OverlayRingHandles handles, boolean ringActive, @NotNull float[] ringBBounds) {
        Intrinsics.checkNotNullParameter(ringBBounds, "ringBBounds");
        if (handles == null) {
            return;
        }
        if (!ringActive) {
            GLES20.glUniform1i(handles.getActive(), 0);
        } else {
            GLES20.glUniform1i(handles.getActive(), 1);
            GLES20.glUniform4f(handles.getBBounds(), ringBBounds[0], ringBBounds[1], ringBBounds[2], ringBBounds[3]);
        }
    }

    public final void e(int samplerHandle, int textureId, int textureUnit) {
        if (samplerHandle < 0) {
            return;
        }
        GLES20.glActiveTexture(textureUnit);
        GLES20.glBindTexture(3553, textureId);
        GLES20.glUniform1i(samplerHandle, textureUnit - 33984);
        GLES20.glActiveTexture(33984);
    }

    public final void f(int bgMaskTexId, int fgMaskTexId, int slotMaskHandle, int slotFgMaskHandle, int slotMaskModeHandle, int slotFgMaskModeHandle, boolean enableBgMask, boolean enableFgMask) {
        boolean z = enableBgMask && bgMaskTexId != 0;
        boolean z2 = enableFgMask && fgMaskTexId != 0;
        if (slotMaskModeHandle >= 0) {
            GLES20.glUniform1f(slotMaskModeHandle, z ? 1.0f : 0.0f);
        }
        if (slotFgMaskModeHandle >= 0) {
            GLES20.glUniform1f(slotFgMaskModeHandle, z2 ? 1.0f : 0.0f);
        }
        if (slotMaskHandle >= 0) {
            GLES20.glActiveTexture(33985);
            if (!z) {
                bgMaskTexId = 0;
            }
            GLES20.glBindTexture(3553, bgMaskTexId);
            GLES20.glUniform1i(slotMaskHandle, 1);
        }
        if (slotFgMaskHandle >= 0) {
            GLES20.glActiveTexture(33986);
            if (!z2) {
                fgMaskTexId = 0;
            }
            GLES20.glBindTexture(3553, fgMaskTexId);
            GLES20.glUniform1i(slotFgMaskHandle, 2);
        }
    }

    public final int h() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameteri(36197, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(36197, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        GLES20.glBindTexture(36197, 0);
        return iArr[0];
    }

    @NotNull
    public final FloatBuffer i(@NotNull float[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(values.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(values);
        floatBufferAsFloatBuffer.position(0);
        Intrinsics.checkNotNullExpressionValue(floatBufferAsFloatBuffer, "apply(...)");
        return floatBufferAsFloatBuffer;
    }

    public final int j(@NotNull String vertex, @NotNull String fragment) {
        Intrinsics.checkNotNullParameter(vertex, "vertex");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        int iL = l(35633, vertex);
        int iL2 = l(35632, fragment);
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iL);
        GLES20.glAttachShader(iGlCreateProgram, iL2);
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glDeleteShader(iL);
        GLES20.glDeleteShader(iL2);
        return iGlCreateProgram;
    }

    public final void k(@NotNull Matrix hostMatrix, float childW, float childH, int viewW, int viewH, @NotNull float[] ndcCorners, @NotNull FloatBuffer vertexBuffer) {
        Intrinsics.checkNotNullParameter(hostMatrix, "hostMatrix");
        Intrinsics.checkNotNullParameter(ndcCorners, "ndcCorners");
        Intrinsics.checkNotNullParameter(vertexBuffer, "vertexBuffer");
        if (childW <= 0.0f || childH <= 0.0f) {
            return;
        }
        float[] fArr = {0.0f, 0.0f, childW, 0.0f, 0.0f, childH, childW, childH};
        hostMatrix.mapPoints(fArr);
        for (int i = 0; i < 4; i++) {
            int i2 = i * 2;
            float f = fArr[i2];
            int i3 = i2 + 1;
            float f2 = fArr[i3];
            ndcCorners[i2] = ((f * 2.0f) / viewW) - 1.0f;
            ndcCorners[i3] = 1.0f - ((f2 * 2.0f) / viewH);
        }
        vertexBuffer.clear();
        vertexBuffer.put(ndcCorners);
        vertexBuffer.position(0);
    }

    public final int l(int type, String code) {
        int iGlCreateShader = GLES20.glCreateShader(type);
        GLES20.glShaderSource(iGlCreateShader, code);
        GLES20.glCompileShader(iGlCreateShader);
        return iGlCreateShader;
    }

    public final void m(@NotNull GlOverlayGpuSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        SurfaceTexture surfaceTexture = slot.getSurfaceTexture();
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
        }
        Surface surface = slot.getSurface();
        if (surface != null) {
            surface.release();
        }
        slot.u(null);
        SurfaceTexture surfaceTexture2 = slot.getSurfaceTexture();
        if (surfaceTexture2 != null) {
            surfaceTexture2.release();
        }
        slot.v(null);
        if (slot.getOesTextureId() != 0) {
            GLES20.glDeleteTextures(1, new int[]{slot.getOesTextureId()}, 0);
            slot.t(0);
        }
        ugj ugjVar = ugj.a;
        ugjVar.b(slot.getFgMaskTexId());
        ugjVar.b(slot.getBgMaskTexId());
        slot.q(0);
        slot.n(0);
        slot.p(null);
        slot.m(null);
    }

    public final void n(int posHandle, int uvHandle) {
        GLES20.glDisableVertexAttribArray(posHandle);
        GLES20.glDisableVertexAttribArray(uvHandle);
    }
}
