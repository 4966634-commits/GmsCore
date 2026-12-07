package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.work.Data;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.health.video.render.VideoOrientation;
import com.oplus.aiunit.vision.ExportSplitPrograms;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u001a\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ+\u0010!\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u001dJ\u001f\u0010$\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u001dJ\u001f\u0010%\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u001dJ'\u0010(\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b*\u0010+JU\u00101\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020&2\b\b\u0002\u0010/\u001a\u00020\u00042\b\b\u0002\u00100\u001a\u00020\u0004H\u0002¢\u0006\u0004\b1\u00102J'\u00106\u001a\u00020\b2\u0006\u00103\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b8\u0010\u001dJ\r\u00109\u001a\u00020\b¢\u0006\u0004\b9\u0010\u0003J\u0015\u0010:\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\b¢\u0006\u0004\b<\u0010\u0003J'\u0010=\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b=\u0010\u001bJ\u0015\u0010>\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b>\u0010;J5\u0010B\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010?\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u00042\u0006\u0010A\u001a\u00020\u0004¢\u0006\u0004\bB\u0010CJ-\u0010H\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u00042\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IJ%\u0010J\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\bJ\u0010\u0018J5\u0010K\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0006¢\u0006\u0004\bK\u0010LJ5\u0010O\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010D\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u00042\u0006\u0010M\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u0004¢\u0006\u0004\bO\u0010CJE\u0010R\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010D\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u00042\u0006\u0010M\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u0004¢\u0006\u0004\bR\u0010SJE\u0010T\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010D\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u00042\u0006\u0010M\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\u0004¢\u0006\u0004\bT\u0010SJE\u0010Y\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00042\b\b\u0002\u0010U\u001a\u00020\u000b2\b\b\u0002\u0010V\u001a\u00020\u000b2\b\b\u0002\u0010W\u001a\u00020\u00042\b\b\u0002\u0010X\u001a\u00020\u0004¢\u0006\u0004\bY\u0010ZJ?\u0010^\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010[\u001a\u00020\u00042\u0006\u0010\\\u001a\u00020&2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010]\u001a\u00020\u000b¢\u0006\u0004\b^\u0010_¨\u0006`"}, d2 = {"Lcom/oplus/aiunit/vision/xa7;", "", "<init>", "()V", "", "program", "", "alpha", "", "j", "(IF)V", "", "straightRgb", CmcdData.STREAM_TYPE_LIVE, "(IZ)V", "enabled", "k", "Lcom/oplus/aiunit/vision/qa7;", "state", "Landroid/graphics/Bitmap;", "bitmap", "", "overlayTexIdHolder", "u", "(Lcom/oplus/aiunit/vision/qa7;Landroid/graphics/Bitmap;[I)V", "slotMaskTexId", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/oplus/aiunit/vision/qa7;II)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/qa7;I)V", "f", "d", "colorTransferOverride", "g", "(Lcom/oplus/aiunit/vision/qa7;ILjava/lang/Integer;)V", "e", "B", "C", "Ljava/nio/FloatBuffer;", "uvBuffer", "D", "(Lcom/oplus/aiunit/vision/qa7;ILjava/nio/FloatBuffer;)V", "I", "(Lcom/oplus/aiunit/vision/qa7;)I", "textureId", "shapeMode", "cornerRadiusPx", "viewWidth", "viewHeight", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/qa7;IIIFLjava/nio/FloatBuffer;II)V", DBIndicatorStat.UNIT, "uniformHandle", "bindTexId", CmcdData.OBJECT_TYPE_MANIFEST, "(III)V", ExifInterface.LONGITUDE_EAST, "G", "b", "(Lcom/oplus/aiunit/vision/qa7;)V", "H", "y", UserInfo.SEX_FEMALE, "fboId", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "t", "(Lcom/oplus/aiunit/vision/qa7;IIII)V", "sourceTexId", "destFboId", "Lcom/oplus/aiunit/vision/nb7$c;", "tm", "x", "(Lcom/oplus/aiunit/vision/qa7;IILcom/oplus/aiunit/vision/nb7$c;)V", "v", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/qa7;IIIF)V", "destWidth", "destHeight", CmcdData.STREAMING_FORMAT_SS, "srcWidth", "srcHeight", "r", "(Lcom/oplus/aiunit/vision/qa7;IIIIII)V", "c", "fromShapeFbo", "fboOrientedForDirectReadback", "viewportWidth", "viewportHeight", "n", "(Lcom/oplus/aiunit/vision/qa7;IZZII)V", "texId", "quad", "opaqueInsideSlotMask", "w", "(Lcom/oplus/aiunit/vision/qa7;ILjava/nio/FloatBuffer;FZZ)V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExportPipelineSplitDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExportPipelineSplitDrawer.kt\ncom/heytap/health/video/internal/export/gl/ExportPipelineSplitDrawer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,895:1\n1#2:896\n*E\n"})
/* loaded from: classes10.dex */
public final class xa7 {

