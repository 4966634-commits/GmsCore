package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.Data;
import com.heytap.health.video.depth.GlOverlayVideoKind;
import com.heytap.health.video.depth.OverlayPlainVideoOffscreenFrameDecoder;
import com.heytap.health.video.model.OverlaySlotSplitPass;
import com.oplus.aiunit.vision.MaskedSlotOverlayPlan;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.nzd;
import java.io.InputStream;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 [2\u00020\u0001:\u0003EHCB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00172\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019J5\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0014¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0005¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010$J\u001f\u0010*\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u001f\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u00100J/\u00104\u001a\u00020.2\u0006\u0010-\u001a\u00020,2\u0006\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u0014H\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020.2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020.2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u0004\u0018\u0001062\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u0004\u0018\u00010\u00142\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0005H\u0002¢\u0006\u0004\bB\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR0\u0010O\u001a\u001e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00140Kj\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u0014`L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR0\u0010Q\u001a\u001e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00140Kj\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u0014`L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010NRH\u0010S\u001a6\u0012\u0004\u0012\u00020:\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00170Kj\u001a\u0012\u0004\u0012\u00020:\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0017`L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010NR0\u0010X\u001a\u001e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020,0Tj\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020,`U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Z\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010Y¨\u0006\\"}, d2 = {"Lcom/oplus/aiunit/vision/mzd;", "", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "ensureExportContextCurrent", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "", "Lcom/oplus/aiunit/vision/hyd;", "blits", CmcdData.STREAMING_FORMAT_SS, "(Ljava/util/List;)V", "", "exportMs", "y", "(J)V", "Lcom/oplus/aiunit/vision/nzd;", "source", "", "x", "(Lcom/oplus/aiunit/vision/nzd;)I", "Lkotlin/Pair;", "w", "(Lcom/oplus/aiunit/vision/nzd;)Lkotlin/Pair;", "Landroid/graphics/Matrix;", "transform", "sourceWidth", "sourceHeight", "outWidth", "outHeight", "Ljava/nio/FloatBuffer;", "t", "(Landroid/graphics/Matrix;IIII)Ljava/nio/FloatBuffer;", "u", "()V", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/dzd$c;", "spec", "Lcom/heytap/health/video/model/OverlaySlotSplitPass;", "splitPass", "n", "(Lcom/oplus/aiunit/vision/dzd$c;Lcom/heytap/health/video/model/OverlaySlotSplitPass;)V", "Lcom/oplus/aiunit/vision/mzd$b;", "slot", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/mzd$b;J)Z", "timeUs", "outW", "outH", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/mzd$b;JII)Z", "Landroid/graphics/Bitmap;", "bitmap", "C", "(Landroid/graphics/Bitmap;)Z", "Landroid/net/Uri;", "uri", "B", "(Landroid/net/Uri;)Z", "k", "(Landroid/net/Uri;)Landroid/graphics/Bitmap;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroid/graphics/Bitmap;)Ljava/lang/Integer;", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Lkotlin/jvm/functions/Function0;", "Lcom/oplus/aiunit/vision/mzd$c;", "c", "Lcom/oplus/aiunit/vision/mzd$c;", "targetEglContext", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "d", "Ljava/util/HashMap;", "staticTexIds", "e", "fileTexIds", "f", "fileSizes", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "g", "Ljava/util/LinkedHashMap;", "maskedSlots", "Ljava/nio/FloatBuffer;", "quadBuffer", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverlayTextureSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayTextureSession.kt\ncom/heytap/health/video/internal/export/gl/OverlayTextureSession\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,527:1\n774#2:528\n865#2,2:529\n1563#2:531\n1634#2,3:532\n1#3:535\n*S KotlinDebug\n*F\n+ 1 OverlayTextureSession.kt\ncom/heytap/health/video/internal/export/gl/OverlayTextureSession\n*L\n108#1:528\n108#1:529,2\n136#1:531\n136#1:532,3\n*E\n"})
/* loaded from: classes10.dex */
public final class mzd {

