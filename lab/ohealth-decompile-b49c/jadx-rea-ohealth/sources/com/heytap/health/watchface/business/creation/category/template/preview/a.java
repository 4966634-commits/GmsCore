package com.heytap.health.watchface.business.creation.category.template.preview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.compose.material.OutlinedTextFieldKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.i1n;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.rtm;
import com.oplus.aiunit.vision.s1n;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ3\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0011\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0010J;\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010!\u001a\u0004\u0018\u00010\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u00042\b\u0010 \u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\nJ7\u0010#\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b%\u0010&JQ\u0010+\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010\u00042\u0006\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010,J)\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010/JG\u00101\u001a\u0002002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b1\u00102J/\u00103\u001a\u0002002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/a;", "", "<init>", "()V", "Landroid/graphics/Bitmap;", DataCollection.CONTENT, OutlinedTextFieldKt.BorderId, "", "w", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "g", "image", "screenW", "screenH", "d", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "targetW", "targetH", "Lcom/heytap/health/watchface/business/creation/category/template/preview/a$a;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIII)Lcom/heytap/health/watchface/business/creation/category/template/preview/a$a;", "", "scaleK", "n", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIF)Landroid/graphics/Bitmap;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;II)Landroid/graphics/Bitmap;", "background", DownloadService.KEY_FOREGROUND, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "bgLayer", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;FII)Landroid/graphics/Bitmap;", "k", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Landroid/graphics/Bitmap;", "mask", "userScale", "userTx", "userTy", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;FFFII)Landroid/graphics/Bitmap;", "Landroid/graphics/RectF;", "f", "(Landroid/graphics/Bitmap;II)Landroid/graphics/RectF;", "Landroid/graphics/Matrix;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;FFFII)Landroid/graphics/Matrix;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;II)Landroid/graphics/Matrix;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFrameImageCompositor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameImageCompositor.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/FrameImageCompositor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Color.kt\nandroidx/core/graphics/ColorKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,515:1\n1#2:516\n470#3:517\n470#3:518\n183#4,2:519\n*S KotlinDebug\n*F\n+ 1 FrameImageCompositor.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/FrameImageCompositor\n*L\n180#1:517\n318#1:518\n340#1:519,2\n*E\n"})
/* loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J6\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\b2\b\b\u0002\u0010\n\u001a\u00020\t2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b \u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b$\u0010#¨\u0006%"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/a$a;", "", "Landroid/graphics/Bitmap;", "background", DownloadService.KEY_FOREGROUND, "merged", "<init>", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", ExifInterface.GPS_DIRECTION_TRUE, "", "keepMerged", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", Constants.EXTRA_INTENT_ACTION, "f", "(ZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "bitmap", "", "d", "(Landroid/graphics/Bitmap;)V", "e", "()V", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "getBackground", "()Landroid/graphics/Bitmap;", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFrameImageCompositor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameImageCompositor.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/FrameImageCompositor$FrameLayers\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,515:1\n1#2:516\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.a$a, reason: collision with other inner class name and from toString */
    public static final /* data */ class FrameLayers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap background;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap foreground;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap merged;

        public FrameLayers(@Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, @Nullable Bitmap bitmap3) {
            this.background = bitmap;
            this.foreground = bitmap2;
            this.merged = bitmap3;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final Bitmap getForeground() {
            return this.foreground;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Bitmap getMerged() {
            return this.merged;
        }

        public final void c() {
            e();
            d(this.merged);
        }

        public final void d(Bitmap bitmap) {
            if (bitmap != null) {
                if (bitmap.isRecycled()) {
                    bitmap = null;
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
            }
        }

        public final void e() {
            d(this.background);
            d(this.foreground);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FrameLayers)) {
                return false;
            }
            FrameLayers frameLayers = (FrameLayers) other;
            return Intrinsics.areEqual(this.background, frameLayers.background) && Intrinsics.areEqual(this.foreground, frameLayers.foreground) && Intrinsics.areEqual(this.merged, frameLayers.merged);
        }

        public final <T> T f(boolean keepMerged, @NotNull Function1<? super FrameLayers, ? extends T> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            try {
                T tInvoke = action.invoke(this);
                if (keepMerged) {
                    e();
                    return tInvoke;
                }
                c();
                return tInvoke;
            } catch (Throwable th) {
                if (keepMerged) {
                    e();
                } else {
                    c();
                }
                throw th;
            }
        }

        public int hashCode() {
            Bitmap bitmap = this.background;
            int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
            Bitmap bitmap2 = this.foreground;
            int iHashCode2 = (iHashCode + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
            Bitmap bitmap3 = this.merged;
            return iHashCode2 + (bitmap3 != null ? bitmap3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FrameLayers(background=" + this.background + ", foreground=" + this.foreground + ", merged=" + this.merged + ")";
        }
    }

    public static /* synthetic */ Bitmap o(a aVar, TemplateImageItem templateImageItem, int i, int i2, float f, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            f = templateImageItem.getContentViewWidth() > 0 ? i / templateImageItem.getContentViewWidth() : 1.0f;
        }
        return aVar.n(templateImageItem, i, i2, f);
    }

    @Nullable
    public final Bitmap a(@Nullable Bitmap border, int screenW, int screenH) {
        if (border == null || border.isRecycled() || screenW <= 0 || screenH <= 0) {
            return null;
        }
        return d(border, screenW, screenH);
    }

    public final Matrix b(TemplateImageItem item, Bitmap image, int screenW, int screenH) {
        float width = image.getWidth();
        float height = image.getHeight();
        Bitmap bgMask = item.getBgMask();
        RectF rectFF = null;
        if (bgMask != null) {
            if (bgMask.isRecycled()) {
                bgMask = null;
            }
            if (bgMask != null) {
                rectFF = a.f(bgMask, screenW, screenH);
            }
        }
        float f = rectFF != null ? rectFF.left : 0.0f;
        float f2 = rectFF != null ? rectFF.top : 0.0f;
        float fWidth = rectFF != null ? rectFF.width() : screenW;
        float fHeight = rectFF != null ? rectFF.height() : screenH;
        float fMax = Math.max(fWidth / width, fHeight / height);
        Matrix matrix = new Matrix();
        matrix.setScale(fMax, fMax);
        matrix.postTranslate(f + ((fWidth - (width * fMax)) / 2.0f), f2 + ((fHeight - (height * fMax)) / 2.0f));
        return matrix;
    }

    public final Matrix c(TemplateImageItem item, Bitmap image, float userScale, float userTx, float userTy, int screenW, int screenH) {
        ic4 persistedCropRegion = item.readPersistedCropRegion();
        if (persistedCropRegion instanceof ic4.User) {
            return erm.a.a(screenW, screenH, image.getWidth(), image.getHeight(), persistedCropRegion);
        }
        if (item.isUninitializedContentTransform()) {
            return b(item, image, screenW, screenH);
        }
        if (Math.abs(userScale - 1.0f) <= 0.002f && Math.abs(userTx) <= 0.002f && Math.abs(userTy) <= 0.002f && item.getContentViewWidth() <= 0) {
            return b(item, image, screenW, screenH);
        }
        Matrix matrix = new Matrix();
        matrix.postScale(userScale, userScale);
        matrix.postTranslate(userTx, userTy);
        return matrix;
    }

    @NotNull
    public final Bitmap d(@NotNull Bitmap image, int screenW, int screenH) {
        Intrinsics.checkNotNullParameter(image, "image");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(screenW, screenH, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, image.getWidth(), image.getHeight()), new RectF(0.0f, 0.0f, screenW, screenH), Matrix.ScaleToFit.FILL);
        canvas.drawBitmap(image, matrix, paint);
        return bitmapCreateBitmap;
    }

    public final Bitmap e(TemplateImageItem item, Bitmap image, Bitmap mask, float userScale, float userTx, float userTy, int screenW, int screenH) {
        Matrix matrixC = c(item, image, userScale, userTx, userTy, screenW, screenH);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(screenW, screenH, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        if (mask == null || mask.isRecycled()) {
            canvas.drawBitmap(image, matrixC, paint);
            return bitmapCreateBitmap;
        }
        float f = screenW;
        float f2 = screenH;
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, f, f2, null);
        canvas.drawBitmap(image, matrixC, paint);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, mask.getWidth(), mask.getHeight()), new RectF(0.0f, 0.0f, f, f2), Matrix.ScaleToFit.FILL);
        Paint paint2 = new Paint(3);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawBitmap(mask, matrix, paint2);
        canvas.restoreToCount(iSaveLayer);
        return bitmapCreateBitmap;
    }

    public final RectF f(Bitmap mask, int targetW, int targetH) {
        Bitmap bitmap;
        RectF rectF = null;
        if (targetW <= 0 || targetH <= 0) {
            return null;
        }
        int i = 0;
        boolean z = mask.getConfig() == Bitmap.Config.HARDWARE;
        if (z) {
            Bitmap bitmapCopy = mask.copy(Bitmap.Config.ARGB_8888, false);
            if (bitmapCopy == null) {
                return null;
            }
            bitmap = bitmapCopy;
        } else {
            bitmap = mask;
        }
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width <= 0 || height <= 0) {
                if (z && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                return null;
            }
            int[] iArr = new int[width * height];
            bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
            int i2 = -1;
            int i3 = -1;
            int i4 = 0;
            int i5 = width;
            int i6 = height;
            while (i4 < height) {
                int i7 = i4 * width;
                RectF rectF2 = rectF;
                for (int i8 = i; i8 < width; i8++) {
                    if ((iArr[i7 + i8] >>> 24) > 128) {
                        if (i8 < i5) {
                            i5 = i8;
                        }
                        if (i4 < i6) {
                            i6 = i4;
                        }
                        if (i8 > i2) {
                            i2 = i8;
                        }
                        if (i4 > i3) {
                            i3 = i4;
                        }
                    }
                }
                i4++;
                i = 0;
                rectF = rectF2;
            }
            RectF rectF3 = rectF;
            if (i2 < 0) {
                return rectF3;
            }
            float f = targetW / width;
            float f2 = targetH / height;
            RectF rectF4 = new RectF(i5 * f, i6 * f2, (i2 + 1) * f, (i3 + 1) * f2);
            if (z && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            return rectF4;
        } finally {
            if (z && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
    }

    @Nullable
    public final Bitmap g(@Nullable Bitmap content, @Nullable Bitmap border, int w, int h) {
        return border == null ? content : i(content, border, w, h);
    }

    @Nullable
    public final Bitmap h(@Nullable Bitmap content, @Nullable Bitmap border, int w, int h) {
        return border == null ? content : i(border, content, w, h);
    }

    public final Bitmap i(Bitmap background, Bitmap foreground, int w, int h) {
        if (background == null && foreground == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect = new Rect(0, 0, w, h);
        Paint paint = new Paint(3);
        if (background != null) {
            canvas.drawBitmap(background, (Rect) null, rect, paint);
        }
        if (foreground != null) {
            canvas.drawBitmap(foreground, (Rect) null, rect, paint);
        }
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
    
        r5 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap j(TemplateImageItem item, Bitmap bgLayer, float scaleK, int targetW, int targetH) {
        Bitmap bitmapE;
        Bitmap bitmapI;
        if (!item.getDofEnabled() && !item.getCutoutEnabled()) {
            Bitmap bitmap = item.getStrokeParams().getEnabled() ? null : null;
            if (bitmap != null && (bitmapI = i(bgLayer, (bitmapE = e(item, bitmap, item.getBgMask(), item.getContentScale() * scaleK, item.getContentTranslateX() * scaleK, item.getContentTranslateY() * scaleK, targetW, targetH)), targetW, targetH)) != null) {
                if (bitmapI != bgLayer) {
                    bgLayer.recycle();
                }
                if (bitmapE != bitmapI) {
                    bitmapE.recycle();
                }
                return bitmapI;
            }
        }
        return bgLayer;
    }

    public final Bitmap k(TemplateImageItem item) {
        Object next;
        Object objM4889constructorimpl;
        Bitmap origin = item.getOrigin();
        if (origin != null) {
            if (origin.isRecycled()) {
                origin = null;
            }
            if (origin != null) {
                return origin;
            }
        }
        Iterator it = SequencesKt.sequenceOf((Object[]) new String[]{item.getSourceUri(), item.getPresetImagePath(), item.getUserImagePath()}).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str = (String) next;
            if (!(str == null || StringsKt.isBlank(str))) {
                break;
            }
        }
        String str2 = (String) next;
        if (str2 == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ln1.b(str2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    @Nullable
    public final Bitmap l(@NotNull TemplateImageItem item, int targetW, int targetH) {
        Bitmap bitmapK;
        Bitmap bitmapK2;
        String bgColor;
        Intrinsics.checkNotNullParameter(item, "item");
        if (targetW <= 0 || targetH <= 0 || (bitmapK = i1n.a.k(item)) == null || (bitmapK2 = k(item)) == null) {
            return null;
        }
        float contentViewWidth = item.getContentViewWidth() > 0 ? targetW / item.getContentViewWidth() : 1.0f;
        Bitmap bitmapCopy = bitmapK2.copy(Bitmap.Config.ARGB_8888, true);
        if (item.getCutoutEnabled() && (bgColor = item.getBgColor()) != null) {
            bitmapCopy.eraseColor(Color.parseColor(bgColor));
        }
        float contentScale = item.getContentScale() * contentViewWidth;
        try {
            Intrinsics.checkNotNull(bitmapCopy);
            Bitmap bitmapE = e(item, bitmapCopy, bitmapK, contentScale, item.getContentTranslateX() * contentViewWidth, item.getContentTranslateY() * contentViewWidth, targetW, targetH);
            if (bitmapCopy != bitmapK2 && !bitmapCopy.isRecycled()) {
                bitmapCopy.recycle();
            }
            return bitmapE;
        } finally {
        }
    }

    @Nullable
    public final FrameLayers m(@NotNull TemplateImageItem item, int targetW, int targetH, int screenW, int screenH) {
        Bitmap bitmapCopy;
        String bgColor;
        Intrinsics.checkNotNullParameter(item, "item");
        Bitmap origin = item.getOrigin();
        Bitmap bitmapD = null;
        if (origin == null || (bitmapCopy = origin.copy(Bitmap.Config.ARGB_8888, true)) == null || targetW <= 0 || targetH <= 0) {
            return null;
        }
        float contentViewWidth = item.getContentViewWidth() > 0 ? targetW / item.getContentViewWidth() : 1.0f;
        float contentScale = item.getContentScale() * contentViewWidth;
        if (item.getCutoutEnabled() && (bgColor = item.getBgColor()) != null) {
            bitmapCopy.eraseColor(Color.parseColor(bgColor));
        }
        Bitmap bitmapJ = j(item, e(item, bitmapCopy, item.getBgMask(), contentScale, item.getContentTranslateX() * contentViewWidth, item.getContentTranslateY() * contentViewWidth, targetW, targetH), contentViewWidth, targetW, targetH);
        Bitmap border = item.getBorder();
        if (border != null) {
            if (border.isRecycled()) {
                border = null;
            }
            if (border != null) {
                bitmapD = a.d(border, targetW, targetH);
            }
        }
        Bitmap bitmapH = h(bitmapJ, bitmapD, targetW, targetH);
        if (bitmapH != null) {
            bitmapJ = bitmapH;
        }
        Bitmap bitmapN = n(item, targetW, targetH, contentViewWidth);
        return new FrameLayers(bitmapJ, bitmapN, i(bitmapJ, bitmapN, targetW, targetH));
    }

    @Nullable
    public final Bitmap n(@NotNull TemplateImageItem item, int targetW, int targetH, float scaleK) {
        Intrinsics.checkNotNullParameter(item, "item");
        Bitmap bitmapC = rtm.c(item);
        if (bitmapC == null) {
            return null;
        }
        if (!item.getDofEnabled() && !item.getCutoutEnabled()) {
            return null;
        }
        Bitmap bgMask = (!(item.getDofEnabled() && item.getCutoutEnabled()) && item.getCutoutEnabled()) ? item.getBgMask() : s1n.a.c(item);
        return e(item, bitmapC, bgMask, item.getContentScale() * scaleK, item.getContentTranslateX() * scaleK, item.getContentTranslateY() * scaleK, targetW, targetH);
    }
}
