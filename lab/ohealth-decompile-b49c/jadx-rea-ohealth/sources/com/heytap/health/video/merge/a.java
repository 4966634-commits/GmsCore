package com.heytap.health.video.merge;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.i4c;
import com.oplus.aiunit.vision.qe8;
import com.oplus.aiunit.vision.wm5;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b<\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0019B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\tJ\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\tJ\u0019\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\tJ\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\tJ\u001f\u0010%\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0014H\u0002¢\u0006\u0004\b%\u0010\u0018J\u001f\u0010&\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u00142\u0006\u0010$\u001a\u00020\u0014H\u0002¢\u0006\u0004\b&\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R0\u0010/\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u0007\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010+\u001a\u0004\b,\u0010-\"\u0004\b'\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00101R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00104R\u0016\u00107\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u00106R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010<\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00106R\u0016\u0010@\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00106R\u0016\u0010B\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00106R\u0016\u0010D\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u00106R\u0016\u0010F\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u00106R\u0016\u0010H\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00106R\u0016\u0010J\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u00106R\u0016\u0010L\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u00106R\u0016\u0010N\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00106R\u0016\u0010P\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u00106R\u0016\u0010R\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u00106R\u0016\u0010T\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u00106R\u0016\u0010V\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u00106R\u0016\u0010X\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u00106R\u0016\u0010Z\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u00106R\u0016\u0010\\\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u00106R\u0016\u0010^\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u00106R\u0016\u0010`\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u00106R\u0016\u0010b\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u00106R\u0016\u0010c\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00106R\u0016\u0010e\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u00106R\u0016\u0010g\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u00106R\u0016\u0010i\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u00106R\u0016\u0010k\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u00106R\u0016\u0010m\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u00106R\u0016\u0010o\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u00106R\u0016\u0010r\u001a\u00020p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010]R\u0016\u0010t\u001a\u00020p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010]R\u0016\u0010v\u001a\u00020p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010]R\u0016\u0010x\u001a\u00020p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010]R\u0016\u0010z\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u00106R\u0016\u0010|\u001a\u00020p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010]R\u0016\u0010~\u001a\u00020p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010]R\u0017\u0010\u0080\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010sR\u0018\u0010\u0082\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010sR\u0018\u0010\u0084\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010sR\u0019\u0010\u0087\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0018\u0010\u008d\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008a\u0001¨\u0006\u008e\u0001"}, d2 = {"Lcom/heytap/health/video/merge/a;", "Lcom/oplus/aiunit/vision/qe8;", "Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;", "Lcom/heytap/health/video/merge/a$a;", "host", "<init>", "(Lcom/heytap/health/video/merge/a$a;)V", "", CmcdData.OBJECT_TYPE_MANIFEST, "()V", "", "enabled", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "j", "Lcom/oplus/aiunit/vision/dxd;", "newParams", "k", "(Lcom/oplus/aiunit/vision/dxd;)V", "b", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "c", "(II)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "onFrameAvailable", "(Landroid/graphics/SurfaceTexture;)V", CmcdConfiguration.KEY_STREAM_TYPE, "g", "(Landroid/graphics/SurfaceTexture;)Z", "e", "f", "positionHandle", "uvHandle", "d", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/video/merge/a$a;", "Lkotlin/Function1;", "Landroid/view/Surface;", "Lkotlin/jvm/functions/Function1;", "getOnSurfaceReady", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "onSurfaceReady", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "frameAvailable", "", "[F", "texMatrix", "I", "videoTextureId", "n", "Landroid/graphics/SurfaceTexture;", "o", "Landroid/view/Surface;", "surface", TtmlNode.TAG_P, "bgProgram", "q", "bgPosHandle", "r", "bgUvHandle", CmcdData.STREAMING_FORMAT_SS, "bgTexHandle", "t", "bgTexMatrixHandle", "u", "bgVisibleHandle", "v", "bgPanHandle", "w", "bgRotationHandle", "x", "bgCutoutHandle", "y", "bgThresholdHandle", "z", "bgSoftnessHandle", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "outlineProgram", "B", "outlinePosHandle", "C", "outlineUvHandle", "D", "outlineTexHandle", ExifInterface.LONGITUDE_EAST, "outlineTexMatrixHandle", UserInfo.SEX_FEMALE, "outlineThresholdHandle", "G", "outlineSoftnessHandle", "H", "outlineVisibleHandle", "outlinePanHandle", "L", "outlineRotationHandle", "M", "outlineMorphRadiusHandle", "Q", "outlineMorphSignHandle", "R", "outlineColorHandle", ExifInterface.LONGITUDE_WEST, "viewWidthPx", "X", "viewHeightPx", "", "Y", "visibleWidth", "Z", "visibleHeight", "d0", "panX", "e0", "panY", "f0", "videoRotationDegrees", "g0", "contentAspect", "h0", "viewAspect", "i0", "hasPresentedFrame", "j0", "cutoutEnabled", "k0", "outlineEnabled", "l0", "Lcom/oplus/aiunit/vision/dxd;", Constants.EXTRA_PARAMS, "Ljava/nio/FloatBuffer;", "m0", "Ljava/nio/FloatBuffer;", "vertexBuffer", "n0", "uvBuffer", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMergedMaskSplitGlRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MergedMaskSplitGlRenderer.kt\ncom/heytap/health/video/merge/MergedMaskSplitGlRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,291:1\n1#2:292\n*E\n"})
/* loaded from: classes10.dex */
public final class a implements qe8, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: A, reason: from kotlin metadata */
    public int outlineProgram;

    /* renamed from: B, reason: from kotlin metadata */
    public int outlinePosHandle;

    /* renamed from: C, reason: from kotlin metadata */
    public int outlineUvHandle;

    /* renamed from: D, reason: from kotlin metadata */
    public int outlineTexHandle;

    /* renamed from: E, reason: from kotlin metadata */
    public int outlineTexMatrixHandle;

    /* renamed from: F, reason: from kotlin metadata */
    public int outlineThresholdHandle;

    /* renamed from: G, reason: from kotlin metadata */
    public int outlineSoftnessHandle;

    /* renamed from: H, reason: from kotlin metadata */
    public int outlineVisibleHandle;

    /* renamed from: I, reason: from kotlin metadata */
    public int outlinePanHandle;

    /* renamed from: L, reason: from kotlin metadata */
    public int outlineRotationHandle;

    /* renamed from: M, reason: from kotlin metadata */
    public int outlineMorphRadiusHandle;

    /* renamed from: Q, reason: from kotlin metadata */
    public int outlineMorphSignHandle;

    /* renamed from: R, reason: from kotlin metadata */
    public int outlineColorHandle;

    /* renamed from: W, reason: from kotlin metadata */
    public int viewWidthPx;

    /* renamed from: X, reason: from kotlin metadata */
    public int viewHeightPx;

    /* renamed from: Y, reason: from kotlin metadata */
    public float visibleWidth;

    /* renamed from: Z, reason: from kotlin metadata */
    public float visibleHeight;

    /* renamed from: d0, reason: from kotlin metadata */
    public float panX;

    /* renamed from: e0, reason: from kotlin metadata */
    public float panY;

    /* renamed from: f0, reason: from kotlin metadata */
    public int videoRotationDegrees;

    /* renamed from: g0, reason: from kotlin metadata */
    public float contentAspect;

    /* renamed from: h0, reason: from kotlin metadata */
    public float viewAspect;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0411a host;

    /* renamed from: i0, reason: from kotlin metadata */
    public boolean hasPresentedFrame;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Surface, Unit> onSurfaceReady;

    /* renamed from: j0, reason: from kotlin metadata */
    public boolean cutoutEnabled;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean frameAvailable;

    /* renamed from: k0, reason: from kotlin metadata */
    public boolean outlineEnabled;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final float[] texMatrix;

    /* renamed from: l0, reason: from kotlin metadata */
    @NotNull
    public OutlineMaskParams params;

    /* renamed from: m, reason: from kotlin metadata */
    public int videoTextureId;

    /* renamed from: m0, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer vertexBuffer;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public SurfaceTexture surfaceTexture;

    /* renamed from: n0, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer uvBuffer;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Surface surface;

    /* renamed from: p, reason: from kotlin metadata */
    public int bgProgram;

    /* renamed from: q, reason: from kotlin metadata */
    public int bgPosHandle;

    /* renamed from: r, reason: from kotlin metadata */
    public int bgUvHandle;

    /* renamed from: s, reason: from kotlin metadata */
    public int bgTexHandle;

    /* renamed from: t, reason: from kotlin metadata */
    public int bgTexMatrixHandle;

    /* renamed from: u, reason: from kotlin metadata */
    public int bgVisibleHandle;

    /* renamed from: v, reason: from kotlin metadata */
    public int bgPanHandle;

    /* renamed from: w, reason: from kotlin metadata */
    public int bgRotationHandle;

    /* renamed from: x, reason: from kotlin metadata */
    public int bgCutoutHandle;

    /* renamed from: y, reason: from kotlin metadata */
    public int bgThresholdHandle;

    /* renamed from: z, reason: from kotlin metadata */
    public int bgSoftnessHandle;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/heytap/health/video/merge/a$a;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.merge.a$a, reason: collision with other inner class name */
    public interface InterfaceC0411a {
        void a();
    }

    public a(@NotNull InterfaceC0411a host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        this.frameAvailable = new AtomicBoolean(false);
        this.texMatrix = new float[16];
        this.bgPosHandle = -1;
        this.bgUvHandle = -1;
        this.bgTexHandle = -1;
        this.bgTexMatrixHandle = -1;
        this.bgVisibleHandle = -1;
        this.bgPanHandle = -1;
        this.bgRotationHandle = -1;
        this.bgCutoutHandle = -1;
        this.bgThresholdHandle = -1;
        this.bgSoftnessHandle = -1;
        this.outlinePosHandle = -1;
        this.outlineUvHandle = -1;
        this.outlineTexHandle = -1;
        this.outlineTexMatrixHandle = -1;
        this.outlineThresholdHandle = -1;
        this.outlineSoftnessHandle = -1;
        this.outlineVisibleHandle = -1;
        this.outlinePanHandle = -1;
        this.outlineRotationHandle = -1;
        this.outlineMorphRadiusHandle = -1;
        this.outlineMorphSignHandle = -1;
        this.outlineColorHandle = -1;
        this.viewWidthPx = 1;
        this.viewHeightPx = 1;
        this.visibleWidth = 1.0f;
        this.visibleHeight = 1.0f;
        this.contentAspect = 1.0f;
        this.viewAspect = 1.0f;
        this.outlineEnabled = true;
        this.params = new OutlineMaskParams(0, 0.0f, 0.0f, 0.0f, 15, null);
        wm5 wm5Var = wm5.a;
        this.vertexBuffer = wm5Var.c(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.uvBuffer = wm5Var.c(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    private final void m() {
        float f = this.viewAspect;
        if (f > 0.0f) {
            float f2 = this.contentAspect;
            if (f2 <= 0.0f) {
                return;
            }
            if (f > f2) {
                this.visibleWidth = 1.0f;
                this.visibleHeight = f2 / f;
            } else {
                this.visibleWidth = f / f2;
                this.visibleHeight = 1.0f;
            }
            this.visibleWidth = RangesKt.coerceIn(this.visibleWidth, 0.1f, 1.0f);
            this.visibleHeight = RangesKt.coerceIn(this.visibleHeight, 0.1f, 1.0f);
        }
    }

    @Override // com.oplus.aiunit.vision.qe8
    public void a() {
        SurfaceTexture surfaceTexture = this.surfaceTexture;
        if (surfaceTexture != null && g(surfaceTexture)) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
            e();
            if (this.outlineEnabled) {
                f();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.qe8
    public void b() {
        wm5 wm5Var = wm5.a;
        this.videoTextureId = wm5Var.b();
        i4c i4cVar = i4c.a;
        int iG = wm5.g(wm5Var, "\n            attribute vec4 aPosition;\n            attribute vec4 aTexCoord;\n            varying vec2 vDisplayCoord;\n            void main() {\n                gl_Position = aPosition;\n                vDisplayCoord = aTexCoord.xy;\n            }\n        ", i4cVar.d(), null, 4, null);
        this.bgProgram = iG;
        this.bgPosHandle = GLES20.glGetAttribLocation(iG, "aPosition");
        this.bgUvHandle = GLES20.glGetAttribLocation(this.bgProgram, "aTexCoord");
        this.bgTexHandle = GLES20.glGetUniformLocation(this.bgProgram, "uTexture");
        this.bgTexMatrixHandle = GLES20.glGetUniformLocation(this.bgProgram, "uTexMatrix");
        this.bgVisibleHandle = GLES20.glGetUniformLocation(this.bgProgram, "uVisible");
        this.bgPanHandle = GLES20.glGetUniformLocation(this.bgProgram, "uPan");
        this.bgRotationHandle = GLES20.glGetUniformLocation(this.bgProgram, "uRotation");
        this.bgCutoutHandle = GLES20.glGetUniformLocation(this.bgProgram, "uCutoutEnabled");
        this.bgThresholdHandle = GLES20.glGetUniformLocation(this.bgProgram, "uThreshold");
        this.bgSoftnessHandle = GLES20.glGetUniformLocation(this.bgProgram, "uSoftness");
        int iG2 = wm5.g(wm5Var, "\n            attribute vec4 aPosition;\n            attribute vec4 aTexCoord;\n            varying vec2 vDisplayCoord;\n            void main() {\n                gl_Position = aPosition;\n                vDisplayCoord = aTexCoord.xy;\n            }\n        ", i4cVar.e(), null, 4, null);
        this.outlineProgram = iG2;
        this.outlinePosHandle = GLES20.glGetAttribLocation(iG2, "aPosition");
        this.outlineUvHandle = GLES20.glGetAttribLocation(this.outlineProgram, "aTexCoord");
        this.outlineTexHandle = GLES20.glGetUniformLocation(this.outlineProgram, "uTexture");
        this.outlineTexMatrixHandle = GLES20.glGetUniformLocation(this.outlineProgram, "uTexMatrix");
        this.outlineThresholdHandle = GLES20.glGetUniformLocation(this.outlineProgram, "uThreshold");
        this.outlineSoftnessHandle = GLES20.glGetUniformLocation(this.outlineProgram, "uSoftness");
        this.outlineVisibleHandle = GLES20.glGetUniformLocation(this.outlineProgram, "uVisible");
        this.outlinePanHandle = GLES20.glGetUniformLocation(this.outlineProgram, "uPan");
        this.outlineRotationHandle = GLES20.glGetUniformLocation(this.outlineProgram, "uRotation");
        this.outlineMorphRadiusHandle = GLES20.glGetUniformLocation(this.outlineProgram, "uMorphRadiusDisplay");
        this.outlineMorphSignHandle = GLES20.glGetUniformLocation(this.outlineProgram, "uMorphSign");
        this.outlineColorHandle = GLES20.glGetUniformLocation(this.outlineProgram, "uColor");
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.videoTextureId);
        surfaceTexture.setOnFrameAvailableListener(this);
        surfaceTexture.getTransformMatrix(this.texMatrix);
        this.surfaceTexture = surfaceTexture;
        Surface surface = new Surface(this.surfaceTexture);
        this.surface = surface;
        Function1<? super Surface, Unit> function1 = this.onSurfaceReady;
        if (function1 != null) {
            function1.invoke(surface);
        }
    }

    @Override // com.oplus.aiunit.vision.qe8
    public void c(int width, int height) {
        GLES20.glViewport(0, 0, width, height);
        this.viewWidthPx = RangesKt.coerceAtLeast(width, 1);
        this.viewHeightPx = RangesKt.coerceAtLeast(height, 1);
        this.viewAspect = height == 0 ? 1.0f : width / height;
        m();
    }

    public final void d(int positionHandle, int uvHandle) {
        this.vertexBuffer.position(0);
        GLES20.glEnableVertexAttribArray(positionHandle);
        GLES20.glVertexAttribPointer(positionHandle, 2, 5126, false, 0, (Buffer) this.vertexBuffer);
        this.uvBuffer.position(0);
        GLES20.glEnableVertexAttribArray(uvHandle);
        GLES20.glVertexAttribPointer(uvHandle, 2, 5126, false, 0, (Buffer) this.uvBuffer);
    }

    public final void e() {
        int i;
        if (!this.hasPresentedFrame || (i = this.bgProgram) == 0) {
            return;
        }
        GLES20.glUseProgram(i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.videoTextureId);
        GLES20.glUniform1i(this.bgTexHandle, 0);
        GLES20.glUniformMatrix4fv(this.bgTexMatrixHandle, 1, false, this.texMatrix, 0);
        GLES20.glUniform2f(this.bgVisibleHandle, this.visibleWidth, this.visibleHeight);
        GLES20.glUniform2f(this.bgPanHandle, this.panX, this.panY);
        GLES20.glUniform1i(this.bgRotationHandle, this.videoRotationDegrees);
        GLES20.glUniform1f(this.bgCutoutHandle, this.cutoutEnabled ? 1.0f : 0.0f);
        GLES20.glUniform1f(this.bgThresholdHandle, this.params.getThreshold());
        GLES20.glUniform1f(this.bgSoftnessHandle, this.params.getSoftness());
        d(this.bgPosHandle, this.bgUvHandle);
        GLES20.glDrawArrays(5, 0, 4);
        l(this.bgPosHandle, this.bgUvHandle);
        GLES20.glBindTexture(36197, 0);
    }

    public final void f() {
        if (!this.hasPresentedFrame || this.outlineProgram == 0) {
            return;
        }
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        GLES20.glUseProgram(this.outlineProgram);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.videoTextureId);
        GLES20.glUniform1i(this.outlineTexHandle, 0);
        GLES20.glUniformMatrix4fv(this.outlineTexMatrixHandle, 1, false, this.texMatrix, 0);
        GLES20.glUniform1f(this.outlineThresholdHandle, this.params.getThreshold());
        GLES20.glUniform1f(this.outlineSoftnessHandle, this.params.getSoftness());
        GLES20.glUniform2f(this.outlineVisibleHandle, this.visibleWidth, this.visibleHeight);
        GLES20.glUniform2f(this.outlinePanHandle, this.panX, this.panY);
        GLES20.glUniform1i(this.outlineRotationHandle, this.videoRotationDegrees);
        float fMax = Math.max(this.viewWidthPx, 1);
        float fMax2 = Math.max(this.viewHeightPx, 1);
        float fE = this.params.e();
        float f = this.params.f();
        GLES20.glUniform2f(this.outlineMorphRadiusHandle, fE / fMax, fE / fMax2);
        GLES20.glUniform1f(this.outlineMorphSignHandle, f);
        GLES20.glUniform4f(this.outlineColorHandle, ((this.params.getColorArgb() >>> 16) & 255) / 255.0f, ((this.params.getColorArgb() >>> 8) & 255) / 255.0f, (this.params.getColorArgb() & 255) / 255.0f, ((this.params.getColorArgb() >>> 24) & 255) / 255.0f);
        d(this.outlinePosHandle, this.outlineUvHandle);
        GLES20.glDrawArrays(5, 0, 4);
        l(this.outlinePosHandle, this.outlineUvHandle);
        GLES20.glBindTexture(36197, 0);
        GLES20.glDisable(3042);
    }

    public final boolean g(SurfaceTexture st) {
        if (!this.hasPresentedFrame && !this.frameAvailable.get()) {
            return false;
        }
        if (this.frameAvailable.compareAndSet(true, false)) {
            st.updateTexImage();
            st.getTransformMatrix(this.texMatrix);
            this.hasPresentedFrame = true;
        }
        return this.hasPresentedFrame;
    }

    public final void h(boolean enabled) {
        this.cutoutEnabled = enabled;
        this.host.a();
    }

    public final void i(@Nullable Function1<? super Surface, Unit> function1) {
        this.onSurfaceReady = function1;
    }

    public final void j(boolean enabled) {
        this.outlineEnabled = enabled;
        this.host.a();
    }

    public final void k(@NotNull OutlineMaskParams newParams) {
        Intrinsics.checkNotNullParameter(newParams, "newParams");
        this.params = newParams;
        this.host.a();
    }

    public final void l(int positionHandle, int uvHandle) {
        GLES20.glDisableVertexAttribArray(positionHandle);
        GLES20.glDisableVertexAttribArray(uvHandle);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(@Nullable SurfaceTexture surfaceTexture) {
        this.frameAvailable.set(true);
        this.host.a();
    }
}
