package com.oplus.aiunit.vision;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Display;
import android.view.Surface;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.work.Data;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 l2\u00020\u00012\u00020\u0002:\u0001+B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\u000bJ\u001f\u0010*\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b*\u0010\u001aJ\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u000bJ\u0019\u0010.\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020\u001e¢\u0006\u0004\b1\u00102J\u001d\u00103\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b3\u0010\u001aJ\u0015\u00105\u001a\u00020\t2\u0006\u00104\u001a\u00020\u0010¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\t2\u0006\u00107\u001a\u00020\u0010¢\u0006\u0004\b8\u00106J\u0015\u0010:\u001a\u00020\t2\u0006\u00109\u001a\u00020\u0010¢\u0006\u0004\b:\u00106J\u0015\u0010<\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u0010¢\u0006\u0004\b<\u00106J\u0015\u0010>\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u0010¢\u0006\u0004\b>\u00106J\u0015\u0010@\u001a\u00020\t2\u0006\u0010?\u001a\u00020\u001e¢\u0006\u0004\b@\u00102J\u001d\u0010C\u001a\u00020\t2\u0006\u0010A\u001a\u00020\u001e2\u0006\u0010B\u001a\u00020\u001e¢\u0006\u0004\bC\u0010DJ\u0015\u0010F\u001a\u00020\t2\u0006\u0010E\u001a\u00020\u001e¢\u0006\u0004\bF\u00102J\r\u0010H\u001a\u00020G¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\t¢\u0006\u0004\bJ\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010NR\u0014\u0010R\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010QR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010QR\u0014\u0010V\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010UR\u0016\u0010W\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010'R\u0016\u0010X\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010'R\u0016\u0010Y\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010'R\u0016\u0010[\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010'R\u0016\u0010]\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010'R\u0016\u0010_\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010'R\u0016\u0010a\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010'R\u0016\u0010c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010'R\u0016\u0010e\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010'R\u0014\u0010h\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010gR\u0016\u0010i\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010'R\u0016\u0010j\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010'R\u0016\u0010k\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010'R\u0016\u0010m\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010lR\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010pR\u0014\u0010t\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010sR\u0016\u0010u\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010'R\u0016\u0010v\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010'R\u0016\u0010w\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010'R\u0016\u0010y\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010'R\u0016\u0010z\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010@R\u0016\u0010{\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010@R\u0016\u0010|\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010@R\u0016\u00109\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010'R\u0016\u00107\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010'R\u0016\u0010;\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010'R\u0017\u0010=\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010'R7\u0010\u0087\u0001\u001a\u0011\u0012\u0004\u0012\u00020o\u0012\u0004\u0012\u00020\t\u0018\u00010\u0081\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0005\bx\u0010\u0086\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/oplus/aiunit/vision/pp8;", "Lcom/oplus/aiunit/vision/qe8;", "Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;", "Lcom/oplus/aiunit/vision/pe8;", "renderHost", "Lcom/oplus/aiunit/vision/oe8;", "eglThread", "<init>", "(Lcom/oplus/aiunit/vision/pe8;Lcom/oplus/aiunit/vision/oe8;)V", "", "M", "()V", "j", "x", UserInfo.SEX_OTHER, "k", "", CmcdData.OBJECT_TYPE_MANIFEST, "()I", CmcdData.STREAM_TYPE_LIVE, "textureId", "n", "(I)I", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "N", "(II)V", "", TtmlNode.TAG_P, "()Z", "", "y", "()F", "Lcom/oplus/aiunit/vision/nh9;", TypedValues.AttributesType.S_TARGET, "G", "(Lcom/oplus/aiunit/vision/nh9;)V", "Lcom/oplus/aiunit/vision/hpe;", "spec", "I", "(Lcom/oplus/aiunit/vision/hpe;)V", "b", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "onFrameAvailable", "(Landroid/graphics/SurfaceTexture;)V", "aspect", "J", "(F)V", "K", "rotationDegrees", "L", "(I)V", "colorTransfer", ExifInterface.LONGITUDE_EAST, "colorStandard", "D", "colorRange", "C", "bitDepth", "B", "hdrPeakLuminance", UserInfo.SEX_FEMALE, "dxNormalized", "dyNormalized", "w", "(FF)V", "scaleFactor", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/aiunit/vision/i9n;", "o", "()Lcom/oplus/aiunit/vision/i9n;", "z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/pe8;", "Lcom/oplus/aiunit/vision/fq8;", "Lcom/oplus/aiunit/vision/fq8;", "hostPresenter", "Ljava/nio/FloatBuffer;", "Ljava/nio/FloatBuffer;", "vertexBuffer", "texCoordBuffer", "Lcom/oplus/aiunit/vision/qq8;", "Lcom/oplus/aiunit/vision/qq8;", "toneMapPass", "copyOesProgram", "copyY2yProgram", "copyOesPositionHandle", "q", "copyOesTexCoordHandle", "r", "copyOesTextureHandle", CmcdData.STREAMING_FORMAT_SS, "copyY2yPositionHandle", "t", "copyY2yTexCoordHandle", "u", "copyY2yTextureHandle", "v", "copyY2yToRgbMatrixHandle", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "frameAvailable", "oesTextureId", "frameTextureId", "frameBufferId", "Z", "y2yExtSupported", "Landroid/graphics/SurfaceTexture;", "Landroid/view/Surface;", "Landroid/view/Surface;", "surface", "", "[F", "texMatrix", "viewWidth", "viewHeight", "videoBufferWidth", "H", "videoBufferHeight", "contentAspect", "viewAspect", "globalZoom", "Q", "R", ExifInterface.LONGITUDE_WEST, "X", "Lkotlin/Function1;", "Y", "Lkotlin/jvm/functions/Function1;", "getOnSurfaceReady", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "onSurfaceReady", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHdrSdrGlRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrSdrGlRenderer.kt\ncom/heytap/health/video/internal/playback/HdrSdrGlRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,431:1\n1#2:432\n*E\n"})
/* loaded from: classes10.dex */
public final class pp8 implements qe8, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: A, reason: from kotlin metadata */
    public boolean y2yExtSupported;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public SurfaceTexture surfaceTexture;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public Surface surface;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final float[] texMatrix;

    /* renamed from: E, reason: from kotlin metadata */
    public int viewWidth;

    /* renamed from: F, reason: from kotlin metadata */
    public int viewHeight;

    /* renamed from: G, reason: from kotlin metadata */
    public int videoBufferWidth;

    /* renamed from: H, reason: from kotlin metadata */
    public int videoBufferHeight;

    /* renamed from: I, reason: from kotlin metadata */
    public float contentAspect;

    /* renamed from: L, reason: from kotlin metadata */
    public float viewAspect;

    /* renamed from: M, reason: from kotlin metadata */
    public float globalZoom;

    /* renamed from: Q, reason: from kotlin metadata */
    public int colorStandard;

    /* renamed from: R, reason: from kotlin metadata */
    public int colorTransfer;

    /* renamed from: W, reason: from kotlin metadata */
    public int colorRange;

    /* renamed from: X, reason: from kotlin metadata */
    public int bitDepth;

    /* renamed from: Y, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Surface, Unit> onSurfaceReady;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final pe8 renderHost;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final fq8 hostPresenter;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer vertexBuffer;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer texCoordBuffer;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final qq8 toneMapPass;

    /* renamed from: n, reason: from kotlin metadata */
    public int copyOesProgram;

    /* renamed from: o, reason: from kotlin metadata */
    public int copyY2yProgram;

    /* renamed from: p, reason: from kotlin metadata */
    public int copyOesPositionHandle;

    /* renamed from: q, reason: from kotlin metadata */
    public int copyOesTexCoordHandle;

    /* renamed from: r, reason: from kotlin metadata */
    public int copyOesTextureHandle;

    /* renamed from: s, reason: from kotlin metadata */
    public int copyY2yPositionHandle;

    /* renamed from: t, reason: from kotlin metadata */
    public int copyY2yTexCoordHandle;

    /* renamed from: u, reason: from kotlin metadata */
    public int copyY2yTextureHandle;

    /* renamed from: v, reason: from kotlin metadata */
    public int copyY2yToRgbMatrixHandle;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean frameAvailable;

    /* renamed from: x, reason: from kotlin metadata */
    public int oesTextureId;

    /* renamed from: y, reason: from kotlin metadata */
    public int frameTextureId;

    /* renamed from: z, reason: from kotlin metadata */
    public int frameBufferId;

    public pp8(@NotNull pe8 renderHost, @NotNull oe8 eglThread) {
        Intrinsics.checkNotNullParameter(renderHost, "renderHost");
        Intrinsics.checkNotNullParameter(eglThread, "eglThread");
        this.renderHost = renderHost;
        this.hostPresenter = new fq8(eglThread);
        eq8 eq8Var = eq8.a;
        FloatBuffer floatBufferA = eq8Var.a(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.vertexBuffer = floatBufferA;
        FloatBuffer floatBufferA2 = eq8Var.a(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        this.texCoordBuffer = floatBufferA2;
        this.toneMapPass = new qq8(floatBufferA, floatBufferA2);
        this.frameAvailable = new AtomicBoolean(false);
        this.texMatrix = new float[16];
        this.viewWidth = 1;
        this.viewHeight = 1;
        this.videoBufferWidth = 1;
        this.videoBufferHeight = 1;
        this.contentAspect = 1.0f;
        this.viewAspect = 1.0f;
        this.globalZoom = 1.0f;
        this.colorStandard = 1;
        this.colorTransfer = 3;
        this.colorRange = 2;
        this.bitDepth = 10;
    }

    public static final Unit q(pp8 pp8Var, int i, int i2) {
        pp8Var.toneMapPass.b(pp8Var.oesTextureId, pp8Var.texMatrix, i, i2);
        return Unit.INSTANCE;
    }

    public static final int r(pp8 pp8Var) {
        return pp8Var.viewWidth;
    }

    public static final int s(pp8 pp8Var) {
        return pp8Var.viewHeight;
    }

    public static final Unit t(pp8 pp8Var, int i, int i2) {
        pp8Var.viewWidth = i;
        pp8Var.viewHeight = i2;
        pp8Var.viewAspect = i / RangesKt.coerceAtLeast(i2, 1);
        pp8Var.O();
        return Unit.INSTANCE;
    }

    public static final Unit u(pp8 pp8Var) {
        pp8Var.x();
        return Unit.INSTANCE;
    }

    public static final Unit v(pp8 pp8Var) {
        Function1<? super Surface, Unit> function1;
        Surface surface = pp8Var.surface;
        if (surface != null && (function1 = pp8Var.onSurfaceReady) != null) {
            function1.invoke(surface);
        }
        return Unit.INSTANCE;
    }

    public final void A(float scaleFactor) {
        if (scaleFactor <= 0.0f) {
            return;
        }
        this.globalZoom = RangesKt.coerceIn(this.globalZoom * scaleFactor, 1.0f, 5.0f);
        O();
    }

    public final void B(int bitDepth) {
        this.bitDepth = bitDepth < 10 ? 8 : 10;
    }

    public final void C(int colorRange) {
        this.colorRange = colorRange;
    }

    public final void D(int colorStandard) {
        this.colorStandard = colorStandard;
    }

    public final void E(int colorTransfer) {
        this.colorTransfer = colorTransfer;
        this.toneMapPass.j(colorTransfer);
    }

    public final void F(float hdrPeakLuminance) {
        this.toneMapPass.k(RangesKt.coerceAtLeast(hdrPeakLuminance, 100.0f));
    }

    public final void G(@Nullable nh9 target) {
        this.hostPresenter.d(target);
    }

    public final void H(@Nullable Function1<? super Surface, Unit> function1) {
        this.onSurfaceReady = function1;
    }

    public final void I(@NotNull PlayerPresentationShapeSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.toneMapPass.p(spec);
        j();
    }

    public final void J(float aspect) {
        this.contentAspect = RangesKt.coerceAtLeast(aspect, 0.01f);
        O();
    }

    public final void K(int width, int height) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(width, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(height, 1);
        this.videoBufferWidth = iCoerceAtLeast;
        this.videoBufferHeight = iCoerceAtLeast2;
        SurfaceTexture surfaceTexture = this.surfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(iCoerceAtLeast, iCoerceAtLeast2);
        }
        N(iCoerceAtLeast, iCoerceAtLeast2);
    }

    public final void L(int rotationDegrees) {
        this.toneMapPass.q(((rotationDegrees % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE);
    }

    public final void M() {
        this.toneMapPass.j(this.colorTransfer);
        this.toneMapPass.m(0.05f);
    }

    public final void N(int width, int height) {
        int i = this.frameTextureId;
        if (i == 0) {
            return;
        }
        GLES20.glBindTexture(3553, i);
        GLES20.glTexImage2D(3553, 0, 6408, width, height, 0, 6408, 5121, null);
        GLES20.glBindTexture(3553, 0);
    }

    public final void O() {
        float f = this.contentAspect;
        if (f > 0.0f) {
            float f2 = this.viewAspect;
            if (f2 <= 0.0f) {
                return;
            }
            if (f2 > f) {
                this.toneMapPass.s(1.0f / this.globalZoom);
                this.toneMapPass.r((this.contentAspect / this.viewAspect) / this.globalZoom);
            } else {
                this.toneMapPass.s((f2 / f) / this.globalZoom);
                this.toneMapPass.r(1.0f / this.globalZoom);
            }
            qq8 qq8Var = this.toneMapPass;
            qq8Var.s(RangesKt.coerceIn(qq8Var.getVisibleWidth(), 0.1f, 1.0f));
            qq8 qq8Var2 = this.toneMapPass;
            qq8Var2.r(RangesKt.coerceIn(qq8Var2.getVisibleHeight(), 0.1f, 1.0f));
            k();
        }
    }

    @Override // com.oplus.aiunit.vision.qe8
    public void a() {
        x();
        GLES20.glClear(16384);
        SurfaceTexture surfaceTexture = this.surfaceTexture;
        if (surfaceTexture == null) {
            return;
        }
        if (this.frameAvailable.compareAndSet(true, false)) {
            surfaceTexture.updateTexImage();
            surfaceTexture.getTransformMatrix(this.texMatrix);
        }
        this.toneMapPass.b(this.oesTextureId, this.texMatrix, this.viewWidth, this.viewHeight);
        this.hostPresenter.a(new Function2() { // from class: com.oplus.aiunit.vision.kp8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return pp8.q(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.lp8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(pp8.r(this.i));
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.mp8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(pp8.s(this.i));
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.np8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return pp8.t(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.op8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return pp8.u(this.i);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.qe8
    public void b() {
        j();
        eq8 eq8Var = eq8.a;
        int iB = eq8Var.b("#version 300 es\n        precision highp float;\n        in vec4 aPosition;\n        in vec4 aTexCoord;\n        out vec2 vTexCoord;\n        void main() {\n            gl_Position = aPosition;\n            vTexCoord = aTexCoord.xy;\n        }\n    ", "#version 300 es\n        #extension GL_OES_EGL_image_external_essl3 : require\n        precision highp float;\n        uniform samplerExternalOES uTexture;\n        in vec2 vTexCoord;\n        out vec4 outColor;\n        void main() {\n            vec4 c = texture(uTexture, vTexCoord);\n            outColor = c;\n        }\n    ");
        this.copyOesProgram = iB;
        this.copyOesPositionHandle = GLES20.glGetAttribLocation(iB, "aPosition");
        this.copyOesTexCoordHandle = GLES20.glGetAttribLocation(this.copyOesProgram, "aTexCoord");
        this.copyOesTextureHandle = GLES20.glGetUniformLocation(this.copyOesProgram, "uTexture");
        int iB2 = eq8Var.b("#version 300 es\n        precision highp float;\n        in vec4 aPosition;\n        in vec4 aTexCoord;\n        out vec2 vTexCoord;\n        void main() {\n            gl_Position = aPosition;\n            vTexCoord = aTexCoord.xy;\n        }\n    ", "#version 300 es\n        #extension GL_OES_EGL_image_external_essl3 : require\n        #extension GL_EXT_YUV_target : require\n        precision highp float;\n        uniform __samplerExternal2DY2YEXT uTexture;\n        uniform mat4 uY2YToRgbMatrix;\n        in vec2 vTexCoord;\n        out vec4 outColor;\n        void main() {\n            vec4 c = texture(uTexture, vTexCoord);\n            vec3 rgb = (uY2YToRgbMatrix * vec4(c.rgb, 1.0)).rgb;\n            outColor = vec4(rgb, c.a);\n        }\n    ");
        this.copyY2yProgram = iB2;
        if (iB2 != 0) {
            this.copyY2yPositionHandle = GLES20.glGetAttribLocation(iB2, "aPosition");
            this.copyY2yTexCoordHandle = GLES20.glGetAttribLocation(this.copyY2yProgram, "aTexCoord");
            this.copyY2yTextureHandle = GLES20.glGetUniformLocation(this.copyY2yProgram, "uTexture");
            this.copyY2yToRgbMatrixHandle = GLES20.glGetUniformLocation(this.copyY2yProgram, "uY2YToRgbMatrix");
        }
        this.y2yExtSupported = p() && this.copyY2yProgram != 0;
        this.toneMapPass.i();
        this.toneMapPass.l(y());
        M();
        GLES20.glEnable(3042);
        this.oesTextureId = m();
        int iL = l();
        this.frameTextureId = iL;
        this.frameBufferId = n(iL);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.oesTextureId);
        surfaceTexture.setOnFrameAvailableListener(this);
        surfaceTexture.getTransformMatrix(this.texMatrix);
        this.surfaceTexture = surfaceTexture;
        this.surface = new Surface(this.surfaceTexture);
        this.renderHost.i(new Function0() { // from class: com.oplus.aiunit.vision.jp8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return pp8.v(this.i);
            }
        });
        N(this.videoBufferWidth, this.videoBufferHeight);
    }

    @Override // com.oplus.aiunit.vision.qe8
    public void c(int width, int height) {
        this.viewWidth = RangesKt.coerceAtLeast(width, 1);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(height, 1);
        this.viewHeight = iCoerceAtLeast;
        GLES20.glViewport(0, 0, this.viewWidth, iCoerceAtLeast);
        this.viewAspect = width / RangesKt.coerceAtLeast(height, 1);
        O();
    }

    public final void j() {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, cwe.a.b(this.toneMapPass.getPresentationShapeSpec().getShape()) ? 0.0f : 1.0f);
    }

    public final void k() {
        float fCoerceAtLeast = RangesKt.coerceAtLeast((1.0f - this.toneMapPass.getVisibleWidth()) * 0.5f, 0.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast((1.0f - this.toneMapPass.getVisibleHeight()) * 0.5f, 0.0f);
        qq8 qq8Var = this.toneMapPass;
        qq8Var.n(RangesKt.coerceIn(qq8Var.getPanX(), -fCoerceAtLeast, fCoerceAtLeast));
        qq8 qq8Var2 = this.toneMapPass;
        qq8Var2.o(RangesKt.coerceIn(qq8Var2.getPanY(), -fCoerceAtLeast2, fCoerceAtLeast2));
    }

    public final int l() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(3553, iArr[0]);
        GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexImage2D(3553, 0, 6408, this.videoBufferWidth, this.videoBufferHeight, 0, 6408, 5121, null);
        GLES20.glBindTexture(3553, 0);
        return iArr[0];
    }

    public final int m() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameteri(36197, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(36197, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        return iArr[0];
    }

    public final int n(int textureId) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        GLES20.glBindFramebuffer(36160, iArr[0]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, textureId, 0);
        GLES20.glBindFramebuffer(36160, 0);
        return iArr[0];
    }

    @NotNull
    public final TextureWindowState o() {
        return new TextureWindowState(this.toneMapPass.getVisibleWidth(), this.toneMapPass.getVisibleHeight(), this.toneMapPass.getPanX(), this.toneMapPass.getPanY());
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(@Nullable SurfaceTexture surfaceTexture) {
        this.frameAvailable.set(true);
        this.renderHost.a();
    }

    public final boolean p() {
        String strGlGetString = GLES20.glGetString(7939);
        if (strGlGetString == null) {
            return false;
        }
        return StringsKt.contains$default((CharSequence) strGlGetString, (CharSequence) "GL_EXT_YUV_target", false, 2, (Object) null);
    }

    public final void w(float dxNormalized, float dyNormalized) {
        qq8 qq8Var = this.toneMapPass;
        qq8Var.n(qq8Var.getPanX() - (dxNormalized * this.toneMapPass.getVisibleWidth()));
        qq8 qq8Var2 = this.toneMapPass;
        qq8Var2.o(qq8Var2.getPanY() - (dyNormalized * this.toneMapPass.getVisibleHeight()));
        k();
    }

    public final void x() {
        j();
        if (!cwe.a.b(this.toneMapPass.getPresentationShapeSpec().getShape())) {
            GLES20.glDisable(3042);
        } else {
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
        }
    }

    public final float y() {
        Display previewDisplay = this.renderHost.getPreviewDisplay();
        Display.HdrCapabilities hdrCapabilities = previewDisplay != null ? previewDisplay.getHdrCapabilities() : null;
        float desiredMaxLuminance = hdrCapabilities != null ? hdrCapabilities.getDesiredMaxLuminance() : 0.0f;
        if (desiredMaxLuminance > 1.0f) {
            return desiredMaxLuminance;
        }
        return 1000.0f;
    }

    public final void z() {
        this.hostPresenter.b();
        SurfaceTexture surfaceTexture = this.surfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.setOnFrameAvailableListener(null);
        }
        Surface surface = this.surface;
        if (surface != null) {
            surface.release();
        }
        this.surface = null;
        SurfaceTexture surfaceTexture2 = this.surfaceTexture;
        if (surfaceTexture2 != null) {
            surfaceTexture2.release();
        }
        this.surfaceTexture = null;
        int i = this.oesTextureId;
        if (i != 0) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            this.oesTextureId = 0;
        }
        int i2 = this.frameTextureId;
        if (i2 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.frameTextureId = 0;
        }
        int i3 = this.frameBufferId;
        if (i3 != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i3}, 0);
            this.frameBufferId = 0;
        }
        int i4 = this.copyOesProgram;
        if (i4 != 0) {
            GLES20.glDeleteProgram(i4);
            this.copyOesProgram = 0;
        }
        int i5 = this.copyY2yProgram;
        if (i5 != 0) {
            GLES20.glDeleteProgram(i5);
            this.copyY2yProgram = 0;
        }
        this.toneMapPass.a();
    }
}
