package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.depth.MaskedSlotComposePass;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.dzd;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001+B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010$J\u001b\u0010&\u001a\u0004\u0018\u00010\f2\b\u0010%\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b&\u0010 J'\u0010'\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b)\u0010 J\u001f\u0010*\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010$J\u0019\u0010+\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u001b2\b\u0010%\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b-\u0010.R\u0014\u00100\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010/R0\u00104\u001a\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f01j\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f`28\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00103R0\u00105\u001a\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f01j\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\f`28\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00103¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/yho;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/oplus/aiunit/vision/dzd$c;", "spec", "", "Lcom/oplus/aiunit/vision/yho$a;", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/dzd$c;)Ljava/util/List;", "Landroid/graphics/Bitmap;", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/dzd$c;)Landroid/graphics/Bitmap;", "Lcom/heytap/health/video/depth/MaskedSlotComposePass;", "pass", "f", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/video/depth/MaskedSlotComposePass;)Landroid/graphics/Bitmap;", "Lcom/oplus/aiunit/vision/eab;", "layer", "source", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/dzd$c;Lcom/oplus/aiunit/vision/eab;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", CmcdData.STREAMING_FORMAT_HLS, "(IILcom/oplus/aiunit/vision/eab;)Ljava/lang/String;", "key", "c", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "bitmap", "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;Landroid/graphics/Bitmap;)V", "path", "e", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/dzd$c;Lcom/oplus/aiunit/vision/eab;)Ljava/lang/String;", "d", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "g", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/lang/Object;", "passLock", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "Ljava/util/LinkedHashMap;", "passCache", "maskCache", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoPlaceholderSlotRasterizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlaceholderSlotRasterizer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/placeholder/VideoPlaceholderSlotRasterizer\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,269:1\n382#2,7:270\n1869#3,2:277\n1869#3,2:279\n1#4:281\n*S KotlinDebug\n*F\n+ 1 VideoPlaceholderSlotRasterizer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/placeholder/VideoPlaceholderSlotRasterizer\n*L\n51#1:270,7\n65#1:277,2\n92#1:279,2\n*E\n"})
/* loaded from: classes2.dex */
public final class yho {

