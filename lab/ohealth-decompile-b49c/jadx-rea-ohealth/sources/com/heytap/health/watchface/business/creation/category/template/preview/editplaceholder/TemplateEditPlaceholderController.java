package com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderComposer;
import com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.EditVideoMultiContext;
import com.oplus.aiunit.vision.hnp;
import java.io.File;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000 S2\u00020\u0001:\u0003),'B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u000e*\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u000e*\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u000e¢\u0006\u0004\b$\u0010\u0018J\r\u0010%\u001a\u00020\u000e¢\u0006\u0004\b%\u0010\u0018J\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010.\u001a\n +*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR \u0010I\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010L\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010N\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010KR\u0016\u0010P\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u00108R\u0018\u0010R\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010D¨\u0006T"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController;", "", "Landroid/content/Context;", "context", "Landroid/widget/FrameLayout;", "previewHost", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Landroid/content/Context;Landroid/widget/FrameLayout;Lkotlinx/coroutines/CoroutineScope;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;", "request", "", "showIfHolding", "", "D", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;Z)V", ExifInterface.LONGITUDE_EAST, "()Z", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$b;", "entry", UserInfo.SEX_FEMALE, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$b;)Z", "v", "()V", "w", "C", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$b;)Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$b;", "Landroid/graphics/Bitmap;", "B", "(Landroid/graphics/Bitmap;)V", "z", "G", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;)V", "t", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y", "u", "x", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/widget/FrameLayout;", "b", "Lkotlinx/coroutines/CoroutineScope;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "appContext", "Landroid/os/Handler;", "d", "Landroid/os/Handler;", "mainHandler", "Landroid/widget/ImageView;", "e", "Landroid/widget/ImageView;", "placeholderView", "f", "Z", "attached", "", "g", "J", "generation", "Lkotlinx/coroutines/Job;", CmcdData.STREAMING_FORMAT_HLS, "Lkotlinx/coroutines/Job;", "composeJob", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$c;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$c;", "pendingKey", "Lkotlinx/coroutines/CompletableDeferred;", "j", "Lkotlinx/coroutines/CompletableDeferred;", "pendingReady", "k", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$b;", "cachedEntry", CmcdData.STREAM_TYPE_LIVE, "displayedEntry", CmcdData.OBJECT_TYPE_MANIFEST, "holding", "n", "desiredKey", "o", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateEditPlaceholderController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditPlaceholderController.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n1#2:322\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateEditPlaceholderController {
    public static final int p = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout previewHost;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    /* renamed from: c, reason: from kotlin metadata */
    public final Context appContext;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ImageView placeholderView;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean attached;

    /* renamed from: g, reason: from kotlin metadata */
    public long generation;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public Job composeJob;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public PlaceholderKey pendingKey;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public CompletableDeferred<Entry> pendingReady;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Entry cachedEntry;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Entry displayedEntry;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean holding;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public PlaceholderKey desiredKey;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0082\b\u0018\u0000 !2\u00020\u0001:\u0001\u0016B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0011R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b\u001c\u0010\u0011¨\u0006\""}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$b;", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$c;", "key", "Landroid/graphics/Bitmap;", "bitmap", "", "viewLeftPx", "viewTopPx", "viewWidthPx", "viewHeightPx", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$c;Landroid/graphics/Bitmap;IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$c;", "b", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$c;", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "c", "I", "d", "e", "f", "g", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController$b, reason: from toString */
    public static final /* data */ class Entry {

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PlaceholderKey key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bitmap bitmap;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int viewLeftPx;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int viewTopPx;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int viewWidthPx;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int viewHeightPx;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$b$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$c;", "key", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$h$b;", "result", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$c;Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$h$b;)Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$b;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController$b$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final Entry a(@NotNull PlaceholderKey key, @NotNull TemplateEditPlaceholderComposer.h.Success result) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(result, "result");
                return new Entry(key, result.getBitmap(), result.getViewLeftPx(), result.getViewTopPx(), result.getViewWidthPx(), result.getViewHeightPx());
            }

            public Companion() {
            }
        }

        public Entry(@NotNull PlaceholderKey key, @NotNull Bitmap bitmap, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.key = key;
            this.bitmap = bitmap;
            this.viewLeftPx = i;
            this.viewTopPx = i2;
            this.viewWidthPx = i3;
            this.viewHeightPx = i4;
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

        /* renamed from: c, reason: from getter */
        public final int getViewHeightPx() {
            return this.viewHeightPx;
        }

        /* renamed from: d, reason: from getter */
        public final int getViewLeftPx() {
            return this.viewLeftPx;
        }

        /* renamed from: e, reason: from getter */
        public final int getViewTopPx() {
            return this.viewTopPx;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) other;
            return Intrinsics.areEqual(this.key, entry.key) && Intrinsics.areEqual(this.bitmap, entry.bitmap) && this.viewLeftPx == entry.viewLeftPx && this.viewTopPx == entry.viewTopPx && this.viewWidthPx == entry.viewWidthPx && this.viewHeightPx == entry.viewHeightPx;
        }

        /* renamed from: f, reason: from getter */
        public final int getViewWidthPx() {
            return this.viewWidthPx;
        }

        public int hashCode() {
            return (((((((((this.key.hashCode() * 31) + this.bitmap.hashCode()) * 31) + Integer.hashCode(this.viewLeftPx)) * 31) + Integer.hashCode(this.viewTopPx)) * 31) + Integer.hashCode(this.viewWidthPx)) * 31) + Integer.hashCode(this.viewHeightPx);
        }

        @NotNull
        public String toString() {
            return "Entry(key=" + this.key + ", bitmap=" + this.bitmap + ", viewLeftPx=" + this.viewLeftPx + ", viewTopPx=" + this.viewTopPx + ", viewWidthPx=" + this.viewWidthPx + ", viewHeightPx=" + this.viewHeightPx + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0011B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$c;", "", "", "hostWidth", "hostHeight", "", "contentSignature", "<init>", "(IILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "b", "Ljava/lang/String;", "d", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController$c, reason: from toString */
    public static final /* data */ class PlaceholderKey {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int hostWidth;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int hostHeight;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String contentSignature;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$c$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;", "request", "Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$c;", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderComposer$g;)Lcom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$c;", "", "path", "c", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/graphics/Bitmap;", "timeBp", "g", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTemplateEditPlaceholderController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditPlaceholderController.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$PlaceholderKey$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n1#2:322\n*E\n"})
        /* renamed from: com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController$c$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static final CharSequence e(TemplateImageItem it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String widgetId = it.getWidgetId();
                return widgetId == null ? "" : widgetId;
            }

            public static final CharSequence f(TemplateImageItem it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String widgetId = it.getWidgetId();
                return widgetId == null ? "" : widgetId;
            }

            public final String c(String path) {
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
                if (!file.isFile()) {
                    return "-";
                }
                return file.getAbsolutePath() + ":" + file.length() + ":" + file.lastModified();
            }

            @NotNull
            public final PlaceholderKey d(@NotNull TemplateEditPlaceholderComposer.Request request) {
                String strJoinToString$default;
                List<TemplateImageItem> listD;
                String strJoinToString$default2;
                List<TemplateImageItem> listC;
                Intrinsics.checkNotNullParameter(request, "request");
                TemplateImageItem item = request.getItem();
                int hostWidth = request.getHostWidth();
                int hostHeight = request.getHostHeight();
                StringBuilder sb = new StringBuilder();
                sb.append(item.getWidgetId());
                sb.append('|');
                sb.append(item.getDofEnabled());
                sb.append('|');
                sb.append(item.getStrokeParams().getEnabled());
                sb.append('|');
                sb.append(item.getStrokeParams().getStyle());
                sb.append('|');
                sb.append(item.getStrokeParams().getStrokeWidth());
                sb.append('|');
                sb.append(item.getStrokeParams().getColor());
                sb.append('|');
                Companion companion = PlaceholderKey.INSTANCE;
                sb.append(companion.c(item.getCover()));
                sb.append('|');
                sb.append(companion.c(item.getDofBitmapPath()));
                sb.append('|');
                sb.append(companion.c(item.getStrokeCoverImagePath()));
                sb.append('|');
                sb.append(companion.c(item.getVideoFusedUri()));
                sb.append('|');
                String videoFusionModeName = item.getVideoFusionModeName();
                if (videoFusionModeName == null) {
                    videoFusionModeName = "-";
                }
                sb.append(videoFusionModeName);
                sb.append('|');
                sb.append(item.getTextureWindowVisibleW());
                sb.append('|');
                sb.append(item.getTextureWindowVisibleH());
                sb.append('|');
                sb.append(item.getTextureWindowPanX());
                sb.append('|');
                sb.append(item.getTextureWindowPanY());
                sb.append('|');
                sb.append(item.getContentScale());
                sb.append('|');
                sb.append(item.getContentTranslateX());
                sb.append('|');
                sb.append(item.getContentTranslateY());
                sb.append('|');
                sb.append(item.getContentViewWidth());
                sb.append('|');
                sb.append(item.getContentViewHeight());
                sb.append('|');
                sb.append(item.getVideoContentKey());
                sb.append('|');
                TemplateTimeState time = request.getTime();
                sb.append(companion.g(time != null ? time.getTimeBp() : null));
                sb.append('|');
                EditVideoMultiContext multi = request.getMulti();
                String str = "";
                if (multi == null || (listC = multi.c()) == null || (strJoinToString$default = CollectionsKt.joinToString$default(listC, Consistents.CONTACT_DOS, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.jrm
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TemplateEditPlaceholderController.PlaceholderKey.Companion.e((TemplateImageItem) obj);
                    }
                }, 30, null)) == null) {
                    strJoinToString$default = "";
                }
                sb.append(strJoinToString$default);
                sb.append('|');
                EditVideoMultiContext multi2 = request.getMulti();
                if (multi2 != null && (listD = multi2.d()) != null && (strJoinToString$default2 = CollectionsKt.joinToString$default(listD, Consistents.CONTACT_DOS, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.krm
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TemplateEditPlaceholderController.PlaceholderKey.Companion.f((TemplateImageItem) obj);
                    }
                }, 30, null)) != null) {
                    str = strJoinToString$default2;
                }
                sb.append(str);
                sb.append('|');
                sb.append(request.getSiblingContentAlpha());
                sb.append('|');
                sb.append(request.getSlotOnly());
                Unit unit = Unit.INSTANCE;
                return new PlaceholderKey(hostWidth, hostHeight, sb.toString());
            }

            public final String g(Bitmap timeBp) {
                if (timeBp == null) {
                    return "0";
                }
                if (timeBp.isRecycled()) {
                    timeBp = null;
                }
                if (timeBp == null) {
                    return "0";
                }
                return timeBp.getGenerationId() + ":" + timeBp.getWidth() + "x" + timeBp.getHeight();
            }

            public Companion() {
            }
        }

        public PlaceholderKey(int i, int i2, @NotNull String contentSignature) {
            Intrinsics.checkNotNullParameter(contentSignature, "contentSignature");
            this.hostWidth = i;
            this.hostHeight = i2;
            this.contentSignature = contentSignature;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getContentSignature() {
            return this.contentSignature;
        }

        /* renamed from: b, reason: from getter */
        public final int getHostHeight() {
            return this.hostHeight;
        }

        /* renamed from: c, reason: from getter */
        public final int getHostWidth() {
            return this.hostWidth;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaceholderKey)) {
                return false;
            }
            PlaceholderKey placeholderKey = (PlaceholderKey) other;
            return this.hostWidth == placeholderKey.hostWidth && this.hostHeight == placeholderKey.hostHeight && Intrinsics.areEqual(this.contentSignature, placeholderKey.contentSignature);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.hostWidth) * 31) + Integer.hashCode(this.hostHeight)) * 31) + this.contentSignature.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlaceholderKey(hostWidth=" + this.hostWidth + ", hostHeight=" + this.hostHeight + ", contentSignature=" + this.contentSignature + ")";
        }
    }

    public TemplateEditPlaceholderController(@NotNull Context context, @NotNull FrameLayout previewHost, @NotNull CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previewHost, "previewHost");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.previewHost = previewHost;
        this.scope = scope;
        this.appContext = context.getApplicationContext();
        this.mainHandler = new Handler(Looper.getMainLooper());
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setClickable(false);
        imageView.setFocusable(false);
        imageView.setVisibility(8);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.placeholderView = imageView;
    }

    public static final void A(TemplateEditPlaceholderController templateEditPlaceholderController, Bitmap bitmap) {
        Entry entry = templateEditPlaceholderController.cachedEntry;
        if ((entry != null ? entry.getBitmap() : null) != bitmap) {
            Entry entry2 = templateEditPlaceholderController.displayedEntry;
            if ((entry2 != null ? entry2.getBitmap() : null) != bitmap) {
                templateEditPlaceholderController.B(bitmap);
            }
        }
    }

    public final void B(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            return;
        }
        bitmap.recycle();
    }

    public final Entry C(Entry entry) {
        Entry entry2 = this.cachedEntry;
        this.cachedEntry = entry;
        if (entry2 == null || entry2.getBitmap() == entry.getBitmap()) {
            return null;
        }
        return entry2;
    }

    public final void D(TemplateEditPlaceholderComposer.Request request, boolean showIfHolding) {
        Entry entry;
        PlaceholderKey placeholderKeyD = PlaceholderKey.INSTANCE.d(request);
        Entry entry2 = this.cachedEntry;
        if (Intrinsics.areEqual(entry2 != null ? entry2.getKey() : null, placeholderKeyD) || Intrinsics.areEqual(this.pendingKey, placeholderKeyD)) {
            if (showIfHolding && this.holding && Intrinsics.areEqual(this.desiredKey, placeholderKeyD) && (entry = this.cachedEntry) != null) {
                Entry entry3 = Intrinsics.areEqual(entry.getKey(), placeholderKeyD) ? entry : null;
                if (entry3 != null) {
                    F(entry3);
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
        this.pendingKey = placeholderKeyD;
        this.composeJob = BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getDefault(), null, new TemplateEditPlaceholderController$requestCompose$3(this, request, placeholderKeyD, completableDeferredCompletableDeferred$default, j, null), 2, null);
        hnp.a("TemplateEditPlaceholderCtrl", "edit placeholder request key=" + placeholderKeyD + " gen=" + j);
    }

    public final boolean E() {
        Entry entry;
        PlaceholderKey placeholderKey = this.desiredKey;
        if (placeholderKey != null && (entry = this.cachedEntry) != null) {
            if (!Intrinsics.areEqual(entry.getKey(), placeholderKey) || entry.getBitmap().isRecycled()) {
                entry = null;
            }
            if (entry != null) {
                return F(entry);
            }
        }
        return false;
    }

    public final boolean F(Entry entry) {
        if (!this.holding || !Intrinsics.areEqual(this.desiredKey, entry.getKey()) || entry.getBitmap().isRecycled()) {
            return false;
        }
        v();
        ImageView imageView = this.placeholderView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(entry.getViewWidthPx(), entry.getViewHeightPx());
        layoutParams.leftMargin = entry.getViewLeftPx();
        layoutParams.topMargin = entry.getViewTopPx();
        imageView.setLayoutParams(layoutParams);
        this.placeholderView.setImageBitmap(entry.getBitmap());
        this.placeholderView.setVisibility(0);
        this.placeholderView.bringToFront();
        this.displayedEntry = entry;
        hnp.d("TemplateEditPlaceholderCtrl", "edit placeholder shown widgetId=" + StringsKt.substringBefore$default(entry.getKey().getContentSignature(), '|', (String) null, 2, (Object) null) + " host=" + entry.getKey().getHostWidth() + "x" + entry.getKey().getHostHeight() + " view=" + entry.getViewWidthPx() + "x" + entry.getViewHeightPx() + " at=" + entry.getViewLeftPx() + Consistents.CONTACT_DOS + entry.getViewTopPx() + " sig=" + StringsKt.take(entry.getKey().getContentSignature(), 48));
        return true;
    }

    public final void G(@NotNull TemplateEditPlaceholderComposer.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.getHostWidth() <= 0 || request.getHostHeight() <= 0) {
            return;
        }
        D(request, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00f4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object t(@NotNull TemplateEditPlaceholderComposer.Request request, @NotNull Continuation<? super Boolean> continuation) {
        TemplateEditPlaceholderController$awaitAndShow$1 templateEditPlaceholderController$awaitAndShow$1;
        PlaceholderKey placeholderKey;
        TemplateEditPlaceholderComposer.Request request2;
        CompletableDeferred completableDeferred;
        if (continuation instanceof TemplateEditPlaceholderController$awaitAndShow$1) {
            templateEditPlaceholderController$awaitAndShow$1 = (TemplateEditPlaceholderController$awaitAndShow$1) continuation;
            int i = templateEditPlaceholderController$awaitAndShow$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                templateEditPlaceholderController$awaitAndShow$1.label = i - Integer.MIN_VALUE;
            } else {
                templateEditPlaceholderController$awaitAndShow$1 = new TemplateEditPlaceholderController$awaitAndShow$1(this, continuation);
            }
        }
        Object obj = templateEditPlaceholderController$awaitAndShow$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = templateEditPlaceholderController$awaitAndShow$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (request.getHostWidth() <= 0 || request.getHostHeight() <= 0) {
                return Boxing.boxBoolean(false);
            }
            PlaceholderKey placeholderKeyD = PlaceholderKey.INSTANCE.d(request);
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            TemplateEditPlaceholderController$awaitAndShow$pending$1 templateEditPlaceholderController$awaitAndShow$pending$1 = new TemplateEditPlaceholderController$awaitAndShow$pending$1(this, placeholderKeyD, request, null);
            templateEditPlaceholderController$awaitAndShow$1.L$0 = SpillingKt.nullOutSpilledVariable(request);
            templateEditPlaceholderController$awaitAndShow$1.L$1 = placeholderKeyD;
            templateEditPlaceholderController$awaitAndShow$1.label = 1;
            Object objWithContext = BuildersKt.withContext(immediate, templateEditPlaceholderController$awaitAndShow$pending$1, templateEditPlaceholderController$awaitAndShow$1);
            if (objWithContext != coroutine_suspended) {
                placeholderKey = placeholderKeyD;
                obj = objWithContext;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            completableDeferred = (CompletableDeferred) templateEditPlaceholderController$awaitAndShow$1.L$2;
            placeholderKey = (PlaceholderKey) templateEditPlaceholderController$awaitAndShow$1.L$1;
            request2 = (TemplateEditPlaceholderComposer.Request) templateEditPlaceholderController$awaitAndShow$1.L$0;
            ResultKt.throwOnFailure(obj);
            Entry entry = (Entry) obj;
            MainCoroutineDispatcher immediate2 = Dispatchers.getMain().getImmediate();
            TemplateEditPlaceholderController$awaitAndShow$2 templateEditPlaceholderController$awaitAndShow$2 = new TemplateEditPlaceholderController$awaitAndShow$2(this, placeholderKey, entry, null);
            templateEditPlaceholderController$awaitAndShow$1.L$0 = SpillingKt.nullOutSpilledVariable(request2);
            templateEditPlaceholderController$awaitAndShow$1.L$1 = SpillingKt.nullOutSpilledVariable(placeholderKey);
            templateEditPlaceholderController$awaitAndShow$1.L$2 = SpillingKt.nullOutSpilledVariable(completableDeferred);
            templateEditPlaceholderController$awaitAndShow$1.L$3 = SpillingKt.nullOutSpilledVariable(entry);
            templateEditPlaceholderController$awaitAndShow$1.label = 3;
            Object objWithContext2 = BuildersKt.withContext(immediate2, templateEditPlaceholderController$awaitAndShow$2, templateEditPlaceholderController$awaitAndShow$1);
            return objWithContext2 != coroutine_suspended ? coroutine_suspended : objWithContext2;
        }
        PlaceholderKey placeholderKey2 = (PlaceholderKey) templateEditPlaceholderController$awaitAndShow$1.L$1;
        TemplateEditPlaceholderComposer.Request request3 = (TemplateEditPlaceholderComposer.Request) templateEditPlaceholderController$awaitAndShow$1.L$0;
        ResultKt.throwOnFailure(obj);
        placeholderKey = placeholderKey2;
        request = request3;
        CompletableDeferred completableDeferred2 = (CompletableDeferred) obj;
        if (completableDeferred2 == null) {
            return Boxing.boxBoolean(true);
        }
        templateEditPlaceholderController$awaitAndShow$1.L$0 = SpillingKt.nullOutSpilledVariable(request);
        templateEditPlaceholderController$awaitAndShow$1.L$1 = placeholderKey;
        templateEditPlaceholderController$awaitAndShow$1.L$2 = SpillingKt.nullOutSpilledVariable(completableDeferred2);
        templateEditPlaceholderController$awaitAndShow$1.label = 2;
        Object objAwait = completableDeferred2.await(templateEditPlaceholderController$awaitAndShow$1);
        if (objAwait != coroutine_suspended) {
            request2 = request;
            completableDeferred = completableDeferred2;
            obj = objAwait;
            Entry entry2 = (Entry) obj;
            MainCoroutineDispatcher immediate22 = Dispatchers.getMain().getImmediate();
            TemplateEditPlaceholderController$awaitAndShow$2 templateEditPlaceholderController$awaitAndShow$22 = new TemplateEditPlaceholderController$awaitAndShow$2(this, placeholderKey, entry2, null);
            templateEditPlaceholderController$awaitAndShow$1.L$0 = SpillingKt.nullOutSpilledVariable(request2);
            templateEditPlaceholderController$awaitAndShow$1.L$1 = SpillingKt.nullOutSpilledVariable(placeholderKey);
            templateEditPlaceholderController$awaitAndShow$1.L$2 = SpillingKt.nullOutSpilledVariable(completableDeferred);
            templateEditPlaceholderController$awaitAndShow$1.L$3 = SpillingKt.nullOutSpilledVariable(entry2);
            templateEditPlaceholderController$awaitAndShow$1.label = 3;
            Object objWithContext22 = BuildersKt.withContext(immediate22, templateEditPlaceholderController$awaitAndShow$22, templateEditPlaceholderController$awaitAndShow$1);
            if (objWithContext22 != coroutine_suspended) {
            }
        }
    }

    public final void u() {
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
        w();
        this.displayedEntry = null;
        Entry entry = this.cachedEntry;
        Bitmap bitmap = entry != null ? entry.getBitmap() : null;
        this.cachedEntry = null;
        if (bitmap != null) {
            z(bitmap);
        }
        if (this.attached) {
            this.previewHost.removeView(this.placeholderView);
            this.attached = false;
        }
    }

    public final void v() {
        if (this.attached) {
            return;
        }
        if (this.placeholderView.getParent() == null) {
            this.previewHost.addView(this.placeholderView);
        }
        this.attached = true;
    }

    public final void w() {
        this.placeholderView.setImageBitmap(null);
        this.placeholderView.setVisibility(8);
    }

    public final boolean x() {
        Bitmap bitmap;
        Entry entry = this.displayedEntry;
        return (entry == null || (bitmap = entry.getBitmap()) == null || bitmap.isRecycled() || this.placeholderView.getVisibility() != 0) ? false : true;
    }

    public final void y() {
        this.holding = false;
        this.desiredKey = null;
        this.displayedEntry = null;
        w();
        hnp.a("TemplateEditPlaceholderCtrl", "edit placeholder clear presented");
    }

    public final void z(final Bitmap bitmap) {
        this.mainHandler.post(new Runnable() { // from class: com.oplus.aiunit.vision.irm
            @Override // java.lang.Runnable
            public final void run() {
                TemplateEditPlaceholderController.A(this.i, bitmap);
            }
        });
    }
}
