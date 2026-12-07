package com.heytap.health.video.depth.gl;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.depth.DepthPreviewStage;
import com.heytap.health.video.depth.gl.DepthPreviewDrawPipeline;
import com.heytap.health.video.depth.gl.a;
import com.heytap.health.video.depth.h;
import com.heytap.health.video.model.PlayerPresentationShape;
import com.heytap.health.video.model.VerticalGravity;
import com.heytap.health.video.render.VideoOrientation;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.RingPreviewParams;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.ak1;
import com.oplus.aiunit.vision.an5;
import com.oplus.aiunit.vision.azd;
import com.oplus.aiunit.vision.bn5;
import com.oplus.aiunit.vision.cwe;
import com.oplus.aiunit.vision.do9;
import com.oplus.aiunit.vision.exd;
import com.oplus.aiunit.vision.q4h;
import com.oplus.aiunit.vision.sm5;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.wd8;
import com.oplus.aiunit.vision.wm5;
import com.oplus.aiunit.vision.xl6;
import com.oplus.aiunit.vision.ye8;
import com.oplus.aiunit.vision.ym5;
import com.oplus.aiunit.vision.yn5;
import com.oplus.aiunit.vision.zj1;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0011\b\u0000\u0018\u0000 n2\u00020\u0001:\u0004\u008a\u0001\u0088\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\u0010\f\u001a\u00060\nj\u0002`\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u0015J\u0017\u0010\u001e\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0013¢\u0006\u0004\b \u0010\u0015J\r\u0010!\u001a\u00020\u0013¢\u0006\u0004\b!\u0010\u0015J\r\u0010\"\u001a\u00020\u0013¢\u0006\u0004\b\"\u0010\u0015J\u0017\u0010%\u001a\u00020\u00132\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0013¢\u0006\u0004\b'\u0010\u0015J\r\u0010(\u001a\u00020\u0013¢\u0006\u0004\b(\u0010\u0015J\r\u0010)\u001a\u00020\u0013¢\u0006\u0004\b)\u0010\u0015J\r\u0010*\u001a\u00020\u0013¢\u0006\u0004\b*\u0010\u0015J\r\u0010+\u001a\u00020\u0013¢\u0006\u0004\b+\u0010\u0015J\r\u0010,\u001a\u00020\u0013¢\u0006\u0004\b,\u0010\u0015J\r\u0010-\u001a\u00020\u0013¢\u0006\u0004\b-\u0010\u0015J\r\u0010.\u001a\u00020#¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0013¢\u0006\u0004\b0\u0010\u0015J\r\u00101\u001a\u00020\u0013¢\u0006\u0004\b1\u0010\u0015J\r\u00102\u001a\u00020\u0013¢\u0006\u0004\b2\u0010\u0015J\r\u00103\u001a\u00020\u0013¢\u0006\u0004\b3\u0010\u0015J%\u00108\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u00162\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020#¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00132\b\b\u0002\u0010:\u001a\u00020#¢\u0006\u0004\b;\u0010&J\r\u0010<\u001a\u00020\u0013¢\u0006\u0004\b<\u0010\u0015J\r\u0010=\u001a\u00020\u0013¢\u0006\u0004\b=\u0010\u0015J\r\u0010>\u001a\u00020\u0013¢\u0006\u0004\b>\u0010\u0015J-\u0010B\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u00162\u0006\u0010@\u001a\u00020?2\u0006\u00106\u001a\u0002052\u0006\u0010A\u001a\u00020#¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0013¢\u0006\u0004\bD\u0010\u0015J\r\u0010E\u001a\u00020\u0013¢\u0006\u0004\bE\u0010\u0015J\r\u0010F\u001a\u00020\u0013¢\u0006\u0004\bF\u0010\u0015J-\u0010I\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u00162\u0006\u0010H\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020#¢\u0006\u0004\bK\u0010/J\u000f\u0010L\u001a\u00020#H\u0002¢\u0006\u0004\bL\u0010/J\u000f\u0010M\u001a\u00020\u0013H\u0002¢\u0006\u0004\bM\u0010\u0015J\u0019\u0010O\u001a\u0004\u0018\u00010\u001c2\u0006\u0010N\u001a\u00020\u001cH\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020#H\u0002¢\u0006\u0004\bQ\u0010/J\u000f\u0010R\u001a\u00020#H\u0002¢\u0006\u0004\bR\u0010/J\u000f\u0010S\u001a\u00020#H\u0002¢\u0006\u0004\bS\u0010/J\u000f\u0010T\u001a\u00020#H\u0002¢\u0006\u0004\bT\u0010/J\u000f\u0010U\u001a\u00020#H\u0002¢\u0006\u0004\bU\u0010/J\u000f\u0010V\u001a\u00020\u0013H\u0002¢\u0006\u0004\bV\u0010\u0015J\u000f\u0010X\u001a\u00020WH\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010[\u001a\u00020ZH\u0002¢\u0006\u0004\b[\u0010\\J%\u0010_\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0^2\b\b\u0002\u0010]\u001a\u00020#H\u0002¢\u0006\u0004\b_\u0010`J\u0019\u0010b\u001a\u00020\u00132\b\b\u0002\u0010a\u001a\u00020#H\u0002¢\u0006\u0004\bb\u0010&J\u000f\u0010c\u001a\u00020\u0013H\u0002¢\u0006\u0004\bc\u0010\u0015J\u0017\u0010d\u001a\u00020\u00132\u0006\u0010A\u001a\u00020#H\u0002¢\u0006\u0004\bd\u0010&J\u000f\u0010e\u001a\u00020\u0013H\u0002¢\u0006\u0004\be\u0010\u0015J\u000f\u0010f\u001a\u00020\u0013H\u0002¢\u0006\u0004\bf\u0010\u0015J\u000f\u0010g\u001a\u00020\u0013H\u0002¢\u0006\u0004\bg\u0010\u0015J\u000f\u0010h\u001a\u00020\u0013H\u0002¢\u0006\u0004\bh\u0010\u0015J\u0017\u0010i\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u0016H\u0002¢\u0006\u0004\bi\u0010jJ\u000f\u0010l\u001a\u00020kH\u0002¢\u0006\u0004\bl\u0010mJ\u0017\u0010n\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u0016H\u0002¢\u0006\u0004\bn\u0010jJ\u0017\u0010p\u001a\u00020\u00132\u0006\u0010o\u001a\u00020kH\u0002¢\u0006\u0004\bp\u0010qJ\u001f\u0010r\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\br\u0010\u001aJ/\u0010w\u001a\u00020\u00132\u0006\u0010s\u001a\u00020#2\u0006\u0010t\u001a\u00020\u00162\u0006\u00107\u001a\u00020#2\u0006\u0010v\u001a\u00020uH\u0002¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020#H\u0002¢\u0006\u0004\by\u0010/J\u000f\u0010z\u001a\u000205H\u0002¢\u0006\u0004\bz\u0010{J\"\u0010\u007f\u001a\u00020\u00132\b\u0010}\u001a\u0004\u0018\u00010|2\u0006\u0010~\u001a\u00020\u0016H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020\u0013H\u0002¢\u0006\u0005\b\u0081\u0001\u0010\u0015J\u001d\u0010\u0083\u0001\u001a\u00020\u00132\t\u0010}\u001a\u0005\u0018\u00010\u0082\u0001H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0013\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bM\u0010\u008c\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010\u008d\u0001R\u001a\u0010\f\u001a\u00060\nj\u0002`\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u008e\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bp\u0010\u008f\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0090\u0001R\u0017\u0010\u0092\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0091\u0001R\u0016\u0010\u0094\u0001\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bd\u0010\u0093\u0001R\u0016\u0010\u0095\u0001\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bF\u0010\u0093\u0001¨\u0006\u0096\u0001"}, d2 = {"Lcom/heytap/health/video/depth/gl/DepthPreviewDrawPipeline;", "", "Lcom/oplus/aiunit/vision/sm5;", "state", "Lcom/heytap/health/video/depth/gl/a;", "programs", "Lcom/oplus/aiunit/vision/ym5;", "overlayTextures", "Lcom/oplus/aiunit/vision/an5;", "mainTrackHold", "Lcom/oplus/aiunit/vision/ye8;", "Lcom/heytap/health/video/depth/GlVideoOverlayManager;", "glVideoOverlays", "Lcom/oplus/aiunit/vision/yn5;", "topSprites", "Lcom/heytap/health/video/depth/h$b;", "host", "<init>", "(Lcom/oplus/aiunit/vision/sm5;Lcom/heytap/health/video/depth/gl/a;Lcom/oplus/aiunit/vision/ym5;Lcom/oplus/aiunit/vision/an5;Lcom/oplus/aiunit/vision/ye8;Lcom/oplus/aiunit/vision/yn5;Lcom/heytap/health/video/depth/h$b;)V", "", "U", "()V", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(II)V", "a0", "Landroid/graphics/Bitmap;", "backgroundMask", "m0", "(Landroid/graphics/Bitmap;)V", "d0", "b0", "g0", "", "fromUserScale", "n0", "(Z)V", "d", "Z", "n", "f0", "e0", "X", "Y", "j0", "()Z", "z", "C", "x", "w", "textureId", "", "alpha", "fillViewport", "H", "(IFZ)V", "skipSlotOutside", CmcdData.STREAMING_FORMAT_SS, "N", UserInfo.SEX_FEMALE, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/nio/FloatBuffer;", "quad", "straightRgb", "D", "(ILjava/nio/FloatBuffer;FZ)V", "K", ExifInterface.LONGITUDE_EAST, "j", "sourceTexId", "targetFboId", "r", "(IIII)V", "S", "P", "c", "source", "o", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "Q", "l0", "i0", "h0", "k0", "G", "Lcom/oplus/aiunit/vision/i9n;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/i9n;", "Lcom/oplus/aiunit/vision/azd;", TtmlNode.TAG_P, "()Lcom/oplus/aiunit/vision/azd;", "forDepthEffect", "Lkotlin/Pair;", "p0", "(Z)Lkotlin/Pair;", "slotMaskAsDepthOff", "t", "B", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "L", "y", "J", "I", CmcdData.STREAM_TYPE_LIVE, "(I)V", "Lcom/oplus/aiunit/vision/hpe;", UserInfo.SEX_OTHER, "()Lcom/oplus/aiunit/vision/hpe;", "k", "spec", "f", "(Lcom/oplus/aiunit/vision/hpe;)V", "c0", "drawn", "plateTexId", "", "pass", ExifInterface.GPS_DIRECTION_TRUE, "(ZIZLjava/lang/String;)V", "R", ExifInterface.LONGITUDE_WEST, "()F", "Lcom/heytap/health/video/depth/gl/a$c;", "handles", "textureUnit", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/health/video/depth/gl/a$c;I)V", "e", "Lcom/heytap/health/video/depth/gl/a$b;", "g", "(Lcom/heytap/health/video/depth/gl/a$b;)V", "", "q", "()[F", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/sm5;", "b", "Lcom/heytap/health/video/depth/gl/a;", "Lcom/oplus/aiunit/vision/ym5;", "Lcom/oplus/aiunit/vision/an5;", "Lcom/oplus/aiunit/vision/ye8;", "Lcom/oplus/aiunit/vision/yn5;", "Lcom/heytap/health/video/depth/h$b;", "[F", "topSpriteNdcCorners", "Ljava/nio/FloatBuffer;", "topSpriteNdcBuffer", "topSpriteUvBuffer", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthPreviewDrawPipeline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthPreviewDrawPipeline.kt\ncom/heytap/health/video/depth/gl/DepthPreviewDrawPipeline\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1662:1\n1#2:1663\n*E\n"})
/* loaded from: classes10.dex */
public final class DepthPreviewDrawPipeline {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final sm5 state;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final a programs;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ym5 overlayTextures;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final an5 mainTrackHold;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ye8 glVideoOverlays;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final yn5 topSprites;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final h.b host;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final float[] topSpriteNdcCorners;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer topSpriteNdcBuffer;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer topSpriteUvBuffer;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/video/depth/gl/DepthPreviewDrawPipeline$b;", "", "", "slotMaskTextureId", "", "slotMaskModeOn", "slotBgMaskTextureId", "slotBgMaskModeOn", "<init>", "(IZIZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "d", "b", "Z", "c", "()Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.depth.gl.DepthPreviewDrawPipeline$b, reason: from toString */
    public static final /* data */ class QuadMaskSelection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int slotMaskTextureId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean slotMaskModeOn;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int slotBgMaskTextureId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean slotBgMaskModeOn;

        public QuadMaskSelection(int i, boolean z, int i2, boolean z2) {
            this.slotMaskTextureId = i;
            this.slotMaskModeOn = z;
            this.slotBgMaskTextureId = i2;
            this.slotBgMaskModeOn = z2;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getSlotBgMaskModeOn() {
            return this.slotBgMaskModeOn;
        }

        /* renamed from: b, reason: from getter */
        public final int getSlotBgMaskTextureId() {
            return this.slotBgMaskTextureId;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getSlotMaskModeOn() {
            return this.slotMaskModeOn;
        }

        /* renamed from: d, reason: from getter */
        public final int getSlotMaskTextureId() {
            return this.slotMaskTextureId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuadMaskSelection)) {
                return false;
            }
            QuadMaskSelection quadMaskSelection = (QuadMaskSelection) other;
            return this.slotMaskTextureId == quadMaskSelection.slotMaskTextureId && this.slotMaskModeOn == quadMaskSelection.slotMaskModeOn && this.slotBgMaskTextureId == quadMaskSelection.slotBgMaskTextureId && this.slotBgMaskModeOn == quadMaskSelection.slotBgMaskModeOn;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.slotMaskTextureId) * 31) + Boolean.hashCode(this.slotMaskModeOn)) * 31) + Integer.hashCode(this.slotBgMaskTextureId)) * 31) + Boolean.hashCode(this.slotBgMaskModeOn);
        }

        @NotNull
        public String toString() {
            return "QuadMaskSelection(slotMaskTextureId=" + this.slotMaskTextureId + ", slotMaskModeOn=" + this.slotMaskModeOn + ", slotBgMaskTextureId=" + this.slotBgMaskTextureId + ", slotBgMaskModeOn=" + this.slotBgMaskModeOn + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VerticalGravity.values().length];
            try {
                iArr[VerticalGravity.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VerticalGravity.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VerticalGravity.BOTTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DepthPreviewDrawPipeline(@NotNull sm5 state, @NotNull a programs, @NotNull ym5 overlayTextures, @NotNull an5 mainTrackHold, @NotNull ye8 glVideoOverlays, @NotNull yn5 topSprites, @NotNull h.b host) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(programs, "programs");
        Intrinsics.checkNotNullParameter(overlayTextures, "overlayTextures");
        Intrinsics.checkNotNullParameter(mainTrackHold, "mainTrackHold");
        Intrinsics.checkNotNullParameter(glVideoOverlays, "glVideoOverlays");
        Intrinsics.checkNotNullParameter(topSprites, "topSprites");
        Intrinsics.checkNotNullParameter(host, "host");
        this.state = state;
        this.programs = programs;
        this.overlayTextures = overlayTextures;
        this.mainTrackHold = mainTrackHold;
        this.glVideoOverlays = glVideoOverlays;
        this.topSprites = topSprites;
        this.host = host;
        this.topSpriteNdcCorners = new float[8];
        wm5 wm5Var = wm5.a;
        this.topSpriteNdcBuffer = wm5Var.c(new float[8]);
        this.topSpriteUvBuffer = wm5Var.c(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
    }

    public static final Unit M(int i, int i2, DepthPreviewDrawPipeline depthPreviewDrawPipeline, int i3, float f, float f2, float f3, Matrix hostMatrix) {
        Intrinsics.checkNotNullParameter(hostMatrix, "hostMatrix");
        wd8.a.k(hostMatrix, f2, f3, i, i2, depthPreviewDrawPipeline.topSpriteNdcCorners, depthPreviewDrawPipeline.topSpriteNdcBuffer);
        GLES20.glBindTexture(3553, i3);
        GLES20.glUniform1f(depthPreviewDrawPipeline.programs.getMAlphaHandle(), f);
        if (depthPreviewDrawPipeline.programs.getMPosHandle() >= 0) {
            depthPreviewDrawPipeline.topSpriteNdcBuffer.position(0);
            GLES20.glEnableVertexAttribArray(depthPreviewDrawPipeline.programs.getMPosHandle());
            GLES20.glVertexAttribPointer(depthPreviewDrawPipeline.programs.getMPosHandle(), 2, 5126, false, 0, (Buffer) depthPreviewDrawPipeline.topSpriteNdcBuffer);
        }
        if (depthPreviewDrawPipeline.programs.getMUvHandle() >= 0) {
            depthPreviewDrawPipeline.topSpriteUvBuffer.position(0);
            GLES20.glEnableVertexAttribArray(depthPreviewDrawPipeline.programs.getMUvHandle());
            GLES20.glVertexAttribPointer(depthPreviewDrawPipeline.programs.getMUvHandle(), 2, 5126, false, 0, (Buffer) depthPreviewDrawPipeline.topSpriteUvBuffer);
        }
        GLES20.glDrawArrays(5, 0, 4);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void o0(DepthPreviewDrawPipeline depthPreviewDrawPipeline, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        depthPreviewDrawPipeline.n0(z);
    }

    public static /* synthetic */ Pair q0(DepthPreviewDrawPipeline depthPreviewDrawPipeline, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = depthPreviewDrawPipeline.state.getDepthEffectEnabled();
        }
        return depthPreviewDrawPipeline.p0(z);
    }

    public static /* synthetic */ void u(DepthPreviewDrawPipeline depthPreviewDrawPipeline, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        depthPreviewDrawPipeline.t(z);
    }

    public static final Unit v(int i, int i2, DepthPreviewDrawPipeline depthPreviewDrawPipeline, int i3, int i4, int i5, int i6, int i7) {
        GLES20.glUniform1i(i, 0);
        GLES20.glUniformMatrix4fv(i2, 1, false, depthPreviewDrawPipeline.state.getTexMatrix(), 0);
        GLES20.glUniform2f(i3, depthPreviewDrawPipeline.state.getVisibleWidth(), depthPreviewDrawPipeline.state.getVisibleHeight());
        GLES20.glUniform2f(i4, depthPreviewDrawPipeline.state.getPanX(), depthPreviewDrawPipeline.state.getPanY());
        GLES20.glUniform1i(i5, depthPreviewDrawPipeline.state.getVideoRotationDegrees());
        depthPreviewDrawPipeline.programs.b(i6, i7);
        GLES20.glDrawArrays(5, 0, 4);
        depthPreviewDrawPipeline.programs.U0(i6, i7);
        return Unit.INSTANCE;
    }

    public final void A() {
        if (q4h.a.d(this.state) || this.state.getOverlayTextureId() == 0) {
            return;
        }
        GLES20.glUseProgram(this.programs.getMiddleProgram());
        h(this.programs.getMiddleRingHandles(), 33985);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.state.getOverlayTextureId());
        GLES20.glUniform1i(this.programs.getMTexHandle(), 0);
        GLES20.glUniform1f(this.programs.getMAlphaHandle(), this.state.getMiddleAlpha());
        i(false);
        a aVar = this.programs;
        aVar.b(aVar.getMPosHandle(), this.programs.getMUvHandle());
        GLES20.glDrawArrays(5, 0, 4);
        a aVar2 = this.programs;
        aVar2.U0(aVar2.getMPosHandle(), this.programs.getMUvHandle());
        GLES20.glBindTexture(3553, 0);
    }

    public final void B() {
        xl6.Handles outlineHandles;
        QuadMaskSelection quadMaskSelection;
        float[] fArr;
        if (this.state.getHasPresentedStageFrame() && (outlineHandles = this.programs.getOutlineHandles()) != null) {
            boolean z = this.state.getDepthEffectEnabled() && this.state.getUseSplitVideoSampling();
            if (z) {
                quadMaskSelection = new QuadMaskSelection(this.state.getFgMaskTextureId(), this.state.getUserMaskEffectEnabled() && this.state.getFgMaskTextureId() != 0, this.state.getBgMaskTextureId(), false);
            } else {
                boolean z2 = this.state.getUserMaskEffectEnabled() && this.state.getBgMaskTextureId() != 0;
                quadMaskSelection = new QuadMaskSelection(this.state.getBgMaskTextureId(), z2, this.state.getFgMaskTextureId(), bn5.a(z2, this.state.getFgMaskTextureId(), this.state.getCutoutEnabled(), this.state.getDepthEffectEnabled(), this.state.getStaticBgPortraitVideoMode()));
            }
            boolean zS = S();
            if (zS) {
                float fCoerceAtLeast = RangesKt.coerceAtLeast(this.state.getViewWidthPx(), 1.0f);
                float fCoerceAtLeast2 = RangesKt.coerceAtLeast(this.state.getViewHeightPx(), 1.0f);
                float bRingOffsetLeftPx = this.state.getBRingOffsetLeftPx();
                float bRingOffsetTopPx = this.state.getBRingOffsetTopPx();
                fArr = new float[]{RangesKt.coerceIn(bRingOffsetLeftPx / fCoerceAtLeast, 0.0f, 1.0f), RangesKt.coerceIn(bRingOffsetTopPx / fCoerceAtLeast2, 0.0f, 1.0f), RangesKt.coerceIn((bRingOffsetLeftPx + this.state.getContentWidthPx()) / fCoerceAtLeast, 0.0f, 1.0f), RangesKt.coerceIn((bRingOffsetTopPx + this.state.getContentHeightPx()) / fCoerceAtLeast2, 0.0f, 1.0f)};
            } else {
                fArr = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
            }
            float[] fArr2 = fArr;
            xl6 xl6Var = xl6.a;
            int videoTextureId = this.state.getVideoTextureId();
            float[] texMatrix = this.state.getTexMatrix();
            OutlineMaskParams outlineParams = this.state.getOutlineParams();
            float visibleWidth = this.state.getVisibleWidth();
            float visibleHeight = this.state.getVisibleHeight();
            float panX = this.state.getPanX();
            float panY = this.state.getPanY();
            int videoRotationDegrees = this.state.getVideoRotationDegrees();
            float portraitCenterX = z ? this.state.getPortraitCenterX() : 0.0f;
            float portraitCenterY = z ? this.state.getPortraitCenterY() : 0.0f;
            float portraitScaleX = z ? this.state.getPortraitScaleX() : 1.0f;
            float portraitScaleY = z ? this.state.getPortraitScaleY() : 1.0f;
            int slotMaskTextureId = quadMaskSelection.getSlotMaskTextureId();
            int slotBgMaskTextureId = quadMaskSelection.getSlotBgMaskTextureId();
            boolean slotMaskModeOn = quadMaskSelection.getSlotMaskModeOn();
            boolean slotBgMaskModeOn = quadMaskSelection.getSlotBgMaskModeOn();
            int viewWidthPx = this.state.getViewWidthPx();
            int viewHeightPx = this.state.getViewHeightPx();
            xl6Var.d(outlineHandles, videoTextureId, texMatrix, outlineParams, visibleWidth, visibleHeight, panX, panY, videoRotationDegrees, portraitCenterX, portraitCenterY, portraitScaleX, portraitScaleY, slotMaskTextureId, slotBgMaskTextureId, slotMaskModeOn, slotBgMaskModeOn, viewWidthPx, viewHeightPx, this.programs.getVertexBuffer(), this.programs.getUvBuffer(), new DepthPreviewDrawPipeline$drawOutlineLayer$1(this.overlayTextures), (62914560 & 4194304) != 0 ? false : zS, (62914560 & 8388608) != 0 ? new float[]{0.0f, 0.0f, 0.0f, 0.0f} : fArr2, (62914560 & 16777216) != 0 ? viewWidthPx : 0, (62914560 & 33554432) != 0 ? viewHeightPx : 0);
        }
    }

    public final void C() {
        if (h0()) {
            B();
        }
    }

    public final void D(int textureId, @NotNull FloatBuffer quad, float alpha, boolean straightRgb) {
        Intrinsics.checkNotNullParameter(quad, "quad");
        if (textureId == 0) {
            return;
        }
        GLES20.glUseProgram(this.programs.getMiddleProgram());
        e();
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, textureId);
        GLES20.glUniform1i(this.programs.getMTexHandle(), 0);
        GLES20.glUniform1f(this.programs.getMAlphaHandle(), alpha);
        i(straightRgb);
        a aVar = this.programs;
        aVar.d(aVar.getMPosHandle(), this.programs.getMUvHandle(), quad);
        GLES20.glDrawArrays(5, 0, 4);
        a aVar2 = this.programs;
        aVar2.U0(aVar2.getMPosHandle(), this.programs.getMUvHandle());
        GLES20.glBindTexture(3553, 0);
    }

    public final void E() {
        if (this.state.getUseStaticBgFgImages()) {
            I();
            return;
        }
        if (this.state.getHasPresentedStageFrame()) {
            GLES20.glUseProgram(this.programs.getPortraitProgram());
            boolean z = this.state.getUserMaskEffectEnabled() && this.state.getFgMaskTextureId() != 0;
            this.overlayTextures.b(33985, this.programs.getPSlotMaskHandle(), this.state.getFgMaskTextureId());
            GLES20.glBindTexture(36197, this.state.getVideoTextureId());
            GLES20.glUniform1i(this.programs.getPTexHandle(), 0);
            GLES20.glUniformMatrix4fv(this.programs.getPTexMatrixHandle(), 1, false, this.state.getTexMatrix(), 0);
            GLES20.glUniform1f(this.programs.getPThresholdHandle(), this.state.getMaskThreshold());
            GLES20.glUniform1f(this.programs.getPSoftnessHandle(), this.state.getMaskSoftness());
            Pair<Float, Float> pairG = VideoOrientation.a.g(this.state.getPortraitFrameWidth(), this.state.getPortraitFrameHeight(), this.state.getPortraitRotationDegrees(), this.state.getPortraitRotationDegrees());
            GLES20.glUniform2f(this.programs.getPContentTexelHandle(), pairG.component1().floatValue(), pairG.component2().floatValue());
            GLES20.glUniform2f(this.programs.getPCenterHandle(), this.state.getPortraitCenterX(), this.state.getPortraitCenterY());
            GLES20.glUniform2f(this.programs.getPScaleHandle(), this.state.getPortraitScaleX(), this.state.getPortraitScaleY());
            GLES20.glUniform2f(this.programs.getPVisibleHandle(), this.state.getVisibleWidth(), this.state.getVisibleHeight());
            GLES20.glUniform2f(this.programs.getPPanHandle(), this.state.getPanX(), this.state.getPanY());
            GLES20.glUniform1i(this.programs.getPRotationHandle(), this.state.getVideoRotationDegrees());
            GLES20.glUniform1f(this.programs.getPSlotMaskModeHandle(), z ? 1.0f : 0.0f);
            g(this.programs.getPortraitRingRemapHandles());
            a aVar = this.programs;
            aVar.b(aVar.getPPosHandle(), this.programs.getPUvHandle());
            GLES20.glDrawArrays(5, 0, 4);
            a aVar2 = this.programs;
            aVar2.U0(aVar2.getPPosHandle(), this.programs.getPUvHandle());
            GLES20.glBindTexture(36197, 0);
        }
    }

    public final void F() {
        if (q4h.a.d(this.state) || this.state.getSlotBackOverlayTextureId() == 0) {
            return;
        }
        GLES20.glUseProgram(this.programs.getMiddleProgram());
        h(this.programs.getMiddleRingHandles(), 33985);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.state.getSlotBackOverlayTextureId());
        GLES20.glUniform1i(this.programs.getMTexHandle(), 0);
        GLES20.glUniform1f(this.programs.getMAlphaHandle(), this.state.getSlotBackOverlayAlpha());
        i(false);
        a aVar = this.programs;
        aVar.b(aVar.getMPosHandle(), this.programs.getMUvHandle());
        GLES20.glDrawArrays(5, 0, 4);
        a aVar2 = this.programs;
        aVar2.U0(aVar2.getMPosHandle(), this.programs.getMUvHandle());
        GLES20.glBindTexture(3553, 0);
    }

    public final void G() {
        boolean zI0 = i0();
        boolean z = this.state.getStaticBgPortraitVideoMode() && this.state.getDepthEffectEnabled();
        boolean zK0 = k0();
        if (this.state.getDebugHybridDepthDrawLogCount() < 6) {
            sm5 sm5Var = this.state;
            sm5Var.u1(sm5Var.getDebugHybridDepthDrawLogCount() + 1);
            tho.d("SingleVideoDepthGlRenderer", "fact drawStage hybrid=" + this.state.getStaticBgPortraitVideoMode() + " depth=" + this.state.getDepthEffectEnabled() + " outline=" + this.state.getOutlineEffectEnabled() + " split=" + this.state.getUseSplitVideoSampling() + " presented=" + this.state.getHasPresentedStageFrame() + " skipOes=" + zK0 + " wouldSkipLegacy=" + z + " outlineSlotBase=" + zI0 + " bgTex=" + this.state.getStaticBgTextureId() + " plateTex=" + this.state.getStaticPlateTextureId() + " bgMask=" + this.state.getBgMaskTextureId() + " fgMask=" + this.state.getFgMaskTextureId() + " userMask=" + this.state.getUserMaskEffectEnabled() + " buf=" + this.state.getVideoBufferWidth() + "x" + this.state.getVideoBufferHeight() + " (gate≠pixels)");
        }
        q4h q4hVar = q4h.a;
        if (!q4hVar.d(this.state)) {
            N();
        }
        if (!zK0) {
            if (zI0 && this.state.getHasPresentedStageFrame()) {
                t(true);
            }
            s(zI0);
        }
        F();
        if (q4hVar.c(this.state)) {
            this.glVideoOverlays.k();
        } else {
            this.glVideoOverlays.l(false, this.state.getViewWidthPx(), this.state.getViewHeightPx(), p(), m());
        }
        A();
        w();
        if (j0()) {
            E();
        }
        if (h0()) {
            B();
        }
        if (q4hVar.c(this.state)) {
            return;
        }
        this.glVideoOverlays.l(true, this.state.getViewWidthPx(), this.state.getViewHeightPx(), p(), m());
    }

    public final void H(int textureId, float alpha, boolean fillViewport) {
        if (fillViewport && textureId == this.state.getStaticPlateTextureId()) {
            T(true, textureId, true, "overlay");
        }
        GLES20.glUseProgram(this.programs.getStaticBgProgram());
        GLES20.glUniform1f(this.programs.getStaticBgGreenCutoutHandle(), 0.0f);
        GLES20.glUniform1f(this.programs.getStaticBgSlotMaskModeHandle(), 0.0f);
        GLES20.glUniform1f(this.programs.getStaticBgSlotFgMaskModeHandle(), 0.0f);
        GLES20.glUniform1f(this.programs.getStaticBgAlphaHandle(), alpha);
        GLES20.glUniform1f(this.programs.getStaticBgOpaqueMaskOutsideHandle(), 0.0f);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, textureId);
        GLES20.glUniform1i(this.programs.getStaticBgTexHandle(), 0);
        GLES20.glUniformMatrix4fv(this.programs.getStaticBgTexMatrixHandle(), 1, false, this.state.getIdentityTexMatrix(), 0);
        if (fillViewport) {
            GLES20.glUniform2f(this.programs.getStaticBgVisibleHandle(), 1.0f, 1.0f);
            GLES20.glUniform2f(this.programs.getStaticBgPanHandle(), 0.0f, 0.0f);
            GLES20.glUniform1i(this.programs.getStaticBgRotationHandle(), 0);
        } else {
            GLES20.glUniform2f(this.programs.getStaticBgVisibleHandle(), this.state.getVisibleWidth(), this.state.getVisibleHeight());
            GLES20.glUniform2f(this.programs.getStaticBgPanHandle(), this.state.getPanX(), this.state.getPanY());
            GLES20.glUniform1i(this.programs.getStaticBgRotationHandle(), this.state.getVideoRotationDegrees());
        }
        a aVar = this.programs;
        aVar.b(aVar.getStaticBgPosHandle(), this.programs.getStaticBgUvHandle());
        GLES20.glDrawArrays(5, 0, 4);
        a aVar2 = this.programs;
        aVar2.U0(aVar2.getStaticBgPosHandle(), this.programs.getStaticBgUvHandle());
        GLES20.glBindTexture(3553, 0);
    }

    public final void I() {
        if (this.state.getStaticFgTextureId() == 0) {
            return;
        }
        GLES20.glUseProgram(this.programs.getStaticFgProgram());
        boolean zE = bn5.e(this.state.getDepthEffectEnabled(), this.state.getCutoutEnabled(), this.state.getUserMaskEffectEnabled());
        boolean zD = bn5.d(this.state.getDepthEffectEnabled(), this.state.getCutoutEnabled(), this.state.getUserMaskEffectEnabled(), this.state.getBgMaskTextureId(), this.state.getFgMaskTextureId());
        int bgMaskTextureId = zE ? this.state.getBgMaskTextureId() : this.state.getFgMaskTextureId();
        boolean zF = bn5.f(this.state.getDepthEffectEnabled(), this.state.getCutoutEnabled());
        this.overlayTextures.b(33985, this.programs.getStaticFgSlotMaskHandle(), bgMaskTextureId);
        this.overlayTextures.b(33986, this.programs.getStaticFgSlotBgMaskHandle(), this.state.getBgMaskTextureId());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.state.getStaticFgTextureId());
        GLES20.glUniform1i(this.programs.getStaticFgTexHandle(), 0);
        GLES20.glUniformMatrix4fv(this.programs.getStaticFgTexMatrixHandle(), 1, false, this.state.getIdentityTexMatrix(), 0);
        GLES20.glUniform2f(this.programs.getStaticFgVisibleHandle(), this.state.getVisibleWidth(), this.state.getVisibleHeight());
        GLES20.glUniform2f(this.programs.getStaticFgPanHandle(), this.state.getPanX(), this.state.getPanY());
        GLES20.glUniform1i(this.programs.getStaticFgRotationHandle(), this.state.getVideoRotationDegrees());
        GLES20.glUniform1f(this.programs.getStaticFgSlotMaskModeHandle(), zD ? 1.0f : 0.0f);
        GLES20.glUniform1f(this.programs.getStaticFgSlotBgMaskModeHandle(), zF ? 1.0f : 0.0f);
        GLES20.glUniform1f(this.programs.getStaticFgAlphaHandle(), this.state.getStaticFgAlpha());
        GLES20.glUniform2f(this.programs.getStaticFgCenterHandle(), this.state.getPortraitCenterX(), this.state.getPortraitCenterY());
        GLES20.glUniform2f(this.programs.getStaticFgScaleHandle(), this.state.getPortraitScaleX(), this.state.getPortraitScaleY());
        g(this.programs.getStaticFgRingRemapHandles());
        a aVar = this.programs;
        aVar.b(aVar.getStaticFgPosHandle(), this.programs.getStaticFgUvHandle());
        GLES20.glDrawArrays(5, 0, 4);
        a aVar2 = this.programs;
        aVar2.U0(aVar2.getStaticFgPosHandle(), this.programs.getStaticFgUvHandle());
        GLES20.glBindTexture(3553, 0);
    }

    public final void J() {
        if (this.state.getStaticBgTextureId() == 0) {
            return;
        }
        GLES20.glUseProgram(this.programs.getStaticBgProgram());
        boolean zBooleanValue = bn5.c(DepthPreviewStage.STATIC_BG_FG, this.state.getUserMaskEffectEnabled(), this.state.getBgMaskTextureId(), this.state.getFgMaskTextureId()).component1().booleanValue();
        boolean zB = bn5.b(zBooleanValue, this.state.getFgMaskTextureId(), this.state.getCutoutEnabled(), this.state.getDepthEffectEnabled(), false, 16, null);
        GLES20.glUniform1f(this.programs.getStaticBgGreenCutoutHandle(), this.state.getCutoutEnabled() ? 1.0f : 0.0f);
        GLES20.glUniform3f(this.programs.getStaticBgCutoutColorHandle(), this.state.getCutoutColorRgb()[0], this.state.getCutoutColorRgb()[1], this.state.getCutoutColorRgb()[2]);
        GLES20.glUniform1f(this.programs.getStaticBgSlotMaskModeHandle(), zBooleanValue ? 1.0f : 0.0f);
        GLES20.glUniform1f(this.programs.getStaticBgSlotFgMaskModeHandle(), zB ? 1.0f : 0.0f);
        GLES20.glUniform1f(this.programs.getStaticBgAlphaHandle(), this.state.getStaticBgAlpha());
        GLES20.glUniform3f(this.programs.getStaticBgMaskOutsideColorHandle(), this.state.getMaskOutsideColorRgb()[0], this.state.getMaskOutsideColorRgb()[1], this.state.getMaskOutsideColorRgb()[2]);
        GLES20.glUniform1f(this.programs.getStaticBgOpaqueMaskOutsideHandle(), W());
        GLES20.glUniform1f(this.programs.getStaticBgMaskOutsideVideoAlphaHandle(), RangesKt.coerceIn(this.state.getMaskOutsideVideoAlpha(), 0.0f, 1.0f));
        this.overlayTextures.b(33985, this.programs.getStaticBgSlotMaskHandle(), this.state.getBgMaskTextureId());
        this.overlayTextures.b(33986, this.programs.getStaticBgSlotFgMaskHandle(), this.state.getFgMaskTextureId());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.state.getStaticBgTextureId());
        GLES20.glUniform1i(this.programs.getStaticBgTexHandle(), 0);
        GLES20.glUniformMatrix4fv(this.programs.getStaticBgTexMatrixHandle(), 1, false, this.state.getIdentityTexMatrix(), 0);
        GLES20.glUniform2f(this.programs.getStaticBgVisibleHandle(), this.state.getVisibleWidth(), this.state.getVisibleHeight());
        GLES20.glUniform2f(this.programs.getStaticBgPanHandle(), this.state.getPanX(), this.state.getPanY());
        GLES20.glUniform1i(this.programs.getStaticBgRotationHandle(), this.state.getVideoRotationDegrees());
        h(this.programs.getStaticBgRingHandles(), 33987);
        a aVar = this.programs;
        aVar.b(aVar.getStaticBgPosHandle(), this.programs.getStaticBgUvHandle());
        GLES20.glDrawArrays(5, 0, 4);
        a aVar2 = this.programs;
        aVar2.U0(aVar2.getStaticBgPosHandle(), this.programs.getStaticBgUvHandle());
        GLES20.glBindTexture(3553, 0);
    }

    public final void K() {
        if (q4h.a.d(this.state)) {
            return;
        }
        this.topSprites.n();
        int topOverlayTextureId = this.state.getTopOverlayTextureId();
        if (topOverlayTextureId != 0 || this.topSprites.i()) {
            GLES20.glUseProgram(this.programs.getMiddleProgram());
            h(this.programs.getMiddleRingHandles(), 33985);
            GLES20.glActiveTexture(33984);
            GLES20.glUniform1i(this.programs.getMTexHandle(), 0);
            i(false);
            if (topOverlayTextureId != 0) {
                GLES20.glBindTexture(3553, topOverlayTextureId);
                GLES20.glUniform1f(this.programs.getMAlphaHandle(), this.state.getTopOverlayAlpha());
                a aVar = this.programs;
                aVar.b(aVar.getMPosHandle(), this.programs.getMUvHandle());
                GLES20.glDrawArrays(5, 0, 4);
            }
            L();
            a aVar2 = this.programs;
            aVar2.U0(aVar2.getMPosHandle(), this.programs.getMUvHandle());
            GLES20.glBindTexture(3553, 0);
        }
    }

    public final void L() {
        final int viewWidthPx = this.state.getViewWidthPx();
        final int viewHeightPx = this.state.getViewHeightPx();
        if (viewWidthPx <= 0 || viewHeightPx <= 0) {
            return;
        }
        this.topSprites.h(new Function5() { // from class: com.oplus.aiunit.vision.qm5
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return DepthPreviewDrawPipeline.M(viewWidthPx, viewHeightPx, this, ((Integer) obj).intValue(), ((Float) obj2).floatValue(), ((Float) obj3).floatValue(), ((Float) obj4).floatValue(), (Matrix) obj5);
            }
        });
    }

    public final void N() {
        if (q4h.a.d(this.state) || this.state.getUnderVideoOverlayTextureId() == 0) {
            return;
        }
        GLES20.glUseProgram(this.programs.getMiddleProgram());
        h(this.programs.getMiddleRingHandles(), 33985);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, this.state.getUnderVideoOverlayTextureId());
        GLES20.glUniform1i(this.programs.getMTexHandle(), 0);
        GLES20.glUniform1f(this.programs.getMAlphaHandle(), this.state.getUnderVideoOverlayAlpha());
        i(false);
        a aVar = this.programs;
        aVar.b(aVar.getMPosHandle(), this.programs.getMUvHandle());
        GLES20.glDrawArrays(5, 0, 4);
        a aVar2 = this.programs;
        aVar2.U0(aVar2.getMPosHandle(), this.programs.getMUvHandle());
        GLES20.glBindTexture(3553, 0);
    }

    public final PlayerPresentationShapeSpec O() {
        PlayerPresentationShapeSpec shapeSpec;
        if (!S()) {
            return this.state.getPresentationShapeSpec();
        }
        RingPreviewParams ringPreviewParams = this.state.getRingPreviewParams();
        return (ringPreviewParams == null || (shapeSpec = ringPreviewParams.getShapeSpec()) == null) ? this.state.getPresentationShapeSpec() : shapeSpec;
    }

    public final boolean P() {
        if (this.state.getUseStaticBgFgImages()) {
            return true;
        }
        return this.state.getUseSplitVideoSampling() ? this.state.getPortraitFrameWidth() > 0 && this.state.getPortraitFrameHeight() > 0 : this.state.getOriginalFrameWidth() > 0 && this.state.getOriginalFrameHeight() > 0;
    }

    public final boolean Q() {
        return this.state.getOutlineEffectEnabled() && !this.state.getDepthEffectEnabled() && this.state.getIsFusedStage() && !this.state.getUseStaticBgFgImages();
    }

    public final boolean R() {
        return (!this.state.getMaskOutsidePreviewEnabled() || this.state.getExportFboCaptureActive() || this.state.getStaticBgPortraitVideoMode()) ? false : true;
    }

    public final boolean S() {
        RingPreviewParams ringPreviewParams = this.state.getRingPreviewParams();
        return (ringPreviewParams == null || !ringPreviewParams.j() || this.state.getExportFboCaptureActive() || this.state.getStaticBgPortraitVideoMode()) ? false : true;
    }

    public final void T(boolean drawn, int plateTexId, boolean fillViewport, String pass) {
        StringBuilder sb = new StringBuilder();
        sb.append(pass);
        sb.append('|');
        sb.append(drawn ? "draw" : "skip");
        sb.append("|tex=");
        sb.append(plateTexId);
        sb.append("|plateTex=");
        sb.append(this.state.getStaticPlateTextureId());
        sb.append("|bgTex=");
        sb.append(this.state.getStaticBgTextureId());
        sb.append("|fill=");
        sb.append(fillViewport);
        sb.append("|static=");
        sb.append(this.state.getUseStaticBgFgImages());
        sb.append("|hybrid=");
        sb.append(this.state.getStaticBgPortraitVideoMode());
        sb.append("|pending=");
        sb.append(this.state.getPendingStaticPlateBitmap() != null);
        String string = sb.toString();
        if (Intrinsics.areEqual(string, this.state.getBorderPlateDrawLogKey())) {
            return;
        }
        this.state.h1(string);
        tho.d("SingleVideoDepthGlRenderer", "BorderPreview drawBorderPlateOverlay " + string);
    }

    public final void U() {
        boolean z = this.overlayTextures.e() || this.topSprites.j();
        this.overlayTextures.o();
        this.topSprites.n();
        if (z) {
            this.state.n1(true);
        }
        if (!this.state.getUseStaticBgFgImages()) {
            SurfaceTexture surfaceTexture = this.state.getSurfaceTexture();
            if (surfaceTexture == null || !this.mainTrackHold.v(surfaceTexture)) {
                return;
            }
        } else if (!this.state.getContentDirty() && !this.mainTrackHold.getMainTrackTransitionHoldActive() && !this.glVideoOverlays.s()) {
            return;
        }
        if (this.state.getComposeFboId() == 0 || this.state.getComposeFboTexId() == 0) {
            X();
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
            x();
            G();
            K();
        } else {
            GLES20.glBindFramebuffer(36160, this.state.getComposeFboId());
            GLES20.glViewport(0, 0, this.state.getViewWidthPx(), this.state.getViewHeightPx());
            X();
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
            x();
            G();
            K();
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glViewport(0, 0, this.state.getViewWidthPx(), this.state.getViewHeightPx());
            Y();
            GLES20.glClear(16384);
            y();
        }
        if (this.state.getUseStaticBgFgImages() && !this.mainTrackHold.getMainTrackTransitionHoldActive() && !this.glVideoOverlays.s() && this.glVideoOverlays.e() && this.glVideoOverlays.g()) {
            this.state.D1(true);
            this.state.n1(false);
        }
    }

    public final void V(int width, int height) {
        GLES20.glViewport(0, 0, width, height);
        this.state.P2(RangesKt.coerceAtLeast(width, 1));
        this.state.O2(RangesKt.coerceAtLeast(height, 1));
        a0();
        c0(this.state.getViewWidthPx(), this.state.getViewHeightPx());
        this.mainTrackHold.w();
        b0();
        this.state.n1(true);
    }

    public final float W() {
        return R() ? 1.0f : 0.0f;
    }

    public final void X() {
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
    }

    public final void Y() {
        boolean zB = cwe.a.b(this.state.getPresentationShapeSpec().getShape());
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        if (!zB) {
            GLES20.glDisable(3042);
        } else {
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(1, 771);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0143, code lost:
    
        if (r3 != 270) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0145, code lost:
    
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x015f, code lost:
    
        if (r3 != 270) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Z() {
        float f;
        float f2;
        float f3;
        if (this.state.getUseStaticBgFgImages()) {
            return;
        }
        boolean zQ = Q();
        boolean z = this.state.getUseSplitVideoSampling() || (this.state.getFusedLeftHalfBgMode() && this.state.getDepthEffectEnabled());
        Triple triple = (!zQ || this.state.getPortraitFrameWidth() <= 0) ? (!z || this.state.getPortraitFrameWidth() <= 0) ? ((z || this.state.getOriginalFrameWidth() <= 0) && this.state.getPortraitFrameWidth() > 0) ? new Triple(Integer.valueOf(this.state.getPortraitFrameWidth()), Integer.valueOf(this.state.getPortraitFrameHeight()), Integer.valueOf(this.state.getPortraitRotationDegrees())) : new Triple(Integer.valueOf(this.state.getOriginalFrameWidth()), Integer.valueOf(this.state.getOriginalFrameHeight()), Integer.valueOf(this.state.getOriginalRotationDegrees())) : new Triple(Integer.valueOf(this.state.getPortraitFrameWidth()), Integer.valueOf(this.state.getPortraitFrameHeight()), Integer.valueOf(this.state.getPortraitRotationDegrees())) : new Triple(Integer.valueOf(this.state.getPortraitFrameWidth() / 2), Integer.valueOf(this.state.getPortraitFrameHeight()), Integer.valueOf(this.state.getPortraitRotationDegrees()));
        int iIntValue = ((Number) triple.component1()).intValue();
        int iIntValue2 = ((Number) triple.component2()).intValue();
        int iIntValue3 = ((Number) triple.component3()).intValue();
        if (iIntValue <= 0 || iIntValue2 <= 0) {
            return;
        }
        this.state.L2(iIntValue3);
        int iCoerceAtLeast = RangesKt.coerceAtLeast(iIntValue, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(iIntValue2, 1);
        sm5 sm5Var = this.state;
        if (zQ) {
            if (iIntValue3 != 90) {
            }
            f = iCoerceAtLeast2;
            f2 = iCoerceAtLeast;
            f3 = f / f2;
        } else if (!z) {
            if (iIntValue3 != 90) {
            }
            f = iCoerceAtLeast2;
            f2 = iCoerceAtLeast;
            f3 = f / f2;
        } else if (iIntValue3 == 90 || iIntValue3 == 270) {
            f = iCoerceAtLeast2;
            f2 = iCoerceAtLeast / 2.0f;
            f3 = f / f2;
        } else {
            float f4 = iCoerceAtLeast / 2.0f;
            f3 = f4 / iCoerceAtLeast2;
        }
        sm5Var.m1(f3);
        b0();
        tho.d("SingleVideoDepthGlRenderer", "fact recomputeContentAspect: w=" + iIntValue + " h=" + iIntValue2 + " norm=" + iIntValue3 + " contentAspect=" + this.state.getContentAspect() + " depth=" + this.state.getDepthEffectEnabled() + " outline=" + this.state.getOutlineEffectEnabled() + " split=" + this.state.getUseSplitVideoSampling() + " fusedHalf=" + this.state.getFusedLeftHalfBgMode() + " fusedOut=" + zQ + " sampleHalf=" + z);
    }

    public final void a0() {
        float bRingMarginTopPx;
        float bRingMarginTopPx2;
        RingPreviewParams ringPreviewParams = this.state.getRingPreviewParams();
        if (ringPreviewParams == null || !ringPreviewParams.j()) {
            sm5 sm5Var = this.state;
            sm5Var.p1(sm5Var.getViewWidthPx());
            sm5 sm5Var2 = this.state;
            sm5Var2.o1(sm5Var2.getViewHeightPx());
            this.state.d1(0.0f);
            this.state.e1(0.0f);
        } else {
            float fCoerceAtLeast = RangesKt.coerceAtLeast(this.state.getViewWidthPx(), 1.0f);
            float fCoerceAtLeast2 = RangesKt.coerceAtLeast(this.state.getViewHeightPx(), 1.0f);
            Pair<Float, Float> pairK = ringPreviewParams.k(this.state.getViewWidthPx(), this.state.getViewHeightPx());
            float fFloatValue = pairK.component1().floatValue();
            float fFloatValue2 = pairK.component2().floatValue();
            this.state.p1(RangesKt.coerceAtLeast((int) fFloatValue, 1));
            this.state.o1(RangesKt.coerceAtLeast((int) fFloatValue2, 1));
            this.state.d1(ringPreviewParams.getBRingMarginLeftPx() + ((((fCoerceAtLeast - ringPreviewParams.getBRingMarginLeftPx()) - ringPreviewParams.getBRingMarginRightPx()) - fFloatValue) * 0.5f));
            float bRingMarginTopPx3 = ((fCoerceAtLeast2 - ringPreviewParams.getBRingMarginTopPx()) - ringPreviewParams.getBRingMarginBottomPx()) - fFloatValue2;
            sm5 sm5Var3 = this.state;
            int i = c.$EnumSwitchMapping$0[ringPreviewParams.getBRingVerticalGravity().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    bRingMarginTopPx2 = ringPreviewParams.getBRingMarginTopPx();
                    bRingMarginTopPx3 *= 0.5f;
                } else {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    bRingMarginTopPx2 = ringPreviewParams.getBRingMarginTopPx();
                }
                bRingMarginTopPx = bRingMarginTopPx2 + bRingMarginTopPx3;
            } else {
                bRingMarginTopPx = ringPreviewParams.getBRingMarginTopPx();
            }
            sm5Var3.e1(bRingMarginTopPx);
        }
        int contentHeightPx = this.state.getContentHeightPx();
        this.state.N2(contentHeightPx != 0 ? r3.getContentWidthPx() / contentHeightPx : 1.0f);
        boolean zJ = ringPreviewParams != null ? ringPreviewParams.j() : false;
        tho.d("SingleVideoDepthGlRenderer", "fact recomputeRing: ringActive=" + zJ + " viewW=" + this.state.getViewWidthPx() + " viewH=" + this.state.getViewHeightPx() + " bW=" + this.state.getContentWidthPx() + " bH=" + this.state.getContentHeightPx() + " bLeft=" + this.state.getBRingOffsetLeftPx() + " bTop=" + this.state.getBRingOffsetTopPx() + " viewAspect=" + this.state.getViewAspect());
    }

    public final void b0() {
        d0();
        if (!this.state.getUserTextureWindowLocked()) {
            o0(this, false, 1, null);
            return;
        }
        g0();
        if (ak1.a.k(this.state)) {
            n();
        }
    }

    public final void c() {
        if (this.state.getPendingDefaultCenterPan() && P()) {
            ak1 ak1Var = ak1.a;
            RectF maskLimitRectNorm = ak1Var.k(this.state) ? this.state.getMaskLimitRectNorm() : null;
            if (maskLimitRectNorm != null || this.state.getRingPreviewParams() == null) {
                Pair<Float, Float> pairE = ak1Var.e(this.state.getVisibleWidth(), this.state.getVisibleHeight(), maskLimitRectNorm);
                float fFloatValue = pairE.component1().floatValue();
                float fFloatValue2 = pairE.component2().floatValue();
                this.state.P1(fFloatValue);
                this.state.Q1(fFloatValue2);
                this.state.R1(false);
            }
        }
    }

    public final void c0(int width, int height) {
        e0();
        sm5 sm5Var = this.state;
        wm5 wm5Var = wm5.a;
        sm5Var.l1(wm5Var.h(width, height));
        sm5 sm5Var2 = this.state;
        sm5Var2.k1(wm5Var.d(sm5Var2.getComposeFboTexId()));
    }

    public final void d() {
        sm5 sm5Var = this.state;
        sm5Var.m1(sm5Var.getStaticBgContentAspect() > 0.0f ? this.state.getStaticBgContentAspect() : this.state.getStaticFgContentAspect() > 0.0f ? this.state.getStaticFgContentAspect() : this.state.getContentAspect());
        o0(this, false, 1, null);
    }

    public final void d0() {
        Bitmap bgMaskBitmapForLimitRect = this.state.getBgMaskBitmapForLimitRect();
        this.state.E1((bgMaskBitmapForLimitRect == null || bgMaskBitmapForLimitRect.isRecycled()) ? null : zj1.a.a(bgMaskBitmapForLimitRect));
    }

    public final void e() {
        a.c middleRingHandles = this.programs.getMiddleRingHandles();
        if (middleRingHandles == null) {
            return;
        }
        GLES20.glUniform1i(middleRingHandles.getActive(), 0);
        if (middleRingHandles.getShapeMask() < 0 || this.state.getPlaceholderMaskTextureId() == 0) {
            return;
        }
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, this.state.getPlaceholderMaskTextureId());
        GLES20.glUniform1i(middleRingHandles.getShapeMask(), 1);
        GLES20.glActiveTexture(33984);
    }

    public final void e0() {
        if (this.state.getComposeFboId() != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{this.state.getComposeFboId()}, 0);
            this.state.k1(0);
        }
        if (this.state.getComposeFboTexId() != 0) {
            GLES20.glDeleteTextures(1, new int[]{this.state.getComposeFboTexId()}, 0);
            this.state.l1(0);
        }
    }

    public final void f(PlayerPresentationShapeSpec spec) {
        this.programs.getShapeMaskGpu().a(spec.getShape(), this.state.getViewWidthPx(), this.state.getViewHeightPx(), spec.getCornerRadiusPx(), false, 33985, this.programs.getBlitShapeMaskHandle());
        GLES20.glActiveTexture(33984);
    }

    public final void f0() {
        this.state.P1(0.0f);
        this.state.Q1(0.0f);
        this.state.C1(1.0f);
        this.state.I2(false);
        this.state.R1(true);
        b0();
    }

    public final void g(a.b handles) {
        if (handles == null) {
            return;
        }
        if (!S()) {
            GLES20.glUniform1i(handles.getActive(), 0);
            return;
        }
        float[] fArrQ = q();
        GLES20.glUniform1i(handles.getActive(), 1);
        GLES20.glUniform4f(handles.getBBounds(), fArrQ[0], fArrQ[1], fArrQ[2], fArrQ[3]);
    }

    public final void g0() {
        if (this.state.getViewAspect() <= 0.0f || this.state.getContentAspect() <= 0.0f) {
            return;
        }
        ak1 ak1Var = ak1.a;
        RectF maskLimitRectNorm = ak1Var.k(this.state) ? this.state.getMaskLimitRectNorm() : null;
        sm5 sm5Var = this.state;
        sm5Var.C1(ak1Var.i(sm5Var.getViewAspect(), this.state.getContentAspect(), this.state.getVisibleWidth(), this.state.getVisibleHeight(), maskLimitRectNorm, this.state.getWindowPolicy().f(), this.state.getWindowPolicy().e()));
        tho.d("SingleVideoDepthGlRenderer", "fact resyncZoomFromVisible: viewAspect=" + this.state.getViewAspect() + " contentAspect=" + this.state.getContentAspect() + " visibleW=" + this.state.getVisibleWidth() + " visibleH=" + this.state.getVisibleHeight() + " panX=" + this.state.getPanX() + " panY=" + this.state.getPanY() + " globalZoom=" + this.state.getGlobalZoom() + " hasLimit=" + (maskLimitRectNorm != null));
    }

    public final void h(a.c handles, int textureUnit) {
        if (handles == null) {
            return;
        }
        if (!S()) {
            GLES20.glUniform1i(handles.getActive(), 0);
            if (handles.getShapeMask() < 0 || this.state.getPlaceholderMaskTextureId() == 0) {
                return;
            }
            GLES20.glActiveTexture(textureUnit);
            GLES20.glBindTexture(3553, this.state.getPlaceholderMaskTextureId());
            GLES20.glUniform1i(handles.getShapeMask(), textureUnit - 33984);
            GLES20.glActiveTexture(33984);
            return;
        }
        RingPreviewParams ringPreviewParams = this.state.getRingPreviewParams();
        if (ringPreviewParams == null) {
            return;
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(this.state.getViewWidthPx(), 1.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(this.state.getViewHeightPx(), 1.0f);
        float bRingOffsetLeftPx = this.state.getBRingOffsetLeftPx();
        float bRingOffsetTopPx = this.state.getBRingOffsetTopPx();
        float contentWidthPx = this.state.getContentWidthPx();
        float contentHeightPx = this.state.getContentHeightPx();
        float fCoerceIn = RangesKt.coerceIn(bRingOffsetLeftPx / fCoerceAtLeast, 0.0f, 1.0f);
        float fCoerceIn2 = RangesKt.coerceIn(bRingOffsetTopPx / fCoerceAtLeast2, 0.0f, 1.0f);
        float fCoerceIn3 = RangesKt.coerceIn((bRingOffsetLeftPx + contentWidthPx) / fCoerceAtLeast, 0.0f, 1.0f);
        float fCoerceIn4 = RangesKt.coerceIn((bRingOffsetTopPx + contentHeightPx) / fCoerceAtLeast2, 0.0f, 1.0f);
        GLES20.glUniform1i(handles.getActive(), 1);
        GLES20.glUniform4f(handles.getBBounds(), fCoerceIn, fCoerceIn2, fCoerceIn3, fCoerceIn4);
        GLES20.glUniform1f(handles.getAlpha(), RangesKt.coerceIn(ringPreviewParams.getAlpha(), 0.0f, 1.0f));
        float f = bRingOffsetLeftPx + (contentWidthPx * 0.5f);
        float f2 = (fCoerceAtLeast2 - bRingOffsetTopPx) - (0.5f * contentHeightPx);
        GLES20.glUniform2f(handles.getContentCenterPx(), f, f2);
        GLES20.glUniform2f(handles.getContentSizePx(), contentWidthPx, contentHeightPx);
        PlayerPresentationShape shape = this.state.getPresentationShapeSpec().getShape();
        int iA = cwe.a.a(shape);
        GLES20.glUniform1i(handles.getShapeMode(), iA);
        GLES20.glUniform1f(handles.getCornerRadius(), RangesKt.coerceAtLeast(this.state.getPresentationShapeSpec().getCornerRadiusPx(), 0.0f));
        this.programs.getShapeMaskGpu().a(shape, this.state.getContentWidthPx(), this.state.getContentHeightPx(), this.state.getPresentationShapeSpec().getCornerRadiusPx(), false, textureUnit, handles.getShapeMask());
        GLES20.glActiveTexture(33984);
        if (this.state.getDebugRingBindLogCount() < 6) {
            sm5 sm5Var = this.state;
            sm5Var.v1(sm5Var.getDebugRingBindLogCount() + 1);
            tho.d("SingleVideoDepthGlRenderer", "fact bindRing: bBounds=(" + fCoerceIn + Consistents.CONTACT_DOS + fCoerceIn2 + Consistents.CONTACT_DOS + fCoerceIn3 + Consistents.CONTACT_DOS + fCoerceIn4 + ") contentCtr=(" + f + Consistents.CONTACT_DOS + f2 + ") contentSize=(" + contentWidthPx + Consistents.CONTACT_DOS + contentHeightPx + ") viewW=" + fCoerceAtLeast + " viewH=" + fCoerceAtLeast2 + " shape=" + shape.name() + " mode=" + iA);
        }
    }

    public final boolean h0() {
        return this.state.getOutlineEffectEnabled() && this.state.getDepthEffectEnabled() && this.state.getUseSplitVideoSampling() && !this.state.getUseStaticBgFgImages();
    }

    public final void i(boolean straightRgb) {
        GLES20.glUniform1f(this.programs.getMStraightHandle(), straightRgb ? 1.0f : 0.0f);
    }

    public final boolean i0() {
        return do9.a.a(this.state.getOutlineEffectEnabled(), this.state.getDepthEffectEnabled(), this.state.getIsFusedStage(), this.state.getUseStaticBgFgImages(), this.state.getUseSplitVideoSampling());
    }

    public final void j() {
        if (this.mainTrackHold.getHoldFboTexId() == 0) {
            return;
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, this.state.getViewWidthPx(), this.state.getViewHeightPx());
        Y();
        GLES20.glClear(16384);
        l(this.mainTrackHold.getHoldFboTexId());
        if (this.mainTrackHold.getMainTrackTransitionHoldActive() || this.mainTrackHold.getDeferLivePresentUntilFrameAfterHold()) {
            this.host.a();
        }
    }

    public final boolean j0() {
        if (this.state.getUseStaticBgFgImages()) {
            return bn5.g(this.state.getDepthEffectEnabled(), this.state.getCutoutEnabled(), this.state.getUserMaskEffectEnabled(), this.state.getStaticFgTextureId());
        }
        if (!this.state.getStaticBgPortraitVideoMode() && !this.state.getUseSplitVideoSampling()) {
            return this.state.getFusedLeftHalfBgMode() && this.state.getDepthEffectEnabled();
        }
        return this.state.getDepthEffectEnabled();
    }

    public final void k(int textureId) {
        GLES20.glUseProgram(this.programs.getBlitProgram());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, textureId);
        GLES20.glUniform1i(this.programs.getBlitTexHandle(), 0);
        if (this.programs.getBlitShapeModeHandle() >= 0) {
            GLES20.glUniform1i(this.programs.getBlitShapeModeHandle(), 0);
        }
        if (this.programs.getBlitCornerRadiusHandle() >= 0) {
            GLES20.glUniform1f(this.programs.getBlitCornerRadiusHandle(), 0.0f);
        }
        if (this.programs.getBlitViewSizeHandle() >= 0) {
            GLES20.glUniform2f(this.programs.getBlitViewSizeHandle(), this.state.getViewWidthPx(), this.state.getViewHeightPx());
        }
        a aVar = this.programs;
        aVar.b(aVar.getBlitPosHandle(), this.programs.getBlitUvHandle());
        GLES20.glDrawArrays(5, 0, 4);
        a aVar2 = this.programs;
        aVar2.U0(aVar2.getBlitPosHandle(), this.programs.getBlitUvHandle());
        GLES20.glBindTexture(3553, 0);
    }

    public final boolean k0() {
        return do9.a.b();
    }

    public final void l(int textureId) {
        PlayerPresentationShapeSpec playerPresentationShapeSpecO = O();
        GLES20.glUseProgram(this.programs.getBlitProgram());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, textureId);
        GLES20.glUniform1i(this.programs.getBlitTexHandle(), 0);
        if (this.programs.getBlitShapeModeHandle() >= 0) {
            GLES20.glUniform1i(this.programs.getBlitShapeModeHandle(), cwe.a.a(playerPresentationShapeSpecO.getShape()));
        }
        if (this.programs.getBlitCornerRadiusHandle() >= 0) {
            GLES20.glUniform1f(this.programs.getBlitCornerRadiusHandle(), RangesKt.coerceAtLeast(playerPresentationShapeSpecO.getCornerRadiusPx(), 0.0f));
        }
        if (this.programs.getBlitViewSizeHandle() >= 0) {
            GLES20.glUniform2f(this.programs.getBlitViewSizeHandle(), this.state.getViewWidthPx(), this.state.getViewHeightPx());
        }
        f(playerPresentationShapeSpecO);
        a aVar = this.programs;
        aVar.b(aVar.getBlitPosHandle(), this.programs.getBlitUvHandle());
        GLES20.glDrawArrays(5, 0, 4);
        a aVar2 = this.programs;
        aVar2.U0(aVar2.getBlitPosHandle(), this.programs.getBlitUvHandle());
        GLES20.glBindTexture(3553, 0);
    }

    public final boolean l0() {
        return this.state.getOutlineEffectEnabled() && !this.state.getDepthEffectEnabled() && this.state.getIsFusedStage() && !this.state.getUseStaticBgFgImages();
    }

    public final TextureWindowState m() {
        return new TextureWindowState(this.state.getVisibleWidth(), this.state.getVisibleHeight(), this.state.getPanX(), this.state.getPanY());
    }

    public final void m0(@Nullable Bitmap backgroundMask) {
        Bitmap bgMaskBitmapForLimitRect = this.state.getBgMaskBitmapForLimitRect();
        if (bgMaskBitmapForLimitRect != null) {
            bgMaskBitmapForLimitRect.recycle();
        }
        this.state.f1(backgroundMask != null ? o(backgroundMask) : null);
        d0();
    }

    public final void n() {
        if (this.state.getWindowPolicy().getClampPanWithMask()) {
            ak1 ak1Var = ak1.a;
            RectF maskLimitRectNorm = ak1Var.k(this.state) ? this.state.getMaskLimitRectNorm() : null;
            if (maskLimitRectNorm != null || (this.state.getVisibleWidth() <= 1.0f && this.state.getVisibleHeight() <= 1.0f)) {
                Pair<Float, Float> pairA = ak1Var.a(this.state.getVisibleWidth(), this.state.getVisibleHeight(), this.state.getPanX(), this.state.getPanY(), maskLimitRectNorm);
                float fFloatValue = pairA.component1().floatValue();
                float fFloatValue2 = pairA.component2().floatValue();
                this.state.P1(fFloatValue);
                this.state.Q1(fFloatValue2);
            }
        }
    }

    public final void n0(boolean fromUserScale) {
        if (this.state.getViewAspect() <= 0.0f || this.state.getContentAspect() <= 0.0f) {
            return;
        }
        ak1 ak1Var = ak1.a;
        if (ak1Var.k(this.state)) {
            Pair<Float, Float> pairD = ak1Var.d(this.state.getViewAspect(), this.state.getContentAspect());
            float fFloatValue = pairD.component1().floatValue();
            float fFloatValue2 = pairD.component2().floatValue();
            RectF maskLimitRectNorm = this.state.getMaskLimitRectNorm();
            Intrinsics.checkNotNull(maskLimitRectNorm);
            Pair<Float, Float> pairH = ak1Var.h(fFloatValue, fFloatValue2, maskLimitRectNorm, this.state.getGlobalZoom());
            float fFloatValue3 = pairH.component1().floatValue();
            float fFloatValue4 = pairH.component2().floatValue();
            this.state.R2(fFloatValue3);
            this.state.Q2(fFloatValue4);
            tho.d("SingleVideoDepthGlRenderer", "fact updateVisible: viewAspect=" + this.state.getViewAspect() + " contentAspect=" + this.state.getContentAspect() + " visibleW=" + fFloatValue3 + " visibleH=" + fFloatValue4 + " panX=" + this.state.getPanX() + " panY=" + this.state.getPanY() + " globalZoom=" + this.state.getGlobalZoom() + " hasLimit=true");
            c();
            n();
            return;
        }
        if (ak1Var.l(this.state.getPendingDefaultCenterPan(), fromUserScale, this.state.getVisibleWidth(), this.state.getVisibleHeight())) {
            tho.d("SingleVideoDepthGlRenderer", "fact updateVisible keep noLimit visibleW=" + this.state.getVisibleWidth() + " visibleH=" + this.state.getVisibleHeight() + " panX=" + this.state.getPanX() + " panY=" + this.state.getPanY() + " globalZoom=" + this.state.getGlobalZoom() + " userScale=" + fromUserScale);
            return;
        }
        if (!fromUserScale && this.state.getRingPreviewParams() != null) {
            tho.d("SingleVideoDepthGlRenderer", "fact updateVisible defer pending ring noLimit viewAspect=" + this.state.getViewAspect() + " contentAspect=" + this.state.getContentAspect());
            return;
        }
        Pair<Float, Float> pairG = ak1Var.g(this.state.getViewAspect(), this.state.getContentAspect(), this.state.getGlobalZoom(), this.state.getWindowPolicy().f());
        float fFloatValue5 = pairG.component1().floatValue();
        float fFloatValue6 = pairG.component2().floatValue();
        this.state.R2(fFloatValue5);
        this.state.Q2(fFloatValue6);
        tho.d("SingleVideoDepthGlRenderer", "fact updateVisible: viewAspect=" + this.state.getViewAspect() + " contentAspect=" + this.state.getContentAspect() + " visibleW=" + fFloatValue5 + " visibleH=" + fFloatValue6 + " panX=" + this.state.getPanX() + " panY=" + this.state.getPanY() + " globalZoom=" + this.state.getGlobalZoom() + " hasLimit=false");
        c();
        n();
    }

    public final Bitmap o(Bitmap source) {
        Bitmap.Config config;
        Object objM4889constructorimpl;
        if (source.isRecycled() || source.getWidth() <= 0 || source.getHeight() <= 0) {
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

    public final azd p() {
        int placeholderMaskTextureId = this.state.getPlaceholderMaskTextureId();
        RingPreviewParams ringPreviewParams = this.state.getRingPreviewParams();
        if (ringPreviewParams == null || !S()) {
            return new azd(false, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0, placeholderMaskTextureId, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(this.state.getViewHeightPx(), 1.0f);
        float contentWidthPx = this.state.getContentWidthPx();
        float contentHeightPx = this.state.getContentHeightPx();
        PlayerPresentationShapeSpec presentationShapeSpec = this.state.getPresentationShapeSpec();
        return new azd(true, q(), ringPreviewParams.getAlpha(), this.state.getBRingOffsetLeftPx() + (contentWidthPx * 0.5f), (fCoerceAtLeast - this.state.getBRingOffsetTopPx()) - (0.5f * contentHeightPx), contentWidthPx, contentHeightPx, cwe.a.a(presentationShapeSpec.getShape()), presentationShapeSpec.getCornerRadiusPx(), this.programs.getShapeMaskGpu().e(presentationShapeSpec.getShape(), this.state.getContentWidthPx(), this.state.getContentHeightPx(), presentationShapeSpec.getCornerRadiusPx(), false), placeholderMaskTextureId);
    }

    public final Pair<Boolean, Boolean> p0(boolean forDepthEffect) {
        boolean staticBgPortraitVideoMode = this.state.getStaticBgPortraitVideoMode();
        boolean z = this.state.getUserMaskEffectEnabled() && this.state.getBgMaskTextureId() != 0;
        return TuplesKt.to(Boolean.valueOf(z), Boolean.valueOf(bn5.a(z, this.state.getFgMaskTextureId(), this.state.getCutoutEnabled(), forDepthEffect, staticBgPortraitVideoMode)));
    }

    public final float[] q() {
        float fCoerceAtLeast = RangesKt.coerceAtLeast(this.state.getViewWidthPx(), 1.0f);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(this.state.getViewHeightPx(), 1.0f);
        float bRingOffsetLeftPx = this.state.getBRingOffsetLeftPx();
        float bRingOffsetTopPx = this.state.getBRingOffsetTopPx();
        return new float[]{RangesKt.coerceIn(bRingOffsetLeftPx / fCoerceAtLeast, 0.0f, 1.0f), RangesKt.coerceIn(bRingOffsetTopPx / fCoerceAtLeast2, 0.0f, 1.0f), RangesKt.coerceIn((bRingOffsetLeftPx + this.state.getContentWidthPx()) / fCoerceAtLeast, 0.0f, 1.0f), RangesKt.coerceIn((bRingOffsetTopPx + this.state.getContentHeightPx()) / fCoerceAtLeast2, 0.0f, 1.0f)};
    }

    public final void r(int sourceTexId, int targetFboId, int width, int height) {
        GLES20.glBindFramebuffer(36160, targetFboId);
        GLES20.glViewport(0, 0, width, height);
        GLES20.glDisable(3042);
        k(sourceTexId);
        GLES20.glBindFramebuffer(36160, 0);
    }

    public final void s(boolean skipSlotOutside) {
        if (this.state.getUseStaticBgFgImages()) {
            J();
            return;
        }
        if (!this.state.getHasPresentedStageFrame()) {
            if (this.state.getDebugSkipBgLogCount() < 3) {
                sm5 sm5Var = this.state;
                sm5Var.w1(sm5Var.getDebugSkipBgLogCount() + 1);
                tho.d("SingleVideoDepthGlRenderer", "drawBackground skip !hasPresented hybrid=" + this.state.getStaticBgPortraitVideoMode() + " depth=" + this.state.getDepthEffectEnabled() + " outline=" + this.state.getOutlineEffectEnabled() + " split=" + this.state.getUseSplitVideoSampling() + " buf=" + this.state.getVideoBufferWidth() + "x" + this.state.getVideoBufferHeight());
                return;
            }
            return;
        }
        if (l0()) {
            if (this.programs.getBackgroundOutlineThenSlotProgram() != 0) {
                u(this, false, 1, null);
                return;
            }
            if (this.state.getDebugSkipBgLogCount() < 6) {
                sm5 sm5Var2 = this.state;
                sm5Var2.w1(sm5Var2.getDebugSkipBgLogCount() + 1);
                tho.e("SingleVideoDepthGlRenderer", "fallback plain BG: BG_OUTLINE_THEN_SLOT program=0 outline=" + this.state.getOutlineEffectEnabled() + " depth=" + this.state.getDepthEffectEnabled());
            }
        }
        GLES20.glUseProgram(this.programs.getBackgroundProgram());
        boolean staticBgPortraitVideoMode = this.state.getStaticBgPortraitVideoMode();
        Pair pairQ0 = q0(this, false, 1, null);
        boolean zBooleanValue = ((Boolean) pairQ0.component1()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) pairQ0.component2()).booleanValue();
        GLES20.glUniform1f(this.programs.getBgGreenCutoutHandle(), this.state.getCutoutEnabled() ? 1.0f : 0.0f);
        GLES20.glUniform3f(this.programs.getBgCutoutColorHandle(), this.state.getCutoutColorRgb()[0], this.state.getCutoutColorRgb()[1], this.state.getCutoutColorRgb()[2]);
        GLES20.glUniform1f(this.programs.getBgSlotMaskModeHandle(), zBooleanValue ? 1.0f : 0.0f);
        GLES20.glUniform1f(this.programs.getBgSlotFgMaskModeHandle(), zBooleanValue2 ? 1.0f : 0.0f);
        GLES20.glUniform1f(this.programs.getBgSplitHalfModeHandle(), (this.state.getUseSplitVideoSampling() || (this.state.getFusedLeftHalfBgMode() && this.state.getDepthEffectEnabled()) || (staticBgPortraitVideoMode && this.state.getDepthEffectEnabled())) ? 1.0f : 0.0f);
        GLES20.glUniform1f(this.programs.getBgOpaqueMaskOutsideHandle(), W());
        if (this.programs.getBgSkipSlotOutsidePreviewHandle() >= 0) {
            GLES20.glUniform1f(this.programs.getBgSkipSlotOutsidePreviewHandle(), skipSlotOutside ? 1.0f : 0.0f);
        }
        GLES20.glUniform3f(this.programs.getBgMaskOutsideColorHandle(), this.state.getMaskOutsideColorRgb()[0], this.state.getMaskOutsideColorRgb()[1], this.state.getMaskOutsideColorRgb()[2]);
        GLES20.glUniform1f(this.programs.getBgMaskOutsideVideoAlphaHandle(), RangesKt.coerceIn(this.state.getMaskOutsideVideoAlpha(), 0.0f, 1.0f));
        this.overlayTextures.b(33985, this.programs.getBgSlotMaskHandle(), this.state.getBgMaskTextureId());
        this.overlayTextures.b(33986, this.programs.getBgSlotFgMaskHandle(), this.state.getFgMaskTextureId());
        GLES20.glBindTexture(36197, this.state.getVideoTextureId());
        GLES20.glUniform1i(this.programs.getBgTexHandle(), 0);
        GLES20.glUniformMatrix4fv(this.programs.getBgTexMatrixHandle(), 1, false, this.state.getTexMatrix(), 0);
        GLES20.glUniform2f(this.programs.getBgVisibleHandle(), this.state.getVisibleWidth(), this.state.getVisibleHeight());
        GLES20.glUniform2f(this.programs.getBgPanHandle(), this.state.getPanX(), this.state.getPanY());
        GLES20.glUniform1i(this.programs.getBgRotationHandle(), this.state.getVideoRotationDegrees());
        h(this.programs.getBgRingHandles(), 33987);
        a aVar = this.programs;
        aVar.b(aVar.getBgPosHandle(), this.programs.getBgUvHandle());
        GLES20.glDrawArrays(5, 0, 4);
        a aVar2 = this.programs;
        aVar2.U0(aVar2.getBgPosHandle(), this.programs.getBgUvHandle());
        GLES20.glBindTexture(36197, 0);
    }

    public final void t(boolean slotMaskAsDepthOff) {
        int backgroundOutlineThenSlotProgram = this.programs.getBackgroundOutlineThenSlotProgram();
        if (backgroundOutlineThenSlotProgram == 0) {
            return;
        }
        GLES20.glUseProgram(backgroundOutlineThenSlotProgram);
        Pair<Boolean, Boolean> pairP0 = p0(!slotMaskAsDepthOff && this.state.getDepthEffectEnabled());
        boolean zBooleanValue = pairP0.component1().booleanValue();
        boolean zBooleanValue2 = pairP0.component2().booleanValue();
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(backgroundOutlineThenSlotProgram, "uGreenCutout");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(backgroundOutlineThenSlotProgram, "uCutoutColor");
        int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(backgroundOutlineThenSlotProgram, "uSlotMaskMode");
        int iGlGetUniformLocation4 = GLES20.glGetUniformLocation(backgroundOutlineThenSlotProgram, "uSlotFgMaskMode");
        int iGlGetUniformLocation5 = GLES20.glGetUniformLocation(backgroundOutlineThenSlotProgram, "uOpaqueMaskOutside");
        int iGlGetUniformLocation6 = GLES20.glGetUniformLocation(backgroundOutlineThenSlotProgram, "uMaskOutsideColor");
        int iGlGetUniformLocation7 = GLES20.glGetUniformLocation(backgroundOutlineThenSlotProgram, "uMaskOutsideVideoAlpha");
        int iGlGetUniformLocation8 = GLES20.glGetUniformLocation(backgroundOutlineThenSlotProgram, "uSlotMask");
        int iGlGetUniformLocation9 = GLES20.glGetUniformLocation(backgroundOutlineThenSlotProgram, "uSlotFgMask");
        final int iGlGetUniformLocation10 = GLES20.glGetUniformLocation(backgroundOutlineThenSlotProgram, "uTexture");
        final int iGlGetUniformLocation11 = GLES20.glGetUniformLocation(backgroundOutlineThenSlotProgram, "uTexMatrix");
        final int iGlGetUniformLocation12 = GLES20.glGetUniformLocation(backgroundOutlineThenSlotProgram, "uVisible");
        final int iGlGetUniformLocation13 = GLES20.glGetUniformLocation(backgroundOutlineThenSlotProgram, "uPan");
        final int iGlGetUniformLocation14 = GLES20.glGetUniformLocation(backgroundOutlineThenSlotProgram, "uRotation");
        final int iGlGetAttribLocation = GLES20.glGetAttribLocation(backgroundOutlineThenSlotProgram, "aPosition");
        final int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(backgroundOutlineThenSlotProgram, "aTexCoord");
        GLES20.glUniform1f(iGlGetUniformLocation, this.state.getCutoutEnabled() ? 1.0f : 0.0f);
        GLES20.glUniform3f(iGlGetUniformLocation2, this.state.getCutoutColorRgb()[0], this.state.getCutoutColorRgb()[1], this.state.getCutoutColorRgb()[2]);
        GLES20.glUniform1f(iGlGetUniformLocation3, zBooleanValue ? 1.0f : 0.0f);
        GLES20.glUniform1f(iGlGetUniformLocation4, zBooleanValue2 ? 1.0f : 0.0f);
        GLES20.glUniform1f(iGlGetUniformLocation5, W());
        GLES20.glUniform3f(iGlGetUniformLocation6, this.state.getMaskOutsideColorRgb()[0], this.state.getMaskOutsideColorRgb()[1], this.state.getMaskOutsideColorRgb()[2]);
        GLES20.glUniform1f(iGlGetUniformLocation7, RangesKt.coerceIn(this.state.getMaskOutsideVideoAlpha(), 0.0f, 1.0f));
        this.programs.c(this.state.getOutlineParams(), this.state.getViewWidthPx(), this.state.getViewHeightPx());
        this.overlayTextures.b(33985, iGlGetUniformLocation8, this.state.getBgMaskTextureId());
        this.overlayTextures.b(33986, iGlGetUniformLocation9, this.state.getFgMaskTextureId());
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.state.getVideoTextureId());
        h(this.programs.getBgOutlineThenSlotRingHandles(), 33987);
        exd.a.b(this.state.getOutlineParams().getSoftness(), new Function0() { // from class: com.oplus.aiunit.vision.rm5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DepthPreviewDrawPipeline.v(iGlGetUniformLocation10, iGlGetUniformLocation11, this, iGlGetUniformLocation12, iGlGetUniformLocation13, iGlGetUniformLocation14, iGlGetAttribLocation, iGlGetAttribLocation2);
            }
        });
        GLES20.glBindTexture(36197, 0);
    }

    public final void w() {
        if (q4h.a.d(this.state)) {
            return;
        }
        if (this.state.getStaticPlateTextureId() == 0) {
            T(false, 0, true, "overlay");
        } else {
            H(this.state.getStaticPlateTextureId(), this.state.getStaticPlateAlpha(), true);
        }
    }

    public final void x() {
        if (!this.state.getStaticBgPortraitVideoMode() || this.state.getStaticBgTextureId() == 0) {
            return;
        }
        H(this.state.getStaticBgTextureId(), this.state.getStaticBgAlpha(), true);
    }

    public final void y() {
        l(this.state.getComposeFboTexId());
    }

    public final void z() {
        boolean zI0 = i0();
        boolean zK0 = k0();
        if (this.state.getExportFboCaptureActive() && this.state.getDebugExportCaptureOutlineLogCount() < 4) {
            sm5 sm5Var = this.state;
            sm5Var.r1(sm5Var.getDebugExportCaptureOutlineLogCount() + 1);
            tho.d("SingleVideoDepthGlRenderer", "fact exportCapture bgPass outlineSlotBase=" + zI0 + " skipOes=" + zK0 + " outlineLayer=" + h0() + " depth=" + this.state.getDepthEffectEnabled() + " outline=" + this.state.getOutlineEffectEnabled() + " hybrid=" + this.state.getStaticBgPortraitVideoMode() + " (gate≠pixels)");
        }
        if (zK0) {
            return;
        }
        if (zI0 && this.state.getHasPresentedStageFrame()) {
            t(true);
        }
        s(zI0);
    }
}
