package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/be8;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/ce8;", "handles", "Lcom/oplus/aiunit/vision/i9n;", "textureWindow", "", "surfaceTexMatrix", "", "rotationDegrees", "sampleMatrix", "", "preferTextureWindow", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ce8;Lcom/oplus/aiunit/vision/i9n;[FI[FZ)V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class be8 {

    @NotNull
    public static final be8 a = new be8();

    public final void a(@NotNull GlOverlayMaskedTextureWindowHandles handles, @Nullable TextureWindowState textureWindow, @NotNull float[] surfaceTexMatrix, int rotationDegrees, @NotNull float[] sampleMatrix, boolean preferTextureWindow) {
        Intrinsics.checkNotNullParameter(handles, "handles");
        Intrinsics.checkNotNullParameter(surfaceTexMatrix, "surfaceTexMatrix");
        Intrinsics.checkNotNullParameter(sampleMatrix, "sampleMatrix");
        boolean z = (preferTextureWindow && textureWindow != null) || gab.a.b(textureWindow);
        GLES20.glUniform1f(handles.getModeHandle(), z ? 1.0f : 0.0f);
        if (z && textureWindow != null) {
            GLES20.glUniform2f(handles.getVisibleHandle(), textureWindow.getVisibleWidth(), textureWindow.getVisibleHeight());
            GLES20.glUniform2f(handles.getPanHandle(), textureWindow.getPanX(), textureWindow.getPanY());
            GLES20.glUniformMatrix4fv(handles.getTexMatrixHandle(), 1, false, surfaceTexMatrix, 0);
            GLES20.glUniform1i(handles.getRotationHandle(), rotationDegrees);
        }
        GLES20.glUniformMatrix4fv(handles.getSampleMatrixHandle(), 1, false, sampleMatrix, 0);
    }
}
