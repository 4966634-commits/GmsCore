package com.heytap.health.watchface.business.creation.category.template.editor.video.session;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.legacy.creation.album.bean.FrontBgStatus;
import com.heytap.health.watchface.business.creation.category.template.editor.io.VideoEditDraftIo;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateImageSaveRebaker;
import com.heytap.health.watchface.business.creation.category.template.preview.MatchedColorInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingCache;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.TemplateDepthExportPaths;
import com.oplus.aiunit.vision.VideoEditGateContext;
import com.oplus.aiunit.vision.fso;
import com.oplus.aiunit.vision.g0n;
import com.oplus.aiunit.vision.g3n;
import com.oplus.aiunit.vision.gom;
import com.oplus.aiunit.vision.ic4;
import com.oplus.aiunit.vision.k3n;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.otm;
import com.oplus.aiunit.vision.rtm;
import com.oplus.aiunit.vision.wgo;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.FilesKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001*B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J>\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0010J\u008d\u0001\u0010 \u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001a2\b\b\u0002\u0010\u001e\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b \u0010!J)\u0010#\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J3\u0010*\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u00142\b\u0010)\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b*\u0010+J)\u0010-\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010,\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b-\u0010.J\"\u00102\u001a\u0004\u0018\u00010\u00142\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b2\u00103J/\u00106\u001a\u0004\u0018\u00010\u00142\b\u00104\u001a\u0004\u0018\u00010\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u00142\b\u00105\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b6\u00107J+\u0010;\u001a\u0004\u0018\u00010:2\b\u00104\u001a\u0004\u0018\u00010\u00142\u0006\u00108\u001a\u00020\u00142\u0006\u00109\u001a\u00020\u0014H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u0004\u0018\u00010\u00142\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\f2\u0006\u0010?\u001a\u00020\u0014H\u0002¢\u0006\u0004\b@\u0010A¨\u0006B"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/session/VideoEditSessionHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/hgo;", "gate", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "Landroid/graphics/Bitmap;", "bgColorBitmap", "", "loadPreviewFrameIfAbsent", "Lcom/heytap/health/watchface/business/creation/category/template/editor/video/session/VideoEditSessionHelper$a;", "b", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/hgo;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/graphics/Bitmap;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/bp5;", "f", "dofEnabled", "", "fgExportPath", "bgExportPath", "Lcom/oplus/aiunit/vision/ic4;", "cropRegion", "outputDirPath", "", "previewViewWidth", "previewViewHeight", "exportWidth", "exportHeight", "relocateTrimToOutputDir", "d", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/hgo;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZLjava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/ic4;Ljava/lang/String;IIIIZ)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "saveDirPath", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Landroid/graphics/Bitmap;", "Landroid/net/Uri;", "uri", "g", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;", "videoPreviewFrame", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Landroid/graphics/Bitmap;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "slotDirPath", "k", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;)Ljava/lang/String;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingCache;", "cache", "videoUriStr", "n", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateVideoMattingCache;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "videoUri", "widgetId", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "slotImgDir", "slotKey", "Ljava/io/File;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "path", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoEditSessionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditSessionHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/session/VideoEditSessionHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,507:1\n1#2:508\n3829#3:509\n4344#3,2:510\n1068#4:512\n1869#4,2:513\n1669#4,8:515\n295#4,2:523\n*S KotlinDebug\n*F\n+ 1 VideoEditSessionHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/session/VideoEditSessionHelper\n*L\n451#1:509\n451#1:510,2\n456#1:512\n457#1:513,2\n459#1:515,8\n460#1:523,2\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoEditSessionHelper {

    @NotNull
    public static final VideoEditSessionHelper a = new VideoEditSessionHelper();

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/session/VideoEditSessionHelper$a;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "templateItem", "", "supportsDof", "Landroid/graphics/Bitmap;", "videoPreviewFrame", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZLandroid/graphics/Bitmap;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "b", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Z", "()Z", "c", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.editor.video.session.VideoEditSessionHelper$a, reason: from toString */
    public static final /* data */ class VideoBindResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TemplateImageItem templateItem;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean supportsDof;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final Bitmap videoPreviewFrame;

        public VideoBindResult(@NotNull TemplateImageItem templateItem, boolean z, @Nullable Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(templateItem, "templateItem");
            this.templateItem = templateItem;
            this.supportsDof = z;
            this.videoPreviewFrame = bitmap;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getSupportsDof() {
            return this.supportsDof;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final TemplateImageItem getTemplateItem() {
            return this.templateItem;
        }

        @Nullable
        /* renamed from: c, reason: from getter */
        public final Bitmap getVideoPreviewFrame() {
            return this.videoPreviewFrame;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoBindResult)) {
                return false;
            }
            VideoBindResult videoBindResult = (VideoBindResult) other;
            return Intrinsics.areEqual(this.templateItem, videoBindResult.templateItem) && this.supportsDof == videoBindResult.supportsDof && Intrinsics.areEqual(this.videoPreviewFrame, videoBindResult.videoPreviewFrame);
        }

        public int hashCode() {
            int iHashCode = ((this.templateItem.hashCode() * 31) + Boolean.hashCode(this.supportsDof)) * 31;
            Bitmap bitmap = this.videoPreviewFrame;
            return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
        }

        @NotNull
        public String toString() {
            return "VideoBindResult(templateItem=" + this.templateItem + ", supportsDof=" + this.supportsDof + ", videoPreviewFrame=" + this.videoPreviewFrame + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 VideoEditSessionHelper.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/session/VideoEditSessionHelper\n*L\n1#1,328:1\n456#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((File) t2).lastModified()), Long.valueOf(((File) t).lastModified()));
        }
    }

    public static /* synthetic */ Object c(VideoEditSessionHelper videoEditSessionHelper, Context context, VideoEditGateContext videoEditGateContext, TemplateImageItem templateImageItem, Bitmap bitmap, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            bitmap = null;
        }
        Bitmap bitmap2 = bitmap;
        if ((i & 16) != 0) {
            z = true;
        }
        return videoEditSessionHelper.b(context, videoEditGateContext, templateImageItem, bitmap2, z, continuation);
    }

    @NotNull
    public final TemplateImageItem a(@NotNull Context context, @NotNull TemplateImageItem template, @Nullable String saveDirPath, @Nullable Bitmap videoPreviewFrame) {
        Integer numA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(template, "template");
        String strG = g0n.g(g0n.a, context, template, saveDirPath, videoPreviewFrame, null, null, null, template.getBgColor(), 112, null);
        otm otmVar = otm.a;
        if (otmVar.c(template.getBgColor()) != null) {
            return TemplateImageItem.copy$default(template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, strG, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -257, 3, null);
        }
        String strA = null;
        Bitmap bitmap = (videoPreviewFrame == null || videoPreviewFrame.isRecycled() || videoPreviewFrame.getWidth() <= 0 || videoPreviewFrame.getHeight() <= 0) ? null : videoPreviewFrame;
        if (bitmap != null && (numA = fso.a.a(context, bitmap)) != null) {
            strA = otmVar.a(numA.intValue());
        }
        String str = strA;
        yr6.a.d("VideoEditSessionHelper", "applyBgColor replaced widgetId=" + template.getWidgetId() + " bgColor=" + strG + " timeColor=" + str);
        return TemplateImageItem.copy$default(template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, strG, MatchedColorInfo.copy$default(template.getMatchedColors(), null, str, strG, 1, null), null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -769, 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull Context context, @NotNull VideoEditGateContext videoEditGateContext, @NotNull TemplateImageItem templateImageItem, @Nullable Bitmap bitmap, boolean z, @NotNull Continuation<? super VideoBindResult> continuation) {
        VideoEditSessionHelper$bindVideoTemplate$1 videoEditSessionHelper$bindVideoTemplate$1;
        VideoEditGateContext videoEditGateContext2;
        TemplateImageItem templateImageItem2;
        Bitmap bitmap2;
        boolean z2;
        String str;
        VideoEditGateContext videoEditGateContext3;
        Bitmap bitmap3;
        TemplateImageItem templateImageItemCopy$default;
        TemplateImageItem templateImageItem3;
        g3n g3nVar;
        String videoContentKey;
        Object obj;
        Context context2 = context;
        if (continuation instanceof VideoEditSessionHelper$bindVideoTemplate$1) {
            videoEditSessionHelper$bindVideoTemplate$1 = (VideoEditSessionHelper$bindVideoTemplate$1) continuation;
            int i = videoEditSessionHelper$bindVideoTemplate$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoEditSessionHelper$bindVideoTemplate$1.label = i - Integer.MIN_VALUE;
            } else {
                videoEditSessionHelper$bindVideoTemplate$1 = new VideoEditSessionHelper$bindVideoTemplate$1(this, continuation);
            }
        }
        Object obj2 = videoEditSessionHelper$bindVideoTemplate$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoEditSessionHelper$bindVideoTemplate$1.label;
        Bitmap bitmapI = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            TemplateVideoMattingCache templateVideoMattingCacheF = TemplateVideoMattingCache.INSTANCE.f(context2);
            String videoContentKey2 = templateImageItem.getVideoContentKey();
            if (videoContentKey2 == null) {
                String sourceUri = templateImageItem.getSourceUri();
                if (sourceUri != null) {
                    VideoEditSessionHelper videoEditSessionHelper = a;
                    videoEditSessionHelper$bindVideoTemplate$1.L$0 = context2;
                    videoEditSessionHelper$bindVideoTemplate$1.L$1 = videoEditGateContext;
                    videoEditSessionHelper$bindVideoTemplate$1.L$2 = SpillingKt.nullOutSpilledVariable(templateImageItem);
                    bitmap2 = bitmap;
                    videoEditSessionHelper$bindVideoTemplate$1.L$3 = bitmap2;
                    videoEditSessionHelper$bindVideoTemplate$1.L$4 = SpillingKt.nullOutSpilledVariable(templateVideoMattingCacheF);
                    templateImageItem2 = templateImageItem;
                    videoEditSessionHelper$bindVideoTemplate$1.L$5 = templateImageItem2;
                    videoEditSessionHelper$bindVideoTemplate$1.L$6 = SpillingKt.nullOutSpilledVariable(sourceUri);
                    z2 = z;
                    videoEditSessionHelper$bindVideoTemplate$1.Z$0 = z2;
                    videoEditSessionHelper$bindVideoTemplate$1.I$0 = 0;
                    videoEditSessionHelper$bindVideoTemplate$1.label = 1;
                    Object objN = videoEditSessionHelper.n(templateVideoMattingCacheF, sourceUri, videoEditSessionHelper$bindVideoTemplate$1);
                    if (objN == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    videoEditGateContext3 = videoEditGateContext;
                    obj = objN;
                } else {
                    videoEditGateContext2 = videoEditGateContext;
                    templateImageItem2 = templateImageItem;
                    bitmap2 = bitmap;
                    z2 = z;
                    str = null;
                }
            } else {
                videoEditGateContext2 = videoEditGateContext;
                templateImageItem2 = templateImageItem;
                bitmap2 = bitmap;
                z2 = z;
                str = videoContentKey2;
            }
            bitmap3 = bitmap2;
            templateImageItemCopy$default = templateImageItem2;
            boolean z3 = z2;
            if (str != null && !StringsKt.isBlank(str) && ((videoContentKey = templateImageItemCopy$default.getVideoContentKey()) == null || StringsKt.isBlank(videoContentKey))) {
                templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, str, false, false, null, null, null, null, null, null, -1, -33554433, 3, null);
            }
            templateImageItem3 = templateImageItemCopy$default;
            g3nVar = g3n.a;
            boolean zG = g3nVar.g(templateImageItem3, videoEditGateContext2.getEngineTemplate(), videoEditGateContext2.getSelectedFrame());
            if (!g3nVar.l(templateImageItem3, videoEditGateContext2.getEngineTemplate(), videoEditGateContext2.getSelectedFrame()) && templateImageItem3.getDofEnabled()) {
                yr6.a.f("VideoEditSessionHelper", "bindVideoTemplate clear dof unsupported widgetId=" + templateImageItem3.getWidgetId());
            }
            TemplateImageItem templateImageItemCopy$default2 = TemplateImageItem.copy$default(templateImageItem3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, zG, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
            if (bitmap3 == null) {
                bitmapI = bitmap3;
            } else if (z3) {
                bitmapI = i(context2, templateImageItemCopy$default2, videoEditGateContext2.getSaveDirPath());
            }
            TemplateImageItem templateImageItemA = a(context2, templateImageItemCopy$default2, videoEditGateContext2.getSaveDirPath(), bitmapI);
            VideoEditGateContext videoEditGateContext4 = videoEditGateContext2;
            yr6.a.d("VideoEditSessionHelper", "bindVideoTemplate widgetId=" + templateImageItemA.getWidgetId() + " sourceUri=" + templateImageItemA.getSourceUri() + " mask=" + templateImageItemA.getVideoMaskUri() + " fused=" + templateImageItemA.getVideoFusedUri() + " stroke=" + templateImageItemA.getStrokeParams().getEnabled() + " dof=" + templateImageItemA.getDofEnabled() + " bgFromCover=" + (bitmap3 != null) + " loadFrame=" + z3 + " previewFrame=" + (bitmapI == null ? bitmapI.getWidth() : 0) + "x" + (bitmapI != null ? bitmapI.getHeight() : 0));
            return new VideoBindResult(templateImageItemA, g3nVar.l(templateImageItemA, videoEditGateContext4.getEngineTemplate(), videoEditGateContext4.getSelectedFrame()), bitmapI);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z4 = videoEditSessionHelper$bindVideoTemplate$1.Z$0;
        TemplateImageItem templateImageItem4 = (TemplateImageItem) videoEditSessionHelper$bindVideoTemplate$1.L$5;
        Bitmap bitmap4 = (Bitmap) videoEditSessionHelper$bindVideoTemplate$1.L$3;
        videoEditGateContext3 = (VideoEditGateContext) videoEditSessionHelper$bindVideoTemplate$1.L$1;
        Context context3 = (Context) videoEditSessionHelper$bindVideoTemplate$1.L$0;
        ResultKt.throwOnFailure(obj2);
        z2 = z4;
        context2 = context3;
        templateImageItem2 = templateImageItem4;
        bitmap2 = bitmap4;
        obj = obj2;
        str = (String) obj;
        videoEditGateContext2 = videoEditGateContext3;
        bitmap3 = bitmap2;
        templateImageItemCopy$default = templateImageItem2;
        boolean z32 = z2;
        if (str != null) {
            templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemCopy$default, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, str, false, false, null, null, null, null, null, null, -1, -33554433, 3, null);
        }
        templateImageItem3 = templateImageItemCopy$default;
        g3nVar = g3n.a;
        boolean zG2 = g3nVar.g(templateImageItem3, videoEditGateContext2.getEngineTemplate(), videoEditGateContext2.getSelectedFrame());
        if (!g3nVar.l(templateImageItem3, videoEditGateContext2.getEngineTemplate(), videoEditGateContext2.getSelectedFrame())) {
            yr6.a.f("VideoEditSessionHelper", "bindVideoTemplate clear dof unsupported widgetId=" + templateImageItem3.getWidgetId());
        }
        TemplateImageItem templateImageItemCopy$default22 = TemplateImageItem.copy$default(templateImageItem3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, zG2, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
        if (bitmap3 == null) {
        }
        TemplateImageItem templateImageItemA2 = a(context2, templateImageItemCopy$default22, videoEditGateContext2.getSaveDirPath(), bitmapI);
        if (bitmap3 != null) {
        }
        if (bitmapI == null) {
        }
        if (bitmapI != null) {
        }
        VideoEditGateContext videoEditGateContext42 = videoEditGateContext2;
        yr6.a.d("VideoEditSessionHelper", "bindVideoTemplate widgetId=" + templateImageItemA2.getWidgetId() + " sourceUri=" + templateImageItemA2.getSourceUri() + " mask=" + templateImageItemA2.getVideoMaskUri() + " fused=" + templateImageItemA2.getVideoFusedUri() + " stroke=" + templateImageItemA2.getStrokeParams().getEnabled() + " dof=" + templateImageItemA2.getDofEnabled() + " bgFromCover=" + (bitmap3 != null) + " loadFrame=" + z32 + " previewFrame=" + (bitmapI == null ? bitmapI.getWidth() : 0) + "x" + (bitmapI != null ? bitmapI.getHeight() : 0));
        return new VideoBindResult(templateImageItemA2, g3nVar.l(templateImageItemA2, videoEditGateContext42.getEngineTemplate(), videoEditGateContext42.getSelectedFrame()), bitmapI);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x01c5 A[PHI: r1
  0x01c5: PHI (r1v32 java.lang.String) = (r1v4 java.lang.String), (r1v33 java.lang.String) binds: [B:28:0x01d2, B:22:0x01c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01c8  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TemplateImageItem d(@NotNull Context context, @NotNull VideoEditGateContext gate, @NotNull TemplateImageItem template, boolean dofEnabled, @Nullable String fgExportPath, @Nullable String bgExportPath, @Nullable ic4 cropRegion, @Nullable String outputDirPath, int previewViewWidth, int previewViewHeight, int exportWidth, int exportHeight, boolean relocateTrimToOutputDir) {
        String str;
        String str2;
        TemplateImageItem templateImageItemCopy$default;
        String strA;
        TemplateImageItem templateImageItemC;
        String bgShadeMask;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(template, "template");
        boolean zH = g3n.a.h(dofEnabled, template, gate.getEngineTemplate(), gate.getSelectedFrame());
        Integer numValueOf = Integer.valueOf(template.getWidthPx());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : previewViewWidth;
        Integer numValueOf2 = Integer.valueOf(template.getHeightPx());
        if (numValueOf2.intValue() <= 0) {
            numValueOf2 = null;
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : previewViewHeight;
        String strK = k(context, template, outputDirPath);
        TemplateImageItem templateImageItemCopy$default2 = TemplateImageItem.copy$default(template, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, zH, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, template.getStrokeParams(), null, null, null, null, null, -268435459, -268435457, 3, null);
        TemplateImageItem templateImageItemK = TemplateImageSaveRebaker.a.k(templateImageItemCopy$default2, new TemplateDepthExportPaths(fgExportPath, bgExportPath, null, 4, null), outputDirPath, RangesKt.coerceAtLeast(iIntValue, 1), RangesKt.coerceAtLeast(iIntValue2, 1), TemplateImageSaveRebaker.StaticSlotEditorMeta.b(TemplateImageSaveRebaker.StaticSlotEditorMeta.INSTANCE.a(templateImageItemCopy$default2), zH, false, strK, cropRegion, previewViewWidth, previewViewHeight, null, null, null, null, 962, null), false);
        String bgShadeMask2 = templateImageItemK.getBgShadeMask();
        if (bgShadeMask2 == null) {
            bgShadeMask2 = gate.getFallbackBgShadeMaskPath();
            str = (bgShadeMask2 == null || StringsKt.isBlank(bgShadeMask2)) ? null : bgShadeMask2;
        } else {
            if (StringsKt.isBlank(bgShadeMask2)) {
                bgShadeMask2 = null;
            }
            if (bgShadeMask2 == null) {
            }
        }
        if (str == null || !((bgShadeMask = templateImageItemK.getBgShadeMask()) == null || StringsKt.isBlank(bgShadeMask))) {
            str2 = str;
            templateImageItemCopy$default = templateImageItemK;
        } else {
            templateImageItemCopy$default = TemplateImageItem.copy$default(templateImageItemK, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, str, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -1025, 3, null);
            str2 = str;
        }
        String str3 = (gate.getIsMultiTemplate() || ((strA = gom.a.a(templateImageItemCopy$default, outputDirPath, gate.getTemplateRootDirPath())) == null && ((strA = templateImageItemK.getBgPath()) == null || a.h(strA)))) ? null : strA;
        if (!gate.getIsMultiTemplate() && ((str3 == null || StringsKt.isBlank(str3)) && str2 != null && !StringsKt.isBlank(str2))) {
            yr6.a.f("VideoEditSessionHelper", "buildResultTemplateForVideo skip, missing bgPath shade=true");
            return null;
        }
        String strL = l(templateImageItemCopy$default2);
        Integer numValueOf3 = Integer.valueOf(previewViewWidth);
        if (numValueOf3.intValue() <= 0) {
            numValueOf3 = null;
        }
        int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : templateImageItemK.getContentViewWidth();
        Integer numValueOf4 = Integer.valueOf(previewViewHeight);
        Integer num = numValueOf4.intValue() > 0 ? numValueOf4 : null;
        int iIntValue4 = num != null ? num.intValue() : templateImageItemK.getContentViewHeight();
        if (cropRegion == null || iIntValue3 <= 0 || iIntValue4 <= 0) {
            yr6.a.f("VideoEditSessionHelper", "buildResultTemplateForVideo content* skip widgetId=" + template.getWidgetId() + " crop=" + cropRegion + " view=" + iIntValue3 + "x" + iIntValue4);
            templateImageItemC = templateImageItemK;
        } else {
            templateImageItemC = wgo.a.c(context, TemplateImageItem.copy$default(templateImageItemK, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, strL, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -524289, 3, null), cropRegion, iIntValue3, iIntValue4, zH);
        }
        String strJ = relocateTrimToOutputDir ? j(templateImageItemK.getSourceUri(), outputDirPath, template.getWidgetId()) : templateImageItemK.getSourceUri();
        String bgShadeMask3 = (gate.getIsMultiTemplate() || str2 == null) ? templateImageItemK.getBgShadeMask() : str2;
        String videoMaskUri = templateImageItemCopy$default2.getVideoMaskUri();
        String videoStrokeMaskUri = templateImageItemCopy$default2.getVideoStrokeMaskUri();
        String videoFusionModeName = templateImageItemCopy$default2.getVideoFusionModeName();
        boolean z = templateImageItemK.getBehindTime() || gate.getIsMultiTemplate();
        float contentScale = templateImageItemC.getContentScale();
        float contentTranslateX = templateImageItemC.getContentTranslateX();
        float contentTranslateY = templateImageItemC.getContentTranslateY();
        int contentViewWidth = templateImageItemC.getContentViewWidth();
        int contentViewHeight = templateImageItemC.getContentViewHeight();
        float textureWindowVisibleW = templateImageItemC.getTextureWindowVisibleW();
        float textureWindowVisibleH = templateImageItemC.getTextureWindowVisibleH();
        float textureWindowPanX = templateImageItemC.getTextureWindowPanX();
        float textureWindowPanY = templateImageItemC.getTextureWindowPanY();
        return rtm.d(TemplateImageItem.copy$default(templateImageItemC, str3, null, null, null, null, null, null, null, null, templateImageItemK.getBgMask(), templateImageItemK.getFgMask(), templateImageItemK.getVideoFgMask(), null, zH ? FrontBgStatus.SUPPORT_AND_DEFAULT_USE : templateImageItemK.getFgStatus(), 0, 0, 0, 0, null, null, null, null, strJ, null, false, null, null, false, zH, false, z, null, false, false, false, contentScale, contentTranslateX, contentTranslateY, contentViewWidth, contentViewHeight, null, null, bgShadeMask3, false, null, null, 0L, null, null, videoMaskUri, videoStrokeMaskUri, strL, videoFusionModeName, textureWindowVisibleW, textureWindowVisibleH, textureWindowPanX, textureWindowPanY, null, false, false, templateImageItemCopy$default2.getStrokeParams(), null, templateImageItemCopy$default2.getStrokeCoverImagePath(), templateImageItemCopy$default2.getStrokeBlackSourceVideoPath(), null, null, -1346383364, 771881731, 3, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(@NotNull Context context, @NotNull VideoEditGateContext videoEditGateContext, @NotNull TemplateImageItem templateImageItem, @Nullable Bitmap bitmap, boolean z, @NotNull Continuation<? super DetectResult> continuation) {
        VideoEditSessionHelper$detectVideoTemplate$1 videoEditSessionHelper$detectVideoTemplate$1;
        VideoEditSessionHelper videoEditSessionHelper;
        if (continuation instanceof VideoEditSessionHelper$detectVideoTemplate$1) {
            videoEditSessionHelper$detectVideoTemplate$1 = (VideoEditSessionHelper$detectVideoTemplate$1) continuation;
            int i = videoEditSessionHelper$detectVideoTemplate$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoEditSessionHelper$detectVideoTemplate$1.label = i - Integer.MIN_VALUE;
                videoEditSessionHelper = this;
            } else {
                videoEditSessionHelper = this;
                videoEditSessionHelper$detectVideoTemplate$1 = new VideoEditSessionHelper$detectVideoTemplate$1(videoEditSessionHelper, continuation);
            }
        }
        VideoEditSessionHelper$detectVideoTemplate$1 videoEditSessionHelper$detectVideoTemplate$12 = videoEditSessionHelper$detectVideoTemplate$1;
        Object objB = videoEditSessionHelper$detectVideoTemplate$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoEditSessionHelper$detectVideoTemplate$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objB);
            videoEditSessionHelper$detectVideoTemplate$12.L$0 = SpillingKt.nullOutSpilledVariable(context);
            videoEditSessionHelper$detectVideoTemplate$12.L$1 = SpillingKt.nullOutSpilledVariable(videoEditGateContext);
            videoEditSessionHelper$detectVideoTemplate$12.L$2 = SpillingKt.nullOutSpilledVariable(templateImageItem);
            videoEditSessionHelper$detectVideoTemplate$12.L$3 = SpillingKt.nullOutSpilledVariable(bitmap);
            videoEditSessionHelper$detectVideoTemplate$12.Z$0 = z;
            videoEditSessionHelper$detectVideoTemplate$12.label = 1;
            objB = videoEditSessionHelper.b(context, videoEditGateContext, templateImageItem, bitmap, z, videoEditSessionHelper$detectVideoTemplate$12);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objB);
        }
        VideoBindResult videoBindResult = (VideoBindResult) objB;
        return new DetectResult(Boxing.boxBoolean(videoBindResult.getSupportsDof()), Boxing.boxBoolean(false), Boxing.boxBoolean(false), videoBindResult.getTemplateItem(), null, null, null, 0, 0, null, null, null, 4080, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004a A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:4:0x0012, B:6:0x0018, B:12:0x002b, B:17:0x003a, B:19:0x0040, B:25:0x0053, B:27:0x005a, B:24:0x004a, B:15:0x0032, B:26:0x0057), top: B:43:0x0012, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0082  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap g(@NotNull Context context, @NotNull Uri uri) {
        Object objM4889constructorimpl;
        MediaMetadataRetriever mediaMetadataRetriever;
        String lowerCase;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Result.Companion companion = Result.INSTANCE;
            mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                String scheme = uri.getScheme();
                if (scheme != null) {
                    lowerCase = scheme.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = null;
                }
                if (lowerCase == null) {
                    lowerCase = "";
                }
            } finally {
            }
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (lowerCase.length() == 0 || Intrinsics.areEqual(lowerCase, "file")) {
            String path = uri.getPath();
            if (path == null) {
                path = uri.toString();
                Intrinsics.checkNotNullExpressionValue(path, "toString(...)");
                mediaMetadataRetriever.setDataSource(path);
            } else {
                if (StringsKt.isBlank(path)) {
                    path = null;
                }
                if (path == null) {
                }
                mediaMetadataRetriever.setDataSource(path);
            }
            return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
        }
        mediaMetadataRetriever.setDataSource(context, uri);
        Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 3);
        AutoCloseableKt.closeFinally(mediaMetadataRetriever, null);
        objM4889constructorimpl = Result.m4889constructorimpl(frameAtTime);
        return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
    }

    public final boolean h(String path) {
        return StringsKt.contains$default((CharSequence) path, (CharSequence) "/fg_", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) path, (CharSequence) "template_fg", false, 2, (Object) null);
    }

    @Nullable
    public final Bitmap i(@NotNull Context context, @NotNull TemplateImageItem template, @Nullable String saveDirPath) {
        Uri uri;
        Bitmap bitmapB;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(template, "template");
        String widgetId = template.getWidgetId();
        if (widgetId == null) {
            widgetId = template.getSourceUri();
        }
        if (widgetId != null && !StringsKt.isBlank(widgetId) && saveDirPath != null) {
            if (StringsKt.isBlank(saveDirPath)) {
                saveDirPath = null;
            }
            if (saveDirPath != null) {
                File file = new File(saveDirPath, "video_first_frame_" + widgetId + ".png");
                if (file.isFile() && (bitmapB = ln1.b(file.getAbsolutePath())) != null) {
                    return bitmapB;
                }
            }
        }
        String sourceUri = template.getSourceUri();
        if (sourceUri != null) {
            if (StringsKt.isBlank(sourceUri)) {
                sourceUri = null;
            }
            if (sourceUri != null && (uri = Uri.parse(sourceUri)) != null) {
                return g(context, uri);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cf A[PHI: r8
  0x00cf: PHI (r8v13 java.lang.String) = (r8v34 java.lang.String), (r8v35 java.lang.String) binds: [B:61:0x00cd, B:70:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String j(String videoUri, String outputDirPath, String widgetId) {
        String strM4889constructorimpl;
        File file = null;
        if (outputDirPath != null) {
            if (StringsKt.isBlank(outputDirPath)) {
                outputDirPath = null;
            }
            if (outputDirPath != null) {
                if (widgetId == null) {
                    widgetId = "idx_no";
                } else {
                    if (StringsKt.isBlank(widgetId)) {
                        widgetId = null;
                    }
                    if (widgetId == null) {
                    }
                }
                File file2 = new File(outputDirPath, VideoEditDraftIo.a.l(widgetId));
                File fileM = m(videoUri, outputDirPath, widgetId);
                if (fileM == null) {
                    if (file2.isFile() && file2.length() > 0) {
                        return file2.getAbsolutePath();
                    }
                    if (videoUri == null || StringsKt.isBlank(videoUri)) {
                        return null;
                    }
                    return videoUri;
                }
                if (Intrinsics.areEqual(fileM.getCanonicalPath(), file2.getCanonicalPath()) && fileM.isFile() && fileM.length() > 0) {
                    return file2.getAbsolutePath();
                }
                if (file2.isFile() && file2.length() > 0 && file2.lastModified() >= fileM.lastModified()) {
                    return file2.getAbsolutePath();
                }
                try {
                    Result.Companion companion = Result.INSTANCE;
                    File parentFile = file2.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    FilesKt.copyTo$default(fileM, file2, true, 0, 4, null);
                    strM4889constructorimpl = Result.m4889constructorimpl((!file2.isFile() || file2.length() <= 0) ? fileM.getAbsolutePath() : file2.getAbsolutePath());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    strM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(strM4889constructorimpl);
                String str = strM4889constructorimpl;
                if (thM4892exceptionOrNullimpl == null) {
                    videoUri = str;
                } else {
                    yr6.a.f("VideoEditSessionHelper", "normalizePersistedVideoUri copy failed " + thM4892exceptionOrNullimpl.getMessage());
                    if (fileM.isFile() && fileM.length() > 0) {
                        file = fileM;
                    }
                    if (file != null) {
                        String absolutePath = file.getAbsolutePath();
                        str = absolutePath;
                        if (absolutePath != null) {
                        }
                    }
                }
                return videoUri;
            }
        }
        if (videoUri == null || StringsKt.isBlank(videoUri)) {
            return null;
        }
        return videoUri;
    }

    public final String k(Context context, TemplateImageItem template, String slotDirPath) {
        return g0n.g(g0n.a, context, template, slotDirPath, null, null, null, null, template.getBgColor(), 112, null);
    }

    public final String l(TemplateImageItem template) {
        String videoFusedUri = template.getVideoFusedUri();
        if (videoFusedUri != null) {
            if (StringsKt.isBlank(videoFusedUri)) {
                videoFusedUri = null;
            }
            if (videoFusedUri != null && k3n.a.a(videoFusedUri)) {
                return new File(videoFusedUri).getAbsolutePath();
            }
        }
        return null;
    }

    public final File m(String videoUri, String slotImgDir, String slotKey) {
        Object objM4889constructorimpl;
        File file = new File(slotImgDir);
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        Object obj = null;
        if (videoUri != null) {
            if (StringsKt.isBlank(videoUri)) {
                videoUri = null;
            }
            if (videoUri != null) {
                if (StringsKt.startsWith$default(videoUri, "file://", false, 2, (Object) null)) {
                    videoUri = Uri.parse(videoUri).getPath();
                }
                if (videoUri != null && !StringsKt.isBlank(videoUri)) {
                    listCreateListBuilder.add(new File(videoUri));
                }
            }
        }
        String strL = VideoEditDraftIo.a.l(slotKey);
        listCreateListBuilder.add(new File(new File(file, "edit"), strL));
        listCreateListBuilder.add(new File(file, strL));
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.startsWith$default(name, "template_trim_", false, 2, (Object) null)) {
                        String name2 = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (StringsKt.endsWith(name2, ".mp4", true)) {
                            arrayList.add(file2);
                        }
                    }
                }
            }
            List listSortedWith = CollectionsKt.sortedWith(arrayList, new b());
            if (listSortedWith != null) {
                Iterator it = listSortedWith.iterator();
                while (it.hasNext()) {
                    listCreateListBuilder.add((File) it.next());
                }
            }
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listBuild) {
            File file3 = (File) obj2;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(file3.getCanonicalPath());
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            String absolutePath = file3.getAbsolutePath();
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                objM4889constructorimpl = absolutePath;
            }
            if (hashSet.add((String) objM4889constructorimpl)) {
                arrayList2.add(obj2);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            File file4 = (File) next;
            if (file4.isFile() && file4.length() > 0) {
                obj = next;
                break;
            }
        }
        return (File) obj;
    }

    public final Object n(TemplateVideoMattingCache templateVideoMattingCache, String str, Continuation<? super String> continuation) {
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNull(uri);
        return templateVideoMattingCache.e(uri, continuation);
    }
}
