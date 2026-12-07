package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 82\u00020\u0001:\u00039:8B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010#\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J;\u0010'\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010(J5\u0010+\u001a\u0004\u0018\u00010\r2\b\u0010)\u001a\u0004\u0018\u00010\r2\b\u0010*\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010,J3\u0010-\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.J1\u00101\u001a\u00020\r2\u0006\u0010/\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u0010,J5\u00105\u001a\u0004\u0018\u00010\r2\b\u00102\u001a\u0004\u0018\u00010\r2\b\u00103\u001a\u0004\u0018\u00010\r2\u0006\u00104\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010,J\u000f\u00106\u001a\u00020!H\u0002¢\u0006\u0004\b6\u00107¨\u0006;"}, d2 = {"Lcom/oplus/aiunit/vision/wp3;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "slotW", "slotH", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IILcom/oplus/aiunit/vision/nsh;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Landroid/graphics/Bitmap;", TtmlNode.ATTR_TTS_ORIGIN, "Lcom/oplus/aiunit/vision/wp3$b;", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;II)Lcom/oplus/aiunit/vision/wp3$b;", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Landroid/graphics/Bitmap;", "", "path", "g", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "layers", "o", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/nsh;Lcom/oplus/aiunit/vision/wp3$b;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lcom/oplus/aiunit/vision/wp3$c;", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;II)Lcom/oplus/aiunit/vision/wp3$c;", "source", "Landroid/graphics/Matrix;", "matrix", "Landroid/graphics/Paint;", "paint", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;IILandroid/graphics/Paint;)Landroid/graphics/Bitmap;", "transformedOrigin", "resolvePersonBitmap", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "bgLayer", OutlinedTextFieldKt.BorderId, "n", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "image", "mask", "f", "bottom", "top", "w", CmcdData.OBJECT_TYPE_MANIFEST, "d", "()Landroid/graphics/Paint;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeImageSlotLayersUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeImageSlotLayersUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/ComposeImageSlotLayersUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Color.kt\nandroidx/core/graphics/ColorKt\n+ 4 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,374:1\n1#2:375\n470#3:376\n470#3:383\n90#4,6:377\n*S KotlinDebug\n*F\n+ 1 ComposeImageSlotLayersUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/ComposeImageSlotLayersUseCase\n*L\n99#1:376\n248#1:383\n247#1:377,6\n*E\n"})
/* loaded from: classes2.dex */
public final class wp3 {

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/wp3$b;", "", "Landroid/graphics/Bitmap;", "background", DownloadService.KEY_FOREGROUND, "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.wp3$b, reason: from toString */
    public static final /* data */ class ComposedLayers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap background;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap foreground;

        public ComposedLayers(@Nullable Bitmap bitmap, @Nullable Bitmap bitmap2) {
            this.background = bitmap;
            this.foreground = bitmap2;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Bitmap getBackground() {
            return this.background;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Bitmap getForeground() {
            return this.foreground;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ComposedLayers)) {
                return false;
            }
            ComposedLayers composedLayers = (ComposedLayers) other;
            return Intrinsics.areEqual(this.background, composedLayers.background) && Intrinsics.areEqual(this.foreground, composedLayers.foreground);
        }

