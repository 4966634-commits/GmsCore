package com.heytap.health.video.depth;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.video.api.DepthOverlayExportTrack;
import com.heytap.health.video.depth.DepthCompositePlayerView;
import com.oplus.aiunit.vision.TopOverlayExportSnapshot;
import com.oplus.aiunit.vision.czd;
import com.oplus.aiunit.vision.lm5;
import com.oplus.aiunit.vision.tho;
import com.oplus.aiunit.vision.yin;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001+B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0010\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ'\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u000fJ\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J=\u0010\u001a\u001a\u0004\u0018\u00010\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u0004\u0018\u00010\r2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J'\u0010'\u001a\u00020&2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001c\u00100\u001a\n -*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\r018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R \u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u000205018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00103R \u00109\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u000208018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00103¨\u0006:"}, d2 = {"Lcom/heytap/health/video/depth/j;", "", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/zin;", "snapshot", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/zin;)V", "", "exportWidth", "exportHeight", "", "presentationTimeUs", "Landroid/graphics/Bitmap;", "o", "(IIJ)Landroid/graphics/Bitmap;", "k", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", CmcdData.STREAMING_FORMAT_HLS, "()V", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/yin;", "", "includeLayer", "q", "(IIJLkotlin/jvm/functions/Function1;)Landroid/graphics/Bitmap;", "layer", "r", "(Lcom/oplus/aiunit/vision/yin;J)Landroid/graphics/Bitmap;", "Landroid/net/Uri;", "uri", "f", "(Landroid/net/Uri;)Landroid/graphics/Bitmap;", "", "scaleX", "scaleY", "Landroid/graphics/Matrix;", "g", "(Lcom/oplus/aiunit/vision/yin;FF)Landroid/graphics/Matrix;", "e", "(Lcom/oplus/aiunit/vision/yin;)Landroid/net/Uri;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/zin;", "kotlin.jvm.PlatformType", "b", "Landroid/content/Context;", "appContext", "", "c", "Ljava/util/Map;", "imageCache", "Lcom/heytap/health/video/depth/OverlayPlainVideoOffscreenFrameDecoder;", "d", "plainVideoDecoders", "Lcom/heytap/health/video/depth/i;", "splitDecoders", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTopOverlayOffscreenExportEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopOverlayOffscreenExportEngine.kt\ncom/heytap/health/video/depth/TopOverlayOffscreenExportEngine\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,461:1\n774#2:462\n865#2,2:463\n1056#2:465\n808#2,11:466\n1869#2,2:477\n808#2,11:479\n1869#2:490\n1870#2:492\n1869#2,2:493\n1869#2,2:495\n1869#2,2:497\n1#3:491\n382#4,7:499\n382#4,7:506\n*S KotlinDebug\n*F\n+ 1 TopOverlayOffscreenExportEngine.kt\ncom/heytap/health/video/depth/TopOverlayOffscreenExportEngine\n*L\n137#1:462\n137#1:463,2\n137#1:465\n186#1:466,11\n186#1:477,2\n189#1:479,11\n189#1:490\n189#1:492\n193#1:493,2\n195#1:495,2\n197#1:497,2\n206#1:499,7\n230#1:506,7\n*E\n"})
/* loaded from: classes10.dex */
public final class j {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final TopOverlayExportSnapshot snapshot;

