package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorDetail;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000e\b\u0000\u0018\u0000 )2\u00020\u0001:\u0001\"BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001c\u0010\u0017J\u001f\u0010\u001d\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u0017J!\u0010 \u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010\u000eJ%\u0010'\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0007¢\u0006\u0004\b)\u0010\u000eJ\u0019\u0010+\u001a\u0004\u0018\u00010\u00122\u0006\u0010*\u001a\u00020\u0012H\u0002¢\u0006\u0004\b+\u0010,J\u001b\u0010-\u001a\u0004\u0018\u00010\u00122\b\u0010*\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b-\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010/R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00100R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u00100R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00100¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/ym5;", "", "Lcom/oplus/aiunit/vision/sm5;", "state", "Lcom/heytap/health/video/depth/gl/a;", "programs", "Lkotlin/Function0;", "", "requestRender", "onContentDirty", "applyStaticWindowContentAspect", "<init>", "(Lcom/oplus/aiunit/vision/sm5;Lcom/heytap/health/video/depth/gl/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "o", "()V", "", "e", "()Z", "Landroid/graphics/Bitmap;", "bitmap", "", "alpha", "n", "(Landroid/graphics/Bitmap;F)V", CmcdData.STREAMING_FORMAT_HLS, "g", CmcdData.OBJECT_TYPE_MANIFEST, "j", "k", CmcdData.STREAM_TYPE_LIVE, "foregroundMask", "backgroundMask", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", DBHealthIndicatorDetail.UNIT, "samplerHandle", "maskTextureId", "b", "(III)V", "f", "source", "d", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "c", "Lcom/oplus/aiunit/vision/sm5;", "Lcom/heytap/health/video/depth/gl/a;", "Lkotlin/jvm/functions/Function0;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthPreviewOverlayTextures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthPreviewOverlayTextures.kt\ncom/heytap/health/video/depth/gl/DepthPreviewOverlayTextures\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1#2:303\n*E\n"})
/* loaded from: classes10.dex */
public final class ym5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final sm5 state;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.health.video.depth.gl.a programs;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> requestRender;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onContentDirty;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> applyStaticWindowContentAspect;

    public ym5(@NotNull sm5 state, @NotNull com.heytap.health.video.depth.gl.a programs, @NotNull Function0<Unit> requestRender, @NotNull Function0<Unit> onContentDirty, @NotNull Function0<Unit> applyStaticWindowContentAspect) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(programs, "programs");
        Intrinsics.checkNotNullParameter(requestRender, "requestRender");
        Intrinsics.checkNotNullParameter(onContentDirty, "onContentDirty");
        Intrinsics.checkNotNullParameter(applyStaticWindowContentAspect, "applyStaticWindowContentAspect");
        this.state = state;
        this.programs = programs;
        this.requestRender = requestRender;
        this.onContentDirty = onContentDirty;
        this.applyStaticWindowContentAspect = applyStaticWindowContentAspect;
    }

    public final void a() {
        Bitmap pendingSlotFgMaskBitmap = this.state.getPendingSlotFgMaskBitmap();
        Bitmap pendingSlotBgMaskBitmap = this.state.getPendingSlotBgMaskBitmap();
        if (pendingSlotFgMaskBitmap == null && pendingSlotBgMaskBitmap == null) {
            return;
        }
        this.state.V1(null);
        this.state.U1(null);
        i(pendingSlotFgMaskBitmap, pendingSlotBgMaskBitmap);
        if (pendingSlotFgMaskBitmap != null) {
            pendingSlotFgMaskBitmap.recycle();
        }
        if (pendingSlotBgMaskBitmap != null) {
            pendingSlotBgMaskBitmap.recycle();
        }
    }

    public final void b(int unit, int samplerHandle, int maskTextureId) {
        GLES20.glActiveTexture(unit);
        if (maskTextureId == 0) {
            maskTextureId = this.state.getPlaceholderMaskTextureId();
        }
        GLES20.glBindTexture(3553, maskTextureId);
        GLES20.glUniform1i(samplerHandle, unit - 33984);
        GLES20.glActiveTexture(33984);
    }

    public final Bitmap c(Bitmap source) {
        if (source == null || source.isRecycled() || source.getWidth() <= 0 || source.getHeight() <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(RangesKt.coerceAtLeast(source.getWidth(), 1), RangesKt.coerceAtLeast(source.getHeight(), 1), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        new Canvas(bitmapCreateBitmap).drawBitmap(source, 0.0f, 0.0f, (Paint) null);
        return bitmapCreateBitmap;
    }

    public final Bitmap d(Bitmap source) {
        Bitmap.Config config;
        Object objM4889constructorimpl;
        if (source.isRecycled()) {
            return null;
        }
        if (source.getConfig() == Bitmap.Config.HARDWARE || (config = source.getConfig()) == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(source.copy(config, false));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final boolean e() {
        return (this.state.getPendingUnderVideoBitmap() == null && this.state.getPendingSlotBackBitmap() == null && this.state.getPendingMiddleBitmap() == null && this.state.getPendingTopBitmap() == null && this.state.getPendingStaticBgBitmap() == null && this.state.getPendingStaticFgBitmap() == null && this.state.getPendingStaticPlateBitmap() == null && this.state.getPendingSlotFgMaskBitmap() == null && this.state.getPendingSlotBgMaskBitmap() == null) ? false : true;
    }

    public final void f() {
        Bitmap pendingUnderVideoBitmap = this.state.getPendingUnderVideoBitmap();
        if (pendingUnderVideoBitmap != null) {
            pendingUnderVideoBitmap.recycle();
        }
        this.state.a2(null);
        Bitmap pendingSlotBackBitmap = this.state.getPendingSlotBackBitmap();
        if (pendingSlotBackBitmap != null) {
            pendingSlotBackBitmap.recycle();
        }
        this.state.T1(null);
        Bitmap pendingMiddleBitmap = this.state.getPendingMiddleBitmap();
        if (pendingMiddleBitmap != null) {
            pendingMiddleBitmap.recycle();
        }
        this.state.S1(null);
        Bitmap pendingTopBitmap = this.state.getPendingTopBitmap();
        if (pendingTopBitmap != null) {
            pendingTopBitmap.recycle();
        }
        this.state.Z1(null);
        Bitmap pendingStaticBgBitmap = this.state.getPendingStaticBgBitmap();
        if (pendingStaticBgBitmap != null) {
            pendingStaticBgBitmap.recycle();
        }
        this.state.W1(null);
        Bitmap pendingStaticFgBitmap = this.state.getPendingStaticFgBitmap();
        if (pendingStaticFgBitmap != null) {
            pendingStaticFgBitmap.recycle();
        }
        this.state.X1(null);
        Bitmap pendingStaticPlateBitmap = this.state.getPendingStaticPlateBitmap();
        if (pendingStaticPlateBitmap != null) {
            pendingStaticPlateBitmap.recycle();
        }
        this.state.Y1(null);
        Bitmap pendingSlotFgMaskBitmap = this.state.getPendingSlotFgMaskBitmap();
        if (pendingSlotFgMaskBitmap != null) {
            pendingSlotFgMaskBitmap.recycle();
        }
        this.state.V1(null);
        Bitmap pendingSlotBgMaskBitmap = this.state.getPendingSlotBgMaskBitmap();
        if (pendingSlotBgMaskBitmap != null) {
            pendingSlotBgMaskBitmap.recycle();
        }
        this.state.U1(null);
    }

    public final void g(@Nullable Bitmap bitmap, float alpha) {
        Bitmap pendingMiddleBitmap = this.state.getPendingMiddleBitmap();
        if (pendingMiddleBitmap != null) {
            pendingMiddleBitmap.recycle();
        }
        this.state.S1(bitmap);
        this.state.H1(alpha);
        if (bitmap != null || this.state.getOverlayTextureId() == 0) {
            return;
        }
        GLES20.glDeleteTextures(1, new int[]{this.state.getOverlayTextureId()}, 0);
        this.state.O1(0);
    }

    public final void h(@Nullable Bitmap bitmap, float alpha) {
        Bitmap pendingSlotBackBitmap = this.state.getPendingSlotBackBitmap();
        if (pendingSlotBackBitmap != null) {
            pendingSlotBackBitmap.recycle();
        }
        this.state.T1(bitmap);
        this.state.k2(alpha);
        if (bitmap != null || this.state.getSlotBackOverlayTextureId() == 0) {
            return;
        }
        GLES20.glDeleteTextures(1, new int[]{this.state.getSlotBackOverlayTextureId()}, 0);
        this.state.l2(0);
    }

    public final void i(@Nullable Bitmap foregroundMask, @Nullable Bitmap backgroundMask) {
        if (this.programs.getBackgroundProgram() != 0) {
            ugj ugjVar = ugj.a;
            ugjVar.b(this.state.getFgMaskTextureId());
            ugjVar.b(this.state.getBgMaskTextureId());
            this.state.z1(ugjVar.c(foregroundMask));
            this.state.g1(ugjVar.c(backgroundMask));
            return;
        }
        Bitmap pendingSlotFgMaskBitmap = this.state.getPendingSlotFgMaskBitmap();
        if (pendingSlotFgMaskBitmap != null) {
            pendingSlotFgMaskBitmap.recycle();
        }
        Bitmap pendingSlotBgMaskBitmap = this.state.getPendingSlotBgMaskBitmap();
        if (pendingSlotBgMaskBitmap != null) {
            pendingSlotBgMaskBitmap.recycle();
        }
        this.state.V1(c(foregroundMask));
        this.state.U1(c(backgroundMask));
    }

    public final void j(@Nullable Bitmap bitmap, float alpha) {
        Bitmap pendingStaticBgBitmap = this.state.getPendingStaticBgBitmap();
        if (pendingStaticBgBitmap != null) {
            pendingStaticBgBitmap.recycle();
        }
        this.state.W1(bitmap != null ? d(bitmap) : null);
        this.state.q2(RangesKt.coerceIn(alpha, 0.0f, 1.0f));
        if (bitmap != null) {
            this.state.r2(bitmap.getWidth() / RangesKt.coerceAtLeast(bitmap.getHeight(), 1));
            if (this.state.getUseStaticBgFgImages()) {
                this.applyStaticWindowContentAspect.invoke();
            }
        } else if (this.state.getStaticBgTextureId() != 0) {
            GLES20.glDeleteTextures(1, new int[]{this.state.getStaticBgTextureId()}, 0);
            this.state.t2(0);
        }
        this.onContentDirty.invoke();
        this.requestRender.invoke();
    }

    public final void k(@Nullable Bitmap bitmap, float alpha) {
        Bitmap pendingStaticPlateBitmap = this.state.getPendingStaticPlateBitmap();
        if (pendingStaticPlateBitmap != null) {
            pendingStaticPlateBitmap.recycle();
        }
        this.state.Y1(bitmap != null ? d(bitmap) : null);
        this.state.x2(RangesKt.coerceIn(alpha, 0.0f, 1.0f));
        Bitmap pendingStaticPlateBitmap2 = this.state.getPendingStaticPlateBitmap();
        Integer numValueOf = pendingStaticPlateBitmap2 != null ? Integer.valueOf(pendingStaticPlateBitmap2.getWidth()) : null;
        Bitmap pendingStaticPlateBitmap3 = this.state.getPendingStaticPlateBitmap();
        Integer numValueOf2 = pendingStaticPlateBitmap3 != null ? Integer.valueOf(pendingStaticPlateBitmap3.getHeight()) : null;
        tho.d("SingleVideoDepthGlRenderer", "BorderPreview setStaticBackgroundPlateBitmap pending=" + numValueOf + "x" + numValueOf2 + " uploadedTex=" + this.state.getStaticPlateTextureId() + " alpha=" + alpha);
        if (this.state.getPendingStaticPlateBitmap() == null && this.state.getStaticPlateTextureId() != 0) {
            GLES20.glDeleteTextures(1, new int[]{this.state.getStaticPlateTextureId()}, 0);
            this.state.y2(0);
        }
        this.onContentDirty.invoke();
        this.requestRender.invoke();
    }

    public final void l(@Nullable Bitmap bitmap, float alpha) {
        Bitmap pendingStaticFgBitmap = this.state.getPendingStaticFgBitmap();
        if (pendingStaticFgBitmap != null) {
            pendingStaticFgBitmap.recycle();
        }
        this.state.X1(bitmap != null ? d(bitmap) : null);
        this.state.u2(RangesKt.coerceIn(alpha, 0.0f, 1.0f));
        if (bitmap != null) {
            this.state.v2(bitmap.getWidth() / RangesKt.coerceAtLeast(bitmap.getHeight(), 1));
            if (this.state.getUseStaticBgFgImages()) {
                this.applyStaticWindowContentAspect.invoke();
            }
        } else if (this.state.getStaticFgTextureId() != 0) {
            GLES20.glDeleteTextures(1, new int[]{this.state.getStaticFgTextureId()}, 0);
            this.state.w2(0);
        }
        this.onContentDirty.invoke();
        this.requestRender.invoke();
    }

    public final void m(@Nullable Bitmap bitmap, float alpha) {
        Bitmap pendingTopBitmap = this.state.getPendingTopBitmap();
        if (pendingTopBitmap != null) {
            pendingTopBitmap.recycle();
        }
        this.state.Z1(bitmap);
        this.state.B2(alpha);
        if (bitmap != null || this.state.getTopOverlayTextureId() == 0) {
            return;
        }
        GLES20.glDeleteTextures(1, new int[]{this.state.getTopOverlayTextureId()}, 0);
        this.state.C2(0);
    }

    public final void n(@Nullable Bitmap bitmap, float alpha) {
        Bitmap pendingUnderVideoBitmap = this.state.getPendingUnderVideoBitmap();
        if (pendingUnderVideoBitmap != null) {
            pendingUnderVideoBitmap.recycle();
        }
        this.state.a2(bitmap);
        this.state.D2(alpha);
        if (bitmap != null || this.state.getUnderVideoOverlayTextureId() == 0) {
            return;
        }
        GLES20.glDeleteTextures(1, new int[]{this.state.getUnderVideoOverlayTextureId()}, 0);
        this.state.E2(0);
    }

    public final void o() {
        Bitmap pendingUnderVideoBitmap = this.state.getPendingUnderVideoBitmap();
        if (pendingUnderVideoBitmap != null) {
            this.state.a2(null);
            if (this.state.getUnderVideoOverlayTextureId() == 0) {
                this.state.E2(wm5.a.a());
            }
            GLES20.glBindTexture(3553, this.state.getUnderVideoOverlayTextureId());
            GLUtils.texImage2D(3553, 0, pendingUnderVideoBitmap, 0);
            GLES20.glBindTexture(3553, 0);
            pendingUnderVideoBitmap.recycle();
        }
        Bitmap pendingSlotBackBitmap = this.state.getPendingSlotBackBitmap();
        if (pendingSlotBackBitmap != null) {
            this.state.T1(null);
            if (this.state.getSlotBackOverlayTextureId() == 0) {
                this.state.l2(wm5.a.a());
            }
            GLES20.glBindTexture(3553, this.state.getSlotBackOverlayTextureId());
            GLUtils.texImage2D(3553, 0, pendingSlotBackBitmap, 0);
            GLES20.glBindTexture(3553, 0);
            pendingSlotBackBitmap.recycle();
        }
        Bitmap pendingMiddleBitmap = this.state.getPendingMiddleBitmap();
        if (pendingMiddleBitmap != null) {
            this.state.S1(null);
            if (this.state.getOverlayTextureId() == 0) {
                this.state.O1(wm5.a.a());
            }
            GLES20.glBindTexture(3553, this.state.getOverlayTextureId());
            GLUtils.texImage2D(3553, 0, pendingMiddleBitmap, 0);
            GLES20.glBindTexture(3553, 0);
            pendingMiddleBitmap.recycle();
        }
        Bitmap pendingTopBitmap = this.state.getPendingTopBitmap();
        if (pendingTopBitmap != null) {
            this.state.Z1(null);
            if (this.state.getTopOverlayTextureId() == 0) {
                this.state.C2(wm5.a.a());
            }
            GLES20.glBindTexture(3553, this.state.getTopOverlayTextureId());
            GLUtils.texImage2D(3553, 0, pendingTopBitmap, 0);
            GLES20.glBindTexture(3553, 0);
            pendingTopBitmap.recycle();
        }
        Bitmap pendingStaticBgBitmap = this.state.getPendingStaticBgBitmap();
        if (pendingStaticBgBitmap != null) {
            this.state.W1(null);
            if (this.state.getStaticBgTextureId() == 0) {
                this.state.t2(wm5.a.a());
            }
            GLES20.glBindTexture(3553, this.state.getStaticBgTextureId());
            GLUtils.texImage2D(3553, 0, pendingStaticBgBitmap, 0);
            GLES20.glBindTexture(3553, 0);
            pendingStaticBgBitmap.recycle();
        }
        Bitmap pendingStaticFgBitmap = this.state.getPendingStaticFgBitmap();
        if (pendingStaticFgBitmap != null) {
            this.state.X1(null);
            if (this.state.getStaticFgTextureId() == 0) {
                this.state.w2(wm5.a.a());
            }
            GLES20.glBindTexture(3553, this.state.getStaticFgTextureId());
            GLUtils.texImage2D(3553, 0, pendingStaticFgBitmap, 0);
            GLES20.glBindTexture(3553, 0);
            pendingStaticFgBitmap.recycle();
        }
        Bitmap pendingStaticPlateBitmap = this.state.getPendingStaticPlateBitmap();
        if (pendingStaticPlateBitmap != null) {
            this.state.Y1(null);
            if (this.state.getStaticPlateTextureId() == 0) {
                this.state.y2(wm5.a.a());
            }
            GLES20.glBindTexture(3553, this.state.getStaticPlateTextureId());
            GLUtils.texImage2D(3553, 0, pendingStaticPlateBitmap, 0);
            GLES20.glBindTexture(3553, 0);
            tho.d("SingleVideoDepthGlRenderer", "BorderPreview uploadStaticPlate texId=" + this.state.getStaticPlateTextureId() + " size=" + pendingStaticPlateBitmap.getWidth() + "x" + pendingStaticPlateBitmap.getHeight());
            pendingStaticPlateBitmap.recycle();
        }
    }
}