    @NotNull
    public static final AtomicInteger j = new AtomicInteger(0);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final Function0<Unit> ensureExportContextCurrent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final c targetEglContext;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Bitmap, Integer> staticTexIds;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Uri, Integer> fileTexIds;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Uri, Pair<Integer, Integer>> fileSizes;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<dzd.MaskedSlotVideo, b> maskedSlots;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer quadBuffer;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u000f\u0010\u001bR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/mzd$b;", "", "Lcom/oplus/aiunit/vision/dzd$c;", "spec", "Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder;", "decoder", "", "dofSplitDualPass", "Ljava/util/concurrent/ExecutorService;", "decodeExecutor", "", "Lcom/heytap/health/video/model/OverlaySlotSplitPass;", "requiredPasses", "<init>", "(Lcom/oplus/aiunit/vision/dzd$c;Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder;ZLjava/util/concurrent/ExecutorService;Ljava/util/Set;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/dzd$c;", "d", "()Lcom/oplus/aiunit/vision/dzd$c;", "b", "Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder;", "()Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder;", "c", "Z", "getDofSplitDualPass", "()Z", "Ljava/util/concurrent/ExecutorService;", "()Ljava/util/concurrent/ExecutorService;", "e", "Ljava/util/Set;", "()Ljava/util/Set;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final dzd.MaskedSlotVideo spec;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final OverlayPlainVideoOffscreenFrameDecoder decoder;

        /* renamed from: c, reason: from kotlin metadata */
        public final boolean dofSplitDualPass;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final ExecutorService decodeExecutor;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final Set<OverlaySlotSplitPass> requiredPasses;

        public b(@NotNull dzd.MaskedSlotVideo spec, @NotNull OverlayPlainVideoOffscreenFrameDecoder decoder, boolean z, @NotNull ExecutorService decodeExecutor, @NotNull Set<OverlaySlotSplitPass> requiredPasses) {
            Intrinsics.checkNotNullParameter(spec, "spec");
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            Intrinsics.checkNotNullParameter(decodeExecutor, "decodeExecutor");
            Intrinsics.checkNotNullParameter(requiredPasses, "requiredPasses");
            this.spec = spec;
            this.decoder = decoder;
            this.dofSplitDualPass = z;
            this.decodeExecutor = decodeExecutor;
            this.requiredPasses = requiredPasses;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ExecutorService getDecodeExecutor() {
            return this.decodeExecutor;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final OverlayPlainVideoOffscreenFrameDecoder getDecoder() {
            return this.decoder;
        }

        @NotNull
        public final Set<OverlaySlotSplitPass> c() {
            return this.requiredPasses;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final dzd.MaskedSlotVideo getSpec() {
            return this.spec;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u000eB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/mzd$c;", "", "Landroid/opengl/EGLDisplay;", "display", "Landroid/opengl/EGLSurface;", "drawSurface", "readSurface", "Landroid/opengl/EGLContext;", "eglContext", "<init>", "(Landroid/opengl/EGLDisplay;Landroid/opengl/EGLSurface;Landroid/opengl/EGLSurface;Landroid/opengl/EGLContext;)V", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/opengl/EGLDisplay;", "Landroid/opengl/EGLSurface;", "c", "d", "Landroid/opengl/EGLContext;", "()Landroid/opengl/EGLContext;", "e", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c {

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final EGLDisplay display;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final EGLSurface drawSurface;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final EGLSurface readSurface;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final EGLContext eglContext;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/mzd$c$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/mzd$c;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/mzd$c;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.mzd$c$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final c a() {
                EGLDisplay eGLDisplayEglGetCurrentDisplay = EGL14.eglGetCurrentDisplay();
                EGLSurface eGLSurfaceEglGetCurrentSurface = EGL14.eglGetCurrentSurface(12377);
                EGLSurface eGLSurfaceEglGetCurrentSurface2 = EGL14.eglGetCurrentSurface(12378);
                EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
                if (Intrinsics.areEqual(eGLDisplayEglGetCurrentDisplay, EGL14.EGL_NO_DISPLAY) || Intrinsics.areEqual(eGLSurfaceEglGetCurrentSurface, EGL14.EGL_NO_SURFACE) || Intrinsics.areEqual(eGLSurfaceEglGetCurrentSurface2, EGL14.EGL_NO_SURFACE) || Intrinsics.areEqual(eGLContextEglGetCurrentContext, EGL14.EGL_NO_CONTEXT)) {
                    throw new IllegalStateException("OverlayTextureSession requires a current EGL context");
                }
                Intrinsics.checkNotNull(eGLDisplayEglGetCurrentDisplay);
                Intrinsics.checkNotNull(eGLSurfaceEglGetCurrentSurface);
                Intrinsics.checkNotNull(eGLSurfaceEglGetCurrentSurface2);
                Intrinsics.checkNotNull(eGLContextEglGetCurrentContext);
                return new c(eGLDisplayEglGetCurrentDisplay, eGLSurfaceEglGetCurrentSurface, eGLSurfaceEglGetCurrentSurface2, eGLContextEglGetCurrentContext);
            }

            public Companion() {
            }
        }

        public c(@NotNull EGLDisplay display, @NotNull EGLSurface drawSurface, @NotNull EGLSurface readSurface, @NotNull EGLContext eglContext) {
            Intrinsics.checkNotNullParameter(display, "display");
            Intrinsics.checkNotNullParameter(drawSurface, "drawSurface");
            Intrinsics.checkNotNullParameter(readSurface, "readSurface");
            Intrinsics.checkNotNullParameter(eglContext, "eglContext");
            this.display = display;
            this.drawSurface = drawSurface;
            this.readSurface = readSurface;
            this.eglContext = eglContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGLContext getEglContext() {
            return this.eglContext;
        }

        public final void b() {
            if (EGL14.eglMakeCurrent(this.display, this.drawSurface, this.readSurface, this.eglContext)) {
                return;
            }
            throw new IllegalStateException(("Unable to restore OverlayTextureSession EGL context: " + EGL14.eglGetError()).toString());
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OverlaySlotSplitPass.values().length];
            try {
                iArr[OverlaySlotSplitPass.COMPOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OverlaySlotSplitPass.SPLIT_BASE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OverlaySlotSplitPass.SPLIT_PORTRAIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[GlOverlayVideoKind.values().length];
            try {
                iArr2[GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[GlOverlayVideoKind.MASKED_SLOT_SPLIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[GlOverlayVideoKind.MASKED_SLOT_OUTLINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[GlOverlayVideoKind.MASKED_SLOT.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[GlOverlayVideoKind.PLAIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[GlOverlayVideoKind.SPLIT_PORTRAIT.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public mzd(@NotNull Context context, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.ensureExportContextCurrent = function0;
        this.targetEglContext = c.INSTANCE.a();
        this.staticTexIds = new HashMap<>();
        this.fileTexIds = new HashMap<>();
        this.fileSizes = new HashMap<>();
        this.maskedSlots = new LinkedHashMap<>();
        this.quadBuffer = na7.a.c(new float[8]);
    }

    public static final Long i(b bVar) {
        return Long.valueOf(bVar.getDecoder().J());
    }

    public static final void j(b bVar, long j2) {
        bVar.getDecoder().X(j2);
    }

    public static final OverlayPlainVideoOffscreenFrameDecoder o(mzd mzdVar, Uri uri, int i, boolean z, dzd.MaskedSlotVideo maskedSlotVideo, EGLContext eGLContext) {
        OverlayPlainVideoOffscreenFrameDecoder overlayPlainVideoOffscreenFrameDecoder = new OverlayPlainVideoOffscreenFrameDecoder(mzdVar.context, uri, i, z, maskedSlotVideo.getMaskThreshold(), maskedSlotVideo.getMaskSoftness(), eGLContext);
        overlayPlainVideoOffscreenFrameDecoder.Z(maskedSlotVideo.getBackgroundSlotMask(), maskedSlotVideo.getForegroundSlotMask());
        overlayPlainVideoOffscreenFrameDecoder.Y(maskedSlotVideo.getOpaqueInsideSlotMask());
        return overlayPlainVideoOffscreenFrameDecoder;
    }

    public static final Boolean p(mzd mzdVar, b bVar) {
        return Boolean.valueOf(mzdVar.m(bVar, 0L));
    }

    public static final Thread q(int i, Runnable runnable) {
        Thread thread = new Thread(runnable, "OverlaySlotDecode-" + i);
        thread.setDaemon(true);
        return thread;
    }

    public static final void v(b bVar) {
        bVar.getDecoder().M();
    }

    public static final Boolean z(mzd mzdVar, b bVar, long j2) {
        Intrinsics.checkNotNull(bVar);
        return Boolean.valueOf(mzdVar.m(bVar, j2));
    }

    public final Integer A(Bitmap bitmap) {
        Object objM4889constructorimpl;
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i = iArr[0];
        Object obj = null;
        if (i == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            GLES20.glBindTexture(3553, i);
            GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
            GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9728);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLUtils.texImage2D(3553, 0, bitmap, 0);
            GLES20.glBindTexture(3553, 0);
            objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            obj = objM4889constructorimpl;
        } else {
            tho.f("OverlayTextureSession", "texImage2D failed " + bitmap.getWidth() + "x" + bitmap.getHeight(), thM4892exceptionOrNullimpl);
            GLES20.glDeleteTextures(1, iArr, 0);
        }
        return (Integer) obj;
    }

    public final boolean B(Uri uri) {
        Bitmap bitmapK;
        if (this.fileTexIds.containsKey(uri) || (bitmapK = k(uri)) == null) {
            return false;
        }
        Integer numA = A(bitmapK);
        this.fileSizes.put(uri, TuplesKt.to(Integer.valueOf(bitmapK.getWidth()), Integer.valueOf(bitmapK.getHeight())));
        bitmapK.recycle();
        if (numA == null) {
            return false;
        }
        this.fileTexIds.put(uri, numA);
        return true;
    }

    public final boolean C(Bitmap bitmap) {
        Integer numA;
        if (bitmap.isRecycled() || this.staticTexIds.containsKey(bitmap) || (numA = A(bitmap)) == null) {
            return false;
        }
        this.staticTexIds.put(bitmap, numA);
        return true;
    }

    public final void h() throws ExecutionException, InterruptedException {
        if (ozd.a.e(this.maskedSlots.size())) {
            ArrayList arrayList = new ArrayList(this.maskedSlots.size());
            for (b bVar : this.maskedSlots.values()) {
                Intrinsics.checkNotNullExpressionValue(bVar, "next(...)");
                final b bVar2 = bVar;
                try {
                    arrayList.add((Long) bVar2.getDecodeExecutor().submit(new Callable() { // from class: com.oplus.aiunit.vision.kzd
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return mzd.i(bVar2);
                        }
                    }).get());
                } catch (ExecutionException e) {
                    e = e;
                    String str = "read overlay playback duration failed uri=" + bVar2.getSpec().getUri();
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        e = cause;
                    }
                    throw new IllegalStateException(str, e);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (((Number) obj).longValue() > 0) {
                    arrayList2.add(obj);
                }
            }
            Long l = (Long) CollectionsKt.maxOrNull((Iterable) arrayList2);
            if (l != null) {
                final long jLongValue = l.longValue();
                for (b bVar3 : this.maskedSlots.values()) {
                    Intrinsics.checkNotNullExpressionValue(bVar3, "next(...)");
                    final b bVar4 = bVar3;
                    try {
                        bVar4.getDecodeExecutor().submit(new Runnable() { // from class: com.oplus.aiunit.vision.lzd
                            @Override // java.lang.Runnable
                            public final void run() {
                                mzd.j(bVar4, jLongValue);
                            }
                        }).get();
                    } catch (ExecutionException e2) {
                        e = e2;
                        String str2 = "set overlay group duration failed uri=" + bVar4.getSpec().getUri();
                        Throwable cause2 = e.getCause();
                        if (cause2 != null) {
                            e = cause2;
                        }
                        throw new IllegalStateException(str2, e);
                    }
                }
                tho.d("OverlayTextureSession", "groupDurationUs=" + jLongValue + " slots=" + this.maskedSlots.size() + " durationsUs=" + arrayList);
            }
        }
    }

    public final Bitmap k(Uri uri) {
        Object objM4889constructorimpl;
        Object obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            InputStream inputStreamOpenInputStream = this.context.getContentResolver().openInputStream(uri);
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                objM4889constructorimpl = Result.m4889constructorimpl(bitmapDecodeStream);
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            obj = objM4889constructorimpl;
        } else {
            tho.f("OverlayTextureSession", "decode overlay source failed uri=" + uri, thM4892exceptionOrNullimpl);
        }
        return (Bitmap) obj;
    }

    public final boolean l(b slot, long timeUs, int outW, int outH) {
        dzd.MaskedSlotVideo spec = slot.getSpec();
        if (spec.getPortraitOnlySampling()) {
            GlOverlayVideoKind kind = MaskedSlotOverlayPlan.INSTANCE.a(spec).getKind();
            return slot.getDecoder().V(timeUs, outW, outH, spec.getTextureWindow(), hab.a.c(spec.getLayerZ()), (kind == GlOverlayVideoKind.MASKED_SLOT_OUTLINE || kind == GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE) ? spec.getOutlineParams() : null);
        }
        MaskedSlotOverlayPlan.Companion companion = MaskedSlotOverlayPlan.INSTANCE;
        switch (d.$EnumSwitchMapping$1[companion.a(spec).getKind().ordinal()]) {
            case 1:
                return slot.getDecoder().O(timeUs, outW, outH, spec.getTextureWindow(), spec.getOutlineParams());
            case 2:
                return slot.getDecoder().O(timeUs, outW, outH, spec.getTextureWindow(), null);
            case 3:
                return slot.getDecoder().U(timeUs, outW, outH, spec.getTextureWindow(), spec.getOutlineParams());
            case 4:
                boolean z = (spec.getBackgroundSlotMask() == null && spec.getForegroundSlotMask() == null) ? false : true;
                boolean portraitOnlySampling = spec.getPortraitOnlySampling();
                boolean zC = hab.a.c(spec.getLayerZ());
                if (z) {
                    return slot.getDecoder().T(timeUs, outW, outH, spec.getTextureWindow(), portraitOnlySampling, !portraitOnlySampling || zC, (portraitOnlySampling && zC) ? false : true);
                }
                return slot.getDecoder().S(timeUs, outW, outH, spec.getTextureWindow(), portraitOnlySampling ? OverlayPlainVideoOffscreenFrameDecoder.SampleMode.SPLIT_PORTRAIT : OverlayPlainVideoOffscreenFrameDecoder.SampleMode.PLAIN);
            case 5:
            case 6:
                throw new IllegalStateException(("export MaskedSlot COMPOSED cannot use kind=" + companion.a(spec).getKind()).toString());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean m(b slot, long exportMs) throws Throwable {
        mzd mzdVar;
        int i;
        int i2;
        long j2;
        b bVar;
        boolean zL;
        long jCoerceAtLeast = RangesKt.coerceAtLeast(exportMs, 0L) * 1000;
        dzd.RectLayout layout = slot.getSpec().getLayout();
        int iCoerceAtLeast = RangesKt.coerceAtLeast(layout.getWidthPx(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(layout.getHeightPx(), 1);
        Set<OverlaySlotSplitPass> setC = slot.c();
        if (setC.isEmpty()) {
            setC = SetsKt.setOf(OverlaySlotSplitPass.COMPOSED);
        }
        Iterator<OverlaySlotSplitPass> it = setC.iterator();
        boolean z = true;
        while (it.hasNext()) {
            int i3 = d.$EnumSwitchMapping$0[it.next().ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    zL = slot.getDecoder().N(jCoerceAtLeast, iCoerceAtLeast, iCoerceAtLeast2, slot.getSpec().getTextureWindow());
                } else {
                    if (i3 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    OverlayPlainVideoOffscreenFrameDecoder decoder = slot.getDecoder();
                    TextureWindowState textureWindow = slot.getSpec().getTextureWindow();
                    OutlineMaskParams outlineParams = slot.getSpec().getOutlineParams();
                    if (!slot.getSpec().getOutlineEffectEnabled()) {
                        outlineParams = null;
                    }
                    zL = decoder.P(jCoerceAtLeast, iCoerceAtLeast, iCoerceAtLeast2, textureWindow, outlineParams);
                }
                mzdVar = this;
                i = iCoerceAtLeast2;
                i2 = iCoerceAtLeast;
                j2 = jCoerceAtLeast;
                bVar = slot;
            } else {
                mzdVar = this;
                i = iCoerceAtLeast2;
                i2 = iCoerceAtLeast;
                j2 = jCoerceAtLeast;
                bVar = slot;
                zL = mzdVar.l(bVar, j2, i2, i);
            }
            z = z && zL;
            this = mzdVar;
            slot = bVar;
            jCoerceAtLeast = j2;
            iCoerceAtLeast = i2;
            iCoerceAtLeast2 = i;
        }
        return z;
    }

    public final void n(final dzd.MaskedSlotVideo spec, OverlaySlotSplitPass splitPass) {
        b bVar = this.maskedSlots.get(spec);
        if (bVar != null) {
            bVar.c().add(splitPass);
            return;
        }
        MaskedSlotOverlayPlan maskedSlotOverlayPlanA = MaskedSlotOverlayPlan.INSTANCE.a(spec);
        final Uri playUri = maskedSlotOverlayPlanA.getPlayUri();
        boolean z = maskedSlotOverlayPlanA.getKind() == GlOverlayVideoKind.MASKED_SLOT_SPLIT || maskedSlotOverlayPlanA.getKind() == GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE;
        final boolean z2 = maskedSlotOverlayPlanA.getKind() != GlOverlayVideoKind.MASKED_SLOT || spec.getPortraitOnlySampling();
        final int iJ = il5.a.j(this.context, playUri);
        final int iIncrementAndGet = j.incrementAndGet();
        final EGLContext eglContext = this.targetEglContext.getEglContext();
        tho.d("OverlayTextureSession", "ensureMaskedSlot kind=" + maskedSlotOverlayPlanA.getKind() + " split=" + z2 + " dualPass=" + z + " dof=" + spec.getDofEnabled() + " outline=" + spec.getOutlineEffectEnabled() + " rot=" + iJ + " worker=" + iIncrementAndGet + " sharedTex=true uri=" + playUri);
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.oplus.aiunit.vision.hzd
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return mzd.q(iIncrementAndGet, runnable);
            }
        });
        try {
            OverlayPlainVideoOffscreenFrameDecoder overlayPlainVideoOffscreenFrameDecoder = (OverlayPlainVideoOffscreenFrameDecoder) executorServiceNewSingleThreadExecutor.submit(new Callable() { // from class: com.oplus.aiunit.vision.izd
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return mzd.o(this.i, playUri, iJ, z2, spec, eglContext);
                }
            }).get();
            Intrinsics.checkNotNull(overlayPlainVideoOffscreenFrameDecoder);
            Intrinsics.checkNotNull(executorServiceNewSingleThreadExecutor);
            final b bVar2 = new b(spec, overlayPlainVideoOffscreenFrameDecoder, z, executorServiceNewSingleThreadExecutor, SetsKt.mutableSetOf(splitPass));
            this.maskedSlots.put(spec, bVar2);
            try {
                if (((Boolean) executorServiceNewSingleThreadExecutor.submit(new Callable() { // from class: com.oplus.aiunit.vision.jzd
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return mzd.p(this.i, bVar2);
                    }
                }).get()).booleanValue()) {
                    r();
                    return;
                }
                throw new IllegalStateException(("pre-decode first frame returned false uri=" + playUri).toString());
            } catch (ExecutionException e) {
                Throwable th = e;
                Throwable cause = th.getCause();
                if (cause != null) {
                    th = cause;
                }
                throw new IllegalStateException("pre-decode first frame failed", th);
            }
        } catch (ExecutionException e2) {
            Throwable th2 = e2;
            executorServiceNewSingleThreadExecutor.shutdownNow();
            Throwable cause2 = th2.getCause();
            if (cause2 != null) {
                th2 = cause2;
            }
            throw new IllegalStateException("create OverlayPlainVideoOffscreenFrameDecoder failed", th2);
        }
    }

    public final void r() {
        Function0<Unit> function0 = this.ensureExportContextCurrent;
        if (function0 != null) {
            function0.invoke();
        } else {
            this.targetEglContext.b();
        }
    }

    public final void s(@NotNull List<OverlayBlit> blits) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(blits, "blits");
        int i = 0;
        for (OverlayBlit overlayBlit : blits) {
            r();
            nzd source = overlayBlit.getSource();
            if (source instanceof nzd.Static) {
                if (C(((nzd.Static) source).getBitmap())) {
                    i++;
                }
            } else if (!(source instanceof nzd.StaticFile)) {
                if (!(source instanceof nzd.MaskedSlotVideo)) {
                    throw new NoWhenBranchMatchedException();
                }
                nzd.MaskedSlotVideo maskedSlotVideo = (nzd.MaskedSlotVideo) source;
                n(maskedSlotVideo.getSpec(), maskedSlotVideo.getSplitPass());
            } else if (B(((nzd.StaticFile) source).getUri())) {
                i++;
            }
        }
        h();
        tho.d("OverlayTextureSession", "prepare blits=" + blits.size() + " uploadedTextures=" + i + " maskedSlots=" + this.maskedSlots.size() + " sharedTex=true");
    }

    @NotNull
    public final FloatBuffer t(@NotNull Matrix transform, int sourceWidth, int sourceHeight, int outWidth, int outHeight) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        float f = sourceWidth;
        float f2 = sourceHeight;
        float[] fArr = {0.0f, f2, f, f2, 0.0f, 0.0f, f, 0.0f};
        transform.mapPoints(fArr);
        float fCoerceAtLeast = RangesKt.coerceAtLeast(outWidth, 1);
        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(outHeight, 1);
        float[] fArr2 = new float[8];
        for (int i = 0; i < 4; i++) {
            int i2 = i * 2;
            fArr2[i2] = ((fArr[i2] / fCoerceAtLeast) * 2.0f) - 1.0f;
            int i3 = i2 + 1;
            fArr2[i3] = 1.0f - ((fArr[i3] / fCoerceAtLeast2) * 2.0f);
        }
        this.quadBuffer.clear();
        this.quadBuffer.put(fArr2);
        this.quadBuffer.position(0);
        return this.quadBuffer;
    }

    public final void u() {
        r();
        Collection<Integer> collectionValues = this.staticTexIds.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Collection<Integer> collectionValues2 = this.fileTexIds.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
        List listPlus = CollectionsKt.plus((Collection) collectionValues, (Iterable) collectionValues2);
        if (!listPlus.isEmpty()) {
            GLES20.glDeleteTextures(listPlus.size(), CollectionsKt.toIntArray(listPlus), 0);
        }
        for (b bVar : this.maskedSlots.values()) {
            Intrinsics.checkNotNullExpressionValue(bVar, "next(...)");
            final b bVar2 = bVar;
            try {
                Result.Companion companion = Result.INSTANCE;
                Result.m4889constructorimpl(bVar2.getDecodeExecutor().submit(new Runnable() { // from class: com.oplus.aiunit.vision.gzd
                    @Override // java.lang.Runnable
                    public final void run() {
                        mzd.v(bVar2);
                    }
                }).get(5L, TimeUnit.SECONDS));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            bVar2.getDecodeExecutor().shutdownNow();
        }
        tho.d("OverlayTextureSession", "release staticTextures=" + listPlus.size() + " masked=" + this.maskedSlots.size());
        this.staticTexIds.clear();
        this.fileTexIds.clear();
        this.fileSizes.clear();
        this.maskedSlots.clear();
    }

    @Nullable
    public final Pair<Integer, Integer> w(@NotNull nzd source) {
        int splitPassWidth;
        int splitPassHeight;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source instanceof nzd.Static) {
            nzd.Static r3 = (nzd.Static) source;
            return TuplesKt.to(Integer.valueOf(r3.getBitmap().getWidth()), Integer.valueOf(r3.getBitmap().getHeight()));
        }
        if (source instanceof nzd.StaticFile) {
            return this.fileSizes.get(((nzd.StaticFile) source).getUri());
        }
        if (!(source instanceof nzd.MaskedSlotVideo)) {
            throw new NoWhenBranchMatchedException();
        }
        nzd.MaskedSlotVideo maskedSlotVideo = (nzd.MaskedSlotVideo) source;
        b bVar = this.maskedSlots.get(maskedSlotVideo.getSpec());
        if (bVar == null) {
            return null;
        }
        if (maskedSlotVideo.getSplitPass() == OverlaySlotSplitPass.COMPOSED) {
            splitPassWidth = bVar.getDecoder().getOutputWidth();
            splitPassHeight = bVar.getDecoder().getOutputHeight();
        } else {
            splitPassWidth = bVar.getDecoder().getSplitPassWidth();
            splitPassHeight = bVar.getDecoder().getSplitPassHeight();
        }
        return (splitPassWidth <= 0 || splitPassHeight <= 0) ? TuplesKt.to(Integer.valueOf(maskedSlotVideo.getSpec().getLayout().getWidthPx()), Integer.valueOf(maskedSlotVideo.getSpec().getLayout().getHeightPx())) : TuplesKt.to(Integer.valueOf(splitPassWidth), Integer.valueOf(splitPassHeight));
    }

    public final int x(@NotNull nzd source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (source instanceof nzd.Static) {
            Integer num = this.staticTexIds.get(((nzd.Static) source).getBitmap());
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        if (source instanceof nzd.StaticFile) {
            Integer num2 = this.fileTexIds.get(((nzd.StaticFile) source).getUri());
            if (num2 != null) {
                return num2.intValue();
            }
            return 0;
        }
        if (!(source instanceof nzd.MaskedSlotVideo)) {
            throw new NoWhenBranchMatchedException();
        }
        nzd.MaskedSlotVideo maskedSlotVideo = (nzd.MaskedSlotVideo) source;
        b bVar = this.maskedSlots.get(maskedSlotVideo.getSpec());
        if (bVar == null) {
            return 0;
        }
        int i = d.$EnumSwitchMapping$0[maskedSlotVideo.getSplitPass().ordinal()];
        if (i == 1) {
            return bVar.getDecoder().getOutputTexId();
        }
        if (i == 2) {
            return bVar.getDecoder().getSplitBaseTexId();
        }
        if (i == 3) {
            return bVar.getDecoder().getSplitPortraitTexId();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void y(final long exportMs) throws ExecutionException, InterruptedException {
        if (this.maskedSlots.isEmpty()) {
            return;
        }
        Collection<b> collectionValues = this.maskedSlots.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List list = CollectionsKt.toList(collectionValues);
        List<b> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (final b bVar : list2) {
            arrayList.add(bVar.getDecodeExecutor().submit(new Callable() { // from class: com.oplus.aiunit.vision.fzd
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return mzd.z(this.i, bVar, exportMs);
                }
            }));
        }
        int size = list.size();
        boolean[] zArr = new boolean[size];
        int size2 = arrayList.size();
        Throwable e = null;
        for (int i = 0; i < size2; i++) {
            try {
                Object obj = ((Future) arrayList.get(i)).get();
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                zArr[i] = ((Boolean) obj).booleanValue();
            } catch (InterruptedException e2) {
                e = e2;
                Thread.currentThread().interrupt();
                zArr[i] = false;
            } catch (ExecutionException e3) {
                e = e3;
                Throwable cause = e.getCause();
                if (cause != null) {
                    e = cause;
                }
                zArr[i] = false;
            }
        }
        if (e != null) {
            throw new IllegalStateException("OverlayTextureSession parallel shared-tex decode failed at exportMs=" + exportMs, e);
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (!zArr[i2]) {
                throw new IllegalStateException(("OverlayTextureSession slot decode returned false at exportMs=" + exportMs + " index=" + i2 + " uri=" + ((b) list.get(i2)).getSpec().getUri()).toString());
            }
        }
        r();
    }

    public /* synthetic */ mzd(Context context, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : function0);
    }
}