    /* renamed from: b, reason: from kotlin metadata */
    public final Context appContext;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<Uri, Bitmap> imageCache;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<Uri, OverlayPlainVideoOffscreenFrameDecoder> plainVideoDecoders;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<Uri, i> splitDecoders;

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/video/depth/j$a;", "", "<init>", "()V", "Lcom/heytap/health/video/depth/DepthCompositePlayerView;", "depthView", "Lcom/oplus/aiunit/vision/zin;", "b", "(Lcom/heytap/health/video/depth/DepthCompositePlayerView;)Lcom/oplus/aiunit/vision/zin;", "Landroid/widget/FrameLayout;", "host", "", "Lcom/oplus/aiunit/vision/yin;", "layers", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/video/depth/DepthCompositePlayerView;Landroid/widget/FrameLayout;Ljava/util/List;)V", "Landroid/view/View;", "child", "Lcom/heytap/health/video/depth/DepthCompositePlayerView$c;", "slot", "c", "(Landroid/view/View;Lcom/heytap/health/video/depth/DepthCompositePlayerView$c;)Lcom/oplus/aiunit/vision/yin;", "", "TAG", "Ljava/lang/String;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.video.depth.j$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.video.depth.j$a$a, reason: collision with other inner class name */
        public static final /* synthetic */ class C0405a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[GlOverlayVideoKind.values().length];
                try {
                    iArr[GlOverlayVideoKind.MASKED_SLOT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[GlOverlayVideoKind.MASKED_SLOT_OUTLINE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[GlOverlayVideoKind.MASKED_SLOT_SPLIT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[GlOverlayVideoKind.SPLIT_PORTRAIT.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[GlOverlayVideoKind.PLAIN.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(DepthCompositePlayerView depthView, FrameLayout host, List<yin> layers) {
            yin yinVarC;
            int childCount = host.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = host.getChildAt(i);
                Intrinsics.checkNotNull(childAt);
                DepthCompositePlayerView.DepthOverlaySlotExportInfo cVarM2 = depthView.M2(childAt);
                if (cVarM2 != null && cVarM2.getExportTrack() != DepthOverlayExportTrack.PREVIEW_ONLY && (yinVarC = c(childAt, cVarM2)) != null) {
                    layers.add(yinVarC);
                }
            }
        }

        @Nullable
        public final TopOverlayExportSnapshot b(@NotNull DepthCompositePlayerView depthView) {
            Intrinsics.checkNotNullParameter(depthView, "depthView");
            int width = depthView.getWidth();
            int height = depthView.getHeight();
            if (width <= 0 || height <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            a(depthView, depthView.getBetweenOverlaysHost(), arrayList);
            a(depthView, depthView.getTopOverlaysHost(), arrayList);
            if (arrayList.isEmpty()) {
                return null;
            }
            boolean zI2 = depthView.getGlView().i2();
            return new TopOverlayExportSnapshot(width, height, arrayList, depthView.t2(), zI2, zI2 ? depthView.getGlView().getRingContentWidthPx() : 0, zI2 ? depthView.getGlView().getRingContentHeightPx() : 0, zI2 ? depthView.getGlView().getRingOffsetLeftPx() : 0.0f, zI2 ? depthView.getGlView().getRingOffsetTopPx() : 0.0f);
        }

        public final yin c(View child, DepthCompositePlayerView.DepthOverlaySlotExportInfo slot) {
            int width = child.getWidth();
            int height = child.getHeight();
            yin.Video video = null;
            if (width <= 0 || height <= 0) {
                return null;
            }
            if (!(child instanceof ExoOverlayVideoView)) {
                if (!(child instanceof ImageView)) {
                    Bitmap bitmapJ = lm5.a.j(child);
                    if (bitmapJ == null) {
                        return null;
                    }
                    return new yin.Rasterized(bitmapJ, slot.getLayerZ(), slot.getAlpha(), slot.getOffsetXPx(), slot.getOffsetYPx(), slot.getScale(), slot.getRotationDeg(), width, height, child.getLeft(), child.getTop(), slot.getExportTrack());
                }
                Object tag = child.getTag(DepthCompositePlayerView.INSTANCE.a());
                Uri uri = tag instanceof Uri ? (Uri) tag : null;
                if (uri == null) {
                    return null;
                }
                ImageView imageView = (ImageView) child;
                return new yin.Image(uri, slot.getLayerZ(), slot.getAlpha(), slot.getOffsetXPx(), slot.getOffsetYPx(), slot.getScale(), slot.getRotationDeg(), width, height, imageView.getLeft(), imageView.getTop(), slot.getExportTrack());
            }
            ExoOverlayVideoView exoOverlayVideoView = (ExoOverlayVideoView) child;
            GlOverlayVideoKind renderKind = exoOverlayVideoView.getRenderKind();
            int[] iArr = C0405a.$EnumSwitchMapping$0;
            int i = iArr[renderKind.ordinal()];
            if (i != 1 && i != 2 && i != 3 && i != 4) {
                Uri exportVideoUri = exoOverlayVideoView.getExportVideoUri();
                if (exportVideoUri == null) {
                    return null;
                }
                video = new yin.Video(exportVideoUri, exoOverlayVideoView.getExportVideoRotationDegrees(), slot.getLayerZ(), slot.getAlpha(), slot.getOffsetXPx(), slot.getOffsetYPx(), slot.getScale(), slot.getRotationDeg(), width, height, exoOverlayVideoView.getLeft(), exoOverlayVideoView.getTop(), slot.getExportTrack(), null, null, null, null, false, null, false, null, 0.0f, 0.0f, false, false, false, 67100672, null);
                switch (iArr[exoOverlayVideoView.getRenderKind().ordinal()]) {
                    case 1:
                    case 2:
                    case 6:
                        break;
                    case 3:
                    case 4:
                        Intrinsics.checkNotNull(child, "null cannot be cast to non-null type com.heytap.health.video.depth.MaskedSlotOverlayVideoView");
                        Pair<Float, Float> exportMaskEdge = ((MaskedSlotOverlayVideoView) child).getExportMaskEdge();
                        return new yin.SplitPortraitVideo(video.getUri(), video.getVideoRotationDegrees(), exportMaskEdge.component1().floatValue(), exportMaskEdge.component2().floatValue(), video.getLayerZ(), video.getAlpha(), video.getOffsetXPx(), video.getOffsetYPx(), video.getScale(), video.getRotationDeg(), video.getChildWidthPx(), video.getChildHeightPx(), video.getChildLeftPx(), video.getChildTopPx(), slot.getExportTrack());
                    case 5:
                        Intrinsics.checkNotNull(child, "null cannot be cast to non-null type com.heytap.health.video.depth.SplitPortraitOverlayVideoView");
                        Pair<Float, Float> exportMaskEdge2 = ((SplitPortraitOverlayVideoView) child).getExportMaskEdge();
                        return new yin.SplitPortraitVideo(video.getUri(), video.getVideoRotationDegrees(), exportMaskEdge2.component1().floatValue(), exportMaskEdge2.component2().floatValue(), video.getLayerZ(), video.getAlpha(), video.getOffsetXPx(), video.getOffsetYPx(), video.getScale(), video.getRotationDeg(), video.getChildWidthPx(), video.getChildHeightPx(), video.getChildLeftPx(), video.getChildTopPx(), slot.getExportTrack());
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            return video;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TopOverlayOffscreenExportEngine.kt\ncom/heytap/health/video/depth/TopOverlayOffscreenExportEngine\n*L\n1#1,328:1\n137#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((yin) t).getLayerZ()), Integer.valueOf(((yin) t2).getLayerZ()));
        }
    }

    public j(@NotNull Context context, @NotNull TopOverlayExportSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        this.snapshot = snapshot;
        this.appContext = context.getApplicationContext();
        this.imageCache = new LinkedHashMap();
        this.plainVideoDecoders = new LinkedHashMap();
        this.splitDecoders = new LinkedHashMap();
    }

    public static final boolean j(yin it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getExportTrack() == DepthOverlayExportTrack.FOREGROUND && it.getLayerZ() > 10;
    }

    public static final boolean l(yin it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getExportTrack() == DepthOverlayExportTrack.BACKGROUND;
    }

    public static final boolean n(yin it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getExportTrack() == DepthOverlayExportTrack.FOREGROUND && it.getLayerZ() <= 10;
    }

    public static final boolean p(yin it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return true;
    }

    public final Uri e(yin layer) {
        if (layer instanceof yin.Video) {
            return ((yin.Video) layer).getUri();
        }
        if (layer instanceof yin.SplitPortraitVideo) {
            return ((yin.SplitPortraitVideo) layer).getUri();
        }
        if (layer instanceof yin.Image) {
            return ((yin.Image) layer).getUri();
        }
        if (layer instanceof yin.Rasterized) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Bitmap f(Uri uri) throws FileNotFoundException {
        Bitmap bitmap = this.imageCache.get(uri);
        if (bitmap != null) {
            return bitmap;
        }
        InputStream inputStreamOpenInputStream = this.appContext.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
                CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                if (bitmapDecodeStream != null) {
                    Bitmap bitmapCopy = bitmapDecodeStream.copy(Bitmap.Config.ARGB_8888, false);
                    if (bitmapCopy == null) {
                        bitmapCopy = bitmapDecodeStream;
                    }
                    if (bitmapCopy != bitmapDecodeStream) {
                        bitmapDecodeStream.recycle();
                    }
                    this.imageCache.put(uri, bitmapCopy);
                    return bitmapCopy;
                }
            } finally {
            }
        }
        return null;
    }

    public final Matrix g(yin layer, float scaleX, float scaleY) {
        float childWidthPx = layer.getChildWidthPx() / 2.0f;
        float childHeightPx = layer.getChildHeightPx() / 2.0f;
        float childLeftPx = (layer.getChildLeftPx() + layer.getOffsetXPx() + childWidthPx) * scaleX;
        float childTopPx = (layer.getChildTopPx() + layer.getOffsetYPx() + childHeightPx) * scaleY;
        Matrix matrix = new Matrix();
        matrix.postTranslate(-childWidthPx, -childHeightPx);
        matrix.postScale(layer.getScale() * scaleX, layer.getScale() * scaleY);
        matrix.postRotate(layer.getRotationDeg());
        matrix.postTranslate(childLeftPx, childTopPx);
        return matrix;
    }

    public final void h() {
        List<yin> listA = this.snapshot.a();
        ArrayList<yin.Rasterized> arrayList = new ArrayList();
        for (Object obj : listA) {
            if (obj instanceof yin.Rasterized) {
                arrayList.add(obj);
            }
        }
        for (yin.Rasterized rasterized : arrayList) {
            if (!rasterized.getBitmap().isRecycled()) {
                rasterized.getBitmap().recycle();
            }
        }
        List<yin> listA2 = this.snapshot.a();
        ArrayList<yin.Video> arrayList2 = new ArrayList();
        for (Object obj2 : listA2) {
            if (obj2 instanceof yin.Video) {
                arrayList2.add(obj2);
            }
        }
        for (yin.Video video : arrayList2) {
            Bitmap foregroundSlotMask = video.getForegroundSlotMask();
            if (foregroundSlotMask != null) {
                if (foregroundSlotMask.isRecycled()) {
                    foregroundSlotMask = null;
                }
                if (foregroundSlotMask != null) {
                    foregroundSlotMask.recycle();
                }
            }
            Bitmap backgroundSlotMask = video.getBackgroundSlotMask();
            if (backgroundSlotMask != null) {
                Bitmap bitmap = backgroundSlotMask.isRecycled() ? null : backgroundSlotMask;
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
        }
        Iterator<T> it = this.imageCache.values().iterator();
        while (it.hasNext()) {
            ((Bitmap) it.next()).recycle();
        }
        this.imageCache.clear();
        Iterator<T> it2 = this.plainVideoDecoders.values().iterator();
        while (it2.hasNext()) {
            ((OverlayPlainVideoOffscreenFrameDecoder) it2.next()).M();
        }
        this.plainVideoDecoders.clear();
        Iterator<T> it3 = this.splitDecoders.values().iterator();
        while (it3.hasNext()) {
            ((i) it3.next()).a();
        }
        this.splitDecoders.clear();
    }

    @Nullable
    public final Bitmap i(int exportWidth, int exportHeight, long presentationTimeUs) {
        return q(exportWidth, exportHeight, presentationTimeUs, new Function1() { // from class: com.oplus.aiunit.vision.ejn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(com.heytap.health.video.depth.j.j((yin) obj));
            }
        });
    }

    @Nullable
    public final Bitmap k(int exportWidth, int exportHeight, long presentationTimeUs) {
        return q(exportWidth, exportHeight, presentationTimeUs, new Function1() { // from class: com.oplus.aiunit.vision.bjn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(com.heytap.health.video.depth.j.l((yin) obj));
            }
        });
    }

    @Nullable
    public final Bitmap m(int exportWidth, int exportHeight, long presentationTimeUs) {
        return q(exportWidth, exportHeight, presentationTimeUs, new Function1() { // from class: com.oplus.aiunit.vision.cjn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(com.heytap.health.video.depth.j.n((yin) obj));
            }
        });
    }

    @Nullable
    public final Bitmap o(int exportWidth, int exportHeight, long presentationTimeUs) {
        return q(exportWidth, exportHeight, presentationTimeUs, new Function1() { // from class: com.oplus.aiunit.vision.djn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(com.heytap.health.video.depth.j.p((yin) obj));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Bitmap q(int exportWidth, int exportHeight, long presentationTimeUs, Function1<? super yin, Boolean> includeLayer) {
        float fCoerceAtLeast;
        float fCoerceAtLeast2;
        j jVar = this;
        if (exportWidth <= 0 || exportHeight <= 0 || jVar.snapshot.a().isEmpty()) {
            return null;
        }
        float f = 1.0f;
        if (jVar.snapshot.getRingActive() && jVar.snapshot.getRingContentWidthPx() > 0 && jVar.snapshot.getRingContentHeightPx() > 0) {
            fCoerceAtLeast = RangesKt.coerceAtLeast(jVar.snapshot.getRingContentWidthPx(), 1.0f);
            fCoerceAtLeast2 = RangesKt.coerceAtLeast(jVar.snapshot.getRingContentHeightPx(), 1.0f);
        } else {
            fCoerceAtLeast = RangesKt.coerceAtLeast(jVar.snapshot.getPreviewHostWidth(), 1.0f);
            fCoerceAtLeast2 = RangesKt.coerceAtLeast(jVar.snapshot.getPreviewHostHeight(), 1.0f);
        }
        float f2 = exportWidth / fCoerceAtLeast;
        float f3 = exportHeight / fCoerceAtLeast2;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(exportWidth, exportHeight, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0);
        List<yin> listA = jVar.snapshot.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (includeLayer.invoke(obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        boolean z = false;
        for (yin yinVar : CollectionsKt.sortedWith(arrayList, new b())) {
            int childWidthPx = yinVar.getChildWidthPx();
            int childHeightPx = yinVar.getChildHeightPx();
            if (childWidthPx > 0 && childHeightPx > 0) {
                Bitmap bitmapR = jVar.r(yinVar, presentationTimeUs);
                if (bitmapR != null) {
                    Matrix matrixG = jVar.g(yinVar, f2, f3);
                    int iCoerceIn = RangesKt.coerceIn((int) (RangesKt.coerceIn(yinVar.getAlpha(), 0.0f, f) * 255.0f), 0, 255);
                    Paint paint = new Paint(3);
                    canvas.save();
                    if (iCoerceIn < 255) {
                        float f4 = childWidthPx;
                        float f5 = childHeightPx;
                        RectF rectF = new RectF(0.0f, 0.0f, f4, f5);
                        matrixG.mapRect(rectF);
                        int iSaveLayerAlpha = canvas.saveLayerAlpha(rectF, iCoerceIn);
                        canvas.concat(matrixG);
                        canvas.drawBitmap(bitmapR, (Rect) null, new RectF(0.0f, 0.0f, f4, f5), paint);
                        canvas.restoreToCount(iSaveLayerAlpha);
                    } else {
                        canvas.concat(matrixG);
                        canvas.drawBitmap(bitmapR, (Rect) null, new RectF(0.0f, 0.0f, childWidthPx, childHeightPx), paint);
                    }
                    canvas.restore();
                    if (!(yinVar instanceof yin.Image) && !(yinVar instanceof yin.Rasterized)) {
                        bitmapR.recycle();
                    }
                    jVar = this;
                    f = 1.0f;
                    z = true;
                } else if ((yinVar instanceof yin.Video) || (yinVar instanceof yin.SplitPortraitVideo)) {
                    int layerZ = yinVar.getLayerZ();
                    DepthOverlayExportTrack exportTrack = yinVar.getExportTrack();
                    Uri uriE = jVar.e(yinVar);
                    tho.e("TopOverlayOffscreenExportEngine", "fact layerSkip nullContent ptsUs=" + presentationTimeUs + " z=" + layerZ + " track=" + exportTrack + " uri=" + (uriE != null ? uriE.getLastPathSegment() : null));
                }
            }
            jVar = this;
            f = 1.0f;
        }
        if (z) {
            return bitmapCreateBitmap;
        }
        bitmapCreateBitmap.recycle();
        return null;
    }

    public final Bitmap r(yin layer, long presentationTimeUs) {
        if (layer instanceof yin.Image) {
            return f(((yin.Image) layer).getUri());
        }
        if (!(layer instanceof yin.Video)) {
            if (!(layer instanceof yin.SplitPortraitVideo)) {
                if (layer instanceof yin.Rasterized) {
                    return ((yin.Rasterized) layer).getBitmap();
                }
                throw new NoWhenBranchMatchedException();
            }
            Map<Uri, i> map = this.splitDecoders;
            yin.SplitPortraitVideo splitPortraitVideo = (yin.SplitPortraitVideo) layer;
            Uri uri = splitPortraitVideo.getUri();
            i iVar = map.get(uri);
            if (iVar == null) {
                Context appContext = this.appContext;
                Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                i iVar2 = new i(appContext, splitPortraitVideo.getUri(), splitPortraitVideo.getVideoRotationDegrees(), splitPortraitVideo.getMaskThreshold(), splitPortraitVideo.getMaskSoftness());
                map.put(uri, iVar2);
                iVar = iVar2;
            }
            return iVar.b(presentationTimeUs, splitPortraitVideo.getChildWidthPx(), splitPortraitVideo.getChildHeightPx());
        }
        Map<Uri, OverlayPlainVideoOffscreenFrameDecoder> map2 = this.plainVideoDecoders;
        yin.Video video = (yin.Video) layer;
        Uri uri2 = video.getUri();
        OverlayPlainVideoOffscreenFrameDecoder overlayPlainVideoOffscreenFrameDecoder = map2.get(uri2);
        if (overlayPlainVideoOffscreenFrameDecoder == null) {
            Context appContext2 = this.appContext;
            Intrinsics.checkNotNullExpressionValue(appContext2, "appContext");
            OverlayPlainVideoOffscreenFrameDecoder overlayPlainVideoOffscreenFrameDecoder2 = new OverlayPlainVideoOffscreenFrameDecoder(appContext2, video.getUri(), video.getVideoRotationDegrees(), false, 0.0f, 0.0f, null, 120, null);
            map2.put(uri2, overlayPlainVideoOffscreenFrameDecoder2);
            overlayPlainVideoOffscreenFrameDecoder = overlayPlainVideoOffscreenFrameDecoder2;
        }
        Bitmap bitmapR = OverlayPlainVideoOffscreenFrameDecoder.R(overlayPlainVideoOffscreenFrameDecoder, presentationTimeUs, video.getChildWidthPx(), video.getChildHeightPx(), video.getTextureWindow(), null, 16, null);
        if (bitmapR == null) {
            return null;
        }
        Bitmap bitmapB = czd.b(czd.a, bitmapR, video.getBackgroundSlotMask(), video.getForegroundSlotMask(), 0.0f, 8, null);
        if (bitmapB != bitmapR && !bitmapR.isRecycled()) {
            bitmapR.recycle();
        }
        return bitmapB;
    }
}
