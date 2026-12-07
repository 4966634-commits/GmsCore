package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import androidx.constraintlayout.motion.widget.Key;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.band.cities.CityBean;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\bÀ\u0002\u0018\u00002\u00020\u0001:\u00015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJª\u0002\u00103\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2K\u0010.\u001aG\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(+\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b)\u0012\b\b*\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u000b0(2\b\b\u0002\u0010/\u001a\u00020 2\b\b\u0002\u00100\u001a\u00020\u00102\b\b\u0002\u00101\u001a\u00020\u000e2\b\b\u0002\u00102\u001a\u00020\u000e¢\u0006\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/xl6;", "", "<init>", "()V", "", "g", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/xl6$a;", "b", "()Lcom/oplus/aiunit/vision/xl6$a;", "handles", "", "c", "(Lcom/oplus/aiunit/vision/xl6$a;)V", "", "videoTextureId", "", "texMatrix", "Lcom/oplus/aiunit/vision/dxd;", Constants.EXTRA_PARAMS, "", "visibleWidth", "visibleHeight", "panX", "panY", "rotationDegrees", "portraitCenterX", "portraitCenterY", "portraitScaleX", "portraitScaleY", "slotMaskTextureId", "slotBgMaskTextureId", "", "slotMaskModeOn", "slotBgMaskModeOn", "viewWidthPx", "viewHeightPx", "Ljava/nio/FloatBuffer;", "vertexBuffer", "uvBuffer", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "textureUnit", "samplerHandle", "maskTextureId", "bindSlotMaskSampler", "ringActive", "ringBBounds", "contentWidthPx", "contentHeightPx", "d", "(Lcom/oplus/aiunit/vision/xl6$a;I[FLcom/oplus/aiunit/vision/dxd;FFFFIFFFFIIZZIILjava/nio/FloatBuffer;Ljava/nio/FloatBuffer;Lkotlin/jvm/functions/Function3;Z[FII)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class xl6 {

    @NotNull
    public static final xl6 a = new xl6();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b+\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b-\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b.\u0010\u001eR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b/\u0010\u001eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b1\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010$\u001a\u0004\b,\u0010\u001eR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010$\u001a\u0004\b3\u0010\u001eR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010$\u001a\u0004\b#\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010$\u001a\u0004\b4\u0010\u001eR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010$\u001a\u0004\b7\u0010\u001eR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010$\u001a\u0004\b5\u0010\u001eR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u0010$\u001a\u0004\b8\u0010\u001eR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b6\u0010\u001eR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b(\u0010\u001eR\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010$\u001a\u0004\b*\u0010\u001eR\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b&\u0010\u001eR\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b0\u0010\u001eR\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010$\u001a\u0004\b2\u0010\u001e¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/xl6$a;", "", "", "program", CityBean.POS, "uv", "tex", "texMatrix", "threshold", "softness", "visible", "pan", Key.ROTATION, TtmlNode.CENTER, "scale", "slotMask", "slotBgMask", "slotMaskMode", "slotBgMaskMode", "morphRadius", "morphSign", "color", "ringActive", "ringBBounds", "<init>", "(IIIIIIIIIIIIIIIIIIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "g", "b", "f", "c", "t", "d", "q", "e", "r", CmcdData.STREAMING_FORMAT_SS, TtmlNode.TAG_P, CmcdData.STREAMING_FORMAT_HLS, "u", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "k", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.xl6$a, reason: from toString */
    public static final /* data */ class Handles {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int program;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int pos;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int uv;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int tex;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int texMatrix;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int threshold;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int softness;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final int visible;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final int pan;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final int rotation;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final int center;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final int scale;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final int slotMask;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final int slotBgMask;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        public final int slotMaskMode;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        public final int slotBgMaskMode;

        /* renamed from: q, reason: from kotlin metadata and from toString */
        public final int morphRadius;

        /* renamed from: r, reason: from kotlin metadata and from toString */
        public final int morphSign;

        /* renamed from: s, reason: from kotlin metadata and from toString */
        public final int color;

        /* renamed from: t, reason: from kotlin metadata and from toString */
        public final int ringActive;

        /* renamed from: u, reason: from kotlin metadata and from toString */
        public final int ringBBounds;

        public Handles(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21) {
            this.program = i;
            this.pos = i2;
            this.uv = i3;
            this.tex = i4;
            this.texMatrix = i5;
            this.threshold = i6;
            this.softness = i7;
            this.visible = i8;
            this.pan = i9;
            this.rotation = i10;
            this.center = i11;
            this.scale = i12;
            this.slotMask = i13;
            this.slotBgMask = i14;
            this.slotMaskMode = i15;
            this.slotBgMaskMode = i16;
            this.morphRadius = i17;
            this.morphSign = i18;
            this.color = i19;
            this.ringActive = i20;
            this.ringBBounds = i21;
        }

        /* renamed from: a, reason: from getter */
        public final int getCenter() {
            return this.center;
        }

        /* renamed from: b, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        /* renamed from: c, reason: from getter */
        public final int getMorphRadius() {
            return this.morphRadius;
        }

        /* renamed from: d, reason: from getter */
        public final int getMorphSign() {
            return this.morphSign;
        }

        /* renamed from: e, reason: from getter */
        public final int getPan() {
            return this.pan;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Handles)) {
                return false;
            }
            Handles handles = (Handles) other;
            return this.program == handles.program && this.pos == handles.pos && this.uv == handles.uv && this.tex == handles.tex && this.texMatrix == handles.texMatrix && this.threshold == handles.threshold && this.softness == handles.softness && this.visible == handles.visible && this.pan == handles.pan && this.rotation == handles.rotation && this.center == handles.center && this.scale == handles.scale && this.slotMask == handles.slotMask && this.slotBgMask == handles.slotBgMask && this.slotMaskMode == handles.slotMaskMode && this.slotBgMaskMode == handles.slotBgMaskMode && this.morphRadius == handles.morphRadius && this.morphSign == handles.morphSign && this.color == handles.color && this.ringActive == handles.ringActive && this.ringBBounds == handles.ringBBounds;
        }

        /* renamed from: f, reason: from getter */
        public final int getPos() {
            return this.pos;
        }

        /* renamed from: g, reason: from getter */
        public final int getProgram() {
            return this.program;
        }

        /* renamed from: h, reason: from getter */
        public final int getRingActive() {
            return this.ringActive;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((((((((((Integer.hashCode(this.program) * 31) + Integer.hashCode(this.pos)) * 31) + Integer.hashCode(this.uv)) * 31) + Integer.hashCode(this.tex)) * 31) + Integer.hashCode(this.texMatrix)) * 31) + Integer.hashCode(this.threshold)) * 31) + Integer.hashCode(this.softness)) * 31) + Integer.hashCode(this.visible)) * 31) + Integer.hashCode(this.pan)) * 31) + Integer.hashCode(this.rotation)) * 31) + Integer.hashCode(this.center)) * 31) + Integer.hashCode(this.scale)) * 31) + Integer.hashCode(this.slotMask)) * 31) + Integer.hashCode(this.slotBgMask)) * 31) + Integer.hashCode(this.slotMaskMode)) * 31) + Integer.hashCode(this.slotBgMaskMode)) * 31) + Integer.hashCode(this.morphRadius)) * 31) + Integer.hashCode(this.morphSign)) * 31) + Integer.hashCode(this.color)) * 31) + Integer.hashCode(this.ringActive)) * 31) + Integer.hashCode(this.ringBBounds);
        }

        /* renamed from: i, reason: from getter */
        public final int getRingBBounds() {
            return this.ringBBounds;
        }

        /* renamed from: j, reason: from getter */
        public final int getRotation() {
            return this.rotation;
        }

        /* renamed from: k, reason: from getter */
        public final int getScale() {
            return this.scale;
        }

        /* renamed from: l, reason: from getter */
        public final int getSlotBgMask() {
            return this.slotBgMask;
        }

        /* renamed from: m, reason: from getter */
        public final int getSlotBgMaskMode() {
            return this.slotBgMaskMode;
        }

        /* renamed from: n, reason: from getter */
        public final int getSlotMask() {
            return this.slotMask;
        }

        /* renamed from: o, reason: from getter */
        public final int getSlotMaskMode() {
            return this.slotMaskMode;
        }

        /* renamed from: p, reason: from getter */
        public final int getSoftness() {
            return this.softness;
        }

        /* renamed from: q, reason: from getter */
        public final int getTex() {
            return this.tex;
        }

        /* renamed from: r, reason: from getter */
        public final int getTexMatrix() {
            return this.texMatrix;
        }

        /* renamed from: s, reason: from getter */
        public final int getThreshold() {
            return this.threshold;
        }

        /* renamed from: t, reason: from getter */
        public final int getUv() {
            return this.uv;
        }

        @NotNull
        public String toString() {
            return "Handles(program=" + this.program + ", pos=" + this.pos + ", uv=" + this.uv + ", tex=" + this.tex + ", texMatrix=" + this.texMatrix + ", threshold=" + this.threshold + ", softness=" + this.softness + ", visible=" + this.visible + ", pan=" + this.pan + ", rotation=" + this.rotation + ", center=" + this.center + ", scale=" + this.scale + ", slotMask=" + this.slotMask + ", slotBgMask=" + this.slotBgMask + ", slotMaskMode=" + this.slotMaskMode + ", slotBgMaskMode=" + this.slotBgMaskMode + ", morphRadius=" + this.morphRadius + ", morphSign=" + this.morphSign + ", color=" + this.color + ", ringActive=" + this.ringActive + ", ringBBounds=" + this.ringBBounds + ")";
        }

        /* renamed from: u, reason: from getter */
        public final int getVisible() {
            return this.visible;
        }
    }

    public static final Unit f(Handles handles, float[] fArr, OutlineMaskParams outlineMaskParams, float f, float f2, float f3, float f4, int i, float f5, float f6, float f7, float f8, boolean z, boolean z2, int i2, int i3, boolean z3, float[] fArr2, FloatBuffer floatBuffer, FloatBuffer floatBuffer2) {
        GLES20.glUniform1i(handles.getTex(), 0);
        GLES20.glUniformMatrix4fv(handles.getTexMatrix(), 1, false, fArr, 0);
        GLES20.glUniform1f(handles.getThreshold(), outlineMaskParams.getThreshold());
        GLES20.glUniform1f(handles.getSoftness(), outlineMaskParams.getSoftness());
        GLES20.glUniform2f(handles.getVisible(), f, f2);
        GLES20.glUniform2f(handles.getPan(), f3, f4);
        GLES20.glUniform1i(handles.getRotation(), i);
        GLES20.glUniform2f(handles.getCenter(), f5, f6);
        GLES20.glUniform2f(handles.getScale(), f7, f8);
        GLES20.glUniform1f(handles.getSlotMaskMode(), z ? 1.0f : 0.0f);
        GLES20.glUniform1f(handles.getSlotBgMaskMode(), z2 ? 1.0f : 0.0f);
        float fMax = Math.max(i2, 1);
        float fMax2 = Math.max(i3, 1);
        float fMax3 = Math.max(outlineMaskParams.e(), 8.0f);
        GLES20.glUniform2f(handles.getMorphRadius(), fMax3 / fMax, fMax3 / fMax2);
        GLES20.glUniform1f(handles.getMorphSign(), 1.0f);
        GLES20.glUniform4f(handles.getColor(), ((outlineMaskParams.getColorArgb() >>> 16) & 255) / 255.0f, ((outlineMaskParams.getColorArgb() >>> 8) & 255) / 255.0f, (outlineMaskParams.getColorArgb() & 255) / 255.0f, ((outlineMaskParams.getColorArgb() >>> 24) & 255) / 255.0f);
        GLES20.glUniform1i(handles.getRingActive(), z3 ? 1 : 0);
        if (z3) {
            GLES20.glUniform4f(handles.getRingBBounds(), fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
        }
        if (handles.getPos() >= 0) {
            floatBuffer.position(0);
            GLES20.glEnableVertexAttribArray(handles.getPos());
            GLES20.glVertexAttribPointer(handles.getPos(), 2, 5126, false, 0, (Buffer) floatBuffer);
        }
        if (handles.getUv() >= 0) {
            floatBuffer2.position(0);
            GLES20.glEnableVertexAttribArray(handles.getUv());
            GLES20.glVertexAttribPointer(handles.getUv(), 2, 5126, false, 0, (Buffer) floatBuffer2);
        }
        GLES20.glDrawArrays(5, 0, 4);
        if (handles.getPos() >= 0) {
            GLES20.glDisableVertexAttribArray(handles.getPos());
        }
        if (handles.getUv() >= 0) {
            GLES20.glDisableVertexAttribArray(handles.getUv());
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final Handles b() {
        int iF = wm5.a.f("\n            attribute vec4 aPosition;\n            uniform vec2 uCenter;\n            uniform vec2 uScale;\n            varying vec2 vDisplayCoord;\n            void main() {\n                vec2 transformed = aPosition.xy * uScale + uCenter;\n                gl_Position = vec4(transformed, 0.0, 1.0);\n                // slot 蒙版与预览坑位同系，须随景深顶点变换映射到屏幕 0..1\n                vDisplayCoord = vec2(\n                    transformed.x * 0.5 + 0.5,\n                    1.0 - (transformed.y * 0.5 + 0.5)\n                );\n            }\n        ", g(), "OUTLINE");
        return new Handles(iF, GLES20.glGetAttribLocation(iF, "aPosition"), GLES20.glGetAttribLocation(iF, "aTexCoord"), GLES20.glGetUniformLocation(iF, "uTexture"), GLES20.glGetUniformLocation(iF, "uTexMatrix"), GLES20.glGetUniformLocation(iF, "uThreshold"), GLES20.glGetUniformLocation(iF, "uSoftness"), GLES20.glGetUniformLocation(iF, "uVisible"), GLES20.glGetUniformLocation(iF, "uPan"), GLES20.glGetUniformLocation(iF, "uRotation"), GLES20.glGetUniformLocation(iF, "uCenter"), GLES20.glGetUniformLocation(iF, "uScale"), GLES20.glGetUniformLocation(iF, "uSlotMask"), GLES20.glGetUniformLocation(iF, "uSlotBgMask"), GLES20.glGetUniformLocation(iF, "uSlotMaskMode"), GLES20.glGetUniformLocation(iF, "uSlotBgMaskMode"), GLES20.glGetUniformLocation(iF, "uMorphRadiusDisplay"), GLES20.glGetUniformLocation(iF, "uMorphSign"), GLES20.glGetUniformLocation(iF, "uColor"), GLES20.glGetUniformLocation(iF, "uRingActive"), GLES20.glGetUniformLocation(iF, "uRingBBounds"));
    }

    public final void c(@Nullable Handles handles) {
        if (handles == null || handles.getProgram() == 0) {
            return;
        }
        GLES20.glDeleteProgram(handles.getProgram());
    }

    public final void d(@NotNull final Handles handles, int videoTextureId, @NotNull final float[] texMatrix, @NotNull final OutlineMaskParams params, final float visibleWidth, final float visibleHeight, final float panX, final float panY, final int rotationDegrees, final float portraitCenterX, final float portraitCenterY, final float portraitScaleX, final float portraitScaleY, int slotMaskTextureId, int slotBgMaskTextureId, final boolean slotMaskModeOn, final boolean slotBgMaskModeOn, int viewWidthPx, int viewHeightPx, @NotNull final FloatBuffer vertexBuffer, @NotNull final FloatBuffer uvBuffer, @NotNull Function3<? super Integer, ? super Integer, ? super Integer, Unit> bindSlotMaskSampler, final boolean ringActive, @NotNull final float[] ringBBounds, final int contentWidthPx, final int contentHeightPx) {
        Intrinsics.checkNotNullParameter(handles, "handles");
        Intrinsics.checkNotNullParameter(texMatrix, "texMatrix");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(vertexBuffer, "vertexBuffer");
        Intrinsics.checkNotNullParameter(uvBuffer, "uvBuffer");
        Intrinsics.checkNotNullParameter(bindSlotMaskSampler, "bindSlotMaskSampler");
        Intrinsics.checkNotNullParameter(ringBBounds, "ringBBounds");
        if (handles.getProgram() == 0 || videoTextureId == 0) {
            return;
        }
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        GLES20.glUseProgram(handles.getProgram());
        bindSlotMaskSampler.invoke(33985, Integer.valueOf(handles.getSlotMask()), Integer.valueOf(slotMaskTextureId));
        bindSlotMaskSampler.invoke(33986, Integer.valueOf(handles.getSlotBgMask()), Integer.valueOf(slotBgMaskTextureId));
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, videoTextureId);
        exd.a.b(params.getSoftness(), new Function0() { // from class: com.oplus.aiunit.vision.wl6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return xl6.f(handles, texMatrix, params, visibleWidth, visibleHeight, panX, panY, rotationDegrees, portraitCenterX, portraitCenterY, portraitScaleX, portraitScaleY, slotMaskModeOn, slotBgMaskModeOn, contentWidthPx, contentHeightPx, ringActive, ringBBounds, vertexBuffer, uvBuffer);
            }
        });
        GLES20.glBindTexture(36197, 0);
    }

    @NotNull
    public final String g() {
        return i4c.a.e();
    }
}
