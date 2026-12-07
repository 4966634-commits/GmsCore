package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\f\"\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/ryd;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", "portrait", "topOverlay", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "belowPortrait", "b", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "", "layers", "c", "([Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverlayComposite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayComposite.kt\ncom/heytap/health/video/overlay/OverlayComposite\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,56:1\n1#2:57\n774#3:58\n865#3,2:59\n1869#3,2:61\n*S KotlinDebug\n*F\n+ 1 OverlayComposite.kt\ncom/heytap/health/video/overlay/OverlayComposite\n*L\n45#1:58\n45#1:59,2\n52#1:61,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ryd {

    @NotNull
    public static final ryd a = new ryd();

    @NotNull
    public final Bitmap a(@NotNull Bitmap portrait, @Nullable Bitmap topOverlay) {
        Intrinsics.checkNotNullParameter(portrait, "portrait");
        return b(portrait, null, topOverlay);
    }

    @NotNull
    public final Bitmap b(@NotNull Bitmap portrait, @Nullable Bitmap belowPortrait, @Nullable Bitmap topOverlay) {
        Intrinsics.checkNotNullParameter(portrait, "portrait");
        if (belowPortrait == null && topOverlay == null) {
            return portrait;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(portrait.getWidth(), portrait.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (belowPortrait != null) {
            canvas.drawBitmap(belowPortrait, 0.0f, 0.0f, (Paint) null);
        }
        canvas.drawBitmap(portrait, 0.0f, 0.0f, (Paint) null);
        if (topOverlay != null) {
            canvas.drawBitmap(topOverlay, 0.0f, 0.0f, (Paint) null);
        }
        if (belowPortrait != null) {
            belowPortrait.recycle();
        }
        if (topOverlay != null) {
            topOverlay.recycle();
        }
        if (portrait != bitmapCreateBitmap) {
            portrait.recycle();
        }
        return bitmapCreateBitmap;
    }

    @Nullable
    public final Bitmap c(@NotNull Bitmap... layers) {
        Intrinsics.checkNotNullParameter(layers, "layers");
        List listFilterNotNull = ArraysKt.filterNotNull(layers);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (!((Bitmap) obj).isRecycled()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() == 1) {
            return (Bitmap) arrayList.get(0);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Bitmap) CollectionsKt.first((List) arrayList)).getWidth(), ((Bitmap) CollectionsKt.first((List) arrayList)).getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            canvas.drawBitmap((Bitmap) it.next(), 0.0f, 0.0f, (Paint) null);
        }
        return bitmapCreateBitmap;
    }
}
