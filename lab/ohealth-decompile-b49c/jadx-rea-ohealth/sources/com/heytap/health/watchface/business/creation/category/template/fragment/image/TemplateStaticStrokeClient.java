package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.content.Context;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.in1;
import com.oplus.gallery.openapi.OpenApiConstants;
import com.oplus.gallery.openapi.stroke.ExtContourPoint;
import com.oplus.gallery.openapi.stroke.ExtContourSubject;
import com.oplus.gallery.openapi.stroke.ExtStaticStrokeRequest;
import com.oplus.gallery.openapi.stroke.ExtStrokeAcceptResult;
import com.oplus.gallery.openapi.stroke.ExtStrokeResult;
import com.oplus.gallery.openapi.stroke.IExtGalleryStrokeCallback;
import com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 <2\u00020\u0001:\u00046930B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JR\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0017H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010 H\u0082@¢\u0006\u0004\b!\u0010\u001fJ\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J-\u0010'\u001a\u0004\u0018\u00010\"2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b'\u0010(J#\u0010*\u001a\u0004\u0018\u00010\"2\u0006\u0010)\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b*\u0010+J-\u0010,\u001a\u0004\u0018\u00010\b2\u0006\u0010)\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u00020\"2\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00108\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006="}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient;", "", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Bitmap;", "mattedBitmap", "", "mattedImagePath", "", "sourceImageWidth", "sourceImageHeight", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;", "strokeParams", "outputDirPath", "widgetId", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$d;", "o", "(Landroid/graphics/Bitmap;Ljava/lang/String;IILcom/heytap/health/watchface/business/creation/category/template/preview/TemplateStrokeParams;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "n", "()V", "Lcom/oplus/gallery/openapi/stroke/IExtGalleryStrokeOpenService;", NotificationCompat.CATEGORY_SERVICE, "Lcom/oplus/gallery/openapi/stroke/ExtStaticStrokeRequest;", "request", "Lcom/oplus/gallery/openapi/stroke/ExtStrokeResult;", "r", "(Lcom/oplus/gallery/openapi/stroke/IExtGalleryStrokeOpenService;Lcom/oplus/gallery/openapi/stroke/ExtStaticStrokeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$b;", "j", "Ljava/io/File;", "file", "Landroid/net/Uri;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/io/File;)Landroid/net/Uri;", TtmlNode.TAG_P, "(Ljava/lang/String;Landroid/graphics/Bitmap;Ljava/lang/String;)Ljava/io/File;", "bitmap", CmcdData.STREAMING_FORMAT_SS, "(Landroid/graphics/Bitmap;Ljava/lang/String;)Ljava/io/File;", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/graphics/Bitmap;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "q", "(Ljava/lang/String;)Ljava/io/File;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "Lkotlinx/coroutines/sync/Mutex;", "b", "Lkotlinx/coroutines/sync/Mutex;", "bindMutex", "c", "Ljava/lang/Object;", "bindLock", "d", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$b;", "galleryConnection", "e", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateStaticStrokeClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateStaticStrokeClient.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,499:1\n1#2:500\n351#3,11:501\n116#4,11:512\n*S KotlinDebug\n*F\n+ 1 TemplateStaticStrokeClient.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient\n*L\n217#1:501,11\n279#1:512,11\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateStaticStrokeClient {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Mutex bindMutex;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Object bindLock;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public volatile GalleryConnection galleryConnection;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$a;", "", "<init>", "()V", "", "maskPath", "", "Landroid/graphics/PointF;", "b", "(Ljava/lang/String;)Ljava/util/List;", "absolutePoints", "Lcom/oplus/gallery/openapi/stroke/ExtContourSubject;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Lcom/oplus/gallery/openapi/stroke/ExtContourSubject;", "TAG", "Ljava/lang/String;", "", "BIND_TIMEOUT_MS", "J", "MATTING_MASK_FILE_NAME", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplateStaticStrokeClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateStaticStrokeClient.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,499:1\n1617#2,9:500\n1869#2:509\n1870#2:511\n1626#2:512\n1869#2,2:513\n1563#2:515\n1634#2,3:516\n1#3:510\n*S KotlinDebug\n*F\n+ 1 TemplateStaticStrokeClient.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$Companion\n*L\n446#1:500,9\n446#1:509\n446#1:511\n446#1:512\n470#1:513,2\n478#1:515\n478#1:516,3\n446#1:510\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateStaticStrokeClient$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ExtContourSubject a(@NotNull List<? extends PointF> absolutePoints) {
            Intrinsics.checkNotNullParameter(absolutePoints, "absolutePoints");
            List<? extends PointF> list = absolutePoints;
            int i = Integer.MAX_VALUE;
            int i2 = Integer.MAX_VALUE;
            int i3 = Integer.MIN_VALUE;
            int i4 = Integer.MIN_VALUE;
            for (PointF pointF : list) {
                int i5 = (int) pointF.x;
                int i6 = (int) pointF.y;
                if (i5 < i) {
                    i = i5;
                }
                if (i6 < i2) {
                    i2 = i6;
                }
                if (i5 > i3) {
                    i3 = i5;
                }
                if (i6 > i4) {
                    i4 = i6;
                }
            }
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (PointF pointF2 : list) {
                arrayList.add(new ExtContourPoint((int) pointF2.x, (int) pointF2.y));
            }
            ExtContourSubject extContourSubject = new ExtContourSubject(i, i2, i3, i4, arrayList, 0, 32, null);
            hnp.a("strokePreview", "buildContourSubject rect=[" + i + Consistents.CONTACT_DOS + i2 + Consistents.CONTACT_DOS + i3 + Consistents.CONTACT_DOS + i4 + "] localN=" + arrayList.size());
            return extContourSubject;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
        @NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final List<PointF> b(@Nullable String maskPath) {
            Object objM4889constructorimpl;
            Float floatOrNull;
            PointF pointF;
            if (maskPath == null || StringsKt.isBlank(maskPath)) {
                return CollectionsKt.emptyList();
            }
            File file = new File(maskPath);
            if (!file.exists()) {
                hnp.g("strokePreview", "readMaskPoints file missing path=" + maskPath);
                return CollectionsKt.emptyList();
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                List lines$default = FilesKt.readLines$default(file, null, 1, null);
                ArrayList arrayList = new ArrayList();
                Iterator it = lines$default.iterator();
                while (it.hasNext()) {
                    List listSplit$default = StringsKt.split$default((CharSequence) it.next(), new char[]{AbstractJsonLexerKt.COMMA}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() >= 3 && (floatOrNull = StringsKt.toFloatOrNull((String) listSplit$default.get(1))) != null) {
                        float fFloatValue = floatOrNull.floatValue();
                        Float floatOrNull2 = StringsKt.toFloatOrNull((String) listSplit$default.get(2));
                        pointF = floatOrNull2 != null ? new PointF(fFloatValue, floatOrNull2.floatValue()) : null;
                    }
                    if (pointF != null) {
                        arrayList.add(pointF);
                    }
                }
                hnp.a("strokePreview", "readMaskPoints path=" + maskPath + " count=" + arrayList.size());
                objM4889constructorimpl = Result.m4889constructorimpl(arrayList);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.g("strokePreview", "readMaskPoints failed path=" + maskPath + " err=" + thM4892exceptionOrNullimpl.getMessage());
                objM4889constructorimpl = CollectionsKt.emptyList();
            }
            return (List) objM4889constructorimpl;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$b;", "", "Landroid/content/ServiceConnection;", "connection", "Lcom/oplus/gallery/openapi/stroke/IExtGalleryStrokeOpenService;", NotificationCompat.CATEGORY_SERVICE, "<init>", "(Landroid/content/ServiceConnection;Lcom/oplus/gallery/openapi/stroke/IExtGalleryStrokeOpenService;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/ServiceConnection;", "()Landroid/content/ServiceConnection;", "b", "Lcom/oplus/gallery/openapi/stroke/IExtGalleryStrokeOpenService;", "()Lcom/oplus/gallery/openapi/stroke/IExtGalleryStrokeOpenService;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateStaticStrokeClient$b, reason: from toString */
    public static final /* data */ class GalleryConnection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ServiceConnection connection;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IExtGalleryStrokeOpenService service;

        public GalleryConnection(@NotNull ServiceConnection connection, @NotNull IExtGalleryStrokeOpenService service) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(service, "service");
            this.connection = connection;
            this.service = service;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ServiceConnection getConnection() {
            return this.connection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final IExtGalleryStrokeOpenService getService() {
            return this.service;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GalleryConnection)) {
                return false;
            }
            GalleryConnection galleryConnection = (GalleryConnection) other;
            return Intrinsics.areEqual(this.connection, galleryConnection.connection) && Intrinsics.areEqual(this.service, galleryConnection.service);
        }

        public int hashCode() {
            return (this.connection.hashCode() * 31) + this.service.hashCode();
        }

        @NotNull
        public String toString() {
            return "GalleryConnection(connection=" + this.connection + ", service=" + this.service + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$c;", "", "", "supported", "", "", "styles", "<init>", "(ZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "getSupported", "()Z", "b", "Ljava/util/List;", "getStyles", "()Ljava/util/List;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateStaticStrokeClient$c, reason: from toString */
    public static final /* data */ class StrokeCapability {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean supported;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Integer> styles;

        public StrokeCapability(boolean z, @NotNull List<Integer> styles) {
            Intrinsics.checkNotNullParameter(styles, "styles");
            this.supported = z;
            this.styles = styles;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StrokeCapability)) {
                return false;
            }
            StrokeCapability strokeCapability = (StrokeCapability) other;
            return this.supported == strokeCapability.supported && Intrinsics.areEqual(this.styles, strokeCapability.styles);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.supported) * 31) + this.styles.hashCode();
        }

        @NotNull
        public String toString() {
            return "StrokeCapability(supported=" + this.supported + ", styles=" + this.styles + ")";
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$d;", "", "Landroid/graphics/Bitmap;", "bitmap", "", "persistedPath", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateStaticStrokeClient$d, reason: from toString */
    public static final /* data */ class StrokeRenderResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bitmap bitmap;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String persistedPath;

        public StrokeRenderResult(@NotNull Bitmap bitmap, @NotNull String persistedPath) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(persistedPath, "persistedPath");
            this.bitmap = bitmap;
            this.persistedPath = persistedPath;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPersistedPath() {
            return this.persistedPath;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StrokeRenderResult)) {
                return false;
            }
            StrokeRenderResult strokeRenderResult = (StrokeRenderResult) other;
            return Intrinsics.areEqual(this.bitmap, strokeRenderResult.bitmap) && Intrinsics.areEqual(this.persistedPath, strokeRenderResult.persistedPath);
        }

        public int hashCode() {
            return (this.bitmap.hashCode() * 31) + this.persistedPath.hashCode();
        }

        @NotNull
        public String toString() {
            return "StrokeRenderResult(bitmap=" + this.bitmap + ", persistedPath=" + this.persistedPath + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplateStaticStrokeClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateStaticStrokeClient.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$startStrokeTask$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,499:1\n1#2:500\n*E\n"})
    public static final class e implements Function1<Throwable, Unit> {
        public final /* synthetic */ ExtStrokeAcceptResult i;
        public final /* synthetic */ TemplateStaticStrokeClient j;
        public final /* synthetic */ IExtGalleryStrokeOpenService k;

        public e(ExtStrokeAcceptResult extStrokeAcceptResult, TemplateStaticStrokeClient templateStaticStrokeClient, IExtGalleryStrokeOpenService iExtGalleryStrokeOpenService) {
            this.i = extStrokeAcceptResult;
            this.j = templateStaticStrokeClient;
            this.k = iExtGalleryStrokeOpenService;
        }

        public final void a(Throwable th) {
            String taskId = this.i.getTaskId();
            if (taskId != null) {
                IExtGalleryStrokeOpenService iExtGalleryStrokeOpenService = this.k;
                hnp.a("strokePreview", "stroke invokeOnCancellation cancel taskId=" + taskId);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Result.m4889constructorimpl(iExtGalleryStrokeOpenService.cancelStrokeTask(taskId));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m4889constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    public TemplateStaticStrokeClient(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.bindMutex = MutexKt.Mutex$default(false, 1, null);
        this.bindLock = new Object();
    }

    public final Object j(Continuation<? super GalleryConnection> continuation) {
        return TimeoutKt.withTimeout(DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT, new TemplateStaticStrokeClient$connectGalleryService$2(this, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009d A[Catch: all -> 0x0033, TryCatch #1 {all -> 0x0033, blocks: (B:13:0x002e, B:52:0x0096, B:55:0x009d, B:56:0x009f, B:58:0x00a4, B:59:0x00a5, B:64:0x00b6, B:65:0x00b7, B:57:0x00a0), top: B:74:0x002e, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(Continuation<? super IExtGalleryStrokeOpenService> continuation) throws Throwable {
        TemplateStaticStrokeClient$ensureGalleryService$1 templateStaticStrokeClient$ensureGalleryService$1;
        Mutex mutex;
        int i;
        Mutex mutex2;
        IExtGalleryStrokeOpenService service;
        GalleryConnection galleryConnection;
        if (continuation instanceof TemplateStaticStrokeClient$ensureGalleryService$1) {
            templateStaticStrokeClient$ensureGalleryService$1 = (TemplateStaticStrokeClient$ensureGalleryService$1) continuation;
            int i2 = templateStaticStrokeClient$ensureGalleryService$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                templateStaticStrokeClient$ensureGalleryService$1.label = i2 - Integer.MIN_VALUE;
            } else {
                templateStaticStrokeClient$ensureGalleryService$1 = new TemplateStaticStrokeClient$ensureGalleryService$1(this, continuation);
            }
        }
        Object obj = templateStaticStrokeClient$ensureGalleryService$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = templateStaticStrokeClient$ensureGalleryService$1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                synchronized (this.bindLock) {
                    GalleryConnection galleryConnection2 = this.galleryConnection;
                    if (galleryConnection2 != null) {
                        IExtGalleryStrokeOpenService service2 = galleryConnection2.getService();
                        if (service2 != null) {
                            return service2;
                        }
                    }
                    mutex = this.bindMutex;
                    templateStaticStrokeClient$ensureGalleryService$1.L$0 = mutex;
                    templateStaticStrokeClient$ensureGalleryService$1.I$0 = 0;
                    templateStaticStrokeClient$ensureGalleryService$1.label = 1;
                    if (mutex.lock(null, templateStaticStrokeClient$ensureGalleryService$1) != coroutine_suspended) {
                        i = 0;
                    }
                    return coroutine_suspended;
                }
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) templateStaticStrokeClient$ensureGalleryService$1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    galleryConnection = (GalleryConnection) obj;
                    if (galleryConnection != null) {
                        mutex = mutex2;
                        service = null;
                    } else {
                        synchronized (this.bindLock) {
                            this.galleryConnection = galleryConnection;
                            Unit unit = Unit.INSTANCE;
                        }
                        hnp.d("strokePreview", "ensureGalleryService bound");
                        service = galleryConnection.getService();
                        mutex = mutex2;
                    }
                    mutex.unlock(null);
                    return service;
                } catch (Throwable th) {
                    th = th;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            i = templateStaticStrokeClient$ensureGalleryService$1.I$0;
            Mutex mutex3 = (Mutex) templateStaticStrokeClient$ensureGalleryService$1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            synchronized (this.bindLock) {
                try {
                    GalleryConnection galleryConnection3 = this.galleryConnection;
                    if (galleryConnection3 != null) {
                        service = galleryConnection3.getService();
                        if (service != null) {
                        }
                    }
                    templateStaticStrokeClient$ensureGalleryService$1.L$0 = mutex;
                    templateStaticStrokeClient$ensureGalleryService$1.I$0 = i;
                    templateStaticStrokeClient$ensureGalleryService$1.I$1 = 0;
                    templateStaticStrokeClient$ensureGalleryService$1.label = 2;
                    Object objJ = j(templateStaticStrokeClient$ensureGalleryService$1);
                    if (objJ != coroutine_suspended) {
                        mutex2 = mutex;
                        obj = objJ;
                        galleryConnection = (GalleryConnection) obj;
                        if (galleryConnection != null) {
                        }
                    }
                    return coroutine_suspended;
                } finally {
                }
            }
            mutex.unlock(null);
            return service;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.unlock(null);
            throw th;
        }
    }

    public final Uri l(File file) throws Throwable {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(FileProvider.getUriForFile(this.appContext, "com.heytap.health.international.watchfacefileprovider", file));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            Uri uri = (Uri) objM4889constructorimpl;
            this.appContext.grantUriPermission(OpenApiConstants.GALLERY_PACKAGE_NAME, uri, 1);
            Intrinsics.checkNotNull(uri);
            return uri;
        }
        hnp.b("strokePreview", "grantReadUri failed path=" + file.getAbsolutePath() + " filesDir=" + this.appContext.getFilesDir().getAbsolutePath() + " err=" + thM4892exceptionOrNullimpl.getMessage());
        throw thM4892exceptionOrNullimpl;
    }

    public final String m(Bitmap bitmap, String outputDirPath, String widgetId) {
        Object objM4889constructorimpl;
        Object obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            File fileQ = q(outputDirPath);
            if (widgetId == null) {
                widgetId = "";
            }
            if (StringsKt.isBlank(widgetId)) {
                widgetId = "slot";
            }
            File file = new File(fileQ, "template_stroke_border_" + UStringsKt.m6201toStringV7xB4Y4(UInt.m4984constructorimpl(widgetId.hashCode()), 16) + ".png");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                objM4889constructorimpl = Result.m4889constructorimpl(file.getAbsolutePath());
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
            hnp.g("strokePreview", "persistBorderBitmap failed: " + thM4892exceptionOrNullimpl.getMessage());
        }
        return (String) obj;
    }

    public final void n() {
        GalleryConnection galleryConnection;
        synchronized (this.bindLock) {
            galleryConnection = this.galleryConnection;
            if (galleryConnection != null) {
                this.galleryConnection = null;
            } else {
                galleryConnection = null;
            }
        }
        if (galleryConnection == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            this.appContext.unbindService(galleryConnection.getConnection());
            Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        hnp.d("strokePreview", "release gallery service unbound");
    }

    @Nullable
    public final Object o(@NotNull Bitmap bitmap, @Nullable String str, int i, int i2, @NotNull TemplateStrokeParams templateStrokeParams, @Nullable String str2, @Nullable String str3, @NotNull Continuation<? super StrokeRenderResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new TemplateStaticStrokeClient$renderStaticStroke$2(templateStrokeParams, str3, bitmap, i, i2, str2, this, str, null), continuation);
    }

    public final File p(String mattedImagePath, Bitmap mattedBitmap, String outputDirPath) {
        File file = null;
        if (mattedImagePath != null) {
            if (StringsKt.isBlank(mattedImagePath)) {
                mattedImagePath = null;
            }
            if (mattedImagePath != null) {
                file = new File(mattedImagePath);
            }
        }
        return (file == null || !file.exists()) ? s(mattedBitmap, outputDirPath) : file;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final File q(String outputDirPath) {
        File cacheDir;
        if (outputDirPath == null) {
            cacheDir = this.appContext.getCacheDir();
        } else {
            if (StringsKt.isBlank(outputDirPath)) {
                outputDirPath = null;
            }
            if (outputDirPath != null) {
                cacheDir = new File(outputDirPath);
            }
        }
        if (!cacheDir.exists()) {
            cacheDir.mkdirs();
        }
        Intrinsics.checkNotNull(cacheDir);
        return cacheDir;
    }

    public final Object r(IExtGalleryStrokeOpenService iExtGalleryStrokeOpenService, final ExtStaticStrokeRequest extStaticStrokeRequest, Continuation<? super ExtStrokeResult> continuation) {
        Object objM4889constructorimpl;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        IExtGalleryStrokeCallback.Stub stub = new IExtGalleryStrokeCallback.Stub() { // from class: com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateStaticStrokeClient$startStrokeTask$2$callback$1
            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeCallback
            public void onAccepted(String taskId) {
                hnp.a("strokePreview", "stroke onAccepted taskId=" + taskId + " requestId=" + extStaticStrokeRequest.getRequestId());
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeCallback
            public void onCancelled(String taskId) {
                hnp.d("strokePreview", "stroke onCancelled taskId=" + taskId);
                if (cancellableContinuationImpl.isActive()) {
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
                }
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeCallback
            public void onCompleted(ExtStrokeResult result) {
                if (cancellableContinuationImpl.isActive()) {
                    if (result != null && result.getErrorCode() == 0) {
                        hnp.a("strokePreview", "stroke onCompleted taskId=" + result.getTaskId() + " uri=" + result.getOutputImageUri());
                        cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(result));
                        return;
                    }
                    hnp.g("strokePreview", "stroke onCompleted invalid code=" + (result != null ? Integer.valueOf(result.getErrorCode()) : null) + " msg=" + (result != null ? result.getErrorMsg() : null));
                    hnp.g("strokePreview", "strokeSdk onCompleted invalid code=" + (result != null ? Integer.valueOf(result.getErrorCode()) : null) + " msg=" + (result != null ? result.getErrorMsg() : null));
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
                }
            }

            @Override // com.oplus.gallery.openapi.stroke.IExtGalleryStrokeCallback
            public void onFailed(int errorCode, String errorMsg) {
                hnp.g("strokePreview", "stroke onFailed code=" + errorCode + " msg=" + errorMsg + " requestId=" + extStaticStrokeRequest.getRequestId());
                hnp.g("strokePreview", "strokeSdk onFailed code=" + errorCode + " msg=" + errorMsg + " requestId=" + extStaticStrokeRequest.getRequestId());
                if (cancellableContinuationImpl.isActive()) {
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
                }
            }
        };
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(iExtGalleryStrokeOpenService.startStaticStrokeTask(extStaticStrokeRequest, stub));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        ExtStrokeAcceptResult extStrokeAcceptResult = (ExtStrokeAcceptResult) objM4889constructorimpl;
        if (extStrokeAcceptResult == null || extStrokeAcceptResult.getErrorCode() != 0) {
            hnp.g("strokePreview", "startStaticStrokeTask accept fail code=" + (extStrokeAcceptResult != null ? Boxing.boxInt(extStrokeAcceptResult.getErrorCode()) : null) + " msg=" + (extStrokeAcceptResult != null ? extStrokeAcceptResult.getErrorMsg() : null));
            hnp.g("strokePreview", "strokeSdk acceptFail code=" + (extStrokeAcceptResult != null ? Boxing.boxInt(extStrokeAcceptResult.getErrorCode()) : null) + " msg=" + (extStrokeAcceptResult != null ? extStrokeAcceptResult.getErrorMsg() : null));
            if (cancellableContinuationImpl.isActive()) {
                cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(null));
            }
        } else {
            hnp.a("strokePreview", "startStaticStrokeTask accepted taskId=" + extStrokeAcceptResult.getTaskId());
            cancellableContinuationImpl.invokeOnCancellation(new e(extStrokeAcceptResult, this, iExtGalleryStrokeOpenService));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final File s(Bitmap bitmap, String outputDirPath) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            File file = new File(q(outputDirPath), "template_matting_fg.png");
            in1.L(bitmap, file.getAbsolutePath());
            hnp.a("strokePreview", "writeMattedPngFallback path=" + file.getAbsolutePath() + " src=" + bitmap.getWidth() + "x" + bitmap.getHeight() + " config=" + bitmap.getConfig());
            objM4889constructorimpl = Result.m4889constructorimpl(file);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("strokePreview", "writeMattedPngFallback failed: " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = null;
        }
        return (File) objM4889constructorimpl;
    }
}
