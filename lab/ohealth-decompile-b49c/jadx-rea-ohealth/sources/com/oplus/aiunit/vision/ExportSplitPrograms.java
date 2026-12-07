package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import androidx.constraintlayout.motion.widget.Key;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0080\b\u0018\u0000 92\u00020\u0001:\u0004$'%\"B\u009b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010#\u001a\u0004\b)\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b*\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b,\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b\"\u0010\u001dR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010#\u001a\u0004\b%\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b'\u0010\u001dR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010#\u001a\u0004\b0\u0010\u001dR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b.\u0010\u001dR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010#\u001a\u0004\b/\u0010\u001dR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010#\u001a\u0004\b1\u0010\u001dR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b-\u0010\u001dR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010#\u001a\u0004\b+\u0010\u001dR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010#\u001a\u0004\b2\u0010\u001dR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b6\u00108¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/nb7;", "", "", "bgProgram", "portraitProgram", "normalProgram", "oesRawCopyProgram", "bgSdrProgram", "portraitSdrProgram", "bgMaskedSdrProgram", "bgOutlineSdrProgram", "bgOutlineThenSlotMaskedSdrProgram", "portraitMaskedSdrProgram", "legacyNormalSdrProgram", "normalSdrProgram", "overlayBlitProgram", "box2xDownsampleProgram", "bicubicDownsampleProgram", "presentationShapeBlitProgram", "Lcom/oplus/aiunit/vision/nb7$d;", "toneMap", "Lcom/oplus/aiunit/vision/nb7$c;", "toneMap2d", "<init>", "(IIIIIIIIIIIIIIIILcom/oplus/aiunit/vision/nb7$d;Lcom/oplus/aiunit/vision/nb7$c;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "b", "n", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "k", "e", "f", "o", "g", CmcdData.STREAMING_FORMAT_HLS, "j", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAM_TYPE_LIVE, TtmlNode.TAG_P, "q", "Lcom/oplus/aiunit/vision/nb7$d;", "()Lcom/oplus/aiunit/vision/nb7$d;", "r", "Lcom/oplus/aiunit/vision/nb7$c;", "()Lcom/oplus/aiunit/vision/nb7$c;", CmcdData.STREAMING_FORMAT_SS, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.nb7, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ExportSplitPrograms {

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int bgProgram;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int portraitProgram;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int normalProgram;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int oesRawCopyProgram;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int bgSdrProgram;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int portraitSdrProgram;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int bgMaskedSdrProgram;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int bgOutlineSdrProgram;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final int bgOutlineThenSlotMaskedSdrProgram;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final int portraitMaskedSdrProgram;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final int legacyNormalSdrProgram;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final int normalSdrProgram;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final int overlayBlitProgram;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final int box2xDownsampleProgram;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final int bicubicDownsampleProgram;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final int presentationShapeBlitProgram;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @Nullable
    public final ToneMapProgramHandles toneMap;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @Nullable
    public final ToneMap2dProgramHandles toneMap2d;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/nb7$a;", "", "Lcom/oplus/aiunit/vision/nb7;", "programs", "", "fgSlotMaskTexId", "bgSlotMaskTexId", "", "maxDisplayLuminance", "<init>", "(Lcom/oplus/aiunit/vision/nb7;IIF)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/nb7;", "d", "()Lcom/oplus/aiunit/vision/nb7;", "b", "I", "c", UserInfo.SEX_FEMALE, "()F", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.nb7$a, reason: from toString */
    public static final /* data */ class Bundle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExportSplitPrograms programs;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int fgSlotMaskTexId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int bgSlotMaskTexId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float maxDisplayLuminance;

        public Bundle(@NotNull ExportSplitPrograms programs, int i, int i2, float f) {
            Intrinsics.checkNotNullParameter(programs, "programs");
            this.programs = programs;
            this.fgSlotMaskTexId = i;
            this.bgSlotMaskTexId = i2;
            this.maxDisplayLuminance = f;
        }

        /* renamed from: a, reason: from getter */
        public final int getBgSlotMaskTexId() {
            return this.bgSlotMaskTexId;
        }

        /* renamed from: b, reason: from getter */
        public final int getFgSlotMaskTexId() {
            return this.fgSlotMaskTexId;
        }

        /* renamed from: c, reason: from getter */
        public final float getMaxDisplayLuminance() {
            return this.maxDisplayLuminance;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final ExportSplitPrograms getPrograms() {
            return this.programs;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bundle)) {
                return false;
            }
            Bundle bundle = (Bundle) other;
            return Intrinsics.areEqual(this.programs, bundle.programs) && this.fgSlotMaskTexId == bundle.fgSlotMaskTexId && this.bgSlotMaskTexId == bundle.bgSlotMaskTexId && Float.compare(this.maxDisplayLuminance, bundle.maxDisplayLuminance) == 0;
        }

        public int hashCode() {
            return (((((this.programs.hashCode() * 31) + Integer.hashCode(this.fgSlotMaskTexId)) * 31) + Integer.hashCode(this.bgSlotMaskTexId)) * 31) + Float.hashCode(this.maxDisplayLuminance);
        }

        @NotNull
        public String toString() {
            return "Bundle(programs=" + this.programs + ", fgSlotMaskTexId=" + this.fgSlotMaskTexId + ", bgSlotMaskTexId=" + this.bgSlotMaskTexId + ", maxDisplayLuminance=" + this.maxDisplayLuminance + ")";
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JW\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u00062\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/nb7$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "slotMaskExportEnabled", "outlineProgramsEnabled", "Landroid/graphics/Bitmap;", "slotForegroundMask", "slotBackgroundMask", "userMaskEffectEnabled", "Lkotlin/Function1;", "", "uploadMask", "Lcom/oplus/aiunit/vision/nb7$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;ZZLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZLkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/nb7$a;", "", "TAG", "Ljava/lang/String;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.nb7$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Bundle a(@NotNull Context context, boolean slotMaskExportEnabled, boolean outlineProgramsEnabled, @Nullable Bitmap slotForegroundMask, @Nullable Bitmap slotBackgroundMask, boolean userMaskEffectEnabled, @NotNull Function1<? super Bitmap, Integer> uploadMask) {
            Integer num;
            int iF;
            na7 na7Var;
            int i;
            String str;
            Triple triple;
            int iIntValue;
            int iIntValue2;
            int i2;
            ob7 ob7Var;
            int i3;
            int i4;
            na7 na7Var2;
            int i5;
            int i6;
            int i7;
            int i8;
            int i9;
            int i10;
            ToneMapProgramHandles toneMapProgramHandles;
            ToneMap2dProgramHandles toneMap2dProgramHandles;
            ToneMap2dProgramHandles toneMap2dProgramHandles2;
            String str2;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uploadMask, "uploadMask");
            na7 na7Var3 = na7.a;
            ob7 ob7Var2 = ob7.a;
            int iF2 = na7.f(na7Var3, ob7Var2.p(), ob7Var2.d(), null, 4, null);
            int iF3 = na7.f(na7Var3, ob7Var2.p(), ob7Var2.m(), null, 4, null);
            int iF4 = na7.f(na7Var3, ob7Var2.p(), ob7Var2.h(), null, 4, null);
            int iF5 = na7.f(na7Var3, ob7Var2.p(), ob7Var2.j(), null, 4, null);
            int iF6 = na7.f(na7Var3, ob7Var2.p(), ob7Var2.e(), null, 4, null);
            int iF7 = na7.f(na7Var3, ob7Var2.p(), ob7Var2.n(), null, 4, null);
            int iF8 = 0;
            if (outlineProgramsEnabled) {
                num = 0;
                iF = na7.f(na7Var3, ob7Var2.p(), ob7Var2.b(ob7Var2.e()), null, 4, null);
            } else {
                num = 0;
                iF = 0;
            }
            if (slotMaskExportEnabled) {
                i = iF2;
                String str3 = "ExportSplitPrograms";
                int iF9 = na7.f(na7Var3, ob7Var2.p(), ob7Var2.a(ob7Var2.e()), null, 4, null);
                if (outlineProgramsEnabled) {
                    String strC = ob7Var2.c(ob7Var2.e());
                    if (StringsKt.contains$default((CharSequence) strC, (CharSequence) "leftUv = vec2(sampleUv.x * 0.5", false, 2, (Object) null)) {
                        str2 = str3;
                    } else {
                        str2 = str3;
                        tho.b(str2, "bgOutlineThenSlot shader patch missed: still full-UV sampling");
                    }
                    str3 = str2;
                    iF8 = na7.f(na7Var3, ob7Var2.p(), strC, null, 4, null);
                }
                str = str3;
                int iF10 = na7.f(na7Var3, ob7Var2.p(), ob7Var2.q(ob7Var2.n(), true), null, 4, null);
                na7Var = na7Var3;
                iIntValue2 = uploadMask.invoke(slotForegroundMask).intValue();
                iIntValue = uploadMask.invoke(slotBackgroundMask).intValue();
                if (userMaskEffectEnabled && iIntValue == 0) {
                    tho.e(str, "bg slot mask texture load failed: fg=" + iIntValue2 + " bg=" + iIntValue);
                }
                triple = new Triple(Integer.valueOf(iF9), Integer.valueOf(iF8), Integer.valueOf(iF10));
            } else {
                na7Var = na7Var3;
                i = iF2;
                str = "ExportSplitPrograms";
                Integer num2 = num;
                triple = new Triple(num2, num2, num2);
                iIntValue = 0;
                iIntValue2 = 0;
            }
            int iIntValue3 = ((Number) triple.component1()).intValue();
            int iIntValue4 = ((Number) triple.component2()).intValue();
            int iIntValue5 = ((Number) triple.component3()).intValue();
            int iF11 = na7.f(na7Var, ob7Var2.p(), ob7Var2.i(), null, 4, null);
            eq8 eq8Var = eq8.a;
            sq8 sq8Var = sq8.a;
            int iB = eq8Var.b("#version 300 es\n        precision highp float;\n        in vec4 aPosition;\n        in vec4 aTexCoord;\n        out vec2 vDisplayCoord;\n        void main() {\n            gl_Position = aPosition;\n            vDisplayCoord = aTexCoord.xy;\n        }\n    ", sq8Var.d());
            if (iB != 0) {
                ob7Var = ob7Var2;
                i4 = iIntValue4;
                na7Var2 = na7Var;
                i5 = iF3;
                i6 = iF4;
                i7 = iF5;
                i8 = iF6;
                i9 = iF7;
                i2 = iIntValue;
                i3 = iIntValue2;
                ToneMapProgramHandles toneMapProgramHandles2 = new ToneMapProgramHandles(iB, GLES20.glGetAttribLocation(iB, "aPosition"), GLES20.glGetAttribLocation(iB, "aTexCoord"), GLES20.glGetUniformLocation(iB, "uTexture"), GLES20.glGetUniformLocation(iB, "uTexMatrix"), GLES20.glGetUniformLocation(iB, "uVisible"), GLES20.glGetUniformLocation(iB, "uPan"), GLES20.glGetUniformLocation(iB, "uRotation"), GLES20.glGetUniformLocation(iB, "uColorTransfer"), GLES20.glGetUniformLocation(iB, "uMinDisplayLuminance"), GLES20.glGetUniformLocation(iB, "uMaxDisplayLuminance"), GLES20.glGetUniformLocation(iB, "uHdrPeakLuminance"), GLES20.glGetUniformLocation(iB, "uExposureGain"));
                int iB2 = eq8Var.b("#version 300 es\n        precision highp float;\n        in vec4 aPosition;\n        in vec4 aTexCoord;\n        out vec2 vDisplayCoord;\n        void main() {\n            gl_Position = aPosition;\n            vDisplayCoord = aTexCoord.xy;\n        }\n    ", sq8Var.c());
                if (iB2 != 0) {
                    toneMap2dProgramHandles2 = new ToneMap2dProgramHandles(iB2, GLES20.glGetAttribLocation(iB2, "aPosition"), GLES20.glGetAttribLocation(iB2, "aTexCoord"), GLES20.glGetUniformLocation(iB2, "uTexture"), GLES20.glGetUniformLocation(iB2, "uTexMatrix"), GLES20.glGetUniformLocation(iB2, "uVisible"), GLES20.glGetUniformLocation(iB2, "uPan"), GLES20.glGetUniformLocation(iB2, "uRotation"), GLES20.glGetUniformLocation(iB2, "uColorTransfer"), GLES20.glGetUniformLocation(iB2, "uMinDisplayLuminance"), GLES20.glGetUniformLocation(iB2, "uMaxDisplayLuminance"), GLES20.glGetUniformLocation(iB2, "uHdrPeakLuminance"), GLES20.glGetUniformLocation(iB2, "uExposureGain"), GLES20.glGetUniformLocation(iB2, "uShapeMode"), GLES20.glGetUniformLocation(iB2, "uCornerRadiusPx"), GLES20.glGetUniformLocation(iB2, "uViewSize"));
                } else {
                    tho.b(str, "tone-map 2D program link failed, export falls back to legacy NORMAL_SDR");
                    toneMap2dProgramHandles2 = null;
                }
                toneMap2dProgramHandles = toneMap2dProgramHandles2;
                toneMapProgramHandles = toneMapProgramHandles2;
                i10 = iB;
            } else {
                i2 = iIntValue;
                ob7Var = ob7Var2;
                i3 = iIntValue2;
                i4 = iIntValue4;
                na7Var2 = na7Var;
                i5 = iF3;
                i6 = iF4;
                i7 = iF5;
                i8 = iF6;
                i9 = iF7;
                tho.b(str, "tone-map program link failed, fallback to legacy NORMAL_SDR shader");
                i10 = iF11;
                toneMapProgramHandles = null;
                toneMap2dProgramHandles = null;
            }
            return new Bundle(new ExportSplitPrograms(i, i5, i6, i7, i8, i9, iIntValue3, iF, i4, iIntValue5, iF11, i10, na7.f(na7Var2, ob7Var.l(), ob7Var.k(), null, 4, null), na7.f(na7Var2, ob7Var.l(), ob7Var.g(), null, 4, null), na7.f(na7Var2, ob7Var.l(), ob7Var.f(), null, 4, null), na7.f(na7Var2, ob7Var.l(), ob7Var.o(), null, 4, null), toneMapProgramHandles, toneMap2dProgramHandles), i3, i2, gp8.a.b(context));
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b+\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b,\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001f\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b)\u0010\u0019R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010\u0019R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u001f\u001a\u0004\b%\u0010\u0019R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\u001f\u001a\u0004\b#\u0010\u0019R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\u001f\u001a\u0004\b-\u0010\u0019R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010\u001f\u001a\u0004\b!\u0010\u0019R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010\u001f\u001a\u0004\b.\u0010\u0019¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/nb7$c;", "", "", "program", "position", "texCoord", "texture", "texMatrix", "visible", "pan", Key.ROTATION, "colorTransfer", "minDisplay", "maxDisplay", "hdrPeak", "exposureGain", "shapeMode", "cornerRadius", "viewSize", "<init>", "(IIIIIIIIIIIIIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", CmcdData.STREAMING_FORMAT_HLS, "b", "g", "c", "j", "d", "k", "e", "getTexMatrix", "f", "getVisible", "getPan", "getRotation", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "o", TtmlNode.TAG_P, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.nb7$c, reason: from toString */
    public static final /* data */ class ToneMap2dProgramHandles {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int program;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int position;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int texCoord;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int texture;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int texMatrix;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int visible;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int pan;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final int rotation;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final int colorTransfer;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final int minDisplay;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final int maxDisplay;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final int hdrPeak;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final int exposureGain;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final int shapeMode;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        public final int cornerRadius;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        public final int viewSize;

        public ToneMap2dProgramHandles(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
            this.program = i;
            this.position = i2;
            this.texCoord = i3;
            this.texture = i4;
            this.texMatrix = i5;
            this.visible = i6;
            this.pan = i7;
            this.rotation = i8;
            this.colorTransfer = i9;
            this.minDisplay = i10;
            this.maxDisplay = i11;
            this.hdrPeak = i12;
            this.exposureGain = i13;
            this.shapeMode = i14;
            this.cornerRadius = i15;
            this.viewSize = i16;
        }

        /* renamed from: a, reason: from getter */
        public final int getColorTransfer() {
            return this.colorTransfer;
        }

        /* renamed from: b, reason: from getter */
        public final int getCornerRadius() {
            return this.cornerRadius;
        }

        /* renamed from: c, reason: from getter */
        public final int getExposureGain() {
            return this.exposureGain;
        }

        /* renamed from: d, reason: from getter */
        public final int getHdrPeak() {
            return this.hdrPeak;
        }

        /* renamed from: e, reason: from getter */
        public final int getMaxDisplay() {
            return this.maxDisplay;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToneMap2dProgramHandles)) {
                return false;
            }
            ToneMap2dProgramHandles toneMap2dProgramHandles = (ToneMap2dProgramHandles) other;
            return this.program == toneMap2dProgramHandles.program && this.position == toneMap2dProgramHandles.position && this.texCoord == toneMap2dProgramHandles.texCoord && this.texture == toneMap2dProgramHandles.texture && this.texMatrix == toneMap2dProgramHandles.texMatrix && this.visible == toneMap2dProgramHandles.visible && this.pan == toneMap2dProgramHandles.pan && this.rotation == toneMap2dProgramHandles.rotation && this.colorTransfer == toneMap2dProgramHandles.colorTransfer && this.minDisplay == toneMap2dProgramHandles.minDisplay && this.maxDisplay == toneMap2dProgramHandles.maxDisplay && this.hdrPeak == toneMap2dProgramHandles.hdrPeak && this.exposureGain == toneMap2dProgramHandles.exposureGain && this.shapeMode == toneMap2dProgramHandles.shapeMode && this.cornerRadius == toneMap2dProgramHandles.cornerRadius && this.viewSize == toneMap2dProgramHandles.viewSize;
        }

        /* renamed from: f, reason: from getter */
        public final int getMinDisplay() {
            return this.minDisplay;
        }

        /* renamed from: g, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        /* renamed from: h, reason: from getter */
        public final int getProgram() {
            return this.program;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((Integer.hashCode(this.program) * 31) + Integer.hashCode(this.position)) * 31) + Integer.hashCode(this.texCoord)) * 31) + Integer.hashCode(this.texture)) * 31) + Integer.hashCode(this.texMatrix)) * 31) + Integer.hashCode(this.visible)) * 31) + Integer.hashCode(this.pan)) * 31) + Integer.hashCode(this.rotation)) * 31) + Integer.hashCode(this.colorTransfer)) * 31) + Integer.hashCode(this.minDisplay)) * 31) + Integer.hashCode(this.maxDisplay)) * 31) + Integer.hashCode(this.hdrPeak)) * 31) + Integer.hashCode(this.exposureGain)) * 31) + Integer.hashCode(this.shapeMode)) * 31) + Integer.hashCode(this.cornerRadius)) * 31) + Integer.hashCode(this.viewSize);
        }

        /* renamed from: i, reason: from getter */
        public final int getShapeMode() {
            return this.shapeMode;
        }

        /* renamed from: j, reason: from getter */
        public final int getTexCoord() {
            return this.texCoord;
        }

        /* renamed from: k, reason: from getter */
        public final int getTexture() {
            return this.texture;
        }

        /* renamed from: l, reason: from getter */
        public final int getViewSize() {
            return this.viewSize;
        }

        @NotNull
        public String toString() {
            return "ToneMap2dProgramHandles(program=" + this.program + ", position=" + this.position + ", texCoord=" + this.texCoord + ", texture=" + this.texture + ", texMatrix=" + this.texMatrix + ", visible=" + this.visible + ", pan=" + this.pan + ", rotation=" + this.rotation + ", colorTransfer=" + this.colorTransfer + ", minDisplay=" + this.minDisplay + ", maxDisplay=" + this.maxDisplay + ", hdrPeak=" + this.hdrPeak + ", exposureGain=" + this.exposureGain + ", shapeMode=" + this.shapeMode + ", cornerRadius=" + this.cornerRadius + ", viewSize=" + this.viewSize + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b&\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b(\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b$\u0010\u0016R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b\"\u0010\u0016R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b \u0010\u0016R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b\u001e\u0010\u0016¨\u0006)"}, d2 = {"Lcom/oplus/aiunit/vision/nb7$d;", "", "", "program", "position", "texCoord", "texture", "texMatrix", "visible", "pan", Key.ROTATION, "colorTransfer", "minDisplay", "maxDisplay", "hdrPeak", "exposureGain", "<init>", "(IIIIIIIIIIIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", CmcdData.STREAMING_FORMAT_HLS, "b", "g", "c", "j", "d", CmcdData.STREAM_TYPE_LIVE, "e", "k", "f", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.nb7$d, reason: from toString */
    public static final /* data */ class ToneMapProgramHandles {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int program;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int position;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int texCoord;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int texture;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int texMatrix;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int visible;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int pan;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final int rotation;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final int colorTransfer;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final int minDisplay;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final int maxDisplay;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final int hdrPeak;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final int exposureGain;

        public ToneMapProgramHandles(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
            this.program = i;
            this.position = i2;
            this.texCoord = i3;
            this.texture = i4;
            this.texMatrix = i5;
            this.visible = i6;
            this.pan = i7;
            this.rotation = i8;
            this.colorTransfer = i9;
            this.minDisplay = i10;
            this.maxDisplay = i11;
            this.hdrPeak = i12;
            this.exposureGain = i13;
        }

        /* renamed from: a, reason: from getter */
        public final int getColorTransfer() {
            return this.colorTransfer;
        }

        /* renamed from: b, reason: from getter */
        public final int getExposureGain() {
            return this.exposureGain;
        }

        /* renamed from: c, reason: from getter */
        public final int getHdrPeak() {
            return this.hdrPeak;
        }

        /* renamed from: d, reason: from getter */
        public final int getMaxDisplay() {
            return this.maxDisplay;
        }

        /* renamed from: e, reason: from getter */
        public final int getMinDisplay() {
            return this.minDisplay;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToneMapProgramHandles)) {
                return false;
            }
            ToneMapProgramHandles toneMapProgramHandles = (ToneMapProgramHandles) other;
            return this.program == toneMapProgramHandles.program && this.position == toneMapProgramHandles.position && this.texCoord == toneMapProgramHandles.texCoord && this.texture == toneMapProgramHandles.texture && this.texMatrix == toneMapProgramHandles.texMatrix && this.visible == toneMapProgramHandles.visible && this.pan == toneMapProgramHandles.pan && this.rotation == toneMapProgramHandles.rotation && this.colorTransfer == toneMapProgramHandles.colorTransfer && this.minDisplay == toneMapProgramHandles.minDisplay && this.maxDisplay == toneMapProgramHandles.maxDisplay && this.hdrPeak == toneMapProgramHandles.hdrPeak && this.exposureGain == toneMapProgramHandles.exposureGain;
        }

        /* renamed from: f, reason: from getter */
        public final int getPan() {
            return this.pan;
        }

        /* renamed from: g, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        /* renamed from: h, reason: from getter */
        public final int getProgram() {
            return this.program;
        }

        public int hashCode() {
            return (((((((((((((((((((((((Integer.hashCode(this.program) * 31) + Integer.hashCode(this.position)) * 31) + Integer.hashCode(this.texCoord)) * 31) + Integer.hashCode(this.texture)) * 31) + Integer.hashCode(this.texMatrix)) * 31) + Integer.hashCode(this.visible)) * 31) + Integer.hashCode(this.pan)) * 31) + Integer.hashCode(this.rotation)) * 31) + Integer.hashCode(this.colorTransfer)) * 31) + Integer.hashCode(this.minDisplay)) * 31) + Integer.hashCode(this.maxDisplay)) * 31) + Integer.hashCode(this.hdrPeak)) * 31) + Integer.hashCode(this.exposureGain);
        }

        /* renamed from: i, reason: from getter */
        public final int getRotation() {
            return this.rotation;
        }

        /* renamed from: j, reason: from getter */
        public final int getTexCoord() {
            return this.texCoord;
        }

        /* renamed from: k, reason: from getter */
        public final int getTexMatrix() {
            return this.texMatrix;
        }

        /* renamed from: l, reason: from getter */
        public final int getTexture() {
            return this.texture;
        }

        /* renamed from: m, reason: from getter */
        public final int getVisible() {
            return this.visible;
        }

        @NotNull
        public String toString() {
            return "ToneMapProgramHandles(program=" + this.program + ", position=" + this.position + ", texCoord=" + this.texCoord + ", texture=" + this.texture + ", texMatrix=" + this.texMatrix + ", visible=" + this.visible + ", pan=" + this.pan + ", rotation=" + this.rotation + ", colorTransfer=" + this.colorTransfer + ", minDisplay=" + this.minDisplay + ", maxDisplay=" + this.maxDisplay + ", hdrPeak=" + this.hdrPeak + ", exposureGain=" + this.exposureGain + ")";
        }
    }

    public ExportSplitPrograms(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, @Nullable ToneMapProgramHandles toneMapProgramHandles, @Nullable ToneMap2dProgramHandles toneMap2dProgramHandles) {
        this.bgProgram = i;
        this.portraitProgram = i2;
        this.normalProgram = i3;
        this.oesRawCopyProgram = i4;
        this.bgSdrProgram = i5;
        this.portraitSdrProgram = i6;
        this.bgMaskedSdrProgram = i7;
        this.bgOutlineSdrProgram = i8;
        this.bgOutlineThenSlotMaskedSdrProgram = i9;
        this.portraitMaskedSdrProgram = i10;
        this.legacyNormalSdrProgram = i11;
        this.normalSdrProgram = i12;
        this.overlayBlitProgram = i13;
        this.box2xDownsampleProgram = i14;
        this.bicubicDownsampleProgram = i15;
        this.presentationShapeBlitProgram = i16;
        this.toneMap = toneMapProgramHandles;
        this.toneMap2d = toneMap2dProgramHandles;
    }

    /* renamed from: a, reason: from getter */
    public final int getBgMaskedSdrProgram() {
        return this.bgMaskedSdrProgram;
    }

    /* renamed from: b, reason: from getter */
    public final int getBgOutlineSdrProgram() {
        return this.bgOutlineSdrProgram;
    }

    /* renamed from: c, reason: from getter */
    public final int getBgOutlineThenSlotMaskedSdrProgram() {
        return this.bgOutlineThenSlotMaskedSdrProgram;
    }

    /* renamed from: d, reason: from getter */
    public final int getBgProgram() {
        return this.bgProgram;
    }

    /* renamed from: e, reason: from getter */
    public final int getBgSdrProgram() {
        return this.bgSdrProgram;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportSplitPrograms)) {
            return false;
        }
        ExportSplitPrograms exportSplitPrograms = (ExportSplitPrograms) other;
        return this.bgProgram == exportSplitPrograms.bgProgram && this.portraitProgram == exportSplitPrograms.portraitProgram && this.normalProgram == exportSplitPrograms.normalProgram && this.oesRawCopyProgram == exportSplitPrograms.oesRawCopyProgram && this.bgSdrProgram == exportSplitPrograms.bgSdrProgram && this.portraitSdrProgram == exportSplitPrograms.portraitSdrProgram && this.bgMaskedSdrProgram == exportSplitPrograms.bgMaskedSdrProgram && this.bgOutlineSdrProgram == exportSplitPrograms.bgOutlineSdrProgram && this.bgOutlineThenSlotMaskedSdrProgram == exportSplitPrograms.bgOutlineThenSlotMaskedSdrProgram && this.portraitMaskedSdrProgram == exportSplitPrograms.portraitMaskedSdrProgram && this.legacyNormalSdrProgram == exportSplitPrograms.legacyNormalSdrProgram && this.normalSdrProgram == exportSplitPrograms.normalSdrProgram && this.overlayBlitProgram == exportSplitPrograms.overlayBlitProgram && this.box2xDownsampleProgram == exportSplitPrograms.box2xDownsampleProgram && this.bicubicDownsampleProgram == exportSplitPrograms.bicubicDownsampleProgram && this.presentationShapeBlitProgram == exportSplitPrograms.presentationShapeBlitProgram && Intrinsics.areEqual(this.toneMap, exportSplitPrograms.toneMap) && Intrinsics.areEqual(this.toneMap2d, exportSplitPrograms.toneMap2d);
    }

    /* renamed from: f, reason: from getter */
    public final int getBicubicDownsampleProgram() {
        return this.bicubicDownsampleProgram;
    }

    /* renamed from: g, reason: from getter */
    public final int getBox2xDownsampleProgram() {
        return this.box2xDownsampleProgram;
    }

    /* renamed from: h, reason: from getter */
    public final int getLegacyNormalSdrProgram() {
        return this.legacyNormalSdrProgram;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((Integer.hashCode(this.bgProgram) * 31) + Integer.hashCode(this.portraitProgram)) * 31) + Integer.hashCode(this.normalProgram)) * 31) + Integer.hashCode(this.oesRawCopyProgram)) * 31) + Integer.hashCode(this.bgSdrProgram)) * 31) + Integer.hashCode(this.portraitSdrProgram)) * 31) + Integer.hashCode(this.bgMaskedSdrProgram)) * 31) + Integer.hashCode(this.bgOutlineSdrProgram)) * 31) + Integer.hashCode(this.bgOutlineThenSlotMaskedSdrProgram)) * 31) + Integer.hashCode(this.portraitMaskedSdrProgram)) * 31) + Integer.hashCode(this.legacyNormalSdrProgram)) * 31) + Integer.hashCode(this.normalSdrProgram)) * 31) + Integer.hashCode(this.overlayBlitProgram)) * 31) + Integer.hashCode(this.box2xDownsampleProgram)) * 31) + Integer.hashCode(this.bicubicDownsampleProgram)) * 31) + Integer.hashCode(this.presentationShapeBlitProgram)) * 31;
        ToneMapProgramHandles toneMapProgramHandles = this.toneMap;
        int iHashCode2 = (iHashCode + (toneMapProgramHandles == null ? 0 : toneMapProgramHandles.hashCode())) * 31;
        ToneMap2dProgramHandles toneMap2dProgramHandles = this.toneMap2d;
        return iHashCode2 + (toneMap2dProgramHandles != null ? toneMap2dProgramHandles.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final int getNormalProgram() {
        return this.normalProgram;
    }

    /* renamed from: j, reason: from getter */
    public final int getNormalSdrProgram() {
        return this.normalSdrProgram;
    }

    /* renamed from: k, reason: from getter */
    public final int getOesRawCopyProgram() {
        return this.oesRawCopyProgram;
    }

    /* renamed from: l, reason: from getter */
    public final int getOverlayBlitProgram() {
        return this.overlayBlitProgram;
    }

    /* renamed from: m, reason: from getter */
    public final int getPortraitMaskedSdrProgram() {
        return this.portraitMaskedSdrProgram;
    }

    /* renamed from: n, reason: from getter */
    public final int getPortraitProgram() {
        return this.portraitProgram;
    }

    /* renamed from: o, reason: from getter */
    public final int getPortraitSdrProgram() {
        return this.portraitSdrProgram;
    }

    /* renamed from: p, reason: from getter */
    public final int getPresentationShapeBlitProgram() {
        return this.presentationShapeBlitProgram;
    }

    @Nullable
    /* renamed from: q, reason: from getter */
    public final ToneMapProgramHandles getToneMap() {
        return this.toneMap;
    }

    @Nullable
    /* renamed from: r, reason: from getter */
    public final ToneMap2dProgramHandles getToneMap2d() {
        return this.toneMap2d;
    }

    @NotNull
    public String toString() {
        return "ExportSplitPrograms(bgProgram=" + this.bgProgram + ", portraitProgram=" + this.portraitProgram + ", normalProgram=" + this.normalProgram + ", oesRawCopyProgram=" + this.oesRawCopyProgram + ", bgSdrProgram=" + this.bgSdrProgram + ", portraitSdrProgram=" + this.portraitSdrProgram + ", bgMaskedSdrProgram=" + this.bgMaskedSdrProgram + ", bgOutlineSdrProgram=" + this.bgOutlineSdrProgram + ", bgOutlineThenSlotMaskedSdrProgram=" + this.bgOutlineThenSlotMaskedSdrProgram + ", portraitMaskedSdrProgram=" + this.portraitMaskedSdrProgram + ", legacyNormalSdrProgram=" + this.legacyNormalSdrProgram + ", normalSdrProgram=" + this.normalSdrProgram + ", overlayBlitProgram=" + this.overlayBlitProgram + ", box2xDownsampleProgram=" + this.box2xDownsampleProgram + ", bicubicDownsampleProgram=" + this.bicubicDownsampleProgram + ", presentationShapeBlitProgram=" + this.presentationShapeBlitProgram + ", toneMap=" + this.toneMap + ", toneMap2d=" + this.toneMap2d + ")";
    }
}
