package com.heytap.health.watchface.business.creation.category.template.preview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.collection.LruCache;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewBlurBackground;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.izm;
import com.oplus.aiunit.vision.yym;
import java.io.File;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\b\u0006*\u0001D\b\u0007\u0018\u0000 H2\u00020\u0001:\u0003/62B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ2\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001c\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\"\u0010#J'\u0010'\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00152\u0006\u0010&\u001a\u00020%H\u0003¢\u0006\u0004\b'\u0010(J'\u0010)\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00152\u0006\u0010&\u001a\u00020%H\u0003¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\bH\u0003¢\u0006\u0004\b*\u0010\fJ#\u0010-\u001a\u00020\b2\b\u0010+\u001a\u0004\u0018\u00010\u00152\b\u0010,\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u0018\u0010C\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006I"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground;", "", "Landroid/view/View;", TypedValues.AttributesType.S_TARGET, "<init>", "(Landroid/view/View;)V", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "", "t", "(Lcom/oplus/aiunit/vision/azm;)V", "q", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$a;", "key", "", "targetAspect", "", "generation", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$a;FJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "pageId", "", "attempt", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;FI)Landroid/graphics/Bitmap;", "src", "n", "(Landroid/graphics/Bitmap;F)Landroid/graphics/Bitmap;", "source", "k", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "blurred", "", "fromCache", "r", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$a;Landroid/graphics/Bitmap;Z)V", "j", "o", "bitmap", "keep", TtmlNode.TAG_P, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/view/View;", "Lkotlinx/coroutines/CoroutineScope;", "b", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/Job;", "c", "Lkotlinx/coroutines/Job;", "blurJob", "d", "J", "requestGeneration", "e", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$a;", "requestedKey", "f", "displayedKey", "g", "Landroid/graphics/Bitmap;", "displayedBlur", "com/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$blurCache$1", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$blurCache$1;", "blurCache", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePreviewBlurBackground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewBlurBackground.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,558:1\n1#2:559\n28#3:560\n28#3:561\n1761#4,3:562\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewBlurBackground.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground\n*L\n364#1:560\n387#1:561\n419#1:562,3\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplatePreviewBlurBackground {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int j = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View target;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Job blurJob;

    /* renamed from: d, reason: from kotlin metadata */
    public long requestGeneration;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public BlurCacheKey requestedKey;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public BlurCacheKey displayedKey;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public Bitmap displayedBlur;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final TemplatePreviewBlurBackground$blurCache$1 blurCache;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$a;", "", "", "pageId", "contentSignature", "aspectToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "getContentSignature", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewBlurBackground$a, reason: from toString */
    public static final /* data */ class BlurCacheKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String contentSignature;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String aspectToken;

        public BlurCacheKey(@NotNull String pageId, @NotNull String contentSignature, @NotNull String aspectToken) {
            Intrinsics.checkNotNullParameter(pageId, "pageId");
            Intrinsics.checkNotNullParameter(contentSignature, "contentSignature");
            Intrinsics.checkNotNullParameter(aspectToken, "aspectToken");
            this.pageId = pageId;
            this.contentSignature = contentSignature;
            this.aspectToken = aspectToken;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAspectToken() {
            return this.aspectToken;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPageId() {
            return this.pageId;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlurCacheKey)) {
                return false;
            }
            BlurCacheKey blurCacheKey = (BlurCacheKey) other;
            return Intrinsics.areEqual(this.pageId, blurCacheKey.pageId) && Intrinsics.areEqual(this.contentSignature, blurCacheKey.contentSignature) && Intrinsics.areEqual(this.aspectToken, blurCacheKey.aspectToken);
        }

        public int hashCode() {
            return (((this.pageId.hashCode() * 31) + this.contentSignature.hashCode()) * 31) + this.aspectToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "BlurCacheKey(pageId=" + this.pageId + ", contentSignature=" + this.contentSignature + ", aspectToken=" + this.aspectToken + ")";
        }
    }

    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001.B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010 \u001a\u0004\u0018\u00010\u001f2.\u0010\u001e\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001d0\u001c\"\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001dH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010%R\u0014\u0010(\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020'8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010)R\u0014\u0010,\u001a\u00020+8\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$b;", "", "<init>", "()V", "", "aspect", "", "e", "(F)Ljava/lang/String;", "Landroid/graphics/Bitmap;", "bitmap", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "f", "(Lcom/oplus/aiunit/vision/azm;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Ljava/lang/String;", "Landroid/content/Context;", "appContext", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$c;", "j", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Landroid/content/Context;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$c;", "context", "videoUri", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Bitmap;", "", "Lkotlin/Pair;", "labeledPaths", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$b$a;", "g", "([Lkotlin/Pair;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$b$a;", "TAG", "Ljava/lang/String;", "BOTTOM_GRADIENT_FRACTION", UserInfo.SEX_FEMALE, "ASPECT_EPSILON", "", "MAX_CACHE_BYTES", "I", "SOURCE_RETRY_COUNT", "", "SOURCE_RETRY_DELAY_MS", "J", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTemplatePreviewBlurBackground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePreviewBlurBackground.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,558:1\n1#2:559\n29#3:560\n29#3:561\n*S KotlinDebug\n*F\n+ 1 TemplatePreviewBlurBackground.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$Companion\n*L\n507#1:560\n526#1:561\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewBlurBackground$b, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$b$a;", "", "Landroid/graphics/Bitmap;", "bitmap", "", "label", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewBlurBackground$b$a, reason: from toString */
        public static final /* data */ class DecodedPath {

            /* renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final Bitmap bitmap;

            /* renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final String label;

            public DecodedPath(@NotNull Bitmap bitmap, @NotNull String label) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Intrinsics.checkNotNullParameter(label, "label");
                this.bitmap = bitmap;
                this.label = label;
            }

            @NotNull
            /* renamed from: a, reason: from getter */
            public final Bitmap getBitmap() {
                return this.bitmap;
            }

            @NotNull
            /* renamed from: b, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DecodedPath)) {
                    return false;
                }
                DecodedPath decodedPath = (DecodedPath) other;
                return Intrinsics.areEqual(this.bitmap, decodedPath.bitmap) && Intrinsics.areEqual(this.label, decodedPath.label);
            }

            public int hashCode() {
                return (this.bitmap.hashCode() * 31) + this.label.hashCode();
            }

            @NotNull
            public String toString() {
                return "DecodedPath(bitmap=" + this.bitmap + ", label=" + this.label + ")";
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String e(float aspect) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(Locale.US, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(aspect)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        public final String f(TemplatePreviewFrame frame, TemplateImageItem item) {
            Bitmap origin = item.getOrigin();
            String str = null;
            if (origin != null) {
                if (origin.isRecycled()) {
                    origin = null;
                }
                if (origin != null) {
                    str = System.identityHashCode(origin) + "_" + origin.getWidth() + "x" + origin.getHeight() + "_" + origin.getByteCount();
                }
            }
            String str2 = str == null ? "" : str;
            String strValueOf = String.valueOf(frame.getImagesRevision());
            String widgetId = item.getWidgetId();
            String str3 = widgetId == null ? "" : widgetId;
            String strValueOf2 = String.valueOf(item.getEditVersion());
            String strValueOf3 = String.valueOf(item.getUserImageReplaced());
            String strName = item.getMediaType().name();
            String sourceUri = item.getSourceUri();
            String str4 = sourceUri == null ? "" : sourceUri;
            String userImagePath = item.getUserImagePath();
            String str5 = userImagePath == null ? "" : userImagePath;
            String presetImagePath = item.getPresetImagePath();
            String str6 = presetImagePath == null ? "" : presetImagePath;
            String fgPath = item.getFgPath();
            String str7 = fgPath == null ? "" : fgPath;
            String bgPath = item.getBgPath();
            return CollectionsKt.joinToString$default(CollectionsKt.listOf((Object[]) new String[]{strValueOf, str3, strValueOf2, strValueOf3, strName, str4, str5, str6, str7, bgPath == null ? "" : bgPath, str2}), "\u0001", null, null, 0, null, null, 62, null);
        }

        public final DecodedPath g(Pair<String, String>... labeledPaths) {
            String string;
            Object objM4889constructorimpl;
            int length = labeledPaths.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    return null;
                }
                Pair<String, String> pair = labeledPaths[i];
                String strComponent1 = pair.component1();
                String strComponent2 = pair.component2();
                if (strComponent2 != null && (string = StringsKt.trim((CharSequence) strComponent2).toString()) != null) {
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string != null && !StringsKt.startsWith$default(string, "content://", false, 2, (Object) null)) {
                        if (StringsKt.startsWith$default(string, "file://", false, 2, (Object) null)) {
                            string = Uri.parse(string).getPath();
                        }
                        if (string != null && new File(string).isFile()) {
                            String lowerCase = string.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            if (!StringsKt.endsWith$default(lowerCase, ".mp4", false, 2, (Object) null) && !StringsKt.endsWith$default(lowerCase, ".mov", false, 2, (Object) null) && !StringsKt.endsWith$default(lowerCase, ".webm", false, 2, (Object) null)) {
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    BitmapFactory.Options options = new BitmapFactory.Options();
                                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                                    objM4889constructorimpl = Result.m4889constructorimpl(BitmapFactory.decodeFile(string, options));
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                                }
                                Bitmap bitmap = (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
                                if (bitmap != null && !bitmap.isRecycled()) {
                                    return new DecodedPath(bitmap, strComponent1 + ":" + string);
                                }
                            }
                        }
                    }
                }
                i++;
            }
        }

        public final String h(Bitmap bitmap) {
            if (bitmap == null) {
                return AbstractJsonLexerKt.NULL;
            }
            if (bitmap.isRecycled()) {
                return "recycled";
            }
            return bitmap.getWidth() + "x" + bitmap.getHeight() + "/" + bitmap.getConfig() + "/id=" + System.identityHashCode(bitmap);
        }

        public final Bitmap i(Context context, String videoUri) {
            Object objM4889constructorimpl;
            if (videoUri == null || StringsKt.isBlank(videoUri)) {
                return null;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(context, (StringsKt.startsWith$default(videoUri, "content:", false, 2, (Object) null) || StringsKt.startsWith$default(videoUri, "file:", false, 2, (Object) null)) ? Uri.parse(videoUri) : Uri.fromFile(new File(videoUri)));
                    Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 3);
                    AutoCloseableKt.closeFinally(mediaMetadataRetriever, null);
                    objM4889constructorimpl = Result.m4889constructorimpl(frameAtTime);
                } finally {
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
            if (thM4892exceptionOrNullimpl != null) {
                hnp.g("TemplatePreviewBlurBug", "extractVideoFirstFrame failed uri=" + videoUri + ": " + thM4892exceptionOrNullimpl.getMessage());
            }
            return (Bitmap) (Result.m4895isFailureimpl(objM4889constructorimpl) ? null : objM4889constructorimpl);
        }

        public final ResolvedSource j(TemplateImageItem item, Context appContext) {
            Bitmap bitmapI;
            Bitmap origin = item.getOrigin();
            if (origin != null) {
                if (origin.isRecycled()) {
                    origin = null;
                }
                if (origin != null) {
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    Bitmap bitmapCopy = origin.copy(config, false);
                    if (bitmapCopy == null) {
                        Bitmap.Config config2 = origin.getConfig();
                        if (config2 != null) {
                            config = config2;
                        }
                        bitmapCopy = origin.copy(config, false);
                    }
                    if (bitmapCopy != null) {
                        return new ResolvedSource(bitmapCopy, TtmlNode.ATTR_TTS_ORIGIN);
                    }
                    hnp.g("TemplatePreviewBlurBug", "origin.copy failed " + TemplatePreviewBlurBackground.INSTANCE.h(origin));
                }
            }
            if (!item.isVideoSlot() || (bitmapI = i(appContext, item.getSourceUri())) == null) {
                DecodedPath decodedPathG = g(TuplesKt.to("userImagePath", item.getUserImagePath()), TuplesKt.to("sourceUri", item.getSourceUri()), TuplesKt.to("fgPath", item.getFgPath()), TuplesKt.to("presetImagePath", item.getPresetImagePath()), TuplesKt.to("bgPath", item.getBgPath()));
                if (decodedPathG == null) {
                    return null;
                }
                return new ResolvedSource(decodedPathG.getBitmap(), decodedPathG.getLabel());
            }
            return new ResolvedSource(bitmapI, "videoFirstFrame:" + item.getSourceUri());
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplatePreviewBlurBackground$c;", "", "Landroid/graphics/Bitmap;", "bitmap", "", "source", "<init>", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "b", "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewBlurBackground$c, reason: from toString */
    public static final /* data */ class ResolvedSource {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bitmap bitmap;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String source;

        public ResolvedSource(@NotNull Bitmap bitmap, @NotNull String source) {
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            Intrinsics.checkNotNullParameter(source, "source");
            this.bitmap = bitmap;
            this.source = source;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResolvedSource)) {
                return false;
            }
            ResolvedSource resolvedSource = (ResolvedSource) other;
            return Intrinsics.areEqual(this.bitmap, resolvedSource.bitmap) && Intrinsics.areEqual(this.source, resolvedSource.source);
        }

        public int hashCode() {
            return (this.bitmap.hashCode() * 31) + this.source.hashCode();
        }

        @NotNull
        public String toString() {
            return "ResolvedSource(bitmap=" + this.bitmap + ", source=" + this.source + ")";
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewBlurBackground$blurCache$1] */
    public TemplatePreviewBlurBackground(@NotNull View target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.target = target;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.blurCache = new LruCache<BlurCacheKey, Bitmap>() { // from class: com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewBlurBackground$blurCache$1
            {
                super(12582912);
            }

            @Override // androidx.collection.LruCache
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void entryRemoved(boolean evicted, TemplatePreviewBlurBackground.BlurCacheKey key, Bitmap oldValue, Bitmap newValue) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(oldValue, "oldValue");
                if (oldValue == this.a.displayedBlur || oldValue.isRecycled()) {
                    return;
                }
                oldValue.recycle();
            }

            @Override // androidx.collection.LruCache
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public int sizeOf(TemplatePreviewBlurBackground.BlurCacheKey key, Bitmap value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                return RangesKt.coerceAtLeast(value.getByteCount(), 1);
            }
        };
        target.setBackgroundColor(0);
    }

    public static final void s(TemplatePreviewBlurBackground templatePreviewBlurBackground, BlurCacheKey blurCacheKey, Bitmap bitmap, boolean z) {
        if (Intrinsics.areEqual(templatePreviewBlurBackground.displayedKey, blurCacheKey) && templatePreviewBlurBackground.displayedBlur == bitmap && !bitmap.isRecycled()) {
            templatePreviewBlurBackground.j(blurCacheKey, bitmap, z);
        }
    }

    public static final void u(TemplatePreviewBlurBackground templatePreviewBlurBackground, TemplatePreviewFrame templatePreviewFrame) {
        templatePreviewBlurBackground.t(templatePreviewFrame);
    }

    @MainThread
    public final void j(BlurCacheKey key, Bitmap blurred, boolean fromCache) {
        if (blurred.isRecycled()) {
            hnp.g("TemplatePreviewBlurBug", "applyBlurDrawable abort recycled page=" + key.getPageId());
            return;
        }
        Bitmap bitmap = this.displayedBlur;
        this.displayedKey = key;
        this.displayedBlur = blurred;
        Resources resources = this.target.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, blurred);
        bitmapDrawable.setGravity(119);
        bitmapDrawable.setAlpha(255);
        bitmapDrawable.setBounds(0, 0, RangesKt.coerceAtLeast(this.target.getWidth(), 1), RangesKt.coerceAtLeast(this.target.getHeight(), 1));
        this.target.setBackground(bitmapDrawable);
        this.target.invalidate();
        hnp.d("TemplatePreviewBlurBug", "showBlur applied to header page=" + key.getPageId() + " fromCache=" + fromCache + " blur=" + INSTANCE.h(blurred) + " target=" + this.target.getWidth() + "x" + this.target.getHeight() + " bg=" + (this.target.getBackground() != null));
        p(bitmap, blurred);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 android.graphics.Bitmap, still in use, count: 2, list:
          (r0v3 android.graphics.Bitmap) from 0x002b: IF  (r0v3 android.graphics.Bitmap) == (null android.graphics.Bitmap)  -> B:30:0x0080 A[HIDDEN]
          (r0v3 android.graphics.Bitmap) from 0x002e: PHI (r0v4 android.graphics.Bitmap) = (r0v3 android.graphics.Bitmap), (r0v6 android.graphics.Bitmap) binds: [B:14:0x002b, B:12:0x0023] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:114)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:62)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:45)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:67)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1117)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:35)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:34)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final android.graphics.Bitmap k(android.graphics.Bitmap r11) {
        /*
            r10 = this;
            int r3 = r11.getWidth()
            int r10 = r11.getHeight()
            if (r3 <= 0) goto L80
            if (r10 <= 0) goto L80
            boolean r0 = r11.isRecycled()
            if (r0 == 0) goto L14
            goto L80
        L14:
            boolean r0 = r11.isMutable()
            r1 = 1
            if (r0 == 0) goto L25
            android.graphics.Bitmap$Config r0 = r11.getConfig()
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            if (r0 != r2) goto L25
            r0 = r11
            goto L2e
        L25:
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r0 = r11.copy(r0, r1)
            if (r0 != 0) goto L2e
            goto L80
        L2e:
            if (r0 == r11) goto L39
            boolean r2 = r11.isRecycled()
            if (r2 != 0) goto L39
            r11.recycle()
        L39:
            float r11 = (float) r10
            r2 = 1048576000(0x3e800000, float:0.25)
            float r11 = r11 * r2
            int r11 = (int) r11
            int r11 = kotlin.ranges.RangesKt.coerceAtLeast(r11, r1)
            int r1 = r10 - r11
            r8 = 0
            int r9 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r8)
            int[] r1 = new int[r3]
            r5 = r8
        L4c:
            if (r5 >= r10) goto L7f
            if (r5 > r9) goto L51
            goto L7c
        L51:
            r4 = 0
            r7 = 1
            r2 = 0
            r6 = r3
            r0.getPixels(r1, r2, r3, r4, r5, r6, r7)
            int r2 = r5 - r9
            float r2 = (float) r2
            float r4 = (float) r11
            float r2 = r2 / r4
            r4 = 0
            r6 = 1065353216(0x3f800000, float:1.0)
            float r2 = kotlin.ranges.RangesKt.coerceIn(r2, r4, r6)
            float r2 = r2 * r2
            r4 = r8
        L66:
            if (r4 >= r3) goto L75
            r6 = r1[r4]
            r7 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            int r6 = androidx.core.graphics.ColorUtils.blendARGB(r6, r7, r2)
            r1[r4] = r6
            int r4 = r4 + 1
            goto L66
        L75:
            r4 = 0
            r7 = 1
            r2 = 0
            r6 = r3
            r0.setPixels(r1, r2, r3, r4, r5, r6, r7)
        L7c:
            int r5 = r5 + 1
            goto L4c
        L7f:
            return r0
        L80:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.health.watchface.business.creation.category.template.preview.TemplatePreviewBlurBackground.k(android.graphics.Bitmap):android.graphics.Bitmap");
    }

    public final Bitmap l(TemplateImageItem item, String pageId, float targetAspect, int attempt) throws Throwable {
        Companion companion = INSTANCE;
        Context applicationContext = this.target.getContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        ResolvedSource resolvedSourceJ = companion.j(item, applicationContext);
        Bitmap bitmap = null;
        if (resolvedSourceJ == null) {
            hnp.g("TemplatePreviewBlurBug", "resolveSource miss page=" + pageId + " attempt=" + attempt + " origin=" + companion.h(item.getOrigin()) + " userPath=" + item.getUserImagePath() + " sourceUri=" + item.getSourceUri() + " fg=" + item.getFgPath() + " bg=" + item.getBgPath() + " preset=" + item.getPresetImagePath() + " video=" + item.isVideoSlot() + " sourceUri=" + item.getSourceUri());
            return null;
        }
        hnp.d("TemplatePreviewBlurBug", "resolveSource page=" + pageId + " attempt=" + attempt + " via=" + resolvedSourceJ.getSource() + " src=" + companion.h(resolvedSourceJ.getBitmap()));
        Bitmap bitmap2 = resolvedSourceJ.getBitmap();
        try {
            if (bitmap2.isRecycled()) {
                hnp.g("TemplatePreviewBlurBug", "source recycled before blur page=" + pageId);
                if (!bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                return null;
            }
            Bitmap bitmapN = n(bitmap2, targetAspect);
            try {
                hnp.d("TemplatePreviewBlurBug", "centerCrop page=" + pageId + " aspect=" + targetAspect + " src=" + companion.h(bitmap2) + " crop=" + companion.h(bitmapN));
                izm izmVar = izm.a;
                Context applicationContext2 = this.target.getContext().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                Bitmap bitmapE = izmVar.e(applicationContext2, bitmapN);
                if (bitmapE != null && !bitmapE.isRecycled()) {
                    hnp.d("TemplatePreviewBlurBug", "heavyBlur+dark ok page=" + pageId + " attempt=" + attempt + " out=" + companion.h(bitmapE));
                    Bitmap bitmapK = k(bitmapE);
                    if (bitmapK != bitmapE && !bitmapE.isRecycled()) {
                        bitmapE.recycle();
                    }
                    if (bitmapN != null && bitmapN != bitmap2 && !bitmapN.isRecycled()) {
                        bitmapN.recycle();
                    }
                    if (!bitmap2.isRecycled()) {
                        bitmap2.recycle();
                    }
                    return bitmapK;
                }
                hnp.g("TemplatePreviewBlurBug", "heavyBlur failed page=" + pageId + " attempt=" + attempt);
                if (bitmapN != null && bitmapN != bitmap2 && !bitmapN.isRecycled()) {
                    bitmapN.recycle();
                }
                if (!bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                return null;
            } catch (Throwable th) {
                th = th;
                bitmap = bitmapN;
                if (bitmap != null && bitmap != bitmap2 && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                if (!bitmap2.isRecycled()) {
                    bitmap2.recycle();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(1:71)|27|28|68|29|30|74|31|(6:34|72|35|36|37|(2:51|(2:53|(5:56|57|58|60|(1:64)(0)))(4:59|58|60|(0)(0)))(1:50))|55) */
    /* JADX WARN: Can't wrap try/catch for region: R(10:71|27|28|68|29|30|74|31|(6:34|72|35|36|37|(2:51|(2:53|(5:56|57|58|60|(1:64)(0)))(4:59|58|60|(0)(0)))(1:50))|55) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d9, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00da, code lost:
    
        r13 = r10;
        r10 = r2;
        r11 = r4;
        r4 = r5;
        r2 = r12;
        r12 = r3;
        r3 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e3, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0194 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0177 -> B:57:0x0178). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0181 -> B:58:0x0179). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(TemplateImageItem templateImageItem, BlurCacheKey blurCacheKey, float f, long j2, Continuation<? super Bitmap> continuation) {
        TemplatePreviewBlurBackground$blurWithRetry$1 templatePreviewBlurBackground$blurWithRetry$1;
        BlurCacheKey blurCacheKey2;
        float f2;
        long j3;
        int i;
        TemplatePreviewBlurBackground$blurWithRetry$1 templatePreviewBlurBackground$blurWithRetry$12;
        int i2;
        TemplateImageItem templateImageItem2;
        long j4;
        BlurCacheKey blurCacheKey3;
        float f3;
        TemplateImageItem templateImageItem3;
        int i3;
        int i4;
        int i5;
        Throwable th;
        int i6;
        Bitmap bitmap;
        int i7;
        int i8;
        long j5;
        float f4;
        TemplateImageItem templateImageItem4;
        TemplatePreviewBlurBackground templatePreviewBlurBackground = this;
        if (continuation instanceof TemplatePreviewBlurBackground$blurWithRetry$1) {
            templatePreviewBlurBackground$blurWithRetry$1 = (TemplatePreviewBlurBackground$blurWithRetry$1) continuation;
            int i9 = templatePreviewBlurBackground$blurWithRetry$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                templatePreviewBlurBackground$blurWithRetry$1.label = i9 - Integer.MIN_VALUE;
            } else {
                templatePreviewBlurBackground$blurWithRetry$1 = new TemplatePreviewBlurBackground$blurWithRetry$1(templatePreviewBlurBackground, continuation);
            }
        }
        Object objWithContext = templatePreviewBlurBackground$blurWithRetry$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = templatePreviewBlurBackground$blurWithRetry$1.label;
        String str = " attempt=";
        String str2 = "TemplatePreviewBlurBug";
        if (i10 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            blurCacheKey2 = blurCacheKey;
            f2 = f;
            j3 = j2;
            i = 4;
            templatePreviewBlurBackground$blurWithRetry$12 = templatePreviewBlurBackground$blurWithRetry$1;
            i2 = 0;
            templateImageItem2 = templateImageItem;
            if (i2 >= i) {
            }
        } else if (i10 == 1) {
            i4 = templatePreviewBlurBackground$blurWithRetry$1.I$3;
            i3 = templatePreviewBlurBackground$blurWithRetry$1.I$2;
            i2 = templatePreviewBlurBackground$blurWithRetry$1.I$1;
            int i11 = templatePreviewBlurBackground$blurWithRetry$1.I$0;
            long j6 = templatePreviewBlurBackground$blurWithRetry$1.J$0;
            f3 = templatePreviewBlurBackground$blurWithRetry$1.F$0;
            blurCacheKey3 = (BlurCacheKey) templatePreviewBlurBackground$blurWithRetry$1.L$1;
            templateImageItem3 = (TemplateImageItem) templatePreviewBlurBackground$blurWithRetry$1.L$0;
            try {
                try {
                    ResultKt.throwOnFailure(objWithContext);
                    i5 = i11;
                    j4 = j6;
                } catch (Throwable th2) {
                    th = th2;
                    i5 = i11;
                    j4 = j6;
                    String pageId = blurCacheKey3.getPageId();
                    String message = th.getMessage();
                    StringBuilder sb = new StringBuilder();
                    int i12 = i5;
                    sb.append("blur exception page=");
                    sb.append(pageId);
                    sb.append(str);
                    sb.append(i3);
                    sb.append(": ");
                    sb.append(message);
                    hnp.g(str2, sb.toString());
                    i6 = i3;
                    bitmap = null;
                    i7 = i12;
                    int i13 = i4;
                    i8 = i2;
                    j5 = j4;
                    f4 = f3;
                    templateImageItem4 = templateImageItem3;
                    if (bitmap == null) {
                    }
                    String pageId2 = blurCacheKey3.getPageId();
                    StringBuilder sb2 = new StringBuilder();
                    Bitmap bitmap2 = bitmap;
                    sb2.append("blur attempt miss page=");
                    sb2.append(pageId2);
                    sb2.append(str);
                    sb2.append(i6);
                    sb2.append("/3");
                    hnp.g(str2, sb2.toString());
                    if (i6 >= 3) {
                    }
                }
                int i14 = i3;
                i7 = i5;
                i6 = i14;
                bitmap = (Bitmap) objWithContext;
                int i132 = i4;
                i8 = i2;
                j5 = j4;
                f4 = f3;
                templateImageItem4 = templateImageItem3;
                if (bitmap == null) {
                }
                String pageId22 = blurCacheKey3.getPageId();
                StringBuilder sb22 = new StringBuilder();
                Bitmap bitmap22 = bitmap;
                sb22.append("blur attempt miss page=");
                sb22.append(pageId22);
                sb22.append(str);
                sb22.append(i6);
                sb22.append("/3");
                hnp.g(str2, sb22.toString());
                if (i6 >= 3) {
                }
            } catch (CancellationException e) {
                throw e;
            }
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i8 = templatePreviewBlurBackground$blurWithRetry$1.I$1;
            i7 = templatePreviewBlurBackground$blurWithRetry$1.I$0;
            j5 = templatePreviewBlurBackground$blurWithRetry$1.J$0;
            f4 = templatePreviewBlurBackground$blurWithRetry$1.F$0;
            BlurCacheKey blurCacheKey4 = (BlurCacheKey) templatePreviewBlurBackground$blurWithRetry$1.L$1;
            templateImageItem4 = (TemplateImageItem) templatePreviewBlurBackground$blurWithRetry$1.L$0;
            ResultKt.throwOnFailure(objWithContext);
            String str3 = " attempt=";
            String str4 = "TemplatePreviewBlurBug";
            blurCacheKey3 = blurCacheKey4;
            float f5 = f4;
            i = i7;
            f2 = f5;
            TemplatePreviewBlurBackground$blurWithRetry$1 templatePreviewBlurBackground$blurWithRetry$13 = templatePreviewBlurBackground$blurWithRetry$1;
            templateImageItem2 = templateImageItem4;
            templatePreviewBlurBackground = this;
            str = str3;
            str2 = str4;
            j3 = j5;
            i2 = i8 + 1;
            blurCacheKey2 = blurCacheKey3;
            templatePreviewBlurBackground$blurWithRetry$12 = templatePreviewBlurBackground$blurWithRetry$13;
            if (i2 >= i) {
                int i15 = i;
                if (j3 != templatePreviewBlurBackground.requestGeneration || !Intrinsics.areEqual(templatePreviewBlurBackground.requestedKey, blurCacheKey2)) {
                    return null;
                }
                try {
                } catch (Throwable th3) {
                    th = th3;
                    i5 = i15;
                }
                CoroutineDispatcher io2 = Dispatchers.getIO();
                TemplatePreviewBlurBackground$blurWithRetry$2$result$1 templatePreviewBlurBackground$blurWithRetry$2$result$1 = new TemplatePreviewBlurBackground$blurWithRetry$2$result$1(templatePreviewBlurBackground, templateImageItem2, blurCacheKey2, f2, i2, null);
                templatePreviewBlurBackground$blurWithRetry$12.L$0 = templateImageItem2;
                templatePreviewBlurBackground$blurWithRetry$12.L$1 = blurCacheKey2;
                templatePreviewBlurBackground$blurWithRetry$12.L$2 = null;
                templatePreviewBlurBackground$blurWithRetry$12.F$0 = f2;
                templatePreviewBlurBackground$blurWithRetry$12.J$0 = j3;
                i5 = i15;
                templatePreviewBlurBackground$blurWithRetry$12.I$0 = i5;
                templatePreviewBlurBackground$blurWithRetry$12.I$1 = i2;
                templatePreviewBlurBackground$blurWithRetry$12.I$2 = i2;
                int i16 = 0;
                templatePreviewBlurBackground$blurWithRetry$12.I$3 = 0;
                templatePreviewBlurBackground$blurWithRetry$12.label = 1;
                objWithContext = BuildersKt.withContext(io2, templatePreviewBlurBackground$blurWithRetry$2$result$1, templatePreviewBlurBackground$blurWithRetry$12);
                if (objWithContext != coroutine_suspended) {
                    j4 = j3;
                    templateImageItem3 = templateImageItem2;
                    f3 = f2;
                    i3 = i2;
                    templatePreviewBlurBackground$blurWithRetry$1 = templatePreviewBlurBackground$blurWithRetry$12;
                    blurCacheKey3 = blurCacheKey2;
                    i4 = 0;
                    try {
                    } catch (Throwable th4) {
                        th = th4;
                        String pageId3 = blurCacheKey3.getPageId();
                        String message2 = th.getMessage();
                        StringBuilder sb3 = new StringBuilder();
                        int i122 = i5;
                        sb3.append("blur exception page=");
                        sb3.append(pageId3);
                        sb3.append(str);
                        sb3.append(i3);
                        sb3.append(": ");
                        sb3.append(message2);
                        hnp.g(str2, sb3.toString());
                        i6 = i3;
                        bitmap = null;
                        i7 = i122;
                        int i1322 = i4;
                        i8 = i2;
                        j5 = j4;
                        f4 = f3;
                        templateImageItem4 = templateImageItem3;
                        if (bitmap == null) {
                        }
                        String pageId222 = blurCacheKey3.getPageId();
                        StringBuilder sb222 = new StringBuilder();
                        Bitmap bitmap222 = bitmap;
                        sb222.append("blur attempt miss page=");
                        sb222.append(pageId222);
                        sb222.append(str);
                        sb222.append(i6);
                        sb222.append("/3");
                        hnp.g(str2, sb222.toString());
                        if (i6 >= 3) {
                        }
                    }
                    int i142 = i3;
                    i7 = i5;
                    i6 = i142;
                    bitmap = (Bitmap) objWithContext;
                    int i13222 = i4;
                    i8 = i2;
                    j5 = j4;
                    f4 = f3;
                    templateImageItem4 = templateImageItem3;
                    if (bitmap == null && !bitmap.isRecycled()) {
                        return bitmap;
                    }
                    String pageId2222 = blurCacheKey3.getPageId();
                    StringBuilder sb2222 = new StringBuilder();
                    Bitmap bitmap2222 = bitmap;
                    sb2222.append("blur attempt miss page=");
                    sb2222.append(pageId2222);
                    sb2222.append(str);
                    sb2222.append(i6);
                    sb2222.append("/3");
                    hnp.g(str2, sb2222.toString());
                    if (i6 >= 3) {
                        Duration.Companion companion = Duration.INSTANCE;
                        str3 = str;
                        str4 = str2;
                        long duration = DurationKt.toDuration(48L, DurationUnit.MILLISECONDS);
                        templatePreviewBlurBackground$blurWithRetry$1.L$0 = templateImageItem4;
                        templatePreviewBlurBackground$blurWithRetry$1.L$1 = blurCacheKey3;
                        templatePreviewBlurBackground$blurWithRetry$1.L$2 = SpillingKt.nullOutSpilledVariable(bitmap2222);
                        templatePreviewBlurBackground$blurWithRetry$1.F$0 = f4;
                        templatePreviewBlurBackground$blurWithRetry$1.J$0 = j5;
                        templatePreviewBlurBackground$blurWithRetry$1.I$0 = i7;
                        templatePreviewBlurBackground$blurWithRetry$1.I$1 = i8;
                        templatePreviewBlurBackground$blurWithRetry$1.I$2 = i6;
                        templatePreviewBlurBackground$blurWithRetry$1.I$3 = i13222;
                        templatePreviewBlurBackground$blurWithRetry$1.label = 2;
                        if (DelayKt.m6353delayVtjQ1oo(duration, templatePreviewBlurBackground$blurWithRetry$1) != coroutine_suspended) {
                            blurCacheKey4 = blurCacheKey3;
                            blurCacheKey3 = blurCacheKey4;
                            float f52 = f4;
                            i = i7;
                            f2 = f52;
                            TemplatePreviewBlurBackground$blurWithRetry$1 templatePreviewBlurBackground$blurWithRetry$132 = templatePreviewBlurBackground$blurWithRetry$1;
                            templateImageItem2 = templateImageItem4;
                            templatePreviewBlurBackground = this;
                            str = str3;
                            str2 = str4;
                            j3 = j5;
                            i2 = i8 + 1;
                            blurCacheKey2 = blurCacheKey3;
                            templatePreviewBlurBackground$blurWithRetry$12 = templatePreviewBlurBackground$blurWithRetry$132;
                            if (i2 >= i) {
                                return null;
                            }
                        }
                    } else {
                        str3 = str;
                        str4 = str2;
                        float f522 = f4;
                        i = i7;
                        f2 = f522;
                        TemplatePreviewBlurBackground$blurWithRetry$1 templatePreviewBlurBackground$blurWithRetry$1322 = templatePreviewBlurBackground$blurWithRetry$1;
                        templateImageItem2 = templateImageItem4;
                        templatePreviewBlurBackground = this;
                        str = str3;
                        str2 = str4;
                        j3 = j5;
                        i2 = i8 + 1;
                        blurCacheKey2 = blurCacheKey3;
                        templatePreviewBlurBackground$blurWithRetry$12 = templatePreviewBlurBackground$blurWithRetry$1322;
                        if (i2 >= i) {
                        }
                    }
                }
                return coroutine_suspended;
            }
        }
    }

    public final Bitmap n(Bitmap src, float targetAspect) {
        int height;
        int iCoerceIn;
        int height2;
        if (!src.isRecycled() && src.getWidth() > 0 && src.getHeight() > 0 && targetAspect > 0.0f) {
            float width = src.getWidth() / src.getHeight();
            if (Math.abs(width - targetAspect) >= 0.01f) {
                int width2 = 0;
                if (width > targetAspect) {
                    height2 = src.getHeight();
                    iCoerceIn = RangesKt.coerceIn(MathKt.roundToInt(height2 * targetAspect), 1, src.getWidth());
                    height = 0;
                    width2 = (src.getWidth() - iCoerceIn) / 2;
                } else {
                    int width3 = src.getWidth();
                    int iCoerceIn2 = RangesKt.coerceIn(MathKt.roundToInt(width3 / targetAspect), 1, src.getHeight());
                    height = (src.getHeight() - iCoerceIn2) / 2;
                    iCoerceIn = width3;
                    height2 = iCoerceIn2;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(src, width2, height, iCoerceIn, height2);
                Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                return bitmapCreateBitmap;
            }
        }
        return src;
    }

    @MainThread
    public final void o() {
        BlurCacheKey blurCacheKey = this.displayedKey;
        hnp.d("TemplatePreviewBlurBug", "clearToPlaceholder wasDisplayed=" + (blurCacheKey != null ? blurCacheKey.getPageId() : null));
        this.requestGeneration = this.requestGeneration + 1;
        Job job = this.blurJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.blurJob = null;
        this.requestedKey = null;
        this.displayedKey = null;
        this.target.setBackgroundColor(0);
        Bitmap bitmap = this.displayedBlur;
        this.displayedBlur = null;
        p(bitmap, null);
    }

    public final void p(Bitmap bitmap, Bitmap keep) {
        if (bitmap == null || bitmap == keep || bitmap.isRecycled()) {
            return;
        }
        Collection<Bitmap> collectionValues = snapshot().values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((Bitmap) it.next()) == bitmap) {
                    return;
                }
            }
        }
        bitmap.recycle();
    }

    @MainThread
    public final void q() {
        hnp.d("TemplatePreviewBlurBug", "release");
        Job job = this.blurJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.blurJob = null;
        this.requestGeneration++;
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        this.requestedKey = null;
        this.displayedKey = null;
        this.target.setBackground(null);
        this.displayedBlur = null;
        evictAll();
    }

    @MainThread
    public final void r(final BlurCacheKey key, final Bitmap blurred, final boolean fromCache) {
        if (blurred.isRecycled()) {
            hnp.g("TemplatePreviewBlurBug", "showBlur abort recycled page=" + key.getPageId());
            return;
        }
        if (this.target.getWidth() > 0 && this.target.getHeight() > 0) {
            j(key, blurred, fromCache);
            return;
        }
        hnp.d("TemplatePreviewBlurBug", "showBlur defer until laid out page=" + key.getPageId() + " target=" + this.target.getWidth() + "x" + this.target.getHeight());
        Bitmap bitmap = this.displayedBlur;
        this.displayedKey = key;
        this.displayedBlur = blurred;
        View view = this.target;
        Resources resources = view.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, blurred);
        bitmapDrawable.setGravity(119);
        bitmapDrawable.setAlpha(255);
        view.setBackground(bitmapDrawable);
        p(bitmap, blurred);
        this.target.post(new Runnable() { // from class: com.oplus.aiunit.vision.wym
            @Override // java.lang.Runnable
            public final void run() {
                TemplatePreviewBlurBackground.s(this.i, key, blurred, fromCache);
            }
        });
    }

    @MainThread
    public final void t(@Nullable final TemplatePreviewFrame frame) {
        List<TemplateImageItem> listE;
        Bitmap bitmap;
        TemplateImageItem templateImageItemB = frame != null ? yym.b(frame) : null;
        if (frame == null || templateImageItemB == null) {
            hnp.d("TemplatePreviewBlurBug", "updateFromFrame skip: frameNull=" + (frame == null) + " itemNull=true pageId=" + (frame != null ? frame.getPageId() : null) + " images=" + ((frame == null || (listE = frame.e()) == null) ? null : Integer.valueOf(listE.size())));
            o();
            return;
        }
        int width = this.target.getWidth();
        int height = this.target.getHeight();
        if (width <= 0 || height <= 0) {
            hnp.d("TemplatePreviewBlurBug", "updateFromFrame wait layout page=" + frame.getPageId());
            this.target.post(new Runnable() { // from class: com.oplus.aiunit.vision.xym
                @Override // java.lang.Runnable
                public final void run() {
                    TemplatePreviewBlurBackground.u(this.i, frame);
                }
            });
            return;
        }
        float f = width / height;
        String pageId = frame.getPageId();
        Companion companion = INSTANCE;
        BlurCacheKey blurCacheKey = new BlurCacheKey(pageId, companion.f(frame, templateImageItemB), companion.e(f));
        String pageId2 = blurCacheKey.getPageId();
        String widgetId = templateImageItemB.getWidgetId();
        long editVersion = templateImageItemB.getEditVersion();
        boolean userImageReplaced = templateImageItemB.getUserImageReplaced();
        String strH = companion.h(templateImageItemB.getOrigin());
        String userImagePath = templateImageItemB.getUserImagePath();
        String sourceUri = templateImageItemB.getSourceUri();
        TemplateImageItem templateImageItem = templateImageItemB;
        String fgPath = templateImageItem.getFgPath();
        String bgPath = templateImageItem.getBgPath();
        String presetImagePath = templateImageItem.getPresetImagePath();
        String aspectToken = blurCacheKey.getAspectToken();
        BlurCacheKey blurCacheKey2 = this.displayedKey;
        String pageId3 = blurCacheKey2 != null ? blurCacheKey2.getPageId() : null;
        hnp.d("TemplatePreviewBlurBug", "updateFromFrame page=" + pageId2 + " widgetId=" + widgetId + " edit=" + editVersion + " replaced=" + userImageReplaced + " origin=" + strH + " userPath=" + userImagePath + " sourceUri=" + sourceUri + " fg=" + fgPath + " bg=" + bgPath + " preset=" + presetImagePath + " target=" + width + "x" + height + " aspect=" + aspectToken + " displayed=" + pageId3 + " gen=" + this.requestGeneration);
        if (Intrinsics.areEqual(blurCacheKey, this.displayedKey) && (bitmap = this.displayedBlur) != null && !bitmap.isRecycled()) {
            hnp.d("TemplatePreviewBlurBug", "updateFromFrame hit displayed same key page=" + blurCacheKey.getPageId());
            return;
        }
        Bitmap bitmap2 = get(blurCacheKey);
        if (bitmap2 == null || bitmap2.isRecycled()) {
            bitmap2 = null;
        }
        if (bitmap2 != null) {
            Job job = this.blurJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.blurJob = null;
            this.requestedKey = blurCacheKey;
            hnp.d("TemplatePreviewBlurBug", "updateFromFrame cacheHit page=" + blurCacheKey.getPageId() + " blur=" + companion.h(bitmap2));
            r(blurCacheKey, bitmap2, true);
            return;
        }
        remove(blurCacheKey);
        long j2 = this.requestGeneration + 1;
        this.requestGeneration = j2;
        this.requestedKey = blurCacheKey;
        Job job2 = this.blurJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        hnp.d("TemplatePreviewBlurBug", "updateFromFrame scheduleBlur page=" + blurCacheKey.getPageId() + " gen=" + j2);
        this.blurJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new TemplatePreviewBlurBackground$updateFromFrame$2(this, templateImageItem, blurCacheKey, f, j2, null), 3, null);
    }
}
