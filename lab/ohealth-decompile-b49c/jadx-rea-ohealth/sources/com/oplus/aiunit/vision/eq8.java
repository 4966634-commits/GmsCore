package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/eq8;", "", "<init>", "()V", "", "vertexShaderCode", "fragmentShaderCode", "", "b", "(Ljava/lang/String;Ljava/lang/String;)I", "type", "shaderCode", "c", "(ILjava/lang/String;)I", "", "data", "Ljava/nio/FloatBuffer;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([F)Ljava/nio/FloatBuffer;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class eq8 {

    @NotNull
    public static final eq8 a = new eq8();

    @NotNull
    public final FloatBuffer a(@NotNull float[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(data.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(data);
        floatBufferAsFloatBuffer.position(0);
        Intrinsics.checkNotNullExpressionValue(floatBufferAsFloatBuffer, "apply(...)");
        return floatBufferAsFloatBuffer;
    }

    public final int b(@NotNull String vertexShaderCode, @NotNull String fragmentShaderCode) {
        Intrinsics.checkNotNullParameter(vertexShaderCode, "vertexShaderCode");
        Intrinsics.checkNotNullParameter(fragmentShaderCode, "fragmentShaderCode");
        int iC = c(35633, vertexShaderCode);
        int iC2 = c(35632, fragmentShaderCode);
        if (iC == 0 || iC2 == 0) {
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iC);
        GLES20.glAttachShader(iGlCreateProgram, iC2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        GLES20.glDeleteShader(iC);
        GLES20.glDeleteShader(iC2);
        if (iArr[0] != 0) {
            return iGlCreateProgram;
        }
        tho.b("HdrSdrGlUtil", "link program failed: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glDeleteProgram(iGlCreateProgram);
        return 0;
    }

    public final int c(int type, @NotNull String shaderCode) {
        Intrinsics.checkNotNullParameter(shaderCode, "shaderCode");
        int iGlCreateShader = GLES20.glCreateShader(type);
        GLES20.glShaderSource(iGlCreateShader, shaderCode);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        tho.b("HdrSdrGlUtil", "compile shader failed: " + GLES20.glGetShaderInfoLog(iGlCreateShader));
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }
}
