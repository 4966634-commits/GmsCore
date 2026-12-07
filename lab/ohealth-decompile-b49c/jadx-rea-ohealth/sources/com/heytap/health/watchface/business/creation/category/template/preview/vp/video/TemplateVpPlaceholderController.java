package com.heytap.health.watchface.business.creation.category.template.preview.vp.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watch.watchface.business.view.WfPreviewImageView;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderComposer;
import com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderController;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.TemplateStickerLayer;
import com.oplus.aiunit.vision.hnp;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u0000 )2\u00020\u0001:\u0003/2-B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u000f*\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u000f*\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\"\u0010\u0011J%\u0010#\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b#\u0010\u0011J(\u0010$\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0086@¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u000f¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u000f¢\u0006\u0004\b(\u0010'J\r\u0010)\u001a\u00020\u000f¢\u0006\u0004\b)\u0010'J\r\u0010*\u001a\u00020\u0012¢\u0006\u0004\b*\u0010\u0014J%\u0010+\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001c\u00104\u001a\n 1*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR \u0010H\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010K\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010JR\u0016\u0010P\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010CR\u0016\u0010T\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010O¨\u0006U"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController;", "", "Landroid/content/Context;", "context", "Lcom/heytap/health/watch/watchface/business/view/WfPreviewImageView;", "placeholderView", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Landroid/content/Context;Lcom/heytap/health/watch/watchface/business/view/WfPreviewImageView;Lkotlinx/coroutines/CoroutineScope;)V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "", "hostWidth", "hostHeight", "", "z", "(Lcom/oplus/aiunit/vision/azm;II)V", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Z", "t", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$b;", "entry", "y", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$b;)Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$b;", "B", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$b;)Z", "Landroid/graphics/Bitmap;", "x", "(Landroid/graphics/Bitmap;)V", "v", "D", "(Lcom/oplus/aiunit/vision/azm;)Z", "C", "q", "o", "(Lcom/oplus/aiunit/vision/azm;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "()V", TtmlNode.TAG_P, "n", CmcdData.STREAMING_FORMAT_SS, "r", "(Lcom/oplus/aiunit/vision/azm;II)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watch/watchface/business/view/WfPreviewImageView;", "b", "Lkotlinx/coroutines/CoroutineScope;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "appContext", "Landroid/os/Handler;", "d", "Landroid/os/Handler;", "mainHandler", "", "e", "J", "generation", "Lkotlinx/coroutines/Job;", "f", "Lkotlinx/coroutines/Job;", "composeJob", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$c;", "g", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$c;", "pendingKey", "Lkotlinx/coroutines/CompletableDeferred;", CmcdData.STREAMING_FORMAT_HLS, "Lkotlinx/coroutines/CompletableDeferred;", "pendingReady", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$b;", "cachedEntry", "j", "displayedEntry", "k", "Z", "placeholderDrawableMounted", CmcdData.STREAM_TYPE_LIVE, "desiredKey", CmcdData.OBJECT_TYPE_MANIFEST, "holding", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateVpPlaceholderController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpPlaceholderController.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,391:1\n1761#2,3:392\n1#3:395\n*S KotlinDebug\n*F\n+ 1 TemplateVpPlaceholderController.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController\n*L\n51#1:392,3\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateVpPlaceholderController {
    public static final int o = 8;

    @NotNull
    public static final Bitmap p;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final WfPreviewImageView placeholderView;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: c, reason: from kotlin metadata */
    public final Context appContext;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler;

    /* renamed from: e, reason: from kotlin metadata */
    public long generation;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Job composeJob;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public PlaceholderKey pendingKey;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public CompletableDeferred<Entry> pendingReady;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public Entry cachedEntry;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Entry displayedEntry;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean placeholderDrawableMounted;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public PlaceholderKey desiredKey;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean holding;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$b;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$c;", "key", "Landroid/graphics/Bitmap;", "bitmap", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$c;Landroid/graphics/Bitmap;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$c;", "b", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$c;", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderController$b, reason: from toString */
    public static final /* data */ class Entry {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PlaceholderKey key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bitmap bitmap;

        public Entry(@NotNull PlaceholderKey key, @NotNull Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.key = key;
            this.bitmap = bitmap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PlaceholderKey getKey() {
            return this.key;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.key, entry.key) && Intrinsics.areEqual(this.bitmap, entry.bitmap);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.bitmap.hashCode();
        }

        @NotNull
        public String toString() {
            return "Entry(key=" + this.key + ", bitmap=" + this.bitmap + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0012B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$c;", "", "", "pageId", "", "hostWidth", "hostHeight", "contentSignature", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "I", "d", "getContentSignature", "e", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderController$c, reason: from toString */
    public static final /* data */ class PlaceholderKey {

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int hostWidth;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int hostHeight;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String contentSignature;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$c$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "", "hostWidth", "hostHeight", "Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$c;", "b", "(Lcom/oplus/aiunit/vision/azm;II)Lcom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$c;", "", "path", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTemplateVpPlaceholderController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateVpPlaceholderController.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$PlaceholderKey$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,391:1\n1869#2,2:392\n*S KotlinDebug\n*F\n+ 1 TemplateVpPlaceholderController.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/vp/video/TemplateVpPlaceholderController$PlaceholderKey$Companion\n*L\n343#1:392,2\n*E\n"})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpPlaceholderController$c$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final String a(String path) {
                if (path == null || StringsKt.isBlank(path) || StringsKt.startsWith$default(path, "content:", false, 2, (Object) null)) {
                    return path == null ? "" : path;
                }
                File file = new File(path);
                return path + "@" + file.length() + ":" + file.lastModified();
            }

            @NotNull
            public final PlaceholderKey b(@NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight) {
                int generationId;
                Bitmap bitmap;
                Bitmap timeBgBp;
                Bitmap timeBp;
                Intrinsics.checkNotNullParameter(frame, "frame");
                String pageId = frame.getPageId();
                StringBuilder sb = new StringBuilder();
                sb.append(frame.getImagesRevision());
                sb.append('|');
                sb.append(frame.getScreenWidth());
                sb.append('x');
                sb.append(frame.getScreenHeight());
                Iterator<T> it = frame.e().iterator();
                while (true) {
                    generationId = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    TemplateImageItem templateImageItem = (TemplateImageItem) it.next();
                    sb.append('|');
                    sb.append(templateImageItem.getWidgetId());
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(templateImageItem.getEditVersion());
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(templateImageItem.getVideoContentKey());
                    sb.append(AbstractJsonLexerKt.COLON);
                    Companion companion = PlaceholderKey.INSTANCE;
                    sb.append(companion.a(templateImageItem.getCover()));
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(companion.a(templateImageItem.getSourceUri()));
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(companion.a(templateImageItem.getBgPath()));
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(companion.a(templateImageItem.getBorderPath()));
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(templateImageItem.getTextureWindowVisibleW());
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(templateImageItem.getTextureWindowVisibleH());
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(templateImageItem.getTextureWindowPanX());
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(templateImageItem.getTextureWindowPanY());
                    sb.append(AbstractJsonLexerKt.COLON);
                    Bitmap bgMask = templateImageItem.getBgMask();
                    sb.append(bgMask != null ? bgMask.getGenerationId() : 0);
                    sb.append(AbstractJsonLexerKt.COLON);
                    Bitmap videoFgMask = templateImageItem.getVideoFgMask();
                    sb.append(videoFgMask != null ? videoFgMask.getGenerationId() : 0);
                    sb.append(AbstractJsonLexerKt.COLON);
                    Bitmap border = templateImageItem.getBorder();
                    sb.append(border != null ? border.getGenerationId() : 0);
                    sb.append(":dof=");
                    sb.append(templateImageItem.getDofEnabled());
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(companion.a(templateImageItem.getDofBitmapPath()));
                    sb.append(AbstractJsonLexerKt.COLON);
                    Bitmap dofBitmap = templateImageItem.getDofBitmap();
                    if (dofBitmap != null) {
                        generationId = dofBitmap.getGenerationId();
                    }
                    sb.append(generationId);
                    sb.append(":stroke=");
                    sb.append(templateImageItem.getStrokeParams().getEnabled());
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(templateImageItem.getStrokeParams().getColor());
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(companion.a(templateImageItem.getStrokeCoverImagePath()));
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(companion.a(templateImageItem.getBorderDofBitmapPath()));
                }
                sb.append("|time=");
                sb.append(frame.getTime());
                sb.append(AbstractJsonLexerKt.COLON);
                TemplateTimeState time = frame.getTime();
                sb.append((time == null || (timeBp = time.getTimeBp()) == null) ? 0 : timeBp.getGenerationId());
                sb.append(AbstractJsonLexerKt.COLON);
                TemplateTimeState time2 = frame.getTime();
                sb.append((time2 == null || (timeBgBp = time2.getTimeBgBp()) == null) ? 0 : timeBgBp.getGenerationId());
                sb.append("|top=");
                sb.append(frame.m());
                sb.append("|sticker=");
                TemplateStickerLayer sticker = frame.getSticker();
                sb.append(sticker != null ? sticker.b() : null);
                sb.append(AbstractJsonLexerKt.COLON);
                TemplateStickerLayer sticker2 = frame.getSticker();
                if (sticker2 != null && (bitmap = sticker2.getBitmap()) != null) {
                    generationId = bitmap.getGenerationId();
                }
                sb.append(generationId);
                Unit unit = Unit.INSTANCE;
                return new PlaceholderKey(pageId, hostWidth, hostHeight, sb.toString());
            }

            public Companion() {
            }
        }

        public PlaceholderKey(@NotNull String pageId, int i, int i2, @NotNull String contentSignature) {
            Intrinsics.checkNotNullParameter(pageId, "pageId");
            Intrinsics.checkNotNullParameter(contentSignature, "contentSignature");
            this.pageId = pageId;
            this.hostWidth = i;
            this.hostHeight = i2;
            this.contentSignature = contentSignature;
        }

        /* renamed from: a, reason: from getter */
        public final int getHostHeight() {
            return this.hostHeight;
        }

        /* renamed from: b, reason: from getter */
        public final int getHostWidth() {
            return this.hostWidth;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPageId() {
            return this.pageId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaceholderKey)) {
                return false;
            }
            PlaceholderKey placeholderKey = (PlaceholderKey) other;
            return Intrinsics.areEqual(this.pageId, placeholderKey.pageId) && this.hostWidth == placeholderKey.hostWidth && this.hostHeight == placeholderKey.hostHeight && Intrinsics.areEqual(this.contentSignature, placeholderKey.contentSignature);
        }

        public int hashCode() {
            return (((((this.pageId.hashCode() * 31) + Integer.hashCode(this.hostWidth)) * 31) + Integer.hashCode(this.hostHeight)) * 31) + this.contentSignature.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlaceholderKey(pageId=" + this.pageId + ", hostWidth=" + this.hostWidth + ", hostHeight=" + this.hostHeight + ", contentSignature=" + this.contentSignature + ")";
        }
    }

    static {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.eraseColor(0);
        p = bitmapCreateBitmap;
    }

    public TemplateVpPlaceholderController(@NotNull Context context, @NotNull WfPreviewImageView placeholderView, @NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(placeholderView, "placeholderView");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.placeholderView = placeholderView;
        this.scope = scope;
        this.appContext = context.getApplicationContext();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    public static final void w(TemplateVpPlaceholderController templateVpPlaceholderController, Bitmap bitmap) {
        Entry entry = templateVpPlaceholderController.cachedEntry;
        if ((entry != null ? entry.getBitmap() : null) != bitmap) {
            Entry entry2 = templateVpPlaceholderController.displayedEntry;
            if ((entry2 != null ? entry2.getBitmap() : null) != bitmap) {
                templateVpPlaceholderController.x(bitmap);
            }
        }
    }

    public final boolean A() {
        Entry entry;
        PlaceholderKey placeholderKey = this.desiredKey;
        if (placeholderKey != null && (entry = this.cachedEntry) != null) {
            if (!Intrinsics.areEqual(entry.getKey(), placeholderKey) || entry.getBitmap().isRecycled()) {
                entry = null;
            }
            if (entry != null) {
                return B(entry);
            }
        }
        return false;
    }

    public final boolean B(Entry entry) {
        if (!this.holding || !Intrinsics.areEqual(this.desiredKey, entry.getKey()) || entry.getBitmap().isRecycled()) {
            return false;
        }
        this.placeholderView.setImageBitmap(entry.getBitmap());
        this.placeholderView.setVisibility(0);
        this.displayedEntry = entry;
        this.placeholderDrawableMounted = true;
        hnp.a("TemplateVpPlaceholder", "vp_preview placeholder shown page=" + entry.getKey().getPageId() + " host=" + entry.getKey().getHostWidth() + "x" + entry.getKey().getHostHeight());
        return true;
    }

    public final void C(@NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (!D(frame) || hostWidth <= 0 || hostHeight <= 0) {
            return;
        }
        z(frame, hostWidth, hostHeight);
    }

    public final boolean D(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        List<TemplateImageItem> listE = frame.e();
        if ((listE instanceof Collection) && listE.isEmpty()) {
            return false;
        }
        Iterator<T> it = listE.iterator();
        while (it.hasNext()) {
            if (((TemplateImageItem) it.next()).isVideoSlot()) {
                return true;
            }
        }
        return false;
    }

    public final void n() {
        this.placeholderView.setImageBitmap(p);
        this.placeholderView.setVisibility(0);
    }

    @Nullable
    public final Object o(@NotNull TemplatePreviewFrame templatePreviewFrame, int i, int i2, @NotNull Continuation<? super Boolean> continuation) {
        return (!D(templatePreviewFrame) || i <= 0 || i2 <= 0) ? Boxing.boxBoolean(false) : BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new TemplateVpPlaceholderController$awaitAndShow$2(this, templatePreviewFrame, i, i2, null), continuation);
    }

    public final void p() {
        this.generation++;
        this.holding = false;
        this.desiredKey = null;
        this.pendingKey = null;
        CompletableDeferred<Entry> completableDeferred = this.pendingReady;
        if (completableDeferred != null) {
            completableDeferred.complete(null);
        }
        this.pendingReady = null;
        Job job = this.composeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.composeJob = null;
        if (this.placeholderDrawableMounted) {
            n();
        }
        this.displayedEntry = null;
        this.placeholderDrawableMounted = false;
        Entry entry = this.cachedEntry;
        Bitmap bitmap = entry != null ? entry.getBitmap() : null;
        this.cachedEntry = null;
        if (bitmap != null) {
            v(bitmap);
        }
    }

    public final void q(@NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (!D(frame)) {
            throw new IllegalStateException(("unsupported placeholder frame page=" + frame.getPageId()).toString());
        }
        if (hostWidth > 0 && hostHeight > 0) {
            this.holding = true;
            this.desiredKey = PlaceholderKey.INSTANCE.b(frame, hostWidth, hostHeight);
            if (A()) {
                return;
            }
            t(frame, hostWidth, hostHeight);
            return;
        }
        throw new IllegalStateException(("cover holding requires sized host page=" + frame.getPageId() + " host=" + hostWidth + "x" + hostHeight).toString());
    }

    public final boolean r(@NotNull TemplatePreviewFrame frame, int hostWidth, int hostHeight) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        return this.holding && Intrinsics.areEqual(this.desiredKey, PlaceholderKey.INSTANCE.b(frame, hostWidth, hostHeight));
    }

    public final boolean s() {
        Bitmap bitmap;
        Entry entry = this.displayedEntry;
        return (entry == null || (bitmap = entry.getBitmap()) == null || bitmap.isRecycled()) ? false : true;
    }

    public final void t(TemplatePreviewFrame frame, int hostWidth, int hostHeight) {
        Bitmap bitmap;
        this.generation++;
        CompletableDeferred<Entry> completableDeferred = this.pendingReady;
        if (completableDeferred != null) {
            completableDeferred.complete(null);
        }
        this.pendingReady = null;
        this.pendingKey = null;
        Job job = this.composeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.composeJob = null;
        TemplateVpPlaceholderComposer.b bVar = (TemplateVpPlaceholderComposer.b) BuildersKt__BuildersKt.runBlocking$default(null, new TemplateVpPlaceholderController$mountCoverNow$result$1(this, frame, hostWidth, hostHeight, null), 1, null);
        if (bVar instanceof TemplateVpPlaceholderComposer.b.Success) {
            Entry entry = new Entry(PlaceholderKey.INSTANCE.b(frame, hostWidth, hostHeight), ((TemplateVpPlaceholderComposer.b.Success) bVar).getBitmap());
            Entry entryY = y(entry);
            B(entry);
            if (entryY == null || (bitmap = entryY.getBitmap()) == null) {
                return;
            }
            v(bitmap);
            return;
        }
        if (!(bVar instanceof TemplateVpPlaceholderComposer.b.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        n();
        TemplateVpPlaceholderComposer.b.Failure aVar = (TemplateVpPlaceholderComposer.b.Failure) bVar;
        String strB = aVar.getReason();
        Throwable thA = aVar.getCause();
        hnp.b("TemplateVpPlaceholder", strB + ", cause=" + (thA != null ? thA.getMessage() : null));
    }

    public final void u() {
        this.holding = false;
        this.desiredKey = null;
        this.displayedEntry = null;
        this.placeholderDrawableMounted = false;
        n();
        hnp.a("TemplateVpPlaceholder", "vp_preview placeholder clear presented");
    }

    public final void v(final Bitmap bitmap) {
        this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.j4n
            @Override // java.lang.Runnable
            public final void run() {
                TemplateVpPlaceholderController.w(this.i, bitmap);
            }
        });
    }

    public final void x(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    public final Entry y(Entry entry) {
        Entry entry2 = this.cachedEntry;
        this.cachedEntry = entry;
        if (entry2 == null || entry2.getBitmap() == entry.getBitmap()) {
            return null;
        }
        return entry2;
    }

    public final void z(TemplatePreviewFrame frame, int hostWidth, int hostHeight) {
        Entry entry;
        PlaceholderKey placeholderKeyB = PlaceholderKey.INSTANCE.b(frame, hostWidth, hostHeight);
        Entry entry2 = this.cachedEntry;
        if (Intrinsics.areEqual(entry2 != null ? entry2.getKey() : null, placeholderKeyB) || Intrinsics.areEqual(this.pendingKey, placeholderKeyB)) {
            if (this.holding && Intrinsics.areEqual(this.desiredKey, placeholderKeyB) && (entry = this.cachedEntry) != null) {
                Entry entry3 = Intrinsics.areEqual(entry.getKey(), placeholderKeyB) ? entry : null;
                if (entry3 != null) {
                    B(entry3);
                    return;
                }
                return;
            }
            return;
        }
        long j = this.generation + 1;
        this.generation = j;
        CompletableDeferred<Entry> completableDeferred = this.pendingReady;
        if (completableDeferred != null) {
            completableDeferred.complete(null);
        }
        Job job = this.composeJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        CompletableDeferred<Entry> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        this.pendingReady = completableDeferredCompletableDeferred$default;
        this.pendingKey = placeholderKeyB;
        this.composeJob = BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getDefault(), null, new TemplateVpPlaceholderController$request$3(this, frame, hostWidth, hostHeight, completableDeferredCompletableDeferred$default, j, placeholderKeyB, null), 2, null);
        hnp.a("TemplateVpPlaceholder", "vp_preview placeholder request page=" + placeholderKeyB.getPageId() + " host=" + placeholderKeyB.getHostWidth() + "x" + placeholderKeyB.getHostHeight() + " gen=" + j);
    }
}
