package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0002\u0015\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003JA\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/vn5;", "", "<init>", "()V", "", "c", "Landroid/widget/FrameLayout;", "topHost", "", "Landroid/view/View;", "Lcom/oplus/aiunit/vision/mm5;", "slotByView", "", "canvasOffsetX", "canvasOffsetY", "", "Lcom/oplus/aiunit/vision/un5;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/widget/FrameLayout;Ljava/util/Map;FF)Ljava/util/List;", "view", "", "b", "(Landroid/view/View;)I", "", "Lcom/oplus/aiunit/vision/vn5$b;", "Ljava/util/Map;", "publishedKeys", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class vn5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public Map<Long, SpriteKey> publishedKeys = MapsKt.emptyMap();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b#\b\u0082\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001c\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b)\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b/\u0010-R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b2\u0010+\u001a\u0004\b3\u0010-R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b4\u0010+\u001a\u0004\b5\u0010-R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b6\u0010+\u001a\u0004\b7\u0010-R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u0010\u001e\u001a\u0004\b9\u0010\u001b¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/vn5$b;", "", "", "layerZ", "alphaBits", TtmlNode.LEFT, "top", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", "offsetX", "offsetY", "scale", "rotationDeg", "canvasX", "canvasY", "contentToken", "<init>", "(IIIIIIFFFFFFI)V", Vo2MaxRecord.MeasurementMethod.OTHER, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/vn5$b;)Z", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "I", "getLayerZ", "b", "getAlphaBits", "c", "getLeft", "d", "getTop", "e", "getWidth", "f", "getHeight", "g", UserInfo.SEX_FEMALE, "getOffsetX", "()F", CmcdData.STREAMING_FORMAT_HLS, "getOffsetY", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getScale", "j", "getRotationDeg", "k", "getCanvasX", CmcdData.STREAM_TYPE_LIVE, "getCanvasY", CmcdData.OBJECT_TYPE_MANIFEST, "getContentToken", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.vn5$b, reason: from toString */
    public static final /* data */ class SpriteKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int layerZ;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int alphaBits;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int left;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int top;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int width;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int height;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final float offsetX;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final float offsetY;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final float scale;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final float rotationDeg;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final float canvasX;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final float canvasY;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final int contentToken;

        public SpriteKey(int i, int i2, int i3, int i4, int i5, int i6, float f, float f2, float f3, float f4, float f5, float f6, int i7) {
            this.layerZ = i;
            this.alphaBits = i2;
            this.left = i3;
            this.top = i4;
            this.width = i5;
            this.height = i6;
            this.offsetX = f;
            this.offsetY = f2;
            this.scale = f3;
            this.rotationDeg = f4;
            this.canvasX = f5;
            this.canvasY = f6;
            this.contentToken = i7;
        }

        public final boolean a(@NotNull SpriteKey other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return this.width == other.width && this.height == other.height && this.contentToken == other.contentToken;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpriteKey)) {
                return false;
            }
            SpriteKey spriteKey = (SpriteKey) other;
            return this.layerZ == spriteKey.layerZ && this.alphaBits == spriteKey.alphaBits && this.left == spriteKey.left && this.top == spriteKey.top && this.width == spriteKey.width && this.height == spriteKey.height && Float.compare(this.offsetX, spriteKey.offsetX) == 0 && Float.compare(this.offsetY, spriteKey.offsetY) == 0 && Float.compare(this.scale, spriteKey.scale) == 0 && Float.compare(this.rotationDeg, spriteKey.rotationDeg) == 0 && Float.compare(this.canvasX, spriteKey.canvasX) == 0 && Float.compare(this.canvasY, spriteKey.canvasY) == 0 && this.contentToken == spriteKey.contentToken;
        }

        public int hashCode() {
            return (((((((((((((((((((((((Integer.hashCode(this.layerZ) * 31) + Integer.hashCode(this.alphaBits)) * 31) + Integer.hashCode(this.left)) * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Float.hashCode(this.offsetX)) * 31) + Float.hashCode(this.offsetY)) * 31) + Float.hashCode(this.scale)) * 31) + Float.hashCode(this.rotationDeg)) * 31) + Float.hashCode(this.canvasX)) * 31) + Float.hashCode(this.canvasY)) * 31) + Integer.hashCode(this.contentToken);
        }

        @NotNull
        public String toString() {
            return "SpriteKey(layerZ=" + this.layerZ + ", alphaBits=" + this.alphaBits + ", left=" + this.left + ", top=" + this.top + ", width=" + this.width + ", height=" + this.height + ", offsetX=" + this.offsetX + ", offsetY=" + this.offsetY + ", scale=" + this.scale + ", rotationDeg=" + this.rotationDeg + ", canvasX=" + this.canvasX + ", canvasY=" + this.canvasY + ", contentToken=" + this.contentToken + ")";
        }
    }

    @Nullable
    public final List<un5> a(@NotNull FrameLayout topHost, @NotNull Map<View, DepthOverlaySlot> slotByView, float canvasOffsetX, float canvasOffsetY) {
        SpriteKey spriteKey;
        Bitmap bitmap;
        DepthOverlaySlot depthOverlaySlot;
        Intrinsics.checkNotNullParameter(topHost, "topHost");
        Intrinsics.checkNotNullParameter(slotByView, "slotByView");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList(topHost.getChildCount());
        int childCount = topHost.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = topHost.getChildAt(i);
            lm5 lm5Var = lm5.a;
            Intrinsics.checkNotNull(childAt);
            if (!lm5Var.f(childAt) && (depthOverlaySlot = slotByView.get(childAt)) != null && childAt.getWidth() > 0 && childAt.getHeight() > 0 && depthOverlaySlot.getAlpha() > 0.0f) {
                linkedHashMap.put(Long.valueOf(depthOverlaySlot.getId()), new SpriteKey(depthOverlaySlot.getLayerZ(), Float.floatToRawIntBits(depthOverlaySlot.getAlpha()), childAt.getLeft(), childAt.getTop(), childAt.getWidth(), childAt.getHeight(), depthOverlaySlot.getOffsetXPx(), depthOverlaySlot.getOffsetYPx(), depthOverlaySlot.getScale(), depthOverlaySlot.getRotationDeg(), canvasOffsetX, canvasOffsetY, b(childAt)));
                arrayList.add(childAt);
            }
        }
        if (Intrinsics.areEqual(linkedHashMap, this.publishedKeys)) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap.size());
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            View view = (View) next;
            DepthOverlaySlot depthOverlaySlot2 = slotByView.get(view);
            if (depthOverlaySlot2 != null && (spriteKey = (SpriteKey) linkedHashMap.get(Long.valueOf(depthOverlaySlot2.getId()))) != null) {
                SpriteKey spriteKey2 = this.publishedKeys.get(Long.valueOf(depthOverlaySlot2.getId()));
                if (spriteKey2 == null || !spriteKey2.a(spriteKey)) {
                    Bitmap bitmapJ = lm5.a.j(view);
                    if (bitmapJ == null) {
                        tho.b("DepthTopSpritePublisher", "top sprite raster failed overlayId=" + depthOverlaySlot2.getId());
                    } else {
                        bitmap = bitmapJ;
                    }
                } else {
                    bitmap = null;
                }
                Matrix matrixG = lm5.a.g(view, depthOverlaySlot2);
                matrixG.postTranslate(canvasOffsetX, canvasOffsetY);
                linkedHashMap2.put(Long.valueOf(depthOverlaySlot2.getId()), spriteKey);
                arrayList2.add(new un5(depthOverlaySlot2.getId(), depthOverlaySlot2.getLayerZ(), depthOverlaySlot2.getAlpha(), view.getWidth(), view.getHeight(), matrixG, bitmap));
            }
        }
        this.publishedKeys = linkedHashMap2;
        return arrayList2;
    }

    public final int b(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ImageView imageView = view instanceof ImageView ? (ImageView) view : null;
        Object drawable = imageView != null ? imageView.getDrawable() : null;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        Bitmap bitmap = bitmapDrawable != null ? bitmapDrawable.getBitmap() : null;
        if (bitmap != null && !bitmap.isRecycled()) {
            drawable = bitmap;
        }
        return System.identityHashCode(drawable);
    }

    public final void c() {
        this.publishedKeys = MapsKt.emptyMap();
    }
}