    @NotNull
    public static final yho a = new yho();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Object passLock = new Object();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final LinkedHashMap<String, Bitmap> passCache = new LinkedHashMap<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final LinkedHashMap<String, Bitmap> maskCache = new LinkedHashMap<>();
    public static final int e = 8;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/yho$a;", "", "Lcom/oplus/aiunit/vision/eab;", "layer", "Landroid/graphics/Bitmap;", "bitmap", "<init>", "(Lcom/oplus/aiunit/vision/eab;Landroid/graphics/Bitmap;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/eab;", "b", "()Lcom/oplus/aiunit/vision/eab;", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.yho$a, reason: from toString */
    public static final /* data */ class LayerBitmap {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final MaskedSlotComposeLayer layer;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bitmap bitmap;

        public LayerBitmap(@NotNull MaskedSlotComposeLayer layer, @NotNull Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(layer, "layer");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.layer = layer;
            this.bitmap = bitmap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final MaskedSlotComposeLayer getLayer() {
            return this.layer;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LayerBitmap)) {
                return false;
            }
            LayerBitmap layerBitmap = (LayerBitmap) other;
            return Intrinsics.areEqual(this.layer, layerBitmap.layer) && Intrinsics.areEqual(this.bitmap, layerBitmap.bitmap);
        }

        public int hashCode() {
            return (this.layer.hashCode() * 31) + this.bitmap.hashCode();
        }

        @NotNull
        public String toString() {
            return "LayerBitmap(layer=" + this.layer + ", bitmap=" + this.bitmap + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MaskedSlotComposePass.values().length];
            try {
                iArr[MaskedSlotComposePass.BASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MaskedSlotComposePass.PORTRAIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MaskedSlotComposePass.STROKE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final String a(Bitmap bitmap) {
        if (bitmap == null) {
            return "-";
        }
        if (bitmap.isRecycled() || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            bitmap = null;
        }
        if (bitmap == null) {
            return "-";
        }
        return bitmap.getGenerationId() + ":" + bitmap.getWidth() + "x" + bitmap.getHeight();
    }

    public final Bitmap b(TemplateImageItem item, dzd.MaskedSlotVideo spec, MaskedSlotComposeLayer layer, Bitmap source) {
        if (layer.getBackgroundSlotMask() == null && layer.getForegroundSlotMask() == null) {
            return sgj.a.b(source, spec, layer);
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(spec.getLayout().getWidthPx(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(spec.getLayout().getHeightPx(), 1);
        String strH = h(iCoerceAtLeast, iCoerceAtLeast2, layer);
        Bitmap bitmapC = c(strH);
        if (bitmapC != null) {
            hnp.a("VideoPlaceholderSlotRaster", "slotMask memHit widgetId=" + item.getWidgetId() + " pass=" + layer.getPass());
            try {
                Bitmap bitmapC2 = sgj.a.c(source, spec, layer, bitmapC);
                if (!bitmapC.isRecycled()) {
                    bitmapC.recycle();
                }
                return bitmapC2;
            } finally {
            }
        } else {
            sgj sgjVar = sgj.a;
            Bitmap bitmapA = sgjVar.a(iCoerceAtLeast, iCoerceAtLeast2, layer.getBackgroundSlotMask(), layer.getForegroundSlotMask(), layer.getMaskOutsideVideoAlpha());
            if (bitmapA == null) {
                return sgjVar.b(source, spec, layer);
            }
            l(strH, bitmapA);
            try {
                Bitmap bitmapC3 = sgjVar.c(source, spec, layer, bitmapA);
                if (!bitmapA.isRecycled()) {
                    bitmapA.recycle();
                }
                return bitmapC3;
            } finally {
            }
        }
    }

    public final Bitmap c(String key) {
        synchronized (passLock) {
            try {
                Bitmap bitmap = maskCache.get(key);
                if (bitmap != null) {
                    if (bitmap.isRecycled()) {
                        bitmap = null;
                    }
                    if (bitmap != null) {
                        Bitmap.Config config = bitmap.getConfig();
                        if (config == null) {
                            config = Bitmap.Config.ARGB_8888;
                        }
                        return bitmap.copy(config, false);
                    }
                }
                return null;
            } finally {
            }
        }
    }

    public final Bitmap d(String key) {
        synchronized (passLock) {
            try {
                Bitmap bitmap = passCache.get(key);
                if (bitmap != null) {
                    if (bitmap.isRecycled()) {
                        bitmap = null;
                    }
                    if (bitmap != null) {
                        Bitmap.Config config = bitmap.getConfig();
                        if (config == null) {
                            config = Bitmap.Config.ARGB_8888;
                        }
                        return bitmap.copy(config, false);
                    }
                }
                return null;
            } finally {
            }
        }
    }

    public final Bitmap e(String path) {
        if (path == null) {
            return null;
        }
        if (StringsKt.isBlank(path)) {
            path = null;
        }
        if (path == null) {
            return null;
        }
        File file = new File(path);
        if (!file.isFile()) {
            file = null;
        }
        if (file == null) {
            return null;
        }
        return BitmapFactory.decodeFile(file.getAbsolutePath());
    }

    public final Bitmap f(TemplateImageItem item, MaskedSlotComposePass pass) {
        int i = b.$EnumSwitchMapping$0[pass.ordinal()];
        Bitmap bitmap = null;
        if (i == 1) {
            String cover = item.getCover();
            if (cover != null) {
                if (StringsKt.isBlank(cover) || !new File(cover).isFile()) {
                    cover = null;
                }
                if (cover != null) {
                    return BitmapFactory.decodeFile(cover);
                }
            }
            return null;
        }
        if (i != 2) {
            if (i == 3) {
                return e(item.getStrokeCoverImagePath());
            }
            throw new NoWhenBranchMatchedException();
        }
        Bitmap dofBitmap = item.getDofBitmap();
        if (dofBitmap != null) {
            if (!dofBitmap.isRecycled() && dofBitmap.getWidth() > 0 && dofBitmap.getHeight() > 0) {
                bitmap = dofBitmap;
            }
            if (bitmap != null) {
                return bitmap;
            }
        }
        return e(item.getDofBitmapPath());
    }

    public final String g(String path) {
        if (path == null) {
            return "-";
        }
        if (StringsKt.isBlank(path)) {
            path = null;
        }
        if (path == null) {
            return "-";
        }
        File file = new File(path);
        File file2 = file.isFile() ? file : null;
        if (file2 == null) {
            return "-";
        }
        return file2.getAbsolutePath() + ":" + file2.length() + ":" + file2.lastModified();
    }

    public final String h(int width, int height, MaskedSlotComposeLayer layer) {
        return CollectionsKt.joinToString$default(CollectionsKt.listOf(Integer.valueOf(width), Integer.valueOf(height), Float.valueOf(layer.getMaskOutsideVideoAlpha()), a(layer.getBackgroundSlotMask()), a(layer.getForegroundSlotMask())), "|", null, null, 0, null, null, 62, null);
    }

    public final String i(TemplateImageItem item, dzd.MaskedSlotVideo spec, MaskedSlotComposeLayer layer) {
        String strG;
        TextureWindowState textureWindow = spec.getTextureWindow();
        int i = b.$EnumSwitchMapping$0[layer.getPass().ordinal()];
        if (i == 1) {
            strG = g(item.getCover());
        } else if (i == 2) {
            strG = g(item.getDofBitmapPath()) + ":" + a(item.getDofBitmap());
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            strG = g(item.getStrokeCoverImagePath());
        }
        String str = strG;
        String widgetId = item.getWidgetId();
        if (widgetId == null) {
            widgetId = "";
        }
        return CollectionsKt.joinToString$default(CollectionsKt.listOf(widgetId, layer.getPass().name(), str, Integer.valueOf(spec.getLayout().getWidthPx()), Integer.valueOf(spec.getLayout().getHeightPx()), textureWindow != null ? Float.valueOf(textureWindow.getVisibleWidth()) : null, textureWindow != null ? Float.valueOf(textureWindow.getVisibleHeight()) : null, textureWindow != null ? Float.valueOf(textureWindow.getPanX()) : null, textureWindow != null ? Float.valueOf(textureWindow.getPanY()) : null, Float.valueOf(spec.getContentScale()), Float.valueOf(spec.getContentTranslateX()), Float.valueOf(spec.getContentTranslateY()), Integer.valueOf(spec.getContentViewWidth()), Integer.valueOf(spec.getContentViewHeight()), Float.valueOf(item.getContentScale()), Float.valueOf(item.getContentTranslateX()), Float.valueOf(item.getContentTranslateY()), Integer.valueOf(item.getContentViewWidth()), Integer.valueOf(item.getContentViewHeight()), Float.valueOf(layer.getMaskOutsideVideoAlpha()), a(layer.getBackgroundSlotMask()), a(layer.getForegroundSlotMask())), "|", null, null, 0, null, null, 62, null);
    }

    @Nullable
    public final Bitmap j(@NotNull TemplateImageItem item, @NotNull dzd.MaskedSlotVideo spec) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(spec, "spec");
        List<LayerBitmap> listK = k(item, spec);
        if (listK.isEmpty()) {
            return null;
        }
        if (listK.size() == 1) {
            return listK.get(0).getBitmap();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(RangesKt.coerceAtLeast(spec.getLayout().getWidthPx(), 1), RangesKt.coerceAtLeast(spec.getLayout().getHeightPx(), 1), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        for (LayerBitmap layerBitmap : listK) {
            canvas.drawBitmap(layerBitmap.getBitmap(), 0.0f, 0.0f, paint);
            if (!layerBitmap.getBitmap().isRecycled()) {
                layerBitmap.getBitmap().recycle();
            }
        }
        return bitmapCreateBitmap;
    }

    @NotNull
    public final List<LayerBitmap> k(@NotNull TemplateImageItem item, @NotNull dzd.MaskedSlotVideo spec) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(spec, "spec");
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        try {
            int i = 0;
            int i2 = 0;
            for (MaskedSlotComposeLayer maskedSlotComposeLayer : hab.a.a(spec)) {
                String strI = i(item, spec, maskedSlotComposeLayer);
                Bitmap bitmapD = d(strI);
                if (bitmapD != null) {
                    arrayList.add(new LayerBitmap(maskedSlotComposeLayer, bitmapD));
                    i++;
                } else {
                    MaskedSlotComposePass pass = maskedSlotComposeLayer.getPass();
                    Object objF = map.get(pass);
                    if (objF == null) {
                        objF = a.f(item, maskedSlotComposeLayer.getPass());
                        map.put(pass, objF);
                    }
                    Bitmap bitmap = (Bitmap) objF;
                    if (bitmap == null) {
                        hnp.g("VideoPlaceholderSlotRaster", "placeholder skip pass=" + maskedSlotComposeLayer.getPass() + " source missing widgetId=" + item.getWidgetId());
                    } else {
                        Bitmap bitmapB = b(item, spec, maskedSlotComposeLayer, bitmap);
                        m(strI, bitmapB);
                        arrayList.add(new LayerBitmap(maskedSlotComposeLayer, bitmapB));
                        i2++;
                    }
                }
            }
            Collection<Bitmap> collectionValues = map.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (Bitmap bitmap2 : collectionValues) {
                if (bitmap2 != null && bitmap2 != item.getDofBitmap() && !bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
            }
            if (i > 0) {
                hnp.a("VideoPlaceholderSlotRaster", "slotRaster memHit=" + i + " miss=" + i2 + " widgetId=" + item.getWidgetId());
            }
            return arrayList;
        } catch (Throwable th) {
            Collection<Bitmap> collectionValues2 = map.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
            for (Bitmap bitmap3 : collectionValues2) {
                if (bitmap3 != null && bitmap3 != item.getDofBitmap() && !bitmap3.isRecycled()) {
                    bitmap3.recycle();
                }
            }
            throw th;
        }
    }

    public final void l(String key, Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            return;
        }
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCopy = bitmap.copy(config, false);
        if (bitmapCopy == null) {
            return;
        }
        synchronized (passLock) {
            try {
                Bitmap bitmapPut = maskCache.put(key, bitmapCopy);
                if (bitmapPut != null && bitmapPut != bitmapCopy && !bitmapPut.isRecycled()) {
                    bitmapPut.recycle();
                }
                while (true) {
                    LinkedHashMap<String, Bitmap> linkedHashMap = maskCache;
                    if (linkedHashMap.size() <= 8) {
                        Unit unit = Unit.INSTANCE;
                        return;
                    }
                    Set<Map.Entry<String, Bitmap>> setEntrySet = linkedHashMap.entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(setEntrySet);
                    if (entry == null) {
                        return;
                    }
                    linkedHashMap.remove(entry.getKey());
                    if (!((Bitmap) entry.getValue()).isRecycled()) {
                        ((Bitmap) entry.getValue()).recycle();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(String key, Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            return;
        }
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCopy = bitmap.copy(config, false);
        if (bitmapCopy == null) {
            return;
        }
        synchronized (passLock) {
            try {
                Bitmap bitmapPut = passCache.put(key, bitmapCopy);
                if (bitmapPut != null && bitmapPut != bitmapCopy && !bitmapPut.isRecycled()) {
                    bitmapPut.recycle();
                }
                while (true) {
                    LinkedHashMap<String, Bitmap> linkedHashMap = passCache;
                    if (linkedHashMap.size() <= 8) {
                        Unit unit = Unit.INSTANCE;
                        return;
                    }
                    Set<Map.Entry<String, Bitmap>> setEntrySet = linkedHashMap.entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(setEntrySet);
                    if (entry == null) {
                        return;
                    }
                    linkedHashMap.remove(entry.getKey());
                    if (!((Bitmap) entry.getValue()).isRecycled()) {
                        ((Bitmap) entry.getValue()).recycle();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
