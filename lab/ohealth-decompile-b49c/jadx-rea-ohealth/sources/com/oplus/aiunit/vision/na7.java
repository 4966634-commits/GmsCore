package com.oplus.aiunit.vision;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.Data;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b \u0010!J\u0015\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/oplus/aiunit/vision/na7;", "", "<init>", "()V", "Landroid/opengl/EGLDisplay;", "display", "Landroid/opengl/EGLConfig;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/opengl/EGLDisplay;)Landroid/opengl/EGLConfig;", "", "b", "()I", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "g", "(II)I", "texId", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(III)V", "colorTex", "d", "(I)I", "", "vertex", "fragment", "tag", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I", "type", "code", "label", CmcdData.STREAMING_FORMAT_HLS, "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)I", "", "data", "Ljava/nio/FloatBuffer;", "c", "([F)Ljava/nio/FloatBuffer;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportGlBootstrap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportGlBootstrap.kt\ncom/heytap/health/video/internal/export/gl/ExportGlBootstrap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
/* loaded from: classes10.dex */
public final class na7 {

    @NotNull
    public static final na7 a = new na7();

    public static /* synthetic */ int f(na7 na7Var, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return na7Var.e(str, str2, str3);
    }

    @NotNull
    public final EGLConfig a(@NotNull EGLDisplay display) {
        EGLConfig eGLConfig;
        Intrinsics.checkNotNullParameter(display, "display");
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        if (!EGL14.eglChooseConfig(display, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 64, 12339, 5, 12610, 1, 12344}, 0, eGLConfigArr, 0, 1, iArr, 0) || iArr[0] <= 0 || (eGLConfig = eGLConfigArr[0]) == null) {
            throw new IllegalArgumentException("eglChooseConfig failed");
        }
        Intrinsics.checkNotNull(eGLConfig);
        return eGLConfig;
    }

    public final int b() {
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
    public final FloatBuffer c(@NotNull float[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(data.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(data);
        floatBufferAsFloatBuffer.position(0);
        Intrinsics.checkNotNullExpressionValue(floatBufferAsFloatBuffer, "apply(...)");
        return floatBufferAsFloatBuffer;
    }

    public final int d(int colorTex) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, colorTex, 0);
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (iGlCheckFramebufferStatus == 36053) {
            GLES20.glBindFramebuffer(36160, 0);
            return iArr[0];
        }
        throw new IllegalArgumentException(("FBO incomplete: " + iGlCheckFramebufferStatus).toString());
    }

    public final int e(@NotNull String vertex, @NotNull String fragment, @Nullable String tag) {
        String str;
        Intrinsics.checkNotNullParameter(vertex, "vertex");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (tag != null) {
            str = tag + " ";
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        if (tag != null) {
            tho.a("ExportGlBootstrap", str + "loadShader vertex begin");
        }
        int iH = h(35633, vertex, "vertex", tag);
        if (tag != null) {
            tho.a("ExportGlBootstrap", str + "loadShader fragment begin");
        }
        int iH2 = h(35632, fragment, "fragment", tag);
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iH);
        GLES20.glAttachShader(iGlCreateProgram, iH2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 0) {
            GLES20.glDeleteShader(iH);
            GLES20.glDeleteShader(iH2);
            return iGlCreateProgram;
        }
        String strGlGetProgramInfoLog = GLES20.glGetProgramInfoLog(iGlCreateProgram);
        GLES20.glDeleteProgram(iGlCreateProgram);
        throw new IllegalStateException(("GL program link failed: " + strGlGetProgramInfoLog).toString());
    }

    public final int g(int width, int height) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexImage2D(3553, 0, 6408, width, height, 0, 6408, 5121, null);
        GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glBindTexture(3553, 0);
        return iArr[0];
    }

    public final int h(int type, @NotNull String code, @NotNull String label, @Nullable String tag) {
        String str;
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(label, "label");
        if (tag != null) {
            str = tag + " ";
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        int iGlCreateShader = GLES20.glCreateShader(type);
        GLES20.glShaderSource(iGlCreateShader, code);
        if (tag != null) {
            tho.a("ExportGlBootstrap", str + "glCompileShader " + label + " begin len=" + code.length());
        }
        GLES20.glCompileShader(iGlCreateShader);
        if (tag != null) {
            tho.a("ExportGlBootstrap", str + "glCompileShader " + label + " ok");
        }
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        throw new IllegalStateException(("GL " + label + " shader compile failed: " + strGlGetShaderInfoLog).toString());
    }

    public final void i(int texId, int width, int height) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(width, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(height, 1);
        GLES20.glBindTexture(3553, texId);
        GLES20.glTexImage2D(3553, 0, 6408, iCoerceAtLeast, iCoerceAtLeast2, 0, 6408, 5121, null);
        GLES20.glBindTexture(3553, 0);
    }
}
