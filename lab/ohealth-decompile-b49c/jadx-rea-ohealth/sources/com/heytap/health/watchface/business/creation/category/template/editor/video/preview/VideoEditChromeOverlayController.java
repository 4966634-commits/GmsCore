package com.heytap.health.watchface.business.creation.category.template.editor.video.preview;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.editor.video.preview.VideoEditChromeOverlayController;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotPreviewPipeline;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.oplus.aiunit.vision.ah5;
import com.oplus.aiunit.vision.com;
import com.oplus.aiunit.vision.m2n;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.qtm;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0004\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u0018¢\u0006\u0004\b\u001e\u0010\u001aJ\u0010\u0010\u001f\u001a\u00020\u0018H\u0082@¢\u0006\u0004\b\u001f\u0010\u001cJ\u000f\u0010 \u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010\u001aJ\u0019\u0010\"\u001a\u0004\u0018\u00010\u000e2\u0006\u0010!\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010*J \u0010+\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00104R\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00100R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00100R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00108R\u0018\u0010;\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010:R\u0014\u0010>\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010?¨\u0006A"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/video/preview/VideoEditChromeOverlayController;", "", "Landroidx/lifecycle/LifecycleCoroutineScope;", "scope", "Lkotlin/Function0;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController;", "previewControllerProvider", "Lcom/oplus/aiunit/vision/qnm;", "templateProvider", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "timeStateProvider", "", "deviceWidth", "deviceHeight", "Landroid/graphics/Bitmap;", "explicitTimeBitmapProvider", "", "timeAbovePortraitProvider", "Lcom/oplus/aiunit/vision/m2n;", "timeStyleResolver", "<init>", "(Landroidx/lifecycle/LifecycleCoroutineScope;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;IILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/oplus/aiunit/vision/m2n;)V", "r", "()Z", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "n", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", CmcdData.OBJECT_TYPE_MANIFEST, "o", "k", "isMulti", TtmlNode.TAG_P, "(Z)Landroid/graphics/Bitmap;", "bitmap", CmcdData.STREAM_TYPE_LIVE, "(Landroid/graphics/Bitmap;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;", "time", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;Z)Ljava/lang/String;", "q", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateTimeState;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroidx/lifecycle/LifecycleCoroutineScope;", "b", "Lkotlin/jvm/functions/Function0;", "c", "d", "e", "I", "f", "g", CmcdData.STREAMING_FORMAT_HLS, "Lcom/oplus/aiunit/vision/m2n;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "resolveJob", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "resolveMutex", "Ljava/lang/String;", "lastChromeKey", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoEditChromeOverlayController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditChromeOverlayController.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/preview/VideoEditChromeOverlayController\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,225:1\n116#2,11:226\n1#3:237\n326#4:238\n*S KotlinDebug\n*F\n+ 1 VideoEditChromeOverlayController.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/preview/VideoEditChromeOverlayController\n*L\n55#1:226,11\n208#1:238\n*E\n"})
/* loaded from: classes2.dex */
public final class VideoEditChromeOverlayController {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LifecycleCoroutineScope scope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<TemplateEditPreviewController> previewControllerProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<qnm> templateProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<TemplateTimeState> timeStateProvider;

    /* renamed from: e, reason: from kotlin metadata */
    public final int deviceWidth;

    /* renamed from: f, reason: from kotlin metadata */
    public final int deviceHeight;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function0<Bitmap> explicitTimeBitmapProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> timeAbovePortraitProvider;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final m2n timeStyleResolver;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Job resolveJob;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Mutex resolveMutex;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public String lastChromeKey;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function0 {
        public static final a i = new a();

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke() {
            return null;
        }
    }