    @NotNull
    public static final xa7 a = new xa7();

    public static /* synthetic */ void h(xa7 xa7Var, qa7 qa7Var, int i, Integer num, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        xa7Var.g(qa7Var, i, num);
    }

    public static /* synthetic */ void o(xa7 xa7Var, qa7 qa7Var, int i, boolean z, boolean z2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            z = false;
        }
        if ((i4 & 8) != 0) {
            z2 = false;
        }
        if ((i4 & 16) != 0) {
            i2 = qa7Var.getOutWidth();
        }
        if ((i4 & 32) != 0) {
            i3 = qa7Var.getOutHeight();
        }
        xa7Var.n(qa7Var, i, z, z2, i2, i3);
    }

    public static /* synthetic */ void q(xa7 xa7Var, qa7 qa7Var, int i, int i2, int i3, float f, FloatBuffer floatBuffer, int i4, int i5, int i6, Object obj) {
        xa7Var.p(qa7Var, i, i2, i3, f, (i6 & 32) != 0 ? qa7Var.getUvBuffer() : floatBuffer, (i6 & 64) != 0 ? qa7Var.getOutWidth() : i4, (i6 & 128) != 0 ? qa7Var.getOutHeight() : i5);
    }

    public static /* synthetic */ void z(xa7 xa7Var, qa7 qa7Var, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        xa7Var.y(qa7Var, i, i2);
    }

    public final void A(qa7 state, int program, int slotMaskTexId) {
        GLES20.glUseProgram(program);
        f(state, program, slotMaskTexId);
        i(state, program);
        e(state, program);
        B(state, program);
    }

    public final void B(qa7 state, int program) {
        D(state, program, state.getUvBuffer());
    }

    public final void C(qa7 state, int program) {
        D(state, program, state.getUvBuffer());
    }

    public final void D(qa7 state, int program, FloatBuffer uvBuffer) {
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(program, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(program, "aTexCoord");
        state.getVertexBuffer().position(0);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) state.getVertexBuffer());
        uvBuffer.position(0);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 0, (Buffer) uvBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
    }

    public final void E(@NotNull qa7 state, int program) {
        Intrinsics.checkNotNullParameter(state, "state");
        GLES20.glBindFramebuffer(36160, state.getFboId());
        GLES20.glViewport(0, 0, state.getOutWidth(), state.getOutHeight());
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glUseProgram(program);
        h(this, state, program, null, 4, null);
        e(state, program);
        C(state, program);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public final void F(@NotNull qa7 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ExportSplitPrograms.ToneMapProgramHandles toneMap = state.getPrograms().getToneMap();
        if (toneMap == null) {
            return;
        }
        GLES20.glBindFramebuffer(36160, state.getFboId());
        GLES20.glViewport(0, 0, state.getOutWidth(), state.getOutHeight());
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glUseProgram(toneMap.getProgram());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, state.getSourceTexId());
        GLES20.glUniform1i(toneMap.getTexture(), 0);
        if (toneMap.getTexMatrix() >= 0) {
            GLES20.glUniformMatrix4fv(toneMap.getTexMatrix(), 1, false, state.getTexMatrix(), 0);
        }
        if (toneMap.getVisible() >= 0) {
            GLES20.glUniform2f(toneMap.getVisible(), state.getVisibleWidth(), state.getVisibleHeight());
        }
        if (toneMap.getPan() >= 0) {
            GLES20.glUniform2f(toneMap.getPan(), state.getPanX(), state.getPanY());
        }
        if (toneMap.getRotation() >= 0) {
            GLES20.glUniform1i(toneMap.getRotation(), state.getRotationDegrees());
        }
        if (toneMap.getColorTransfer() >= 0) {
            GLES20.glUniform1i(toneMap.getColorTransfer(), state.getShaderColorTransfer());
        }
        if (toneMap.getMinDisplay() >= 0) {
            GLES20.glUniform1f(toneMap.getMinDisplay(), state.getMinDisplayLuminance());
        }
        if (toneMap.getMaxDisplay() >= 0) {
            GLES20.glUniform1f(toneMap.getMaxDisplay(), state.getMaxDisplayLuminance());
        }
        if (toneMap.getHdrPeak() >= 0) {
            GLES20.glUniform1f(toneMap.getHdrPeak(), state.getHdrPeakLuminance());
        }
        if (toneMap.getExposureGain() >= 0) {
            GLES20.glUniform1f(toneMap.getExposureGain(), state.getToneMapExposureGainValue());
        }
        state.getVertexBuffer().position(0);
        GLES20.glEnableVertexAttribArray(toneMap.getPosition());
        GLES20.glVertexAttribPointer(toneMap.getPosition(), 2, 5126, false, 0, (Buffer) state.getVertexBuffer());
        state.getUvBuffer().position(0);
        GLES20.glEnableVertexAttribArray(toneMap.getTexCoord());
        GLES20.glVertexAttribPointer(toneMap.getTexCoord(), 2, 5126, false, 0, (Buffer) state.getUvBuffer());
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(toneMap.getPosition());
        GLES20.glDisableVertexAttribArray(toneMap.getTexCoord());
        GLES20.glBindFramebuffer(36160, 0);
    }

    public final void G() {
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
    }

    public final void H() {
        GLES20.glBindFramebuffer(36160, 0);
    }

    public final int I(qa7 state) {
        int shaderColorTransfer = state.getShaderColorTransfer();
        return (shaderColorTransfer == 6 || shaderColorTransfer == 7) ? shaderColorTransfer : state.getColorTransfer();
    }

    public final void a(@NotNull qa7 state, int sourceTexId, int destFboId, int shapeMode, float cornerRadiusPx) {
        Intrinsics.checkNotNullParameter(state, "state");
        GLES20.glBindFramebuffer(36160, destFboId);
        GLES20.glViewport(0, 0, state.getOutWidth(), state.getOutHeight());
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        q(this, state, sourceTexId, state.getPrograms().getPresentationShapeBlitProgram(), shapeMode, cornerRadiusPx, null, state.getOutWidth(), state.getOutHeight(), 32, null);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public final void b(@NotNull qa7 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        GLES20.glBindFramebuffer(36160, state.getFboId());
        GLES20.glViewport(0, 0, state.getOutWidth(), state.getOutHeight());
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
    }

    public final void c(@NotNull qa7 state, int sourceTexId, int srcWidth, int srcHeight, int destFboId, int destWidth, int destHeight) {
        Intrinsics.checkNotNullParameter(state, "state");
        int bicubicDownsampleProgram = state.getPrograms().getBicubicDownsampleProgram();
        if (bicubicDownsampleProgram == 0) {
            throw new IllegalArgumentException("bicubicDownsampleProgram not linked");
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(destWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(destHeight, 1);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(srcWidth, 1);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(srcHeight, 1);
        GLES20.glBindFramebuffer(36160, destFboId);
        GLES20.glViewport(0, 0, iCoerceAtLeast, iCoerceAtLeast2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glUseProgram(bicubicDownsampleProgram);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(bicubicDownsampleProgram, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(bicubicDownsampleProgram, "aTexCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(bicubicDownsampleProgram, "uTexture");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(bicubicDownsampleProgram, "uTexelSize");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, sourceTexId);
        GLES20.glTexParameteri(3553, 10241, 9728);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9728);
        GLES20.glUniform1i(iGlGetUniformLocation, 0);
        if (iGlGetUniformLocation2 >= 0) {
            GLES20.glUniform2f(iGlGetUniformLocation2, 1.0f / iCoerceAtLeast3, 1.0f / iCoerceAtLeast4);
        }
        FloatBuffer encoderBlitUvBuffer = state.getEncoderBlitUvBuffer();
        state.getVertexBuffer().position(0);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) state.getVertexBuffer());
        encoderBlitUvBuffer.position(0);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 0, (Buffer) encoderBlitUvBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public final void d(qa7 state, int program) {
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(program, "uMinDisplayLuminance");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(program, "uMaxDisplayLuminance");
        int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(program, "uHdrPeakLuminance");
        int iGlGetUniformLocation4 = GLES20.glGetUniformLocation(program, "uExposureGain");
        if (iGlGetUniformLocation >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation, state.getMinDisplayLuminance());
        }
        if (iGlGetUniformLocation2 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation2, state.getMaxDisplayLuminance());
        }
        if (iGlGetUniformLocation3 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation3, state.getHdrPeakLuminance());
        }
        if (iGlGetUniformLocation4 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation4, state.getToneMapExposureGainValue());
        }
    }

    public final void e(qa7 state, int program) {
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(program, "uThreshold");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(program, "uSoftness");
        if (iGlGetUniformLocation >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation, state.getMaskThreshold());
        }
        if (iGlGetUniformLocation2 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation2, state.getMaskSoftness());
        }
        int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(program, "uContentTexel");
        if (iGlGetUniformLocation3 >= 0) {
            Pair<Float, Float> pairG = VideoOrientation.a.g(state.getSourceVideoWidth(), state.getSourceVideoHeight(), state.getRotationDegrees(), state.getRotationDegrees());
            GLES20.glUniform2f(iGlGetUniformLocation3, pairG.component1().floatValue(), pairG.component2().floatValue());
        }
    }

    public final void f(qa7 state, int program, int slotMaskTexId) {
        h(this, state, program, null, 4, null);
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(program, "uSlotMask");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(program, "uSlotMaskMode");
        int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(program, "uSlotFgMask");
        int iGlGetUniformLocation4 = GLES20.glGetUniformLocation(program, "uSlotFgMaskMode");
        ExportMaskedSlotSamplerPlan exportMaskedSlotSamplerPlanA = pa7.a(slotMaskTexId, state.getBgSlotMaskTexId(), state.getFgSlotMaskTexId(), state.getPlaceholderMaskTexId(), state.getUserMaskEffectEnabled(), state.getCutoutEnabled(), state.getDepthEffectEnabled(), state.getOutlineSlotBaseBeforeDepth(), state.getStaticBgPortraitVideoHybrid(), iGlGetUniformLocation3 >= 0, state.getForceSlotBgMaskOnly());
        m(33985, iGlGetUniformLocation, exportMaskedSlotSamplerPlanA.getSlotMaskBindTexId());
        if (iGlGetUniformLocation2 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation2, exportMaskedSlotSamplerPlanA.getSlotMaskModeOn() ? 1.0f : 0.0f);
        }
        if (iGlGetUniformLocation3 >= 0) {
            m(33986, iGlGetUniformLocation3, exportMaskedSlotSamplerPlanA.getFgMaskBindTexId());
            if (iGlGetUniformLocation4 >= 0) {
                GLES20.glUniform1f(iGlGetUniformLocation4, exportMaskedSlotSamplerPlanA.getFgMaskModeOn() ? 1.0f : 0.0f);
            }
        }
        int iGlGetUniformLocation5 = GLES20.glGetUniformLocation(program, "uGreenCutout");
        if (iGlGetUniformLocation5 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation5, state.getCutoutEnabled() ? 1.0f : 0.0f);
        }
        int iGlGetUniformLocation6 = GLES20.glGetUniformLocation(program, "uCutoutColor");
        if (iGlGetUniformLocation6 >= 0) {
            GLES20.glUniform3f(iGlGetUniformLocation6, state.getCutoutColorRgb()[0], state.getCutoutColorRgb()[1], state.getCutoutColorRgb()[2]);
        }
        int iGlGetUniformLocation7 = GLES20.glGetUniformLocation(program, "uSplitHalfMode");
        if (iGlGetUniformLocation7 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation7, state.getSplitHalfMode() ? 1.0f : 0.0f);
        }
        int iGlGetUniformLocation8 = GLES20.glGetUniformLocation(program, "uSkipSlotOutside");
        if (iGlGetUniformLocation8 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation8, state.getSkipSlotOutsidePreview() ? 1.0f : 0.0f);
        }
    }

    public final void g(qa7 state, int program, Integer colorTransferOverride) {
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(program, "uTexture");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(program, "uTexMatrix");
        int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(program, "uVisible");
        int iGlGetUniformLocation4 = GLES20.glGetUniformLocation(program, "uPan");
        int iGlGetUniformLocation5 = GLES20.glGetUniformLocation(program, "uRotation");
        int iGlGetUniformLocation6 = GLES20.glGetUniformLocation(program, "uColorTransfer");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, state.getSourceTexId());
        GLES20.glUniform1i(iGlGetUniformLocation, 0);
        if (iGlGetUniformLocation2 >= 0) {
            GLES20.glUniformMatrix4fv(iGlGetUniformLocation2, 1, false, state.getTexMatrix(), 0);
        }
        if (iGlGetUniformLocation3 >= 0) {
            GLES20.glUniform2f(iGlGetUniformLocation3, state.getVisibleWidth(), state.getVisibleHeight());
        }
        if (iGlGetUniformLocation4 >= 0) {
            GLES20.glUniform2f(iGlGetUniformLocation4, state.getPanX(), state.getPanY());
        }
        if (iGlGetUniformLocation5 >= 0) {
            GLES20.glUniform1i(iGlGetUniformLocation5, state.getRotationDegrees());
        }
        if (iGlGetUniformLocation6 >= 0) {
            GLES20.glUniform1i(iGlGetUniformLocation6, colorTransferOverride != null ? colorTransferOverride.intValue() : I(state));
        }
        d(state, program);
        int iGlGetUniformLocation7 = GLES20.glGetUniformLocation(program, "uSplitHalfMode");
        if (iGlGetUniformLocation7 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation7, state.getSplitHalfMode() ? 1.0f : 0.0f);
        }
    }

    public final void i(qa7 state, int program) {
        int iGlGetUniformLocation;
        if (state.getOutlineEffectEnabled() && (iGlGetUniformLocation = GLES20.glGetUniformLocation(program, "uThreshold")) >= 0) {
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(program, "uSoftness");
            int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(program, "uMorphRadiusDisplay");
            int iGlGetUniformLocation4 = GLES20.glGetUniformLocation(program, "uMorphSign");
            int iGlGetUniformLocation5 = GLES20.glGetUniformLocation(program, "uOutlineColor");
            OutlineMaskParams outlineParams = state.getOutlineParams();
            GLES20.glUniform1f(iGlGetUniformLocation, outlineParams.getThreshold());
            GLES20.glUniform1f(iGlGetUniformLocation2, outlineParams.getSoftness());
            float fCoerceAtLeast = RangesKt.coerceAtLeast(state.getOutWidth(), 1);
            float fCoerceAtLeast2 = RangesKt.coerceAtLeast(state.getOutHeight(), 1);
            float fE = outlineParams.e();
            float f = outlineParams.f();
            GLES20.glUniform2f(iGlGetUniformLocation3, fE / fCoerceAtLeast, fE / fCoerceAtLeast2);
            GLES20.glUniform1f(iGlGetUniformLocation4, f);
            GLES20.glUniform4f(iGlGetUniformLocation5, ((outlineParams.getColorArgb() >>> 16) & 255) / 255.0f, ((outlineParams.getColorArgb() >>> 8) & 255) / 255.0f, (outlineParams.getColorArgb() & 255) / 255.0f, ((outlineParams.getColorArgb() >>> 24) & 255) / 255.0f);
        }
    }

    public final void j(int program, float alpha) {
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(program, "uAlpha");
        if (iGlGetUniformLocation >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation, alpha);
        }
    }

    public final void k(int program, boolean enabled) {
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(program, "uOpaqueInsideSlotMask");
        if (iGlGetUniformLocation >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation, enabled ? 1.0f : 0.0f);
        }
    }

    public final void l(int program, boolean straightRgb) {
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(program, "uStraightSource");
        if (iGlGetUniformLocation >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation, straightRgb ? 1.0f : 0.0f);
        }
    }

    public final void m(int unit, int uniformHandle, int bindTexId) {
        if (uniformHandle < 0 || bindTexId == 0) {
            return;
        }
        GLES20.glActiveTexture(unit);
        GLES20.glBindTexture(3553, bindTexId);
        GLES20.glUniform1i(uniformHandle, unit - 33984);
        GLES20.glActiveTexture(33984);
    }

    public final void n(@NotNull qa7 state, int textureId, boolean fromShapeFbo, boolean fboOrientedForDirectReadback, int viewportWidth, int viewportHeight) {
        Intrinsics.checkNotNullParameter(state, "state");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(viewportWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(viewportHeight, 1);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, iCoerceAtLeast, iCoerceAtLeast2);
        p(state, textureId, state.getPrograms().getOverlayBlitProgram(), 0, 0.0f, fromShapeFbo ? state.getUvBuffer() : state.getEncoderBlitUvBuffer(), iCoerceAtLeast, iCoerceAtLeast2);
    }

    public final void p(qa7 state, int textureId, int program, int shapeMode, float cornerRadiusPx, FloatBuffer uvBuffer, int viewWidth, int viewHeight) {
        GLES20.glUseProgram(program);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(program, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(program, "aTexCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(program, "uTexture");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(program, "uShapeMode");
        int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(program, "uCornerRadiusPx");
        int iGlGetUniformLocation4 = GLES20.glGetUniformLocation(program, "uViewSize");
        j(program, 1.0f);
        l(program, false);
        k(program, false);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, textureId);
        GLES20.glUniform1i(iGlGetUniformLocation, 0);
        if (iGlGetUniformLocation2 >= 0) {
            GLES20.glUniform1i(iGlGetUniformLocation2, shapeMode);
        }
        if (iGlGetUniformLocation3 >= 0) {
            GLES20.glUniform1f(iGlGetUniformLocation3, cornerRadiusPx);
        }
        if (iGlGetUniformLocation4 >= 0) {
            GLES20.glUniform2f(iGlGetUniformLocation4, RangesKt.coerceAtLeast(viewWidth, 1), RangesKt.coerceAtLeast(viewHeight, 1));
        }
        state.getVertexBuffer().position(0);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) state.getVertexBuffer());
        uvBuffer.position(0);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 0, (Buffer) uvBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glBindTexture(3553, 0);
    }

    public final void r(@NotNull qa7 state, int sourceTexId, int srcWidth, int srcHeight, int destFboId, int destWidth, int destHeight) {
        Intrinsics.checkNotNullParameter(state, "state");
        int box2xDownsampleProgram = state.getPrograms().getBox2xDownsampleProgram();
        if (box2xDownsampleProgram == 0) {
            throw new IllegalArgumentException("box2xDownsampleProgram not linked");
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(destWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(destHeight, 1);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(srcWidth, 1);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(srcHeight, 1);
        GLES20.glBindFramebuffer(36160, destFboId);
        GLES20.glViewport(0, 0, iCoerceAtLeast, iCoerceAtLeast2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glUseProgram(box2xDownsampleProgram);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(box2xDownsampleProgram, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(box2xDownsampleProgram, "aTexCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(box2xDownsampleProgram, "uTexture");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(box2xDownsampleProgram, "uTexelSize");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, sourceTexId);
        GLES20.glTexParameteri(3553, 10241, 9728);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9728);
        GLES20.glUniform1i(iGlGetUniformLocation, 0);
        if (iGlGetUniformLocation2 >= 0) {
            GLES20.glUniform2f(iGlGetUniformLocation2, 1.0f / iCoerceAtLeast3, 1.0f / iCoerceAtLeast4);
        }
        FloatBuffer encoderBlitUvBuffer = state.getEncoderBlitUvBuffer();
        state.getVertexBuffer().position(0);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) state.getVertexBuffer());
        encoderBlitUvBuffer.position(0);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 0, (Buffer) encoderBlitUvBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public final void s(@NotNull qa7 state, int sourceTexId, int destFboId, int destWidth, int destHeight) {
        Intrinsics.checkNotNullParameter(state, "state");
        int iCoerceAtLeast = RangesKt.coerceAtLeast(destWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(destHeight, 1);
        GLES20.glBindFramebuffer(36160, destFboId);
        GLES20.glViewport(0, 0, iCoerceAtLeast, iCoerceAtLeast2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glBindTexture(3553, sourceTexId);
        GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glBindTexture(3553, 0);
        p(state, sourceTexId, state.getPrograms().getOverlayBlitProgram(), 0, 0.0f, state.getEncoderBlitUvBuffer(), iCoerceAtLeast, iCoerceAtLeast2);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public final void t(@NotNull qa7 state, int program, int fboId, int width, int height) {
        Intrinsics.checkNotNullParameter(state, "state");
        GLES20.glBindFramebuffer(36160, fboId);
        GLES20.glViewport(0, 0, width, height);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glUseProgram(program);
        h(this, state, program, null, 4, null);
        e(state, program);
        C(state, program);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public final void u(qa7 state, Bitmap bitmap, int[] overlayTexIdHolder) {
        int i = overlayTexIdHolder[0];
        if (i == 0) {
            GLES20.glGenTextures(1, overlayTexIdHolder, 0);
            i = overlayTexIdHolder[0];
            GLES20.glBindTexture(3553, i);
            GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
            GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9728);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
        } else {
            GLES20.glBindTexture(3553, i);
        }
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        GLES20.glUseProgram(state.getPrograms().getOverlayBlitProgram());
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(state.getPrograms().getOverlayBlitProgram(), "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(state.getPrograms().getOverlayBlitProgram(), "aTexCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(state.getPrograms().getOverlayBlitProgram(), "uTexture");
        j(state.getPrograms().getOverlayBlitProgram(), 1.0f);
        l(state.getPrograms().getOverlayBlitProgram(), false);
        k(state.getPrograms().getOverlayBlitProgram(), false);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i);
        GLES20.glUniform1i(iGlGetUniformLocation, 0);
        state.getVertexBuffer().position(0);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) state.getVertexBuffer());
        state.getUvBuffer().position(0);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 0, (Buffer) state.getUvBuffer());
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glBindTexture(3553, 0);
        GLES20.glDisable(3042);
    }

    public final void v(@NotNull qa7 state, @NotNull Bitmap bitmap, @NotNull int[] overlayTexIdHolder) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(overlayTexIdHolder, "overlayTexIdHolder");
        GLES20.glBindFramebuffer(36160, state.getFboId());
        GLES20.glViewport(0, 0, state.getOutWidth(), state.getOutHeight());
        u(state, bitmap, overlayTexIdHolder);
    }

    public final void w(@NotNull qa7 state, int texId, @NotNull FloatBuffer quad, float alpha, boolean straightRgb, boolean opaqueInsideSlotMask) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(quad, "quad");
        if (texId == 0) {
            return;
        }
        GLES20.glBindFramebuffer(36160, state.getFboId());
        GLES20.glViewport(0, 0, state.getOutWidth(), state.getOutHeight());
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        int overlayBlitProgram = state.getPrograms().getOverlayBlitProgram();
        GLES20.glUseProgram(overlayBlitProgram);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(overlayBlitProgram, "aPosition");
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(overlayBlitProgram, "aTexCoord");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(overlayBlitProgram, "uTexture");
        j(overlayBlitProgram, alpha);
        l(overlayBlitProgram, straightRgb);
        k(overlayBlitProgram, opaqueInsideSlotMask);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, texId);
        GLES20.glUniform1i(iGlGetUniformLocation, 0);
        quad.position(0);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 2, 5126, false, 0, (Buffer) quad);
        state.getUvBuffer().position(0);
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 0, (Buffer) state.getUvBuffer());
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glBindTexture(3553, 0);
        GLES20.glDisable(3042);
    }

    public final void x(@NotNull qa7 state, int sourceTexId, int destFboId, @NotNull ExportSplitPrograms.ToneMap2dProgramHandles tm) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(tm, "tm");
        GLES20.glBindFramebuffer(36160, destFboId);
        GLES20.glViewport(0, 0, state.getOutWidth(), state.getOutHeight());
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glUseProgram(tm.getProgram());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, sourceTexId);
        GLES20.glUniform1i(tm.getTexture(), 0);
        if (tm.getColorTransfer() >= 0) {
            GLES20.glUniform1i(tm.getColorTransfer(), state.getShaderColorTransfer());
        }
        if (tm.getMinDisplay() >= 0) {
            GLES20.glUniform1f(tm.getMinDisplay(), state.getMinDisplayLuminance());
        }
        if (tm.getMaxDisplay() >= 0) {
            GLES20.glUniform1f(tm.getMaxDisplay(), state.getMaxDisplayLuminance());
        }
        if (tm.getHdrPeak() >= 0) {
            GLES20.glUniform1f(tm.getHdrPeak(), state.getHdrPeakLuminance());
        }
        if (tm.getExposureGain() >= 0) {
            GLES20.glUniform1f(tm.getExposureGain(), state.getToneMapExposureGainValue());
        }
        if (tm.getShapeMode() >= 0) {
            GLES20.glUniform1i(tm.getShapeMode(), 0);
        }
        if (tm.getCornerRadius() >= 0) {
            GLES20.glUniform1f(tm.getCornerRadius(), 0.0f);
        }
        if (tm.getViewSize() >= 0) {
            GLES20.glUniform2f(tm.getViewSize(), state.getOutWidth(), state.getOutHeight());
        }
        state.getVertexBuffer().position(0);
        GLES20.glEnableVertexAttribArray(tm.getPosition());
        GLES20.glVertexAttribPointer(tm.getPosition(), 2, 5126, false, 0, (Buffer) state.getVertexBuffer());
        state.getEncoderBlitUvBuffer().position(0);
        GLES20.glEnableVertexAttribArray(tm.getTexCoord());
        GLES20.glVertexAttribPointer(tm.getTexCoord(), 2, 5126, false, 0, (Buffer) state.getEncoderBlitUvBuffer());
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(tm.getPosition());
        GLES20.glDisableVertexAttribArray(tm.getTexCoord());
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public final void y(@NotNull qa7 state, int program, int slotMaskTexId) {
        Intrinsics.checkNotNullParameter(state, "state");
        A(state, program, slotMaskTexId);
    }
}
