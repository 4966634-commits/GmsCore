package com.heytap.health.watchface.business.creation.category.template.preview.vp.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.video.api.PreviewComposeBand;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.dzd;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.km5;
import com.oplus.aiunit.vision.yho;
import com.oplus.aiunit.vision.yin;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002+,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086@¢\u0006\u0004\b\f\u0010\rJ)\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u001a\u001a\u00020\b2\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010)\u001a\u00020(2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002¢\u0006\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "", "hostWidth", "hostHeight", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$b;", "e", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/azm;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/azm;II)Ljava/lang/String;", "Ljava/util/ArrayList;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$a;", "Lkotlin/collections/ArrayList;", "placed", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/oplus/aiunit/vision/dzd;", "spec", "startOrder", "d", "(Ljava/util/ArrayList;Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/dzd;I)I", "Lcom/oplus/aiunit/vision/dzd$b;", "Landroid/graphics/Bitmap;", "f", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/dzd$b;)Landroid/graphics/Bitmap;", "Lcom/oplus/aiunit/vision/dzd$e;", TtmlNode.TAG_LAYOUT, "Landroid/graphics/Rect;", "g", "(Lcom/oplus/aiunit/vision/dzd$e;)Landroid/graphics/Rect;", "", "Lcom/oplus/aiunit/vision/yin;", "layers", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;)V", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVpPlaceholderComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpPlaceholderComposer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,250:1\n2746#2,3:251\n1869#2,2:254\n808#2,11:257\n1869#2,2:268\n1#3:256\n*S KotlinDebug\n*F\n+ 1 TemplateVpPlaceholderComposer.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer\n*L\n171#1:251,3\n206#1:254,2\n245#1:257,11\n245#1:268,2\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVpPlaceholderComposer {

    @NotNull
    public static final TemplateVpPlaceholderComposer a = new TemplateVpPlaceholderComposer();

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$a;", "", "Lcom/heytap/health/video/api/PreviewComposeBand;", "band", "", "layerZ", "order", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/Rect;", "dest", "", "recycle", "<init>", "(Lcom/heytap/health/video/api/PreviewComposeBand;IILandroid/graphics/Bitmap;Landroid/graphics/Rect;Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/video/api/PreviewComposeBand;", "()Lcom/heytap/health/video/api/PreviewComposeBand;", "b", "I", "d", "()I", "c", "e", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "Landroid/graphics/Rect;", "()Landroid/graphics/Rect;", "f", "Z", "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final PreviewComposeBand band;

        /* renamed from: b, reason: from kotlin metadata */
        public final int layerZ;

        /* renamed from: c, reason: from kotlin metadata */
        public final int order;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Bitmap bitmap;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final Rect dest;

        /* renamed from: f, reason: from kotlin metadata */
        public final boolean recycle;

        public a(@NotNull PreviewComposeBand band, int i, int i2, @NotNull Bitmap bitmap, @NotNull Rect dest, boolean z) {
            Intrinsics.checkNotNullParameter(band, "band");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.band = band;
            this.layerZ = i;
            this.order = i2;
            this.bitmap = bitmap;
            this.dest = dest;
            this.recycle = z;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PreviewComposeBand getBand() {
            return this.band;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Rect getDest() {
            return this.dest;
        }

        /* renamed from: d, reason: from getter */
        public final int getLayerZ() {
            return this.layerZ;
        }

        /* renamed from: e, reason: from getter */
        public final int getOrder() {
            return this.order;
        }

        /* renamed from: f, reason: from getter */
        public final boolean getRecycle() {
            return this.recycle;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$b;", "", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$b$a;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$b$b;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {

        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$b$a;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$b;", "", "reason", "", "cause", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderComposer$b$a, reason: from toString */
        public static final /* data */ class Failure implements b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final String reason;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @Nullable
            public final Throwable cause;

            public Failure(@NotNull String reason, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
                this.cause = th;
            }

            @Nullable
            /* renamed from: a, reason: from getter */
            public final Throwable getCause() {
                return this.cause;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failure)) {
                    return false;
                }
                Failure failure = (Failure) other;
                return Intrinsics.areEqual(this.reason, failure.reason) && Intrinsics.areEqual(this.cause, failure.cause);
            }

            public int hashCode() {
                int iHashCode = this.reason.hashCode() * 31;
                Throwable th = this.cause;
                return iHashCode + (th == null ? 0 : th.hashCode());
            }

            @NotNull
            public String toString() {
                return "Failure(reason=" + this.reason + ", cause=" + this.cause + ")";
            }

            public /* synthetic */ Failure(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : th);
            }
        }

        @StabilityInferred(parameters = 0)
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$b$b;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderComposer$b;", "Landroid/graphics/Bitmap;", "bitmap", "<init>", "(Landroid/graphics/Bitmap;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderComposer$b$b, reason: collision with other inner class name and from toString */
        public static final /* data */ class Success implements b {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final Bitmap bitmap;

            public Success(@NotNull Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                this.bitmap = bitmap;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final Bitmap getBitmap() {
                return this.bitmap;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.bitmap, ((Success) other).bitmap);
            }

            public int hashCode() {
                return this.bitmap.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(bitmap=" + this.bitmap + ")";
            }
        }
    }

    public final int d(ArrayList<a> placed, Context context, TemplateImageItem item, dzd spec, int startOrder) throws FileNotFoundException {
        if (!(spec instanceof dzd.Image)) {
            if (spec instanceof dzd.MaskedSlotVideo) {
                dzd.MaskedSlotVideo maskedSlotVideo = (dzd.MaskedSlotVideo) spec;
                Rect rectG = g(maskedSlotVideo.getLayout());
                int i = startOrder;
                for (yho.LayerBitmap aVar : yho.a.k(item, maskedSlotVideo)) {
                    placed.add(new a(aVar.getLayer().getBand(), maskedSlotVideo.getLayerZ(), i, aVar.getBitmap(), rectG, true));
                    i++;
                }
                return i;
            }
            hnp.g("TemplateVpPlaceholderComposer", "placeholder skip unsupported spec " + spec.getClass().getSimpleName() + " widgetId=" + item.getWidgetId());
            return startOrder;
        }
        dzd.Image image = (dzd.Image) spec;
        dzd.RectLayout layout = image.getLayout();
        if (layout == null) {
            hnp.g("TemplateVpPlaceholderComposer", "placeholder skip image layout missing widgetId=" + item.getWidgetId());
            return startOrder;
        }
        Bitmap bitmapF = f(context, image);
        if (bitmapF != null) {
            int i2 = startOrder + 1;
            placed.add(new a(km5.a.a(image.getLayerZ()), image.getLayerZ(), startOrder, bitmapF, g(layout), true));
            return i2;
        }
        hnp.g("TemplateVpPlaceholderComposer", "placeholder skip image decode widgetId=" + item.getWidgetId());
        return startOrder;
    }

    @Nullable
    public final Object e(@NotNull Context context, @NotNull TemplatePreviewFrame templatePreviewFrame, int i, int i2, @NotNull Continuation<? super b> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new TemplateVpPlaceholderComposer$compose$2(templatePreviewFrame, i, i2, context, null), continuation);
    }

    public final Bitmap f(Context context, dzd.Image spec) throws FileNotFoundException {
        if (!Intrinsics.areEqual(spec.getUri().getScheme(), DataCollection.CONTENT)) {
            return BitmapFactory.decodeFile(spec.getUri().getPath());
        }
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(spec.getUri());
        if (inputStreamOpenInputStream == null) {
            return null;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
            CloseableKt.closeFinally(inputStreamOpenInputStream, null);
            return bitmapDecodeStream;
        } finally {
        }
    }

    public final Rect g(dzd.RectLayout layout) {
        return new Rect(layout.getLeftPx(), layout.getTopPx(), layout.getLeftPx() + layout.getWidthPx(), layout.getTopPx() + layout.getHeightPx());
    }

    public final void h(List<? extends yin> layers) {
        ArrayList<yin.Rasterized> arrayList = new ArrayList();
        for (Object obj : layers) {
            if (obj instanceof yin.Rasterized) {
                arrayList.add(obj);
            }
        }
        for (yin.Rasterized rasterized : arrayList) {
            if (!rasterized.getBitmap().isRecycled()) {
                rasterized.getBitmap().recycle();
            }
        }
    }

    public final String i(TemplatePreviewFrame frame, int hostWidth, int hostHeight) {
        if (hostWidth <= 0 || hostHeight <= 0) {
            return "placeholder invalid host=" + hostWidth + "x" + hostHeight + " page=" + frame.getPageId();
        }
        List<TemplateImageItem> listE = frame.e();
        if (!(listE instanceof Collection) || !listE.isEmpty()) {
            Iterator<T> it = listE.iterator();
            while (it.hasNext()) {
                if (((TemplateImageItem) it.next()).isVideoSlot()) {
                    return null;
                }
            }
        }
        return "placeholder video slot missing page=" + frame.getPageId();
    }
}
