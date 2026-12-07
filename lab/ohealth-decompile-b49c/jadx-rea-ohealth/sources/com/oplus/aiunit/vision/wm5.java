package com.oplus.aiunit.vision;

import android.graphics.Color;
import android.opengl.GLES20;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.Data;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/wm5;", "", "<init>", "()V", "", "hexColor", "", "j", "(Ljava/lang/String;)[F", "values", "Ljava/nio/FloatBuffer;", "c", "([F)Ljava/nio/FloatBuffer;", "", "b", "()I", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, CmcdData.STREAMING_FORMAT_HLS, "(II)I", "colorTex", "d", "(I)I", "vertexShaderCode", "fragmentShaderCode", "name", "f", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I", "type", "code", "label", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(ILjava/lang/String;Ljava/lang/String;)I", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthPreviewGlResources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthPreviewGlResources.kt\ncom/heytap/health/video/depth/DepthPreviewGlResources\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,231:1\n1#2:232\n*E\n"})
/* loaded from: classes10.dex */
public final class wm5 {

    @NotNull
    public static final wm5 a = new wm5();

    public static /* synthetic */ int g(wm5 wm5Var, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "unnamed";
        }
        return wm5Var.f(str, str2, str3);
    }

    public final int a() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glBindTexture(3553, 0);
        return iArr[0];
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
    public final FloatBuffer c(@NotNull float[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(values.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(values);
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
        throw new IllegalArgumentException(("Compose FBO incomplete: " + iGlCheckFramebufferStatus).toString());
    }

    public final int e() {
        int iA = a();
        GLES20.glBindTexture(3553, iA);
        ByteBuffer byteBufferPut = ByteBuffer.allocateDirect(4).order(ByteOrder.nativeOrder()).put((byte) -1).put((byte) -1).put((byte) -1).put((byte) -1);
        byteBufferPut.position(0);
        GLES20.glTexImage2D(3553, 0, 6408, 1, 1, 0, 6408, 5121, byteBufferPut);
        GLES20.glBindTexture(3553, 0);
        return iA;
    }

    public final int f(@NotNull String vertexShaderCode, @NotNull String fragmentShaderCode, @NotNull String name) {
        Intrinsics.checkNotNullParameter(vertexShaderCode, "vertexShaderCode");
        Intrinsics.checkNotNullParameter(fragmentShaderCode, "fragmentShaderCode");
        Intrinsics.checkNotNullParameter(name, "name");
        int i = i(35633, vertexShaderCode, name + " vertex");
        if (i == 0) {
            return 0;
        }
        int i2 = i(35632, fragmentShaderCode, name + " fragment len=" + fragmentShaderCode.length() + " ringTap=" + StringsKt.contains$default((CharSequence) fragmentShaderCode, (CharSequence) "for (int i", false, 2, (Object) null) + " oesFnParam=" + StringsKt.contains$default((CharSequence) fragmentShaderCode, (CharSequence) "samplerExternalOES tex", false, 2, (Object) null) + " morphTap=" + StringsKt.contains$default((CharSequence) fragmentShaderCode, (CharSequence) "__morphTap", false, 2, (Object) null));
        if (i2 == 0) {
            GLES20.glDeleteShader(i);
            return 0;
        }
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, i);
        GLES20.glAttachShader(iGlCreateProgram, i2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        GLES20.glDeleteShader(i);
        GLES20.glDeleteShader(i2);
        if (iArr[0] != 0) {
            return iGlCreateProgram;
        }
        tho.b("DepthPreviewGlResources", "GL program link failed name=" + name + ": " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glDeleteProgram(iGlCreateProgram);
        return 0;
    }

    public final int h(int width, int height) {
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

    public final int i(int type, String code, String label) {
        int iGlCreateShader = GLES20.glCreateShader(type);
        GLES20.glShaderSource(iGlCreateShader, code);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        tho.b("DepthPreviewGlResources", "GL " + label + " shader compile failed: " + GLES20.glGetShaderInfoLog(iGlCreateShader));
        GLES20.glDeleteShader(iGlCreateShader);
        return 0;
    }

    @NotNull
    public final float[] j(@NotNull String hexColor) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(hexColor, "hexColor");
        String string = StringsKt.trim((CharSequence) hexColor).toString();
        if (string.length() == 0) {
            return new float[]{1.0f, 1.0f, 1.0f};
        }
        if (!StringsKt.startsWith$default(string, "#", false, 2, (Object) null)) {
            string = "#" + string;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf(Color.parseColor(string)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = -1;
        }
        int iIntValue = ((Number) objM4889constructorimpl).intValue();
        return new float[]{Color.red(iIntValue) / 255.0f, Color.green(iIntValue) / 255.0f, Color.blue(iIntValue) / 255.0f};
    }
}
