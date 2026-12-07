package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.video.depth.GlOverlayVideoKind;
import com.oplus.aiunit.vision.ye8;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001:\u0001DB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b\u001f\u0010\u001aJ\r\u0010 \u001a\u00020\u0003¢\u0006\u0004\b \u0010\u001aJ\r\u0010!\u001a\u00020\u0003¢\u0006\u0004\b!\u0010\u001aJ\u001b\u0010$\u001a\u00020\u00032\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00070\"¢\u0006\u0004\b$\u0010%J!\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u001bH\u0007¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00032\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u001c¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u001c¢\u0006\u0004\b0\u0010/J\r\u00101\u001a\u00020\u001c¢\u0006\u0004\b1\u0010/J\r\u00102\u001a\u00020\u0003¢\u0006\u0004\b2\u0010\u001aJ\r\u00103\u001a\u00020\u001c¢\u0006\u0004\b3\u0010/J\r\u00104\u001a\u00020\u001c¢\u0006\u0004\b4\u0010/J\r\u00105\u001a\u00020\u0003¢\u0006\u0004\b5\u0010\u001aJ\u001b\u00107\u001a\u00020\u00032\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b7\u0010\u0006J\r\u00108\u001a\u00020\u0003¢\u0006\u0004\b8\u0010\u001aJ\r\u00109\u001a\u00020\u0003¢\u0006\u0004\b9\u0010\u001aJ\u0015\u0010:\u001a\u00020\u00032\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b:\u0010-J\r\u0010;\u001a\u00020\u001c¢\u0006\u0004\b;\u0010/J;\u0010B\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020=2\b\b\u0002\u0010A\u001a\u00020@2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\bB\u0010CR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010H\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001e\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010ER\u0016\u0010K\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010GR$\u0010O\u001a\u00020=2\u0006\u0010L\u001a\u00020=8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b3\u0010\u0019\u001a\u0004\bM\u0010NR0\u0010S\u001a\u001e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00100Pj\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u0010`Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010RR\u001c\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00070\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010TR\u0014\u0010X\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010WR\u0014\u0010[\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010ZR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010ZR\u0014\u0010]\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010ZR\u0014\u0010`\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010_R\u0014\u0010b\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010_R\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010m\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010lR\"\u0010r\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010G\u001a\u0004\bo\u0010/\"\u0004\bp\u0010qR\"\u0010v\u001a\u00020=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010\u0019\u001a\u0004\bs\u0010N\"\u0004\bt\u0010uR\"\u0010y\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010G\u001a\u0004\bw\u0010/\"\u0004\bx\u0010q¨\u0006z"}, d2 = {"Lcom/oplus/aiunit/vision/ye8;", "", "Lkotlin/Function0;", "", "requestRender", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/oplus/aiunit/vision/ye8$a;", "state", "Lcom/oplus/aiunit/vision/i9n;", "carrierTextureWindow", "C", "(Lcom/oplus/aiunit/vision/ye8$a;Lcom/oplus/aiunit/vision/i9n;)Lcom/oplus/aiunit/vision/ye8$a;", "", "x", "(Lcom/oplus/aiunit/vision/ye8$a;)F", "Lcom/oplus/aiunit/vision/xd8;", "gpu", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/ye8$a;Lcom/oplus/aiunit/vision/xd8;)V", "Landroid/graphics/Bitmap;", "fg", "bg", "J", "(Lcom/oplus/aiunit/vision/xd8;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "I", "()V", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "", "v", "(Lcom/heytap/health/video/depth/GlOverlayVideoKind;)Z", "t", "d", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", "states", "H", "(Ljava/util/List;)V", "", "overlayId", "kind", "Landroid/view/Surface;", TtmlNode.TAG_P, "(JLcom/heytap/health/video/depth/GlOverlayVideoKind;)Landroid/view/Surface;", "B", "(J)V", CmcdData.STREAMING_FORMAT_SS, "()Z", "k", "f", "w", "e", "u", "j", "onReady", UserInfo.SEX_FEMALE, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "z", "y", "g", "abovePortrait", "", "viewWidthPx", "viewHeightPx", "Lcom/oplus/aiunit/vision/azd;", "ringPreview", CmcdData.STREAM_TYPE_LIVE, "(ZIILcom/oplus/aiunit/vision/azd;Lcom/oplus/aiunit/vision/i9n;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/jvm/functions/Function0;", "b", "Z", "exportSeekGateActive", "c", "exportFramesAwaitCallback", "exportAwaitSignalDispatching", "value", "r", "()I", "presentDrawGeneration", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "gpuSlots", "Ljava/util/List;", "snapshot", "Lcom/oplus/aiunit/vision/ee8;", "Lcom/oplus/aiunit/vision/ee8;", "programs", "", "[F", "sampleMatrix", "ndcCorners", "texCoords", "Ljava/nio/FloatBuffer;", "Ljava/nio/FloatBuffer;", "vertexBuffer", CmcdData.OBJECT_TYPE_MANIFEST, "uvBuffer", "Lcom/oplus/aiunit/vision/de8;", "n", "Lcom/oplus/aiunit/vision/de8;", "plainDrawer", "Lcom/oplus/aiunit/vision/fe8;", "o", "Lcom/oplus/aiunit/vision/fe8;", "splitDrawer", "Lcom/oplus/aiunit/vision/ae8;", "Lcom/oplus/aiunit/vision/ae8;", "maskedDrawer", "q", "getDepthAllOverlaysAbovePortrait", "D", "(Z)V", "depthAllOverlaysAbovePortrait", "getRingShapePlaceholderTexId", "G", "(I)V", "ringShapePlaceholderTexId", "getExportCaptureActive", ExifInterface.LONGITUDE_EAST, "exportCaptureActive", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGlVideoOverlayManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlVideoOverlayManager.kt\ncom/heytap/health/video/depth/gl/GlVideoOverlayManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,509:1\n1761#2,3:510\n1869#2,2:513\n1869#2,2:515\n1563#2:517\n1634#2,3:518\n774#2:521\n865#2,2:522\n1869#2:524\n1870#2:526\n1869#2:527\n1870#2:535\n1761#2,3:543\n1869#2,2:546\n1563#2:548\n1634#2,3:549\n1740#2,3:552\n1869#2,2:555\n1563#2:557\n1634#2,3:558\n1740#2,3:561\n774#2:564\n865#2,2:565\n1740#2,3:567\n774#2:570\n865#2,2:571\n1#3:525\n382#4,7:528\n382#4,7:536\n*S KotlinDebug\n*F\n+ 1 GlVideoOverlayManager.kt\ncom/heytap/health/video/depth/gl/GlVideoOverlayManager\n*L\n94#1:510,3\n106#1:513,2\n128#1:515,2\n136#1:517\n136#1:518,3\n137#1:521\n137#1:522,2\n137#1:524\n137#1:526\n140#1:527\n140#1:535\n176#1:543,3\n204#1:546,2\n212#1:548\n212#1:549,3\n214#1:552,3\n220#1:555,2\n225#1:557\n225#1:558,3\n227#1:561,3\n268#1:564\n268#1:565,2\n275#1:567,3\n303#1:570\n303#1:571,2\n141#1:528,7\n156#1:536,7\n*E\n"})
/* loaded from: classes10.dex */
public final class ye8 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> requestRender;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean exportSeekGateActive;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> exportFramesAwaitCallback;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean exportAwaitSignalDispatching;

    /* renamed from: e, reason: from kotlin metadata */
    public volatile int presentDrawGeneration;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<Long, GlOverlayGpuSlot> gpuSlots;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public List<SlotState> snapshot;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ee8 programs;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final float[] sampleMatrix;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final float[] ndcCorners;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final float[] texCoords;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer vertexBuffer;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer uvBuffer;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final de8 plainDrawer;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final fe8 splitDrawer;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final ae8 maskedDrawer;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean depthAllOverlaysAbovePortrait;

    /* renamed from: r, reason: from kotlin metadata */
    public int ringShapePlaceholderTexId;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean exportCaptureActive;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b/\b\u0086\b\u0018\u00002\u00020\u0001BÃ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\b\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b \u0010!Jè\u0001\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\b2\b\b\u0002\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\u00042\b\b\u0002\u0010\u001f\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b4\u0010(R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b5\u00107R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b=\u00107R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b=\u00106\u001a\u0004\b<\u00107R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bB\u00106\u001a\u0004\bC\u00107R\u0017\u0010\u0011\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\bD\u00107R\u0017\u0010\u0012\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b@\u00103\u001a\u0004\bE\u0010(R\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b4\u00103\u001a\u0004\bF\u0010(R\u0017\u0010\u0014\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bG\u00103\u001a\u0004\bH\u0010(R\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bD\u00103\u001a\u0004\b>\u0010(R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bC\u0010I\u001a\u0004\bB\u0010JR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\bK\u0010I\u001a\u0004\b8\u0010JR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b-\u0010P\u001a\u0004\bL\u0010QR\u0017\u0010\u001d\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bR\u00106\u001a\u0004\bG\u00107R\u0017\u0010\u001e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bN\u00100\u001a\u0004\bR\u00102R\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u00100\u001a\u0004\bK\u00102¨\u0006S"}, d2 = {"Lcom/oplus/aiunit/vision/ye8$a;", "", "", "overlayId", "", "abovePortrait", "", "layerZ", "", "alpha", "Landroid/graphics/Matrix;", "hostMatrix", "childWidthPx", "childHeightPx", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "kind", "maskThreshold", "maskSoftness", "videoWidth", "videoHeight", "unappliedRotationDegrees", "containerRotationDegrees", "Landroid/graphics/Bitmap;", "foregroundSlotMask", "backgroundSlotMask", "Lcom/oplus/aiunit/vision/i9n;", "textureWindow", "Lcom/oplus/aiunit/vision/dxd;", "outlineParams", "maskOutsideVideoAlpha", "portraitOnlySampling", "opaqueInsideSlotMask", "<init>", "(JZIFLandroid/graphics/Matrix;FFLcom/heytap/health/video/depth/GlOverlayVideoKind;FFIIIILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/dxd;FZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JZIFLandroid/graphics/Matrix;FFLcom/heytap/health/video/depth/GlOverlayVideoKind;FFIIIILandroid/graphics/Bitmap;Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/dxd;FZZ)Lcom/oplus/aiunit/vision/ye8$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "J", "r", "()J", "b", "Z", "c", "()Z", "I", CmcdData.STREAM_TYPE_LIVE, "d", UserInfo.SEX_FEMALE, "()F", "e", "Landroid/graphics/Matrix;", "j", "()Landroid/graphics/Matrix;", "f", "g", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "k", "()Lcom/heytap/health/video/depth/GlOverlayVideoKind;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "o", "n", "w", "v", CmcdData.OBJECT_TYPE_MANIFEST, "u", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", TtmlNode.TAG_P, "q", "Lcom/oplus/aiunit/vision/i9n;", "t", "()Lcom/oplus/aiunit/vision/i9n;", "Lcom/oplus/aiunit/vision/dxd;", "()Lcom/oplus/aiunit/vision/dxd;", CmcdData.STREAMING_FORMAT_SS, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.ye8$a, reason: from toString */
    public static final /* data */ class SlotState {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long overlayId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean abovePortrait;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int layerZ;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float alpha;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final Matrix hostMatrix;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final float childWidthPx;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final float childHeightPx;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final GlOverlayVideoKind kind;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final float maskThreshold;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final float maskSoftness;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final int videoWidth;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final int videoHeight;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final int unappliedRotationDegrees;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final int containerRotationDegrees;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap foregroundSlotMask;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap backgroundSlotMask;

        /* renamed from: q, reason: from kotlin metadata and from toString */
        @Nullable
        public final TextureWindowState textureWindow;

        /* renamed from: r, reason: from kotlin metadata and from toString */
        @NotNull
        public final OutlineMaskParams outlineParams;

        /* renamed from: s, reason: from kotlin metadata and from toString */
        public final float maskOutsideVideoAlpha;

        /* renamed from: t, reason: from kotlin metadata and from toString */
        public final boolean portraitOnlySampling;

        /* renamed from: u, reason: from kotlin metadata and from toString */
        public final boolean opaqueInsideSlotMask;

        public SlotState(long j, boolean z, int i, float f, @NotNull Matrix hostMatrix, float f2, float f3, @NotNull GlOverlayVideoKind kind, float f4, float f5, int i2, int i3, int i4, int i5, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @Nullable TextureWindowState textureWindowState, @NotNull OutlineMaskParams outlineParams, float f6, boolean z2, boolean z3) {
            Intrinsics.checkNotNullParameter(hostMatrix, "hostMatrix");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(outlineParams, "outlineParams");
            this.overlayId = j;
            this.abovePortrait = z;
            this.layerZ = i;
            this.alpha = f;
            this.hostMatrix = hostMatrix;
            this.childWidthPx = f2;
            this.childHeightPx = f3;
            this.kind = kind;
            this.maskThreshold = f4;
            this.maskSoftness = f5;
            this.videoWidth = i2;
            this.videoHeight = i3;
            this.unappliedRotationDegrees = i4;
            this.containerRotationDegrees = i5;
            this.foregroundSlotMask = bitmap;
            this.backgroundSlotMask = bitmap2;
            this.textureWindow = textureWindowState;
            this.outlineParams = outlineParams;
            this.maskOutsideVideoAlpha = f6;
            this.portraitOnlySampling = z2;
            this.opaqueInsideSlotMask = z3;
        }

        public static /* synthetic */ SlotState b(SlotState slotState, long j, boolean z, int i, float f, Matrix matrix, float f2, float f3, GlOverlayVideoKind glOverlayVideoKind, float f4, float f5, int i2, int i3, int i4, int i5, Bitmap bitmap, Bitmap bitmap2, TextureWindowState textureWindowState, OutlineMaskParams outlineMaskParams, float f6, boolean z2, boolean z3, int i6, Object obj) {
            boolean z4;
            boolean z5;
            long j2 = (i6 & 1) != 0 ? slotState.overlayId : j;
            boolean z6 = (i6 & 2) != 0 ? slotState.abovePortrait : z;
            int i7 = (i6 & 4) != 0 ? slotState.layerZ : i;
            float f7 = (i6 & 8) != 0 ? slotState.alpha : f;
            Matrix matrix2 = (i6 & 16) != 0 ? slotState.hostMatrix : matrix;
            float f8 = (i6 & 32) != 0 ? slotState.childWidthPx : f2;
            float f9 = (i6 & 64) != 0 ? slotState.childHeightPx : f3;
            GlOverlayVideoKind glOverlayVideoKind2 = (i6 & 128) != 0 ? slotState.kind : glOverlayVideoKind;
            float f10 = (i6 & 256) != 0 ? slotState.maskThreshold : f4;
            float f11 = (i6 & 512) != 0 ? slotState.maskSoftness : f5;
            int i8 = (i6 & 1024) != 0 ? slotState.videoWidth : i2;
            int i9 = (i6 & 2048) != 0 ? slotState.videoHeight : i3;
            int i10 = (i6 & 4096) != 0 ? slotState.unappliedRotationDegrees : i4;
            long j3 = j2;
            int i11 = (i6 & 8192) != 0 ? slotState.containerRotationDegrees : i5;
            Bitmap bitmap3 = (i6 & 16384) != 0 ? slotState.foregroundSlotMask : bitmap;
            Bitmap bitmap4 = (i6 & 32768) != 0 ? slotState.backgroundSlotMask : bitmap2;
            TextureWindowState textureWindowState2 = (i6 & 65536) != 0 ? slotState.textureWindow : textureWindowState;
            OutlineMaskParams outlineMaskParams2 = (i6 & 131072) != 0 ? slotState.outlineParams : outlineMaskParams;
            float f12 = (i6 & 262144) != 0 ? slotState.maskOutsideVideoAlpha : f6;
            boolean z7 = (i6 & 524288) != 0 ? slotState.portraitOnlySampling : z2;
            if ((i6 & 1048576) != 0) {
                z5 = z7;
                z4 = slotState.opaqueInsideSlotMask;
            } else {
                z4 = z3;
                z5 = z7;
            }
            return slotState.a(j3, z6, i7, f7, matrix2, f8, f9, glOverlayVideoKind2, f10, f11, i8, i9, i10, i11, bitmap3, bitmap4, textureWindowState2, outlineMaskParams2, f12, z5, z4);
        }

        @NotNull
        public final SlotState a(long overlayId, boolean abovePortrait, int layerZ, float alpha, @NotNull Matrix hostMatrix, float childWidthPx, float childHeightPx, @NotNull GlOverlayVideoKind kind, float maskThreshold, float maskSoftness, int videoWidth, int videoHeight, int unappliedRotationDegrees, int containerRotationDegrees, @Nullable Bitmap foregroundSlotMask, @Nullable Bitmap backgroundSlotMask, @Nullable TextureWindowState textureWindow, @NotNull OutlineMaskParams outlineParams, float maskOutsideVideoAlpha, boolean portraitOnlySampling, boolean opaqueInsideSlotMask) {
            Intrinsics.checkNotNullParameter(hostMatrix, "hostMatrix");
            Intrinsics.checkNotNullParameter(kind, "kind");
            Intrinsics.checkNotNullParameter(outlineParams, "outlineParams");
            return new SlotState(overlayId, abovePortrait, layerZ, alpha, hostMatrix, childWidthPx, childHeightPx, kind, maskThreshold, maskSoftness, videoWidth, videoHeight, unappliedRotationDegrees, containerRotationDegrees, foregroundSlotMask, backgroundSlotMask, textureWindow, outlineParams, maskOutsideVideoAlpha, portraitOnlySampling, opaqueInsideSlotMask);
        }

        /* renamed from: c, reason: from getter */
        public final boolean getAbovePortrait() {
            return this.abovePortrait;
        }

        /* renamed from: d, reason: from getter */
        public final float getAlpha() {
            return this.alpha;
        }

        @Nullable
        /* renamed from: e, reason: from getter */
        public final Bitmap getBackgroundSlotMask() {
            return this.backgroundSlotMask;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SlotState)) {
                return false;
            }
            SlotState slotState = (SlotState) other;
            return this.overlayId == slotState.overlayId && this.abovePortrait == slotState.abovePortrait && this.layerZ == slotState.layerZ && Float.compare(this.alpha, slotState.alpha) == 0 && Intrinsics.areEqual(this.hostMatrix, slotState.hostMatrix) && Float.compare(this.childWidthPx, slotState.childWidthPx) == 0 && Float.compare(this.childHeightPx, slotState.childHeightPx) == 0 && this.kind == slotState.kind && Float.compare(this.maskThreshold, slotState.maskThreshold) == 0 && Float.compare(this.maskSoftness, slotState.maskSoftness) == 0 && this.videoWidth == slotState.videoWidth && this.videoHeight == slotState.videoHeight && this.unappliedRotationDegrees == slotState.unappliedRotationDegrees && this.containerRotationDegrees == slotState.containerRotationDegrees && Intrinsics.areEqual(this.foregroundSlotMask, slotState.foregroundSlotMask) && Intrinsics.areEqual(this.backgroundSlotMask, slotState.backgroundSlotMask) && Intrinsics.areEqual(this.textureWindow, slotState.textureWindow) && Intrinsics.areEqual(this.outlineParams, slotState.outlineParams) && Float.compare(this.maskOutsideVideoAlpha, slotState.maskOutsideVideoAlpha) == 0 && this.portraitOnlySampling == slotState.portraitOnlySampling && this.opaqueInsideSlotMask == slotState.opaqueInsideSlotMask;
        }

        /* renamed from: f, reason: from getter */
        public final float getChildHeightPx() {
            return this.childHeightPx;
        }

        /* renamed from: g, reason: from getter */
        public final float getChildWidthPx() {
            return this.childWidthPx;
        }

        /* renamed from: h, reason: from getter */
        public final int getContainerRotationDegrees() {
            return this.containerRotationDegrees;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((((((((((((Long.hashCode(this.overlayId) * 31) + Boolean.hashCode(this.abovePortrait)) * 31) + Integer.hashCode(this.layerZ)) * 31) + Float.hashCode(this.alpha)) * 31) + this.hostMatrix.hashCode()) * 31) + Float.hashCode(this.childWidthPx)) * 31) + Float.hashCode(this.childHeightPx)) * 31) + this.kind.hashCode()) * 31) + Float.hashCode(this.maskThreshold)) * 31) + Float.hashCode(this.maskSoftness)) * 31) + Integer.hashCode(this.videoWidth)) * 31) + Integer.hashCode(this.videoHeight)) * 31) + Integer.hashCode(this.unappliedRotationDegrees)) * 31) + Integer.hashCode(this.containerRotationDegrees)) * 31;
            Bitmap bitmap = this.foregroundSlotMask;
            int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
            Bitmap bitmap2 = this.backgroundSlotMask;
            int iHashCode3 = (iHashCode2 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
            TextureWindowState textureWindowState = this.textureWindow;
            return ((((((((iHashCode3 + (textureWindowState != null ? textureWindowState.hashCode() : 0)) * 31) + this.outlineParams.hashCode()) * 31) + Float.hashCode(this.maskOutsideVideoAlpha)) * 31) + Boolean.hashCode(this.portraitOnlySampling)) * 31) + Boolean.hashCode(this.opaqueInsideSlotMask);
        }

        @Nullable
        /* renamed from: i, reason: from getter */
        public final Bitmap getForegroundSlotMask() {
            return this.foregroundSlotMask;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final Matrix getHostMatrix() {
            return this.hostMatrix;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public final GlOverlayVideoKind getKind() {
            return this.kind;
        }

        /* renamed from: l, reason: from getter */
        public final int getLayerZ() {
            return this.layerZ;
        }

        /* renamed from: m, reason: from getter */
        public final float getMaskOutsideVideoAlpha() {
            return this.maskOutsideVideoAlpha;
        }

        /* renamed from: n, reason: from getter */
        public final float getMaskSoftness() {
            return this.maskSoftness;
        }

        /* renamed from: o, reason: from getter */
        public final float getMaskThreshold() {
            return this.maskThreshold;
        }

        /* renamed from: p, reason: from getter */
        public final boolean getOpaqueInsideSlotMask() {
            return this.opaqueInsideSlotMask;
        }

        @NotNull
        /* renamed from: q, reason: from getter */
        public final OutlineMaskParams getOutlineParams() {
            return this.outlineParams;
        }

        /* renamed from: r, reason: from getter */
        public final long getOverlayId() {
            return this.overlayId;
        }

        /* renamed from: s, reason: from getter */
        public final boolean getPortraitOnlySampling() {
            return this.portraitOnlySampling;
        }

        @Nullable
        /* renamed from: t, reason: from getter */
        public final TextureWindowState getTextureWindow() {
            return this.textureWindow;
        }

        @NotNull
        public String toString() {
            return "SlotState(overlayId=" + this.overlayId + ", abovePortrait=" + this.abovePortrait + ", layerZ=" + this.layerZ + ", alpha=" + this.alpha + ", hostMatrix=" + this.hostMatrix + ", childWidthPx=" + this.childWidthPx + ", childHeightPx=" + this.childHeightPx + ", kind=" + this.kind + ", maskThreshold=" + this.maskThreshold + ", maskSoftness=" + this.maskSoftness + ", videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", unappliedRotationDegrees=" + this.unappliedRotationDegrees + ", containerRotationDegrees=" + this.containerRotationDegrees + ", foregroundSlotMask=" + this.foregroundSlotMask + ", backgroundSlotMask=" + this.backgroundSlotMask + ", textureWindow=" + this.textureWindow + ", outlineParams=" + this.outlineParams + ", maskOutsideVideoAlpha=" + this.maskOutsideVideoAlpha + ", portraitOnlySampling=" + this.portraitOnlySampling + ", opaqueInsideSlotMask=" + this.opaqueInsideSlotMask + ")";
        }

        /* renamed from: u, reason: from getter */
        public final int getUnappliedRotationDegrees() {
            return this.unappliedRotationDegrees;
        }

        /* renamed from: v, reason: from getter */
        public final int getVideoHeight() {
            return this.videoHeight;
        }

        /* renamed from: w, reason: from getter */
        public final int getVideoWidth() {
            return this.videoWidth;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GlOverlayVideoKind.values().length];
            try {
                iArr[GlOverlayVideoKind.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GlOverlayVideoKind.SPLIT_PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT_OUTLINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT_SPLIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ye8(@NotNull Function0<Unit> requestRender) {
        Intrinsics.checkNotNullParameter(requestRender, "requestRender");
        this.requestRender = requestRender;
        this.gpuSlots = new LinkedHashMap<>();
        this.snapshot = CollectionsKt.emptyList();
        ee8 ee8Var = new ee8();
        this.programs = ee8Var;
        this.sampleMatrix = new float[16];
        this.ndcCorners = new float[8];
        float[] fArr = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        this.texCoords = fArr;
        wd8 wd8Var = wd8.a;
        FloatBuffer floatBufferI = wd8Var.i(new float[8]);
        this.vertexBuffer = floatBufferI;
        FloatBuffer floatBufferI2 = wd8Var.i(fArr);
        this.uvBuffer = floatBufferI2;
        this.plainDrawer = new de8(ee8Var, floatBufferI, floatBufferI2);
        this.splitDrawer = new fe8(ee8Var, floatBufferI, floatBufferI2);
        this.maskedDrawer = new ae8(ee8Var, floatBufferI, floatBufferI2);
    }

    public static /* synthetic */ void m(ye8 ye8Var, boolean z, int i, int i2, azd azdVar, TextureWindowState textureWindowState, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            azdVar = azd.INSTANCE.a();
        }
        azd azdVar2 = azdVar;
        if ((i3 & 16) != 0) {
            textureWindowState = null;
        }
        ye8Var.l(z, i, i2, azdVar2, textureWindowState);
    }

    public static final Comparable n(SlotState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getLayerZ());
    }

    public static final Comparable o(SlotState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getOverlayId());
    }

    public static final void q(GlOverlayGpuSlot glOverlayGpuSlot, ye8 ye8Var, SurfaceTexture surfaceTexture) {
        glOverlayGpuSlot.getFrameAvailable().set(true);
        ye8Var.I();
        ye8Var.requestRender.invoke();
    }

    public final void A() {
        Collection<GlOverlayGpuSlot> collectionValues = this.gpuSlots.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (GlOverlayGpuSlot glOverlayGpuSlot : collectionValues) {
            wd8 wd8Var = wd8.a;
            Intrinsics.checkNotNull(glOverlayGpuSlot);
            wd8Var.m(glOverlayGpuSlot);
        }
        this.gpuSlots.clear();
        this.programs.n1();
    }

    public final void B(long overlayId) {
        GlOverlayGpuSlot glOverlayGpuSlotRemove = this.gpuSlots.remove(Long.valueOf(overlayId));
        if (glOverlayGpuSlotRemove != null) {
            wd8.a.m(glOverlayGpuSlotRemove);
        }
    }

    public final SlotState C(SlotState state, TextureWindowState carrierTextureWindow) {
        return (state.getTextureWindow() != null || carrierTextureWindow == null) ? state : SlotState.b(state, 0L, false, 0, 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, 0, 0, 0, 0, null, null, carrierTextureWindow, null, 0.0f, false, false, 2031615, null);
    }

    public final void D(boolean z) {
        this.depthAllOverlaysAbovePortrait = z;
    }

    public final void E(boolean z) {
        this.exportCaptureActive = z;
    }

    public final void F(@NotNull Function0<Unit> onReady) {
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        this.exportFramesAwaitCallback = onReady;
    }

    public final void G(int i) {
        this.ringShapePlaceholderTexId = i;
    }

    public final void H(@NotNull List<SlotState> states) {
        Intrinsics.checkNotNullParameter(states, "states");
        this.snapshot = states;
        List<SlotState> list = states;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((SlotState) it.next()).getOverlayId()));
        }
        Set set = CollectionsKt.toSet(arrayList);
        Set<Long> setKeySet = this.gpuSlots.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setKeySet) {
            if (!set.contains((Long) obj)) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            GlOverlayGpuSlot glOverlayGpuSlotRemove = this.gpuSlots.remove((Long) it2.next());
            if (glOverlayGpuSlotRemove != null) {
                wd8.a.m(glOverlayGpuSlotRemove);
            }
        }
        for (SlotState slotState : list) {
            LinkedHashMap<Long, GlOverlayGpuSlot> linkedHashMap = this.gpuSlots;
            Long lValueOf = Long.valueOf(slotState.getOverlayId());
            GlOverlayGpuSlot glOverlayGpuSlot = linkedHashMap.get(lValueOf);
            if (glOverlayGpuSlot == null) {
                GlOverlayGpuSlot glOverlayGpuSlot2 = new GlOverlayGpuSlot(slotState.getOverlayId(), slotState.getKind(), 0, null, null, null, null, 0, 0, null, null, false, false, 8188, null);
                linkedHashMap.put(lValueOf, glOverlayGpuSlot2);
                glOverlayGpuSlot = glOverlayGpuSlot2;
            }
            GlOverlayGpuSlot glOverlayGpuSlot3 = glOverlayGpuSlot;
            if (glOverlayGpuSlot3.getKind() != slotState.getKind()) {
                wd8.a.m(glOverlayGpuSlot3);
                glOverlayGpuSlot3.r(slotState.getKind());
                glOverlayGpuSlot3.t(0);
                glOverlayGpuSlot3.v(null);
                glOverlayGpuSlot3.u(null);
            }
            J(glOverlayGpuSlot3, slotState.getForegroundSlotMask(), slotState.getBackgroundSlotMask());
        }
    }

    public final void I() {
        Function0<Unit> function0;
        if (this.exportAwaitSignalDispatching || (function0 = this.exportFramesAwaitCallback) == null) {
            return;
        }
        if (this.exportSeekGateActive) {
            if (!e() || !g()) {
                return;
            }
        } else if (s()) {
            return;
        }
        this.exportAwaitSignalDispatching = true;
        try {
            function0.invoke();
        } finally {
            this.exportAwaitSignalDispatching = false;
        }
    }

    public final void J(GlOverlayGpuSlot gpu, Bitmap fg, Bitmap bg) {
        if (gpu.getFgMaskSource() != fg) {
            ugj ugjVar = ugj.a;
            ugjVar.b(gpu.getFgMaskTexId());
            gpu.q(ugjVar.c(fg));
            gpu.p(fg);
        }
        if (gpu.getBgMaskSource() != bg) {
            ugj ugjVar2 = ugj.a;
            ugjVar2.b(gpu.getBgMaskTexId());
            gpu.n(ugjVar2.c(bg));
            gpu.m(bg);
        }
    }

    public final void d() {
        Collection<GlOverlayGpuSlot> collectionValues = this.gpuSlots.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (GlOverlayGpuSlot glOverlayGpuSlot : collectionValues) {
            SurfaceTexture surfaceTexture = glOverlayGpuSlot.getSurfaceTexture();
            if (surfaceTexture != null) {
                surfaceTexture.setOnFrameAvailableListener(null);
            }
            Surface surface = glOverlayGpuSlot.getSurface();
            if (surface != null) {
                surface.release();
            }
            SurfaceTexture surfaceTexture2 = glOverlayGpuSlot.getSurfaceTexture();
            if (surfaceTexture2 != null) {
                surfaceTexture2.release();
            }
            glOverlayGpuSlot.u(null);
            glOverlayGpuSlot.v(null);
            glOverlayGpuSlot.t(0);
            glOverlayGpuSlot.getFrameAvailable().set(false);
            glOverlayGpuSlot.o(false);
            glOverlayGpuSlot.s(false);
            glOverlayGpuSlot.q(0);
            glOverlayGpuSlot.n(0);
            glOverlayGpuSlot.p(null);
            glOverlayGpuSlot.m(null);
        }
        this.gpuSlots.clear();
        this.exportSeekGateActive = false;
        i();
    }

    public final boolean e() {
        if (!this.exportSeekGateActive) {
            return true;
        }
        List<SlotState> list = this.snapshot;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((SlotState) it.next()).getOverlayId()));
        }
        Set set = CollectionsKt.toSet(arrayList);
        if (set.isEmpty()) {
            return true;
        }
        Set set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return true;
        }
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            GlOverlayGpuSlot glOverlayGpuSlot = this.gpuSlots.get(Long.valueOf(((Number) it2.next()).longValue()));
            if (glOverlayGpuSlot == null || !glOverlayGpuSlot.getExportFrameFresh()) {
                return false;
            }
        }
        return true;
    }

    public final boolean f() {
        List<SlotState> list = this.snapshot;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((SlotState) it.next()).getOverlayId()));
        }
        Set set = CollectionsKt.toSet(arrayList);
        if (set.isEmpty()) {
            return true;
        }
        Set set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return true;
        }
        Iterator it2 = set2.iterator();
        while (it2.hasNext()) {
            GlOverlayGpuSlot glOverlayGpuSlot = this.gpuSlots.get(Long.valueOf(((Number) it2.next()).longValue()));
            if (glOverlayGpuSlot == null || !glOverlayGpuSlot.getOesFrameLatched()) {
                return false;
            }
        }
        return true;
    }

    public final boolean g() {
        GlOverlayGpuSlot glOverlayGpuSlot;
        List<SlotState> list = this.snapshot;
        ArrayList<SlotState> arrayList = new ArrayList();
        for (Object obj : list) {
            SlotState slotState = (SlotState) obj;
            if (slotState.getKind() == GlOverlayVideoKind.MASKED_SLOT || slotState.getKind() == GlOverlayVideoKind.MASKED_SLOT_OUTLINE || slotState.getKind() == GlOverlayVideoKind.MASKED_SLOT_SPLIT || slotState.getKind() == GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() || arrayList.isEmpty()) {
            return true;
        }
        for (SlotState slotState2 : arrayList) {
            if (slotState2.getVideoWidth() <= 1 || slotState2.getVideoHeight() <= 1 || (glOverlayGpuSlot = this.gpuSlots.get(Long.valueOf(slotState2.getOverlayId()))) == null) {
                return false;
            }
            Bitmap backgroundSlotMask = slotState2.getBackgroundSlotMask();
            boolean z = (backgroundSlotMask == null || backgroundSlotMask.isRecycled() || backgroundSlotMask.getWidth() <= 0) ? false : true;
            Bitmap foregroundSlotMask = slotState2.getForegroundSlotMask();
            boolean z2 = (foregroundSlotMask == null || foregroundSlotMask.isRecycled() || foregroundSlotMask.getWidth() <= 0) ? false : true;
            if ((z && glOverlayGpuSlot.getBgMaskTexId() == 0) || (z2 && glOverlayGpuSlot.getFgMaskTexId() == 0)) {
                return false;
            }
        }
        return true;
    }

    public final void h(SlotState state, GlOverlayGpuSlot gpu) {
        if (!state.getPortraitOnlySampling() && state.getKind() != GlOverlayVideoKind.SPLIT_PORTRAIT && state.getKind() != GlOverlayVideoKind.MASKED_SLOT_SPLIT && state.getKind() != GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE && state.getKind() != GlOverlayVideoKind.MASKED_SLOT_OUTLINE) {
            il5.a.a(gpu.getSurfaceTexMatrix(), state.getChildWidthPx(), state.getChildHeightPx(), state.getVideoWidth(), state.getVideoHeight(), state.getUnappliedRotationDegrees(), this.sampleMatrix);
            return;
        }
        il5 il5Var = il5.a;
        Pair<Integer, Integer> pairL = il5Var.l(state.getVideoWidth(), state.getVideoHeight(), state.getUnappliedRotationDegrees(), state.getContainerRotationDegrees());
        il5Var.a(gpu.getSurfaceTexMatrix(), state.getChildWidthPx(), state.getChildHeightPx(), pairL.component1().intValue(), pairL.component2().intValue(), state.getUnappliedRotationDegrees(), this.sampleMatrix);
    }

    public final void i() {
        this.exportFramesAwaitCallback = null;
    }

    public final void j() {
        this.exportSeekGateActive = false;
        i();
    }

    public final boolean k() {
        boolean z = false;
        for (GlOverlayGpuSlot glOverlayGpuSlot : this.gpuSlots.values()) {
            Intrinsics.checkNotNullExpressionValue(glOverlayGpuSlot, "next(...)");
            GlOverlayGpuSlot glOverlayGpuSlot2 = glOverlayGpuSlot;
            SurfaceTexture surfaceTexture = glOverlayGpuSlot2.getSurfaceTexture();
            if (surfaceTexture != null && glOverlayGpuSlot2.getFrameAvailable().compareAndSet(true, false)) {
                surfaceTexture.updateTexImage();
                il5.a.b(surfaceTexture, glOverlayGpuSlot2.getSurfaceTexMatrix());
                glOverlayGpuSlot2.o(true);
                glOverlayGpuSlot2.s(true);
                z = true;
            }
        }
        return z;
    }

    public final void l(boolean abovePortrait, int viewWidthPx, int viewHeightPx, @NotNull azd ringPreview, @Nullable TextureWindowState carrierTextureWindow) {
        Intrinsics.checkNotNullParameter(ringPreview, "ringPreview");
        if (viewWidthPx <= 0 || viewHeightPx <= 0) {
            return;
        }
        if (!this.depthAllOverlaysAbovePortrait || abovePortrait) {
            azd azdVarM = ringPreview.m(this.ringShapePlaceholderTexId);
            List<SlotState> list = this.snapshot;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                SlotState slotState = (SlotState) obj;
                if (this.depthAllOverlaysAbovePortrait ? abovePortrait : !(slotState.getPortraitOnlySampling() && v(slotState.getKind())) ? !(hab.a.d(slotState.getKind(), slotState.getLayerZ()) || slotState.getAbovePortrait() == abovePortrait) : slotState.getAbovePortrait() != abovePortrait) {
                    arrayList.add(obj);
                }
            }
            List<SlotState> listSortedWith = CollectionsKt.sortedWith(arrayList, ComparisonsKt.compareBy(new Function1() { // from class: com.oplus.aiunit.vision.we8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ye8.n((ye8.SlotState) obj2);
                }
            }, new Function1() { // from class: com.oplus.aiunit.vision.xe8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ye8.o((ye8.SlotState) obj2);
                }
            }));
            k();
            boolean z = false;
            for (SlotState slotState2 : listSortedWith) {
                GlOverlayGpuSlot glOverlayGpuSlot = this.gpuSlots.get(Long.valueOf(slotState2.getOverlayId()));
                if (glOverlayGpuSlot != null && glOverlayGpuSlot.getSurfaceTexture() != null && (!this.exportSeekGateActive || glOverlayGpuSlot.getExportFrameFresh())) {
                    SlotState slotStateC = C(slotState2, carrierTextureWindow);
                    h(slotStateC, glOverlayGpuSlot);
                    wd8.a.k(slotStateC.getHostMatrix(), slotStateC.getChildWidthPx(), slotStateC.getChildHeightPx(), viewWidthPx, viewHeightPx, this.ndcCorners, this.vertexBuffer);
                    float fX = x(slotStateC);
                    if (!slotStateC.getPortraitOnlySampling() || !v(slotStateC.getKind())) {
                        switch (b.$EnumSwitchMapping$0[slotStateC.getKind().ordinal()]) {
                            case 1:
                                if (slotStateC.getAbovePortrait() == abovePortrait || this.depthAllOverlaysAbovePortrait) {
                                    this.plainDrawer.a(glOverlayGpuSlot, slotStateC, this.sampleMatrix, azdVarM.getActive(), azdVarM.getBBounds());
                                    break;
                                }
                                break;
                            case 2:
                                if (slotStateC.getAbovePortrait() == abovePortrait || this.depthAllOverlaysAbovePortrait) {
                                    this.splitDrawer.a(glOverlayGpuSlot, slotStateC, this.sampleMatrix, azdVarM.getActive(), azdVarM.getBBounds());
                                    break;
                                }
                                break;
                            case 3:
                                if (slotStateC.getAbovePortrait() == abovePortrait || this.depthAllOverlaysAbovePortrait) {
                                    this.maskedDrawer.e(glOverlayGpuSlot, slotStateC, this.sampleMatrix, azdVarM, fX);
                                    break;
                                }
                                break;
                            case 4:
                                if (slotStateC.getAbovePortrait() == abovePortrait || this.depthAllOverlaysAbovePortrait) {
                                    this.maskedDrawer.c(glOverlayGpuSlot, slotStateC, this.sampleMatrix, viewWidthPx, viewHeightPx, azdVarM, fX);
                                    break;
                                }
                                break;
                            case 5:
                                if (this.depthAllOverlaysAbovePortrait) {
                                    if (abovePortrait) {
                                        this.maskedDrawer.f(glOverlayGpuSlot, slotStateC, this.sampleMatrix, azdVarM, fX);
                                        break;
                                    }
                                } else if (hab.a.d(slotStateC.getKind(), slotStateC.getLayerZ())) {
                                    if (abovePortrait) {
                                        azd azdVar = azdVarM;
                                        ae8.p(this.maskedDrawer, glOverlayGpuSlot, slotStateC, this.sampleMatrix, azdVar, false, 16, null);
                                        azdVarM = azdVar;
                                        break;
                                    } else {
                                        this.maskedDrawer.h(glOverlayGpuSlot, slotStateC, this.sampleMatrix, azdVarM, fX);
                                        break;
                                    }
                                } else if (slotStateC.getAbovePortrait() == abovePortrait) {
                                    this.maskedDrawer.f(glOverlayGpuSlot, slotStateC, this.sampleMatrix, azdVarM, fX);
                                    break;
                                }
                                break;
                            case 6:
                                if (this.depthAllOverlaysAbovePortrait) {
                                    if (abovePortrait) {
                                        this.maskedDrawer.i(glOverlayGpuSlot, slotStateC, this.sampleMatrix, viewWidthPx, viewHeightPx, azdVarM, fX);
                                        break;
                                    }
                                } else if (hab.a.d(slotStateC.getKind(), slotStateC.getLayerZ())) {
                                    if (abovePortrait) {
                                        this.maskedDrawer.m(glOverlayGpuSlot, slotStateC, this.sampleMatrix, viewWidthPx, viewHeightPx, azdVarM);
                                        break;
                                    } else {
                                        this.maskedDrawer.j(glOverlayGpuSlot, slotStateC, this.sampleMatrix, viewWidthPx, viewHeightPx, azdVarM, fX);
                                        break;
                                    }
                                } else if (slotStateC.getAbovePortrait() == abovePortrait) {
                                    this.maskedDrawer.i(glOverlayGpuSlot, slotStateC, this.sampleMatrix, viewWidthPx, viewHeightPx, azdVarM, fX);
                                    break;
                                }
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        z = true;
                    } else if (slotStateC.getAbovePortrait() == abovePortrait || this.depthAllOverlaysAbovePortrait) {
                        this.maskedDrawer.q(glOverlayGpuSlot, slotStateC, this.sampleMatrix, viewWidthPx, viewHeightPx, azdVarM, hab.a.c(slotStateC.getLayerZ()), slotStateC.getKind() == GlOverlayVideoKind.MASKED_SLOT_OUTLINE || slotStateC.getKind() == GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE);
                        z = true;
                    }
                }
            }
            if (z) {
                this.presentDrawGeneration++;
            }
            I();
        }
    }

    @SuppressLint({"Recycle"})
    @Nullable
    public final Surface p(long overlayId, @NotNull GlOverlayVideoKind kind) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        LinkedHashMap<Long, GlOverlayGpuSlot> linkedHashMap = this.gpuSlots;
        Long lValueOf = Long.valueOf(overlayId);
        GlOverlayGpuSlot glOverlayGpuSlot = linkedHashMap.get(lValueOf);
        if (glOverlayGpuSlot == null) {
            GlOverlayGpuSlot glOverlayGpuSlot2 = new GlOverlayGpuSlot(overlayId, kind, 0, null, null, null, null, 0, 0, null, null, false, false, 8188, null);
            linkedHashMap.put(lValueOf, glOverlayGpuSlot2);
            glOverlayGpuSlot = glOverlayGpuSlot2;
        }
        final GlOverlayGpuSlot glOverlayGpuSlot3 = glOverlayGpuSlot;
        if (glOverlayGpuSlot3.getSurface() != null) {
            return glOverlayGpuSlot3.getSurface();
        }
        if (glOverlayGpuSlot3.getOesTextureId() == 0) {
            glOverlayGpuSlot3.t(wd8.a.h());
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(glOverlayGpuSlot3.getOesTextureId());
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.oplus.aiunit.vision.ve8
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                ye8.q(glOverlayGpuSlot3, this, surfaceTexture2);
            }
        });
        glOverlayGpuSlot3.v(surfaceTexture);
        glOverlayGpuSlot3.u(new Surface(surfaceTexture));
        return glOverlayGpuSlot3.getSurface();
    }

    /* renamed from: r, reason: from getter */
    public final int getPresentDrawGeneration() {
        return this.presentDrawGeneration;
    }

    public final boolean s() {
        Collection<GlOverlayGpuSlot> collectionValues = this.gpuSlots.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<GlOverlayGpuSlot> collection = collectionValues;
        if (collection.isEmpty()) {
            return false;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (((GlOverlayGpuSlot) it.next()).getFrameAvailable().get()) {
                return true;
            }
        }
        return false;
    }

    public final void t() {
        this.programs.m1();
    }

    /* renamed from: u, reason: from getter */
    public final boolean getExportSeekGateActive() {
        return this.exportSeekGateActive;
    }

    public final boolean v(GlOverlayVideoKind glOverlayVideoKind) {
        return glOverlayVideoKind == GlOverlayVideoKind.MASKED_SLOT || glOverlayVideoKind == GlOverlayVideoKind.MASKED_SLOT_OUTLINE || glOverlayVideoKind == GlOverlayVideoKind.MASKED_SLOT_SPLIT || glOverlayVideoKind == GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE;
    }

    public final void w() {
        this.exportSeekGateActive = true;
        Collection<GlOverlayGpuSlot> collectionValues = this.gpuSlots.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((GlOverlayGpuSlot) it.next()).o(false);
        }
    }

    public final float x(SlotState state) {
        if (this.exportCaptureActive) {
            return 0.0f;
        }
        return state.getMaskOutsideVideoAlpha();
    }

    public final void y(long overlayId) {
        GlOverlayGpuSlot glOverlayGpuSlot = this.gpuSlots.get(Long.valueOf(overlayId));
        if (glOverlayGpuSlot != null) {
            glOverlayGpuSlot.getFrameAvailable().set(true);
            I();
        }
    }

    public final void z() {
        for (GlOverlayGpuSlot glOverlayGpuSlot : this.gpuSlots.values()) {
            Intrinsics.checkNotNullExpressionValue(glOverlayGpuSlot, "next(...)");
            GlOverlayGpuSlot glOverlayGpuSlot2 = glOverlayGpuSlot;
            SurfaceTexture surfaceTexture = glOverlayGpuSlot2.getSurfaceTexture();
            if (surfaceTexture != null && glOverlayGpuSlot2.getFrameAvailable().compareAndSet(true, false)) {
                surfaceTexture.updateTexImage();
                il5.a.b(surfaceTexture, glOverlayGpuSlot2.getSurfaceTexMatrix());
                glOverlayGpuSlot2.o(true);
                glOverlayGpuSlot2.s(true);
            }
        }
    }
}
