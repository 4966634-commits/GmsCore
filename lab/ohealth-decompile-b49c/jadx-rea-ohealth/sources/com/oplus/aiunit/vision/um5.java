package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.api.DepthSegment;
import com.heytap.health.video.api.ExportFrameTrack;
import com.heytap.health.video.depth.gl.DepthPreviewDrawPipeline;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 92\u00020\u0001:\u0001/B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0014J!\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001c\u0010\u001bJ!\u0010\u001d\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001d\u0010\u001bJ!\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001e\u0010\u001bJ!\u0010\u001f\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001f\u0010\u001bJ!\u0010 \u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b \u0010\u001bJY\u0010,\u001a\u0004\u0018\u00010\u00192\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020\u0015H\u0000¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0010¢\u0006\u0004\b.\u0010\u0014J\r\u0010/\u001a\u00020\u0010¢\u0006\u0004\b/\u0010\u0014J\u001f\u00100\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b0\u00101J+\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b022\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000bH\u0002¢\u0006\u0004\b7\u00108JE\u00109\u001a\u00020\u00102\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010)\u001a\u00020(2\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000bH\u0002¢\u0006\u0004\b=\u00108J\u001f\u0010>\u001a\u00020\u00192\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000bH\u0002¢\u0006\u0004\b>\u0010\u001bJ\u000f\u0010?\u001a\u00020\u0010H\u0002¢\u0006\u0004\b?\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010@R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010AR\u0018\u0010\b\u001a\u00060\u0006j\u0002`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010BR\u0016\u0010D\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010CR\u0016\u0010E\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010CR\u0016\u0010F\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010CR\u0016\u0010G\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010CR\u0016\u0010H\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010CR\u0016\u0010I\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010CR\u0016\u0010J\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010CR\u0016\u0010K\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010CR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010M¨\u0006O"}, d2 = {"Lcom/oplus/aiunit/vision/um5;", "", "Lcom/oplus/aiunit/vision/sm5;", "state", "Lcom/heytap/health/video/depth/gl/DepthPreviewDrawPipeline;", "pipeline", "Lcom/oplus/aiunit/vision/ye8;", "Lcom/heytap/health/video/depth/GlVideoOverlayManager;", "glVideoOverlays", "<init>", "(Lcom/oplus/aiunit/vision/sm5;Lcom/heytap/health/video/depth/gl/DepthPreviewDrawPipeline;Lcom/oplus/aiunit/vision/ye8;)V", "", "renderWidth", "renderHeight", "outWidth", "outHeight", "", "k", "(IIII)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "", CmcdData.STREAM_TYPE_LIVE, "()Z", TtmlNode.TAG_P, "Landroid/graphics/Bitmap;", "b", "(II)Landroid/graphics/Bitmap;", "d", "e", "g", "f", "c", "Lcom/heytap/health/video/api/ExportFrameTrack;", "track", "Lcom/heytap/health/video/api/DepthSegment;", TtmlNode.RUBY_BASE, "", "Lcom/oplus/aiunit/vision/hyd;", "blits", "Lcom/oplus/aiunit/vision/mzd;", "textures", "portraitIncludesDepthBase", "backgroundIsFullComposite", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/video/api/ExportFrameTrack;Lcom/heytap/health/video/api/DepthSegment;IILjava/util/List;Lcom/oplus/aiunit/vision/mzd;ZZ)Landroid/graphics/Bitmap;", "t", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "q", "(II)Z", "Lkotlin/Pair;", "j", "(II)Lkotlin/Pair;", "canvasWidth", "canvasHeight", "n", "(II)V", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/List;Lcom/oplus/aiunit/vision/mzd;IIII)V", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "o", "r", CmcdData.STREAMING_FORMAT_SS, "Lcom/oplus/aiunit/vision/sm5;", "Lcom/heytap/health/video/depth/gl/DepthPreviewDrawPipeline;", "Lcom/oplus/aiunit/vision/ye8;", "I", "exportFboId", "exportFboTexId", "exportFboWidth", "exportFboHeight", "exportRenderWidth", "exportRenderHeight", "exportOutWidth", "exportOutHeight", "Lcom/heytap/health/video/internal/export/gl/a;", "Lcom/heytap/health/video/internal/export/gl/a;", "downsampleRunner", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthPreviewExportCapture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthPreviewExportCapture.kt\ncom/heytap/health/video/depth/gl/DepthPreviewExportCapture\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,471:1\n380#1,48:472\n380#1,48:520\n380#1,48:568\n380#1,48:616\n380#1,48:664\n380#1,48:712\n380#1,48:760\n380#1,29:808\n410#1,18:843\n380#1,48:862\n774#2:837\n865#2,2:838\n774#2:840\n865#2,2:841\n1#3:861\n*S KotlinDebug\n*F\n+ 1 DepthPreviewExportCapture.kt\ncom/heytap/health/video/depth/gl/DepthPreviewExportCapture\n*L\n120#1:472,48\n130#1:520,48\n146#1:568,48\n163#1:616,48\n179#1:664,48\n196#1:712,48\n216#1:760,48\n260#1:808,29\n260#1:843,18\n339#1:862,48\n261#1:837\n261#1:838,2\n280#1:840\n280#1:841,2\n*E\n"})
/* loaded from: classes10.dex */
public final class um5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final sm5 state;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final DepthPreviewDrawPipeline pipeline;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ye8 glVideoOverlays;

    /* renamed from: d, reason: from kotlin metadata */
    public int exportFboId;

    /* renamed from: e, reason: from kotlin metadata */
    public int exportFboTexId;

    /* renamed from: f, reason: from kotlin metadata */
    public int exportFboWidth;

    /* renamed from: g, reason: from kotlin metadata */
    public int exportFboHeight;

    /* renamed from: h, reason: from kotlin metadata */
    public int exportRenderWidth;

    /* renamed from: i, reason: from kotlin metadata */
    public int exportRenderHeight;

    /* renamed from: j, reason: from kotlin metadata */
    public int exportOutWidth;

    /* renamed from: k, reason: from kotlin metadata */
    public int exportOutHeight;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.health.video.internal.export.gl.a downsampleRunner;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DepthSegment.values().length];
            try {
                iArr[DepthSegment.BACKGROUND_PLATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DepthSegment.PORTRAIT_SUBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public um5(@NotNull sm5 state, @NotNull DepthPreviewDrawPipeline pipeline, @NotNull ye8 glVideoOverlays) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        Intrinsics.checkNotNullParameter(glVideoOverlays, "glVideoOverlays");
        this.state = state;
        this.pipeline = pipeline;
        this.glVideoOverlays = glVideoOverlays;
        this.downsampleRunner = new com.heytap.health.video.internal.export.gl.a();
    }

    public final void a() {
        this.exportRenderWidth = 0;
        this.exportRenderHeight = 0;
        this.exportOutWidth = 0;
        this.exportOutHeight = 0;
        this.downsampleRunner.a();
        this.exportFboId = 0;
        this.exportFboTexId = 0;
        this.exportFboWidth = 0;
        this.exportFboHeight = 0;
    }

    @Nullable
    public final Bitmap b(int outWidth, int outHeight) {
        int i;
        int i2;
        if (!this.state.getUseStaticBgFgImages() && !this.state.getHasPresentedStageFrame()) {
            return null;
        }
        Pair<Integer, Integer> pairJ = j(outWidth, outHeight);
        int iIntValue = pairJ.component1().intValue();
        int iIntValue2 = pairJ.component2().intValue();
        o(iIntValue, iIntValue2);
        GLES20.glBindFramebuffer(36160, this.exportFboId);
        GLES20.glViewport(0, 0, iIntValue, iIntValue2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        if (this.state.getDebugExportFboClearLogCount() < 8) {
            sm5 sm5Var = this.state;
            sm5Var.s1(sm5Var.getDebugExportFboClearLogCount() + 1);
            tho.d("SingleVideoDepthGlRenderer", "fact exportFbo clearAlpha=0 track=bg compose=" + iIntValue + "x" + iIntValue2 + " out=" + outWidth + "x" + outHeight + " bgTex=" + this.state.getStaticBgTextureId() + " hybrid=" + this.state.getStaticBgPortraitVideoMode());
        }
        this.pipeline.X();
        int viewWidthPx = this.state.getViewWidthPx();
        int viewHeightPx = this.state.getViewHeightPx();
        int contentWidthPx = this.state.getContentWidthPx();
        int contentHeightPx = this.state.getContentHeightPx();
        this.state.P2(iIntValue);
        this.state.O2(iIntValue2);
        this.state.p1(iIntValue);
        this.state.o1(iIntValue2);
        this.state.y1(true);
        this.glVideoOverlays.E(true);
        try {
            this.pipeline.x();
            this.pipeline.z();
            this.state.y1(false);
            this.glVideoOverlays.E(false);
            this.state.P2(viewWidthPx);
            this.state.O2(viewHeightPx);
            this.state.p1(contentWidthPx);
            this.state.o1(contentHeightPx);
            GLES20.glBindFramebuffer(36160, 0);
            if (q(outWidth, outHeight)) {
                i = outWidth;
                i2 = outHeight;
                this.downsampleRunner.b(this.exportFboTexId, iIntValue, iIntValue2, i, i2);
            } else {
                i = outWidth;
                i2 = outHeight;
            }
            return r(i, i2);
        } catch (Throwable th) {
            this.state.y1(false);
            this.glVideoOverlays.E(false);
            this.state.P2(viewWidthPx);
            this.state.O2(viewHeightPx);
            this.state.p1(contentWidthPx);
            this.state.o1(contentHeightPx);
            throw th;
        }
    }

    @Nullable
    public final Bitmap c(int outWidth, int outHeight) throws Throwable {
        int i;
        int i2;
        int i3;
        int i4;
        if (!this.state.getUseStaticBgFgImages() && !this.state.getHasPresentedStageFrame()) {
            return null;
        }
        Pair<Integer, Integer> pairJ = j(outWidth, outHeight);
        int iIntValue = pairJ.component1().intValue();
        int iIntValue2 = pairJ.component2().intValue();
        o(iIntValue, iIntValue2);
        GLES20.glBindFramebuffer(36160, this.exportFboId);
        GLES20.glViewport(0, 0, iIntValue, iIntValue2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        if (this.state.getDebugExportFboClearLogCount() < 8) {
            sm5 sm5Var = this.state;
            sm5Var.s1(sm5Var.getDebugExportFboClearLogCount() + 1);
            int staticBgTextureId = this.state.getStaticBgTextureId();
            boolean staticBgPortraitVideoMode = this.state.getStaticBgPortraitVideoMode();
            StringBuilder sb = new StringBuilder();
            sb.append("fact exportFbo clearAlpha=0 track=");
            sb.append("flatComposite");
            sb.append(" compose=");
            sb.append(iIntValue);
            sb.append("x");
            sb.append(iIntValue2);
            sb.append(" out=");
            i = outWidth;
            sb.append(i);
            sb.append("x");
            i2 = outHeight;
            sb.append(i2);
            sb.append(" bgTex=");
            sb.append(staticBgTextureId);
            sb.append(" hybrid=");
            sb.append(staticBgPortraitVideoMode);
            tho.d("SingleVideoDepthGlRenderer", sb.toString());
        } else {
            i = outWidth;
            i2 = outHeight;
        }
        this.pipeline.X();
        int viewWidthPx = this.state.getViewWidthPx();
        int viewHeightPx = this.state.getViewHeightPx();
        int contentWidthPx = this.state.getContentWidthPx();
        int contentHeightPx = this.state.getContentHeightPx();
        this.state.P2(iIntValue);
        this.state.O2(iIntValue2);
        this.state.p1(iIntValue);
        this.state.o1(iIntValue2);
        this.state.y1(true);
        this.glVideoOverlays.E(true);
        try {
            this.pipeline.x();
            this.pipeline.N();
            this.pipeline.z();
            this.pipeline.F();
            try {
                i3 = contentWidthPx;
                try {
                    ye8.m(this.glVideoOverlays, false, iIntValue, iIntValue2, null, null, 24, null);
                    this.pipeline.A();
                    this.pipeline.w();
                    if (this.pipeline.j0()) {
                        this.pipeline.E();
                    }
                    this.pipeline.C();
                    ye8.m(this.glVideoOverlays, true, iIntValue, iIntValue2, null, null, 24, null);
                    this.pipeline.K();
                    this.state.y1(false);
                    this.glVideoOverlays.E(false);
                    this.state.P2(viewWidthPx);
                    this.state.O2(viewHeightPx);
                    this.state.p1(i3);
                    this.state.o1(contentHeightPx);
                    GLES20.glBindFramebuffer(36160, 0);
                    if (q(outWidth, outHeight)) {
                        this.downsampleRunner.b(this.exportFboTexId, iIntValue, iIntValue2, i, i2);
                    }
                    return r(outWidth, outHeight);
                } catch (Throwable th) {
                    th = th;
                    i4 = contentHeightPx;
                    this.state.y1(false);
                    this.glVideoOverlays.E(false);
                    this.state.P2(viewWidthPx);
                    this.state.O2(viewHeightPx);
                    this.state.p1(i3);
                    this.state.o1(i4);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                i3 = contentWidthPx;
                i4 = contentHeightPx;
                this.state.y1(false);
                this.glVideoOverlays.E(false);
                this.state.P2(viewWidthPx);
                this.state.O2(viewHeightPx);
                this.state.p1(i3);
                this.state.o1(i4);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            i3 = contentWidthPx;
        }
    }

    @Nullable
    public final Bitmap d(int outWidth, int outHeight) {
        int i;
        int i2;
        if (this.state.getStaticBgTextureId() == 0) {
            return null;
        }
        Pair<Integer, Integer> pairJ = j(outWidth, outHeight);
        int iIntValue = pairJ.component1().intValue();
        int iIntValue2 = pairJ.component2().intValue();
        o(iIntValue, iIntValue2);
        GLES20.glBindFramebuffer(36160, this.exportFboId);
        GLES20.glViewport(0, 0, iIntValue, iIntValue2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        if (this.state.getDebugExportFboClearLogCount() < 8) {
            sm5 sm5Var = this.state;
            sm5Var.s1(sm5Var.getDebugExportFboClearLogCount() + 1);
            tho.d("SingleVideoDepthGlRenderer", "fact exportFbo clearAlpha=0 track=bgShade compose=" + iIntValue + "x" + iIntValue2 + " out=" + outWidth + "x" + outHeight + " bgTex=" + this.state.getStaticBgTextureId() + " hybrid=" + this.state.getStaticBgPortraitVideoMode());
        }
        this.pipeline.X();
        int viewWidthPx = this.state.getViewWidthPx();
        int viewHeightPx = this.state.getViewHeightPx();
        int contentWidthPx = this.state.getContentWidthPx();
        int contentHeightPx = this.state.getContentHeightPx();
        this.state.P2(iIntValue);
        this.state.O2(iIntValue2);
        this.state.p1(iIntValue);
        this.state.o1(iIntValue2);
        this.state.y1(true);
        this.glVideoOverlays.E(true);
        try {
            this.pipeline.H(this.state.getStaticBgTextureId(), this.state.getStaticBgAlpha(), true);
            this.state.y1(false);
            this.glVideoOverlays.E(false);
            this.state.P2(viewWidthPx);
            this.state.O2(viewHeightPx);
            this.state.p1(contentWidthPx);
            this.state.o1(contentHeightPx);
            GLES20.glBindFramebuffer(36160, 0);
            if (q(outWidth, outHeight)) {
                i = outWidth;
                i2 = outHeight;
                this.downsampleRunner.b(this.exportFboTexId, iIntValue, iIntValue2, i, i2);
            } else {
                i = outWidth;
                i2 = outHeight;
            }
            return r(i, i2);
        } catch (Throwable th) {
            this.state.y1(false);
            this.glVideoOverlays.E(false);
            this.state.P2(viewWidthPx);
            this.state.O2(viewHeightPx);
            this.state.p1(contentWidthPx);
            this.state.o1(contentHeightPx);
            throw th;
        }
    }

    @Nullable
    public final Bitmap e(int outWidth, int outHeight) {
        int i;
        int i2;
        if (!this.state.getUseStaticBgFgImages() && !this.state.getHasPresentedStageFrame()) {
            return null;
        }
        Pair<Integer, Integer> pairJ = j(outWidth, outHeight);
        int iIntValue = pairJ.component1().intValue();
        int iIntValue2 = pairJ.component2().intValue();
        o(iIntValue, iIntValue2);
        GLES20.glBindFramebuffer(36160, this.exportFboId);
        GLES20.glViewport(0, 0, iIntValue, iIntValue2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        if (this.state.getDebugExportFboClearLogCount() < 8) {
            sm5 sm5Var = this.state;
            sm5Var.s1(sm5Var.getDebugExportFboClearLogCount() + 1);
            tho.d("SingleVideoDepthGlRenderer", "fact exportFbo clearAlpha=0 track=portraitSxjk compose=" + iIntValue + "x" + iIntValue2 + " out=" + outWidth + "x" + outHeight + " bgTex=" + this.state.getStaticBgTextureId() + " hybrid=" + this.state.getStaticBgPortraitVideoMode());
        }
        this.pipeline.X();
        int viewWidthPx = this.state.getViewWidthPx();
        int viewHeightPx = this.state.getViewHeightPx();
        int contentWidthPx = this.state.getContentWidthPx();
        int contentHeightPx = this.state.getContentHeightPx();
        this.state.P2(iIntValue);
        this.state.O2(iIntValue2);
        this.state.p1(iIntValue);
        this.state.o1(iIntValue2);
        this.state.y1(true);
        this.glVideoOverlays.E(true);
        try {
            this.pipeline.z();
            if (this.pipeline.j0()) {
                this.pipeline.E();
            }
            this.pipeline.C();
            this.state.y1(false);
            this.glVideoOverlays.E(false);
            this.state.P2(viewWidthPx);
            this.state.O2(viewHeightPx);
            this.state.p1(contentWidthPx);
            this.state.o1(contentHeightPx);
            GLES20.glBindFramebuffer(36160, 0);
            if (q(outWidth, outHeight)) {
                i = outWidth;
                i2 = outHeight;
                this.downsampleRunner.b(this.exportFboTexId, iIntValue, iIntValue2, i, i2);
            } else {
                i = outWidth;
                i2 = outHeight;
            }
            return r(i, i2);
        } catch (Throwable th) {
            this.state.y1(false);
            this.glVideoOverlays.E(false);
            this.state.P2(viewWidthPx);
            this.state.O2(viewHeightPx);
            this.state.p1(contentWidthPx);
            this.state.o1(contentHeightPx);
            throw th;
        }
    }

    @Nullable
    public final Bitmap f(int outWidth, int outHeight) {
        int i;
        int i2;
        if (!this.state.getUseStaticBgFgImages() && !this.state.getHasPresentedStageFrame()) {
            return null;
        }
        Pair<Integer, Integer> pairJ = j(outWidth, outHeight);
        int iIntValue = pairJ.component1().intValue();
        int iIntValue2 = pairJ.component2().intValue();
        o(iIntValue, iIntValue2);
        GLES20.glBindFramebuffer(36160, this.exportFboId);
        GLES20.glViewport(0, 0, iIntValue, iIntValue2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        if (this.state.getDebugExportFboClearLogCount() < 8) {
            sm5 sm5Var = this.state;
            sm5Var.s1(sm5Var.getDebugExportFboClearLogCount() + 1);
            tho.d("SingleVideoDepthGlRenderer", "fact exportFbo clearAlpha=0 track=maskedComposite compose=" + iIntValue + "x" + iIntValue2 + " out=" + outWidth + "x" + outHeight + " bgTex=" + this.state.getStaticBgTextureId() + " hybrid=" + this.state.getStaticBgPortraitVideoMode());
        }
        this.pipeline.X();
        int viewWidthPx = this.state.getViewWidthPx();
        int viewHeightPx = this.state.getViewHeightPx();
        int contentWidthPx = this.state.getContentWidthPx();
        int contentHeightPx = this.state.getContentHeightPx();
        this.state.P2(iIntValue);
        this.state.O2(iIntValue2);
        this.state.p1(iIntValue);
        this.state.o1(iIntValue2);
        this.state.y1(true);
        this.glVideoOverlays.E(true);
        try {
            this.pipeline.x();
            this.pipeline.z();
            this.pipeline.w();
            if (this.pipeline.j0()) {
                this.pipeline.E();
            }
            this.pipeline.C();
            this.state.y1(false);
            this.glVideoOverlays.E(false);
            this.state.P2(viewWidthPx);
            this.state.O2(viewHeightPx);
            this.state.p1(contentWidthPx);
            this.state.o1(contentHeightPx);
            GLES20.glBindFramebuffer(36160, 0);
            if (q(outWidth, outHeight)) {
                i = outWidth;
                i2 = outHeight;
                this.downsampleRunner.b(this.exportFboTexId, iIntValue, iIntValue2, i, i2);
            } else {
                i = outWidth;
                i2 = outHeight;
            }
            return r(i, i2);
        } catch (Throwable th) {
            this.state.y1(false);
            this.glVideoOverlays.E(false);
            this.state.P2(viewWidthPx);
            this.state.O2(viewHeightPx);
            this.state.p1(contentWidthPx);
            this.state.o1(contentHeightPx);
            throw th;
        }
    }

    @Nullable
    public final Bitmap g(int outWidth, int outHeight) {
        int i;
        int i2;
        if (!this.state.getUseStaticBgFgImages() && !this.state.getHasPresentedStageFrame()) {
            return null;
        }
        Pair<Integer, Integer> pairJ = j(outWidth, outHeight);
        int iIntValue = pairJ.component1().intValue();
        int iIntValue2 = pairJ.component2().intValue();
        o(iIntValue, iIntValue2);
        GLES20.glBindFramebuffer(36160, this.exportFboId);
        GLES20.glViewport(0, 0, iIntValue, iIntValue2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        if (this.state.getDebugExportFboClearLogCount() < 8) {
            sm5 sm5Var = this.state;
            sm5Var.s1(sm5Var.getDebugExportFboClearLogCount() + 1);
            tho.d("SingleVideoDepthGlRenderer", "fact exportFbo clearAlpha=0 track=portrait compose=" + iIntValue + "x" + iIntValue2 + " out=" + outWidth + "x" + outHeight + " bgTex=" + this.state.getStaticBgTextureId() + " hybrid=" + this.state.getStaticBgPortraitVideoMode());
        }
        this.pipeline.X();
        int viewWidthPx = this.state.getViewWidthPx();
        int viewHeightPx = this.state.getViewHeightPx();
        int contentWidthPx = this.state.getContentWidthPx();
        int contentHeightPx = this.state.getContentHeightPx();
        this.state.P2(iIntValue);
        this.state.O2(iIntValue2);
        this.state.p1(iIntValue);
        this.state.o1(iIntValue2);
        this.state.y1(true);
        this.glVideoOverlays.E(true);
        try {
            if (this.pipeline.j0()) {
                this.pipeline.E();
            }
            this.pipeline.C();
            this.state.y1(false);
            this.glVideoOverlays.E(false);
            this.state.P2(viewWidthPx);
            this.state.O2(viewHeightPx);
            this.state.p1(contentWidthPx);
            this.state.o1(contentHeightPx);
            GLES20.glBindFramebuffer(36160, 0);
            if (q(outWidth, outHeight)) {
                i = outWidth;
                i2 = outHeight;
                this.downsampleRunner.b(this.exportFboTexId, iIntValue, iIntValue2, i, i2);
            } else {
                i = outWidth;
                i2 = outHeight;
            }
            return r(i, i2);
        } catch (Throwable th) {
            this.state.y1(false);
            this.glVideoOverlays.E(false);
            this.state.P2(viewWidthPx);
            this.state.O2(viewHeightPx);
            this.state.p1(contentWidthPx);
            this.state.o1(contentHeightPx);
            throw th;
        }
    }

    @Nullable
    public final Bitmap h(@NotNull ExportFrameTrack track, @Nullable DepthSegment base, int outWidth, int outHeight, @NotNull List<OverlayBlit> blits, @NotNull mzd textures, boolean portraitIncludesDepthBase, boolean backgroundIsFullComposite) {
        String strName;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(blits, "blits");
        Intrinsics.checkNotNullParameter(textures, "textures");
        if (base != null && !this.state.getUseStaticBgFgImages() && !this.state.getHasPresentedStageFrame()) {
            return null;
        }
        String strName2 = track.name();
        if (base == null || (strName = base.name()) == null) {
            strName = "NO_BASE";
        }
        String str = "segment:" + strName2 + ":" + strName;
        Pair<Integer, Integer> pairJ = j(outWidth, outHeight);
        int iIntValue = pairJ.component1().intValue();
        int iIntValue2 = pairJ.component2().intValue();
        o(iIntValue, iIntValue2);
        GLES20.glBindFramebuffer(36160, this.exportFboId);
        GLES20.glViewport(0, 0, iIntValue, iIntValue2);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        if (this.state.getDebugExportFboClearLogCount() < 8) {
            sm5 sm5Var = this.state;
            sm5Var.s1(sm5Var.getDebugExportFboClearLogCount() + 1);
            tho.d("SingleVideoDepthGlRenderer", "fact exportFbo clearAlpha=0 track=" + str + " compose=" + iIntValue + "x" + iIntValue2 + " out=" + outWidth + "x" + outHeight + " bgTex=" + this.state.getStaticBgTextureId() + " hybrid=" + this.state.getStaticBgPortraitVideoMode());
        }
        this.pipeline.X();
        int viewWidthPx = this.state.getViewWidthPx();
        int viewHeightPx = this.state.getViewHeightPx();
        int contentWidthPx = this.state.getContentWidthPx();
        int contentHeightPx = this.state.getContentHeightPx();
        this.state.P2(iIntValue);
        this.state.O2(iIntValue2);
        this.state.p1(iIntValue);
        this.state.o1(iIntValue2);
        this.state.y1(true);
        this.glVideoOverlays.E(true);
        try {
            ArrayList arrayList = new ArrayList();
            for (Object obj : blits) {
                if (((OverlayBlit) obj).getBelowBase()) {
                    arrayList.add(obj);
                }
            }
            m(arrayList, textures, iIntValue, iIntValue2, outWidth, outHeight);
            int i = base == null ? -1 : b.$EnumSwitchMapping$0[base.ordinal()];
            if (i != -1) {
                if (i != 1) {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (portraitIncludesDepthBase) {
                        this.pipeline.z();
                    }
                    if (this.pipeline.j0()) {
                        this.pipeline.E();
                    }
                    this.pipeline.C();
                } else if (backgroundIsFullComposite) {
                    n(iIntValue, iIntValue2);
                } else {
                    this.pipeline.x();
                    this.pipeline.z();
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : blits) {
                if (!((OverlayBlit) obj2).getBelowBase()) {
                    arrayList2.add(obj2);
                }
            }
            m(arrayList2, textures, iIntValue, iIntValue2, outWidth, outHeight);
            this.state.y1(false);
            this.glVideoOverlays.E(false);
            this.state.P2(viewWidthPx);
            this.state.O2(viewHeightPx);
            this.state.p1(contentWidthPx);
            this.state.o1(contentHeightPx);
            GLES20.glBindFramebuffer(36160, 0);
            if (q(outWidth, outHeight)) {
                this.downsampleRunner.b(this.exportFboTexId, iIntValue, iIntValue2, outWidth, outHeight);
            }
            return r(outWidth, outHeight);
        } catch (Throwable th) {
            this.state.y1(false);
            this.glVideoOverlays.E(false);
            this.state.P2(viewWidthPx);
            this.state.O2(viewHeightPx);
            this.state.p1(contentWidthPx);
            this.state.o1(contentHeightPx);
            throw th;
        }
    }

    public final void i() {
        this.exportRenderWidth = 0;
        this.exportRenderHeight = 0;
        this.exportOutWidth = 0;
        this.exportOutHeight = 0;
        this.downsampleRunner.g();
    }

    public final Pair<Integer, Integer> j(int outWidth, int outHeight) {
        return q(outWidth, outHeight) ? TuplesKt.to(Integer.valueOf(this.exportRenderWidth), Integer.valueOf(this.exportRenderHeight)) : TuplesKt.to(Integer.valueOf(outWidth), Integer.valueOf(outHeight));
    }

    public final void k(int renderWidth, int renderHeight, int outWidth, int outHeight) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(outWidth, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(outHeight, 1);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(renderWidth, iCoerceAtLeast);
        int iCoerceAtLeast4 = RangesKt.coerceAtLeast(renderHeight, iCoerceAtLeast2);
        if (iCoerceAtLeast3 <= iCoerceAtLeast && iCoerceAtLeast4 <= iCoerceAtLeast2) {
            i();
            return;
        }
        this.exportRenderWidth = iCoerceAtLeast3;
        this.exportRenderHeight = iCoerceAtLeast4;
        this.exportOutWidth = iCoerceAtLeast;
        this.exportOutHeight = iCoerceAtLeast2;
        this.downsampleRunner.e();
        com.heytap.health.video.internal.export.gl.a.INSTANCE.a(iCoerceAtLeast3, iCoerceAtLeast4, iCoerceAtLeast, iCoerceAtLeast2);
    }

    public final boolean l() {
        SurfaceTexture surfaceTexture;
        Object objM4889constructorimpl;
        if (!this.state.getUseStaticBgFgImages() && (surfaceTexture = this.state.getSurfaceTexture()) != null && this.state.getFrameAvailable().compareAndSet(true, false)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                surfaceTexture.updateTexImage();
                surfaceTexture.getTransformMatrix(this.state.getTexMatrix());
                this.state.D1(true);
                objM4889constructorimpl = Result.m4889constructorimpl(Boolean.TRUE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                tho.f("SingleVideoDepthGlRenderer", "consumePendingStageFrameForExport failed", thM4892exceptionOrNullimpl);
                objM4889constructorimpl = Boolean.FALSE;
            }
            return ((Boolean) objM4889constructorimpl).booleanValue();
        }
        return this.state.getHasPresentedStageFrame();
    }

    public final void m(List<OverlayBlit> blits, mzd textures, int canvasWidth, int canvasHeight, int outWidth, int outHeight) {
        Matrix transform;
        mzd mzdVar = textures;
        int i = canvasWidth;
        float fCoerceAtLeast = i / RangesKt.coerceAtLeast(outWidth, 1);
        int i2 = canvasHeight;
        float fCoerceAtLeast2 = i2 / RangesKt.coerceAtLeast(outHeight, 1);
        boolean z = (fCoerceAtLeast == 1.0f && fCoerceAtLeast2 == 1.0f) ? false : true;
        for (OverlayBlit overlayBlit : blits) {
            int iX = mzdVar.x(overlayBlit.getSource());
            if (iX != 0) {
                Pair<Integer, Integer> pairW = mzdVar.w(overlayBlit.getSource());
                if (pairW != null) {
                    if (z) {
                        transform = new Matrix(overlayBlit.getTransform());
                        transform.postScale(fCoerceAtLeast, fCoerceAtLeast2);
                    } else {
                        transform = overlayBlit.getTransform();
                    }
                    this.pipeline.D(iX, mzdVar.t(transform, pairW.getFirst().intValue(), pairW.getSecond().intValue(), i, i2), overlayBlit.getAlpha(), kyd.c(overlayBlit.getSource()) && !overlayBlit.getPremulOver());
                }
            }
            mzdVar = textures;
            i = canvasWidth;
            i2 = canvasHeight;
        }
    }

    public final void n(int canvasWidth, int canvasHeight) {
        this.pipeline.x();
        this.pipeline.N();
        this.pipeline.z();
        this.pipeline.F();
        ye8.m(this.glVideoOverlays, false, canvasWidth, canvasHeight, null, null, 24, null);
        this.pipeline.A();
        this.pipeline.w();
        if (this.pipeline.j0()) {
            this.pipeline.E();
        }
        this.pipeline.C();
        ye8.m(this.glVideoOverlays, true, canvasWidth, canvasHeight, null, null, 24, null);
        this.pipeline.K();
    }

    public final void o(int width, int height) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(width, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(height, 1);
        if (this.exportFboTexId != 0 && this.exportFboWidth == iCoerceAtLeast && this.exportFboHeight == iCoerceAtLeast2) {
            return;
        }
        s();
        wm5 wm5Var = wm5.a;
        int iH = wm5Var.h(iCoerceAtLeast, iCoerceAtLeast2);
        this.exportFboTexId = iH;
        this.exportFboId = wm5Var.d(iH);
        this.exportFboWidth = iCoerceAtLeast;
        this.exportFboHeight = iCoerceAtLeast2;
    }

    public final void p() {
        if (this.state.getUseStaticBgFgImages() && this.glVideoOverlays.e() && this.glVideoOverlays.g()) {
            this.state.D1(true);
        }
    }

    public final boolean q(int outWidth, int outHeight) {
        return this.exportRenderWidth > outWidth || this.exportRenderHeight > outHeight;
    }

    public final Bitmap r(int width, int height) {
        return da7.a.a(q(width, height) ? this.downsampleRunner.d(width, height).getFirst().intValue() : this.exportFboId, width, height, true);
    }

    public final void s() {
        int i = this.exportFboId;
        if (i != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
            this.exportFboId = 0;
        }
        int i2 = this.exportFboTexId;
        if (i2 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.exportFboTexId = 0;
        }
        this.exportFboWidth = 0;
        this.exportFboHeight = 0;
    }

    public final void t() {
        i();
        s();
    }
}