    public VideoEditChromeOverlayController(@NotNull LifecycleCoroutineScope scope, @NotNull Function0<TemplateEditPreviewController> previewControllerProvider, @NotNull Function0<qnm> templateProvider, @NotNull Function0<TemplateTimeState> timeStateProvider, int i, int i2, @NotNull Function0<Bitmap> explicitTimeBitmapProvider, @NotNull Function0<Boolean> timeAbovePortraitProvider, @NotNull m2n timeStyleResolver) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(previewControllerProvider, "previewControllerProvider");
        Intrinsics.checkNotNullParameter(templateProvider, "templateProvider");
        Intrinsics.checkNotNullParameter(timeStateProvider, "timeStateProvider");
        Intrinsics.checkNotNullParameter(explicitTimeBitmapProvider, "explicitTimeBitmapProvider");
        Intrinsics.checkNotNullParameter(timeAbovePortraitProvider, "timeAbovePortraitProvider");
        Intrinsics.checkNotNullParameter(timeStyleResolver, "timeStyleResolver");
        this.scope = scope;
        this.previewControllerProvider = previewControllerProvider;
        this.templateProvider = templateProvider;
        this.timeStateProvider = timeStateProvider;
        this.deviceWidth = i;
        this.deviceHeight = i2;
        this.explicitTimeBitmapProvider = explicitTimeBitmapProvider;
        this.timeAbovePortraitProvider = timeAbovePortraitProvider;
        this.timeStyleResolver = timeStyleResolver;
        this.resolveMutex = MutexKt.Mutex$default(false, 1, null);
    }

    public static final boolean b() {
        return false;
    }

    public final void i() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new VideoEditChromeOverlayController$applyChromeOverlays$1(this, null), 3, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        if (r5.j1(r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(@NotNull Continuation<? super Unit> continuation) {
        VideoEditChromeOverlayController$applyChromeOverlaysAndAwait$1 videoEditChromeOverlayController$applyChromeOverlaysAndAwait$1;
        if (continuation instanceof VideoEditChromeOverlayController$applyChromeOverlaysAndAwait$1) {
            videoEditChromeOverlayController$applyChromeOverlaysAndAwait$1 = (VideoEditChromeOverlayController$applyChromeOverlaysAndAwait$1) continuation;
            int i = videoEditChromeOverlayController$applyChromeOverlaysAndAwait$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoEditChromeOverlayController$applyChromeOverlaysAndAwait$1.label = i - Integer.MIN_VALUE;
            } else {
                videoEditChromeOverlayController$applyChromeOverlaysAndAwait$1 = new VideoEditChromeOverlayController$applyChromeOverlaysAndAwait$1(this, continuation);
            }
        }
        Object obj = videoEditChromeOverlayController$applyChromeOverlaysAndAwait$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoEditChromeOverlayController$applyChromeOverlaysAndAwait$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            videoEditChromeOverlayController$applyChromeOverlaysAndAwait$1.label = 1;
            if (n(videoEditChromeOverlayController$applyChromeOverlaysAndAwait$1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        TemplateEditPreviewController templateEditPreviewControllerInvoke = this.previewControllerProvider.invoke();
        if (templateEditPreviewControllerInvoke == null) {
            return Unit.INSTANCE;
        }
        videoEditChromeOverlayController$applyChromeOverlaysAndAwait$1.label = 2;
    }

    public final void k() {
        Job job = this.resolveJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        boolean zBooleanValue = this.timeAbovePortraitProvider.invoke().booleanValue();
        String str = "none|" + zBooleanValue;
        if (Intrinsics.areEqual(this.lastChromeKey, str)) {
            return;
        }
        TemplateEditPreviewController templateEditPreviewControllerInvoke = this.previewControllerProvider.invoke();
        if (templateEditPreviewControllerInvoke != null) {
            templateEditPreviewControllerInvoke.D1(new TemplateEditPreviewController.EditVideoChrome(null, zBooleanValue, this.deviceWidth, this.deviceHeight, p(zBooleanValue), 1, null));
        }
        this.lastChromeKey = str;
    }

    public final TemplateTimeState l(Bitmap bitmap) {
        TemplateTimeState templateTimeStateInvoke = this.timeStateProvider.invoke();
        return TemplateTimeState.copy$default(templateTimeStateInvoke == null ? new TemplateTimeState(null, null, null, null, 0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null) : templateTimeStateInvoke, null, null, null, null, 0.0f, null, bitmap, null, Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(RangesKt.coerceAtLeast(this.deviceWidth, 1.0f)), Float.valueOf(RangesKt.coerceAtLeast(this.deviceHeight, 1.0f)), null, null, null, null, null, null, 258239, null);
    }

    public final void m() {
        Job job = this.resolveJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.resolveJob = null;
        this.lastChromeKey = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(@NotNull Continuation<? super Unit> continuation) throws Throwable {
        VideoEditChromeOverlayController$resolveChromeAndAwait$1 videoEditChromeOverlayController$resolveChromeAndAwait$1;
        Mutex mutex;
        int i;
        Throwable th;
        Mutex mutex2;
        if (continuation instanceof VideoEditChromeOverlayController$resolveChromeAndAwait$1) {
            videoEditChromeOverlayController$resolveChromeAndAwait$1 = (VideoEditChromeOverlayController$resolveChromeAndAwait$1) continuation;
            int i2 = videoEditChromeOverlayController$resolveChromeAndAwait$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                videoEditChromeOverlayController$resolveChromeAndAwait$1.label = i2 - Integer.MIN_VALUE;
            } else {
                videoEditChromeOverlayController$resolveChromeAndAwait$1 = new VideoEditChromeOverlayController$resolveChromeAndAwait$1(this, continuation);
            }
        }
        Object obj = videoEditChromeOverlayController$resolveChromeAndAwait$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = videoEditChromeOverlayController$resolveChromeAndAwait$1.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex = this.resolveMutex;
                videoEditChromeOverlayController$resolveChromeAndAwait$1.L$0 = mutex;
                videoEditChromeOverlayController$resolveChromeAndAwait$1.I$0 = 0;
                videoEditChromeOverlayController$resolveChromeAndAwait$1.label = 1;
                if (mutex.lock(null, videoEditChromeOverlayController$resolveChromeAndAwait$1) != coroutine_suspended) {
                    i = 0;
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) videoEditChromeOverlayController$resolveChromeAndAwait$1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock(null);
                    throw th;
                }
            }
            i = videoEditChromeOverlayController$resolveChromeAndAwait$1.I$0;
            Mutex mutex3 = (Mutex) videoEditChromeOverlayController$resolveChromeAndAwait$1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            MainCoroutineDispatcher main = Dispatchers.getMain();
            VideoEditChromeOverlayController$resolveChromeAndAwait$2$1 videoEditChromeOverlayController$resolveChromeAndAwait$2$1 = new VideoEditChromeOverlayController$resolveChromeAndAwait$2$1(this, null);
            videoEditChromeOverlayController$resolveChromeAndAwait$1.L$0 = mutex;
            videoEditChromeOverlayController$resolveChromeAndAwait$1.I$0 = i;
            videoEditChromeOverlayController$resolveChromeAndAwait$1.I$1 = 0;
            videoEditChromeOverlayController$resolveChromeAndAwait$1.label = 2;
            if (BuildersKt.withContext(main, videoEditChromeOverlayController$resolveChromeAndAwait$2$1, videoEditChromeOverlayController$resolveChromeAndAwait$1) != coroutine_suspended) {
                mutex2 = mutex;
                Unit unit2 = Unit.INSTANCE;
                mutex2.unlock(null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.unlock(null);
            throw th;
        }
    }

    public final Object o(Continuation<? super Unit> continuation) {
        boolean zBooleanValue = this.timeAbovePortraitProvider.invoke().booleanValue();
        Bitmap bitmapInvoke = this.explicitTimeBitmapProvider.invoke();
        if (bitmapInvoke == null || bitmapInvoke.isRecycled() || bitmapInvoke.getWidth() <= 0 || bitmapInvoke.getHeight() <= 0) {
            bitmapInvoke = null;
        }
        if (bitmapInvoke == null) {
            if (!r()) {
                k();
                return Unit.INSTANCE;
            }
            TemplateTimeState templateTimeStateInvoke = this.timeStateProvider.invoke();
            if (templateTimeStateInvoke == null) {
                k();
                return Unit.INSTANCE;
            }
            Object objQ = q(templateTimeStateInvoke, zBooleanValue, continuation);
            return objQ == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQ : Unit.INSTANCE;
        }
        Job job = this.resolveJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        String str = "explicit|" + zBooleanValue + "|" + bitmapInvoke.getGenerationId() + "|" + bitmapInvoke.getWidth() + "x" + bitmapInvoke.getHeight();
        if (Intrinsics.areEqual(this.lastChromeKey, str)) {
            return Unit.INSTANCE;
        }
        TemplateEditPreviewController templateEditPreviewControllerInvoke = this.previewControllerProvider.invoke();
        if (templateEditPreviewControllerInvoke != null) {
            templateEditPreviewControllerInvoke.D1(new TemplateEditPreviewController.EditVideoChrome(l(bitmapInvoke), zBooleanValue, this.deviceWidth, this.deviceHeight, p(zBooleanValue)));
        }
        this.lastChromeKey = str;
        return Unit.INSTANCE;
    }

    public final Bitmap p(boolean isMulti) {
        qnm qnmVarInvoke;
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette;
        com assetLoader;
        if (!isMulti || (qnmVarInvoke = this.templateProvider.invoke()) == null || (imagePalette = qnmVarInvoke.getImagePalette()) == null || (assetLoader = qnmVarInvoke.getAssetLoader()) == null) {
            return null;
        }
        return TemplateSlotPreviewPipeline.l(TemplateSlotPreviewPipeline.a, null, RangesKt.coerceAtLeast(this.deviceWidth, 1), RangesKt.coerceAtLeast(this.deviceHeight, 1), true, true, qtm.a.c(imagePalette, assetLoader), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(TemplateTimeState templateTimeState, boolean z, Continuation<? super Unit> continuation) {
        VideoEditChromeOverlayController$resolveTimeIntoChrome$1 videoEditChromeOverlayController$resolveTimeIntoChrome$1;
        boolean z2;
        TemplateTimeState templateTimeState2;
        TemplateEditPreviewController templateEditPreviewController;
        String str;
        if (continuation instanceof VideoEditChromeOverlayController$resolveTimeIntoChrome$1) {
            videoEditChromeOverlayController$resolveTimeIntoChrome$1 = (VideoEditChromeOverlayController$resolveTimeIntoChrome$1) continuation;
            int i = videoEditChromeOverlayController$resolveTimeIntoChrome$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                videoEditChromeOverlayController$resolveTimeIntoChrome$1.label = i - Integer.MIN_VALUE;
            } else {
                videoEditChromeOverlayController$resolveTimeIntoChrome$1 = new VideoEditChromeOverlayController$resolveTimeIntoChrome$1(this, continuation);
            }
        }
        VideoEditChromeOverlayController$resolveTimeIntoChrome$1 videoEditChromeOverlayController$resolveTimeIntoChrome$12 = videoEditChromeOverlayController$resolveTimeIntoChrome$1;
        Object objWithContext = videoEditChromeOverlayController$resolveTimeIntoChrome$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = videoEditChromeOverlayController$resolveTimeIntoChrome$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            TemplateEditPreviewController templateEditPreviewControllerInvoke = this.previewControllerProvider.invoke();
            if (templateEditPreviewControllerInvoke == null) {
                return Unit.INSTANCE;
            }
            Float width = templateTimeState.getWidth();
            Float height = templateTimeState.getHeight();
            if (width == null || height == null || width.floatValue() <= 0.0f || height.floatValue() <= 0.0f) {
                k();
                return Unit.INSTANCE;
            }
            String strS = s(templateTimeState, z);
            Bitmap bitmapD0 = templateEditPreviewControllerInvoke.D0();
            if (Intrinsics.areEqual(this.lastChromeKey, strS) && bitmapD0 != null && !bitmapD0.isRecycled()) {
                return Unit.INSTANCE;
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(this.deviceWidth, 1);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(this.deviceHeight, 1);
            Job job = this.resolveJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            qnm qnmVarInvoke = this.templateProvider.invoke();
            CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
            VideoEditChromeOverlayController$resolveTimeIntoChrome$bmp$1 videoEditChromeOverlayController$resolveTimeIntoChrome$bmp$1 = new VideoEditChromeOverlayController$resolveTimeIntoChrome$bmp$1(qnmVarInvoke, this, templateTimeState, iCoerceAtLeast, iCoerceAtLeast2, null);
            videoEditChromeOverlayController$resolveTimeIntoChrome$12.L$0 = templateTimeState;
            videoEditChromeOverlayController$resolveTimeIntoChrome$12.L$1 = templateEditPreviewControllerInvoke;
            videoEditChromeOverlayController$resolveTimeIntoChrome$12.L$2 = SpillingKt.nullOutSpilledVariable(width);
            videoEditChromeOverlayController$resolveTimeIntoChrome$12.L$3 = SpillingKt.nullOutSpilledVariable(height);
            videoEditChromeOverlayController$resolveTimeIntoChrome$12.L$4 = strS;
            videoEditChromeOverlayController$resolveTimeIntoChrome$12.L$5 = SpillingKt.nullOutSpilledVariable(bitmapD0);
            videoEditChromeOverlayController$resolveTimeIntoChrome$12.L$6 = SpillingKt.nullOutSpilledVariable(qnmVarInvoke);
            z2 = z;
            videoEditChromeOverlayController$resolveTimeIntoChrome$12.Z$0 = z2;
            videoEditChromeOverlayController$resolveTimeIntoChrome$12.I$0 = iCoerceAtLeast;
            videoEditChromeOverlayController$resolveTimeIntoChrome$12.I$1 = iCoerceAtLeast2;
            videoEditChromeOverlayController$resolveTimeIntoChrome$12.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcher, videoEditChromeOverlayController$resolveTimeIntoChrome$bmp$1, videoEditChromeOverlayController$resolveTimeIntoChrome$12);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            templateTimeState2 = templateTimeState;
            templateEditPreviewController = templateEditPreviewControllerInvoke;
            str = strS;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = videoEditChromeOverlayController$resolveTimeIntoChrome$12.Z$0;
            str = (String) videoEditChromeOverlayController$resolveTimeIntoChrome$12.L$4;
            templateEditPreviewController = (TemplateEditPreviewController) videoEditChromeOverlayController$resolveTimeIntoChrome$12.L$1;
            TemplateTimeState templateTimeState3 = (TemplateTimeState) videoEditChromeOverlayController$resolveTimeIntoChrome$12.L$0;
            ResultKt.throwOnFailure(objWithContext);
            templateTimeState2 = templateTimeState3;
        }
        boolean z3 = z2;
        Bitmap timeBp = (Bitmap) objWithContext;
        Bitmap bitmap = (timeBp == null && ((timeBp = templateTimeState2.getTimeBp()) == null || timeBp.isRecycled())) ? null : timeBp;
        if (!JobKt.isActive(videoEditChromeOverlayController$resolveTimeIntoChrome$12.get$context())) {
            return Unit.INSTANCE;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            k();
            return Unit.INSTANCE;
        }
        templateEditPreviewController.D1(new TemplateEditPreviewController.EditVideoChrome(TemplateTimeState.copy$default(templateTimeState2, null, null, null, null, 0.0f, null, bitmap, null, null, null, null, null, null, null, null, null, null, null, 262079, null), z3, this.deviceWidth, this.deviceHeight, p(z3)));
        this.lastChromeKey = str;
        return Unit.INSTANCE;
    }

    public final boolean r() {
        com.heytap.health.watchface.business.creation.category.template.engine.palette.a imagePalette;
        qnm qnmVarInvoke = this.templateProvider.invoke();
        boolean z = false;
        if (qnmVarInvoke != null && (imagePalette = qnmVarInvoke.getImagePalette()) != null && !imagePalette.getShowTimeOverlayInImageEditor()) {
            z = true;
        }
        return !z;
    }

    public final String s(TemplateTimeState time, boolean isMulti) {
        return "time|" + isMulti + '|' + time.getTimeStyleId() + '|' + time.getFontId() + '|' + time.getFontWeightId() + '|' + time.getColorHex() + '|' + time.getFinalColorHex() + '|' + time.getSource() + '|' + time.getStartX() + '|' + time.getStartY() + '|' + time.getWidth() + '|' + time.getHeight();
    }

    public /* synthetic */ VideoEditChromeOverlayController(LifecycleCoroutineScope lifecycleCoroutineScope, Function0 function0, Function0 function02, Function0 function03, int i, int i2, Function0 function04, Function0 function05, m2n m2nVar, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(lifecycleCoroutineScope, function0, function02, function03, i, i2, (i3 & 64) != 0 ? a.i : function04, (i3 & 128) != 0 ? new Function0() { // from class: com.oplus.aiunit.vision.jfo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(VideoEditChromeOverlayController.b());
            }
        } : function05, (i3 & 256) != 0 ? new ah5() : m2nVar);
    }
}