        public int hashCode() {
            Bitmap bitmap = this.background;
            int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
            Bitmap bitmap2 = this.foreground;
            return iHashCode + (bitmap2 != null ? bitmap2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ComposedLayers(background=" + this.background + ", foreground=" + this.foreground + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001a\u0010\u0017R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/wp3$c;", "", "Landroid/graphics/Bitmap;", TtmlNode.ATTR_TTS_ORIGIN, "transformedDof", "transformedOutlineDof", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "", "c", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "getTransformedDof", "getTransformedOutlineDof", "d", "resolvePersonBitmap", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComposeImageSlotLayersUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeImageSlotLayersUseCase.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/ComposeImageSlotLayersUseCase$TransformedBitmaps\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,374:1\n1#2:375\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.wp3$c, reason: from toString */
    public static final /* data */ class TransformedBitmaps {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bitmap origin;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap transformedDof;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap transformedOutlineDof;

        /* renamed from: d, reason: from kotlin metadata */
        @Nullable
        public final Bitmap resolvePersonBitmap;

        public TransformedBitmaps(@NotNull Bitmap origin, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            this.origin = origin;
            this.transformedDof = bitmap;
            this.transformedOutlineDof = bitmap2;
            this.resolvePersonBitmap = bitmap2 != null ? bitmap2 : bitmap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bitmap getOrigin() {
            return this.origin;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Bitmap getResolvePersonBitmap() {
            return this.resolvePersonBitmap;
        }

        public final void c() {
            Bitmap bitmap = this.origin;
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                bitmap.recycle();
            }
            Bitmap bitmap2 = this.transformedDof;
            if (bitmap2 != null) {
                if (bitmap2.isRecycled()) {
                    bitmap2 = null;
                }
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
            }
            Bitmap bitmap3 = this.transformedOutlineDof;
            if (bitmap3 != null) {
                Bitmap bitmap4 = bitmap3.isRecycled() ? null : bitmap3;
                if (bitmap4 != null) {
                    bitmap4.recycle();
                }
            }
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TransformedBitmaps)) {
                return false;
            }
            TransformedBitmaps transformedBitmaps = (TransformedBitmaps) other;
            return Intrinsics.areEqual(this.origin, transformedBitmaps.origin) && Intrinsics.areEqual(this.transformedDof, transformedBitmaps.transformedDof) && Intrinsics.areEqual(this.transformedOutlineDof, transformedBitmaps.transformedOutlineDof);
        }

        public int hashCode() {
            int iHashCode = this.origin.hashCode() * 31;
            Bitmap bitmap = this.transformedDof;
            int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
            Bitmap bitmap2 = this.transformedOutlineDof;
            return iHashCode2 + (bitmap2 != null ? bitmap2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TransformedBitmaps(origin=" + this.origin + ", transformedDof=" + this.transformedDof + ", transformedOutlineDof=" + this.transformedOutlineDof + ")";
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
    public static final Unit p(Bitmap bitmap, Ref.ObjectRef objectRef, File file) throws Throwable {
        Intrinsics.checkNotNullParameter(file, "file");
        in1.L(bitmap, file.getAbsolutePath());
        objectRef.element = file.getAbsolutePath();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
    public static final Unit q(Bitmap bitmap, Ref.ObjectRef objectRef, File file) throws Throwable {
        Intrinsics.checkNotNullParameter(file, "file");
        in1.L(bitmap, file.getAbsolutePath());
        objectRef.element = file.getAbsolutePath();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
    public static final Unit r(Bitmap bitmap, Ref.ObjectRef objectRef, File file) throws Throwable {
        Intrinsics.checkNotNullParameter(file, "file");
        in1.L(bitmap, file.getAbsolutePath());
        objectRef.element = file.getAbsolutePath();
        return Unit.INSTANCE;
    }

    public final Paint d() {
        return new Paint(3);
    }

    public final ComposedLayers e(TemplateImageItem item, Bitmap origin, int slotW, int slotH) {
        TransformedBitmaps transformedBitmapsS = s(item, origin, slotW, slotH);
        Bitmap origin2 = transformedBitmapsS.getOrigin();
        Bitmap resolvePersonBitmap = transformedBitmapsS.getResolvePersonBitmap();
        Bitmap bitmapI = i(item, origin2, resolvePersonBitmap != null ? resolvePersonBitmap.copy(Bitmap.Config.ARGB_8888, true) : null, slotW, slotH);
        Bitmap bitmapJ = j(item, transformedBitmapsS.getResolvePersonBitmap(), slotW, slotH);
        transformedBitmapsS.c();
        Bitmap bitmapK = k(item);
        return bitmapK == null ? new ComposedLayers(bitmapI, bitmapJ) : new ComposedLayers(bitmapK, m(bitmapI, bitmapJ, slotW, slotH));
    }

    public final Bitmap f(Bitmap image, Bitmap mask, int slotW, int slotH) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(slotW, slotH, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paintD = d();
        if (mask == null || mask.isRecycled()) {
            mask = null;
        }
        if (mask == null) {
            canvas.drawBitmap(image, 0.0f, 0.0f, paintD);
            return bitmapCreateBitmap;
        }
        float f = slotW;
        float f2 = slotH;
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, f, f2, null);
        canvas.drawBitmap(image, 0.0f, 0.0f, paintD);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, mask.getWidth(), mask.getHeight()), new RectF(0.0f, 0.0f, f, f2), Matrix.ScaleToFit.FILL);
        Paint paint = new Paint(3);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawBitmap(mask, matrix, paint);
        canvas.restoreToCount(iSaveLayer);
        return bitmapCreateBitmap;
    }

    public final Bitmap g(String path) {
        Object objM4889constructorimpl;
        if (path == null) {
            return null;
        }
        if (StringsKt.isBlank(path)) {
            path = null;
        }
        if (path == null) {
            return null;
        }
        if (StringsKt.startsWith$default(path, "file://", false, 2, (Object) null) && (path = Uri.parse(path).getPath()) == null) {
            path = "";
        }
        File file = new File(path);
        if (!file.isFile()) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(file.getAbsolutePath()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final Bitmap h(Bitmap source, Matrix matrix, int slotW, int slotH, Paint paint) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(slotW, slotH, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        new Canvas(bitmapCreateBitmap).drawBitmap(source, matrix, paint);
        return bitmapCreateBitmap;
    }

    public final Bitmap i(TemplateImageItem item, Bitmap transformedOrigin, Bitmap resolvePersonBitmap, int slotW, int slotH) {
        Bitmap bitmapM;
        Bitmap bgMask = item.getBgMask();
        if (bgMask == null || bgMask.isRecycled()) {
            bgMask = null;
        }
        if (!item.getCutoutEnabled() || item.getBgColor() == null) {
            bitmapM = transformedOrigin;
        } else {
            bitmapM = Bitmap.createBitmap(slotW, slotH, Bitmap.Config.ARGB_8888);
            String bgColor = item.getBgColor();
            Intrinsics.checkNotNull(bgColor);
            bitmapM.eraseColor(Color.parseColor(bgColor));
        }
        if (resolvePersonBitmap != null) {
            bitmapM = m(bitmapM, resolvePersonBitmap, slotW, slotH);
        }
        if (bitmapM == null) {
            return null;
        }
        Bitmap bitmapF = f(bitmapM, bgMask, slotW, slotH);
        if (bitmapM != transformedOrigin) {
            Bitmap bitmap = bitmapM.isRecycled() ? null : bitmapM;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        return (bgMask == null || item.isMulti()) ? bitmapF : n(bitmapF, item.getBorder(), slotW, slotH);
    }

    public final Bitmap j(TemplateImageItem item, Bitmap resolvePersonBitmap, int slotW, int slotH) {
        Bitmap bitmap = null;
        if (!item.getDofEnabled() || resolvePersonBitmap == null) {
            return null;
        }
        Bitmap fgMask = item.getFgMask();
        if (fgMask != null && !fgMask.isRecycled()) {
            bitmap = fgMask;
        }
        return f(resolvePersonBitmap, bitmap, slotW, slotH);
    }

    public final Bitmap k(TemplateImageItem item) {
        Bitmap bitmapG;
        if (item.getBgShadeMask() == null) {
            return null;
        }
        if (item.isLinkage() && (bitmapG = g(item.getBgPath())) != null) {
            return bitmapG;
        }
        if (item.getBgShadeNotTint()) {
            return g(item.getBgShadeMask());
        }
        String primaryColor = item.getMatchedColors().getPrimaryColor();
        if (primaryColor != null) {
            if (primaryColor.length() <= 0) {
                primaryColor = null;
            }
            if (primaryColor != null) {
                return fom.b(fom.a, item, Color.parseColor(primaryColor), null, null, null, 28, null);
            }
        }
        return null;
    }

    @NotNull
    public final TemplateImageItem l(@NotNull TemplateImageItem item, int slotW, int slotH, @NotNull nsh fileStore) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Bitmap origin = item.getOrigin();
        if (origin == null || origin.isRecycled()) {
            origin = null;
        }
        if (origin == null) {
            yr6.a.c("ComposeImageSlotLayers", "invoke origin invalid widgetId=" + item.getWidgetId() + " return unchanged");
            return item;
        }
        if (slotW <= 0 || slotH <= 0) {
            yr6.a.c("ComposeImageSlotLayers", "invoke invalid slot widgetId=" + item.getWidgetId() + " slot=" + slotW + "x" + slotH + " return unchanged");
            return item;
        }
        ComposedLayers composedLayersE = e(item, origin, slotW, slotH);
        TemplateImageItem templateImageItemO = o(item, fileStore, composedLayersE);
        yr6 yr6Var = yr6.a;
        yr6Var.d("ComposeImageSlotLayers", "invoke done widgetId=" + templateImageItemO.getWidgetId() + " slot=" + slotW + "x" + slotH + " bg=" + yr6Var.a(composedLayersE.getBackground()) + " fg=" + yr6Var.a(composedLayersE.getForeground()) + " bgPath=" + templateImageItemO.getBgPath() + " fgPath=" + templateImageItemO.getFgPath());
        return templateImageItemO;
    }

    public final Bitmap m(Bitmap bottom, Bitmap top, int w, int h) {
        if (bottom == null || bottom.isRecycled()) {
            bottom = null;
        }
        if (top == null || top.isRecycled()) {
            top = null;
        }
        if (bottom == null) {
            return top;
        }
        if (top == null) {
            return bottom;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect = new Rect(0, 0, w, h);
        Paint paintD = d();
        canvas.drawBitmap(bottom, (Rect) null, rect, paintD);
        canvas.drawBitmap(top, (Rect) null, rect, paintD);
        bottom.recycle();
        top.recycle();
        return bitmapCreateBitmap;
    }

    public final Bitmap n(Bitmap bgLayer, Bitmap border, int slotW, int slotH) {
        if (border != null) {
            if (border.isRecycled()) {
                border = null;
            }
            if (border != null && bgLayer != null && !bgLayer.isRecycled()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(slotW, slotH, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                Rect rect = new Rect(0, 0, slotW, slotH);
                Paint paintD = d();
                canvas.drawBitmap(border, (Rect) null, rect, paintD);
                canvas.drawBitmap(bgLayer, (Rect) null, rect, paintD);
                bgLayer.recycle();
                return bitmapCreateBitmap;
            }
        }
        return bgLayer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v5, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.lang.String] */
    public final TemplateImageItem o(TemplateImageItem item, nsh fileStore, ComposedLayers layers) {
        final Bitmap foreground = layers.getForeground();
        if (foreground == null || foreground.isRecycled()) {
            foreground = null;
        }
        if (item.isMulti() && foreground != null) {
            Bitmap background = layers.getBackground();
            if (background == null || background.isRecycled()) {
                background = null;
            }
            Bitmap bitmapM = m(background, foreground, background != null ? background.getWidth() : foreground.getWidth(), background != null ? background.getHeight() : foreground.getHeight());
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = item.getBgPath();
            if (bitmapM != null) {
                final Bitmap bitmap = bitmapM.isRecycled() ? null : bitmapM;
                if (bitmap != null) {
                    osh.f(fileStore, "template_bg.png", new Function1() { // from class: com.oplus.aiunit.vision.tp3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return wp3.r(bitmap, objectRef, (File) obj);
                        }
                    });
                    bitmap.recycle();
                }
            }
            File file = new File(fileStore.getRoot(), "template_fg.png");
            if (file.exists()) {
                file.delete();
            }
            return TemplateImageItem.copy$default(item, (String) objectRef.element, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, System.currentTimeMillis(), null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -4, -16385, 3, null);
        }
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = item.getBgPath();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = item.getFgPath();
        final Bitmap background2 = layers.getBackground();
        if (background2 != null) {
            if (background2.isRecycled()) {
                background2 = null;
            }
            if (background2 != null) {
                osh.f(fileStore, "template_bg.png", new Function1() { // from class: com.oplus.aiunit.vision.up3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return wp3.p(background2, objectRef2, (File) obj);
                    }
                });
                background2.recycle();
            }
        }
        if (foreground != null) {
            osh.f(fileStore, "template_fg.png", new Function1() { // from class: com.oplus.aiunit.vision.vp3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return wp3.q(foreground, objectRef3, (File) obj);
                }
            });
            foreground.recycle();
        } else {
            File file2 = new File(fileStore.getRoot(), "template_fg.png");
            if (file2.exists()) {
                file2.delete();
            }
            objectRef3.element = null;
        }
        return TemplateImageItem.copy$default(item, (String) objectRef2.element, (String) objectRef3.element, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, System.currentTimeMillis(), null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -4, -16385, 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TransformedBitmaps s(TemplateImageItem item, Bitmap origin, int slotW, int slotH) {
        Bitmap bitmapH;
        if (item.getContentScale() == 0.0f) {
            throw new IllegalStateException(("contentScale=0 is invalid at transformSourceBitmaps widgetId=" + item.getWidgetId()).toString());
        }
        Matrix matrix = new Matrix();
        matrix.postScale(item.getContentScale(), item.getContentScale());
        matrix.postTranslate(item.getContentTranslateX(), item.getContentTranslateY());
        Paint paintD = d();
        Bitmap bitmapH2 = h(origin, matrix, slotW, slotH, paintD);
        Bitmap dofBitmap = item.getDofBitmap();
        Bitmap bitmapH3 = null;
        if (dofBitmap == null) {
            bitmapH = null;
        } else {
            Bitmap bitmap = !dofBitmap.isRecycled() ? dofBitmap : null;
            if (bitmap != null) {
                bitmapH = h(bitmap, matrix, slotW, slotH, paintD);
            }
        }
        Bitmap borderDofBitmap = item.getBorderDofBitmap();
        if (borderDofBitmap != null) {
            Bitmap bitmap2 = !borderDofBitmap.isRecycled() ? borderDofBitmap : null;
            if (bitmap2 != null) {
                bitmapH3 = h(bitmap2, matrix, slotW, slotH, paintD);
            }
        }
        return new TransformedBitmaps(bitmapH2, bitmapH, bitmapH3);
    }
}
