package com.heytap.health.watchface.business.creation.category.template.editor.image;

import android.graphics.Path;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditKind;
import com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditActionStrategy;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.ImageDetectPipelineUseCase;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.QueryStrokeCapabilityUseCase;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.RenderStrokeUseCase;
import com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.StrokeParams;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.ApplyCutoutRequest;
import com.oplus.aiunit.vision.ApplyDofRequest;
import com.oplus.aiunit.vision.ApplyStrokeRequest;
import com.oplus.aiunit.vision.CachedContourResult;
import com.oplus.aiunit.vision.CommitChangesRequest;
import com.oplus.aiunit.vision.DetectRequest;
import com.oplus.aiunit.vision.DetectResult;
import com.oplus.aiunit.vision.DiscardChangesRequest;
import com.oplus.aiunit.vision.ImageDetectPipelineResult;
import com.oplus.aiunit.vision.MaskOpaqueBounds;
import com.oplus.aiunit.vision.MediaEditDofTogglePlan;
import com.oplus.aiunit.vision.MediaEditSessionContext;
import com.oplus.aiunit.vision.MediaEditUiState;
import com.oplus.aiunit.vision.SmartTransform;
import com.oplus.aiunit.vision.StrokeApplyPlan;
import com.oplus.aiunit.vision.StrokeCapabilitySnapshot;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.osh;
import com.oplus.aiunit.vision.otm;
import com.oplus.aiunit.vision.q83;
import com.oplus.aiunit.vision.unb;
import com.oplus.aiunit.vision.vnb;
import com.oplus.aiunit.vision.wp3;
import com.oplus.aiunit.vision.yr6;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001YB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0015H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\u001cH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u001fH\u0096@¢\u0006\u0004\b \u0010!J\u0018\u0010$\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\"H\u0096@¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b.\u0010/J/\u00107\u001a\u0002062\u0006\u00100\u001a\u00020\u00162\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u0002012\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b7\u00108J\u0010\u0010:\u001a\u000209H\u0096@¢\u0006\u0004\b:\u0010;R\u001a\u0010A\u001a\u00020<8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001b\u0010F\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010PR\u0018\u0010S\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010RR\u0018\u0010T\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010RR\u0018\u0010V\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010W¨\u0006Z"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditActionStrategy;", "Lcom/oplus/aiunit/vision/vnb;", "<init>", "()V", "Lcom/oplus/aiunit/vision/bp5;", "Lcom/oplus/aiunit/vision/qk2;", "y", "(Lcom/oplus/aiunit/vision/bp5;)Lcom/oplus/aiunit/vision/qk2;", "Lcom/oplus/aiunit/vision/v9b;", "t", "()Lcom/oplus/aiunit/vision/v9b;", "v", "u", "()Lcom/oplus/aiunit/vision/qk2;", "Lcom/oplus/aiunit/vision/phj;", "w", "()Lcom/oplus/aiunit/vision/phj;", "Lcom/oplus/aiunit/vision/ap5;", "request", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/ap5;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/bm0;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "k", "(Lcom/oplus/aiunit/vision/bm0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/am0;", "f", "(Lcom/oplus/aiunit/vision/am0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/gm0;", "o", "(Lcom/oplus/aiunit/vision/gm0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/vh3;", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/vh3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/ja6;", "", "n", "(Lcom/oplus/aiunit/vision/ja6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "release", "", CmcdData.STREAMING_FORMAT_HLS, "()I", "j", "Lcom/oplus/aiunit/vision/mob;", "uiState", "Lcom/oplus/aiunit/vision/fob;", "g", "(Lcom/oplus/aiunit/vision/mob;)Lcom/oplus/aiunit/vision/fob;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;", "previousParams", "nextParams", "", "dofEnabled", "Lcom/oplus/aiunit/vision/fql;", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/StrokeParams;Z)Lcom/oplus/aiunit/vision/fql;", "Lcom/oplus/aiunit/vision/gql;", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "getKind", "()Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "kind", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/QueryStrokeCapabilityUseCase;", "Lkotlin/Lazy;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/QueryStrokeCapabilityUseCase;", "queryStrokeCapabilityUseCase", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/ImageDetectPipelineUseCase;", "d", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/ImageDetectPipelineUseCase;", "imageDetectPipelineUseCase", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/RenderStrokeUseCase;", "e", "Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/RenderStrokeUseCase;", "renderStrokeUseCase", "Lcom/oplus/aiunit/vision/wp3;", "Lcom/oplus/aiunit/vision/wp3;", "composeImageSlotLayersUseCase", "Lcom/oplus/aiunit/vision/v9b;", "cachedBgMaskOpaqueBounds", "cachedFgMaskOpaqueBounds", "Lcom/oplus/aiunit/vision/qk2;", "cachedContour", "Lcom/oplus/aiunit/vision/phj;", "cachedSmartLayoutDebug", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageEditActionStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageEditActionStrategy.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditActionStrategy\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,247:1\n1#2:248\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageEditActionStrategy implements vnb {
    public static final int l = 8;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final MediaEditKind kind = MediaEditKind.IMAGE;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy queryStrokeCapabilityUseCase = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.s0a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ImageEditActionStrategy.x();
        }
    });

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ImageDetectPipelineUseCase imageDetectPipelineUseCase = new ImageDetectPipelineUseCase();

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final RenderStrokeUseCase renderStrokeUseCase = new RenderStrokeUseCase(null, 1, 0 == true ? 1 : 0);

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final wp3 composeImageSlotLayersUseCase = new wp3();

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public volatile MaskOpaqueBounds cachedBgMaskOpaqueBounds;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public volatile MaskOpaqueBounds cachedFgMaskOpaqueBounds;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public volatile CachedContourResult cachedContour;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public volatile SmartTransform cachedSmartLayoutDebug;

    public static final QueryStrokeCapabilityUseCase x() {
        return new QueryStrokeCapabilityUseCase(null, 1, null);
    }

    @Override // com.oplus.aiunit.vision.vnb
    public void a() {
        super.a();
    }

    @Override // com.oplus.aiunit.vision.vnb
    @NotNull
    public q83 b(@NotNull TemplateImageItem templateImageItem, @NotNull nsh nshVar, @NotNull StrokeParams strokeParams) {
        return super.b(templateImageItem, nshVar, strokeParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.vnb
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(@NotNull Continuation<? super StrokeCapabilitySnapshot> continuation) throws Throwable {
        ImageEditActionStrategy$queryStrokeCapability$1 imageEditActionStrategy$queryStrokeCapability$1;
        if (continuation instanceof ImageEditActionStrategy$queryStrokeCapability$1) {
            imageEditActionStrategy$queryStrokeCapability$1 = (ImageEditActionStrategy$queryStrokeCapability$1) continuation;
            int i = imageEditActionStrategy$queryStrokeCapability$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                imageEditActionStrategy$queryStrokeCapability$1.label = i - Integer.MIN_VALUE;
            } else {
                imageEditActionStrategy$queryStrokeCapability$1 = new ImageEditActionStrategy$queryStrokeCapability$1(this, continuation);
            }
        }
        Object objA = imageEditActionStrategy$queryStrokeCapability$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = imageEditActionStrategy$queryStrokeCapability$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            QueryStrokeCapabilityUseCase queryStrokeCapabilityUseCaseS = s();
            imageEditActionStrategy$queryStrokeCapability$1.label = 1;
            objA = queryStrokeCapabilityUseCaseS.a(imageEditActionStrategy$queryStrokeCapability$1);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        QueryStrokeCapabilityUseCase.Capability capability = (QueryStrokeCapabilityUseCase.Capability) objA;
        return new StrokeCapabilitySnapshot(capability.getSupported(), capability.getSupportDynamic(), capability.a());
    }

    @Override // com.oplus.aiunit.vision.vnb
    public void d(@NotNull MediaEditSessionContext mediaEditSessionContext) {
        super.d(mediaEditSessionContext);
    }

    @Override // com.oplus.aiunit.vision.vnb
    @NotNull
    public q83 e(@NotNull TemplateImageItem templateImageItem, @NotNull nsh nshVar) {
        return super.e(templateImageItem, nshVar);
    }

    @Override // com.oplus.aiunit.vision.vnb
    @Nullable
    public Object f(@NotNull ApplyCutoutRequest am0Var, @NotNull Continuation<? super TemplateImageItem> continuation) {
        String bgColor;
        Integer numA = am0Var.getBgColor();
        if (numA != null) {
            bgColor = otm.a.a(numA.intValue());
        } else {
            bgColor = null;
        }
        yr6.a.d("ImageEditActionStrategy", "applyCutout widgetId=" + am0Var.getItem().getWidgetId() + " enabled=" + am0Var.getEnabled() + " bgColor=" + bgColor);
        TemplateImageItem templateImageItemC = am0Var.getItem();
        boolean zB = am0Var.getEnabled();
        if (bgColor == null) {
            bgColor = am0Var.getItem().getBgColor();
        }
        return TemplateImageItem.copy$default(templateImageItemC, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, zB, 0.0f, 0.0f, 0.0f, 0, 0, bgColor, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -261, 3, null);
    }

    @Override // com.oplus.aiunit.vision.vnb
    @NotNull
    public MediaEditDofTogglePlan g(@NotNull MediaEditUiState uiState) {
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        boolean z = false;
        if ((!uiState.getDofUserPrefer() || uiState.getDofState()) && !uiState.getDofUserPrefer()) {
            z = true;
        }
        return new MediaEditDofTogglePlan(false, null, z, false, false, Integer.valueOf(R$string.watch_face_video_ai_matting), 16, null);
    }

    @Override // com.oplus.aiunit.vision.vnb
    @NotNull
    public MediaEditKind getKind() {
        return this.kind;
    }

    @Override // com.oplus.aiunit.vision.vnb
    public int h() {
        return R$string.watch_face_video_ai_matting;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.aiunit.vision.vnb
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object i(@NotNull DetectRequest detectRequest, @NotNull Continuation<? super DetectResult> continuation) {
        ImageEditActionStrategy$detect$1 imageEditActionStrategy$detect$1;
        ImageDetectPipelineResult imageDetectPipelineResult;
        MaskOpaqueBounds maskOpaqueBounds;
        DetectRequest detectRequest2;
        ImageDetectPipelineResult imageDetectPipelineResult2;
        DetectResult detectResult;
        if (continuation instanceof ImageEditActionStrategy$detect$1) {
            imageEditActionStrategy$detect$1 = (ImageEditActionStrategy$detect$1) continuation;
            int i = imageEditActionStrategy$detect$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                imageEditActionStrategy$detect$1.label = i - Integer.MIN_VALUE;
            } else {
                imageEditActionStrategy$detect$1 = new ImageEditActionStrategy$detect$1(this, continuation);
            }
        }
        Object objL = imageEditActionStrategy$detect$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = imageEditActionStrategy$detect$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objL);
            ImageDetectPipelineUseCase imageDetectPipelineUseCase = this.imageDetectPipelineUseCase;
            imageEditActionStrategy$detect$1.L$0 = detectRequest;
            imageEditActionStrategy$detect$1.label = 1;
            objL = imageDetectPipelineUseCase.l(detectRequest, imageEditActionStrategy$detect$1);
            if (objL != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            imageDetectPipelineResult2 = (ImageDetectPipelineResult) imageEditActionStrategy$detect$1.L$1;
            detectRequest2 = (DetectRequest) imageEditActionStrategy$detect$1.L$0;
            ResultKt.throwOnFailure(objL);
            maskOpaqueBounds = (MaskOpaqueBounds) objL;
            imageDetectPipelineResult = imageDetectPipelineResult2;
            detectRequest = detectRequest2;
            detectResult = imageDetectPipelineResult.getDetectResult();
            if (!detectRequest.getItem().isCoop() && (detectResult.getDofBitmap() == null || detectResult.getContourPath() == null)) {
                return detectResult;
            }
            this.cachedContour = y(detectResult);
            this.cachedBgMaskOpaqueBounds = imageDetectPipelineResult.getBgMaskOpaqueBounds();
            this.cachedFgMaskOpaqueBounds = maskOpaqueBounds;
            this.cachedSmartLayoutDebug = imageDetectPipelineResult.getSmartLayoutDebug();
            yr6 yr6Var = yr6.a;
            boolean z = this.cachedContour != null;
            String widgetId = detectRequest.getItem().getWidgetId();
            CachedContourResult cachedContourResult = this.cachedContour;
            int imageWidth = cachedContourResult == null ? cachedContourResult.getImageWidth() : 0;
            CachedContourResult cachedContourResult2 = this.cachedContour;
            yr6Var.d("ImageEditActionStrategy", "contour cached ready=" + z + " widgetId=" + widgetId + " size=" + imageWidth + "x" + (cachedContourResult2 != null ? cachedContourResult2.getImageHeight() : 0));
            return detectResult;
        }
        detectRequest = (DetectRequest) imageEditActionStrategy$detect$1.L$0;
        ResultKt.throwOnFailure(objL);
        imageDetectPipelineResult = (ImageDetectPipelineResult) objL;
        maskOpaqueBounds = null;
        if (detectRequest.getItem().isCoop()) {
            CoroutineDispatcher io2 = Dispatchers.getIO();
            ImageEditActionStrategy$detect$fgMaskOpaqueBounds$1 imageEditActionStrategy$detect$fgMaskOpaqueBounds$1 = new ImageEditActionStrategy$detect$fgMaskOpaqueBounds$1(detectRequest, null);
            imageEditActionStrategy$detect$1.L$0 = detectRequest;
            imageEditActionStrategy$detect$1.L$1 = imageDetectPipelineResult;
            imageEditActionStrategy$detect$1.label = 2;
            Object objWithContext = BuildersKt.withContext(io2, imageEditActionStrategy$detect$fgMaskOpaqueBounds$1, imageEditActionStrategy$detect$1);
            if (objWithContext != coroutine_suspended) {
                detectRequest2 = detectRequest;
                imageDetectPipelineResult2 = imageDetectPipelineResult;
                objL = objWithContext;
                maskOpaqueBounds = (MaskOpaqueBounds) objL;
                imageDetectPipelineResult = imageDetectPipelineResult2;
                detectRequest = detectRequest2;
            }
            return coroutine_suspended;
        }
        detectResult = imageDetectPipelineResult.getDetectResult();
        if (!detectRequest.getItem().isCoop()) {
        }
        this.cachedContour = y(detectResult);
        this.cachedBgMaskOpaqueBounds = imageDetectPipelineResult.getBgMaskOpaqueBounds();
        this.cachedFgMaskOpaqueBounds = maskOpaqueBounds;
        this.cachedSmartLayoutDebug = imageDetectPipelineResult.getSmartLayoutDebug();
        yr6 yr6Var2 = yr6.a;
        if (this.cachedContour != null) {
        }
        String widgetId2 = detectRequest.getItem().getWidgetId();
        CachedContourResult cachedContourResult3 = this.cachedContour;
        if (cachedContourResult3 == null) {
        }
        CachedContourResult cachedContourResult22 = this.cachedContour;
        if (cachedContourResult22 != null) {
        }
        yr6Var2.d("ImageEditActionStrategy", "contour cached ready=" + z + " widgetId=" + widgetId2 + " size=" + imageWidth + "x" + (cachedContourResult22 != null ? cachedContourResult22.getImageHeight() : 0));
        return detectResult;
    }

    @Override // com.oplus.aiunit.vision.vnb
    public int j() {
        return R$string.watch_face_video_ai_matting;
    }

    @Override // com.oplus.aiunit.vision.vnb
    @Nullable
    public Object k(@NotNull ApplyDofRequest bm0Var, @NotNull Continuation<? super TemplateImageItem> continuation) {
        yr6.a.d("ImageEditActionStrategy", "applyDof widgetId=" + bm0Var.getItem().getWidgetId() + " enabled=" + bm0Var.getEnabled() + " prev=" + bm0Var.getItem().getDofEnabled());
        return TemplateImageItem.copy$default(bm0Var.getItem(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, bm0Var.getEnabled(), false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -268435457, -1, 3, null);
    }

    @Override // com.oplus.aiunit.vision.vnb
    @NotNull
    public q83 l(@NotNull TemplateImageItem templateImageItem, @NotNull nsh nshVar) {
        return super.l(templateImageItem, nshVar);
    }

    @Override // com.oplus.aiunit.vision.vnb
    @NotNull
    public StrokeApplyPlan m(@NotNull TemplateImageItem item, @NotNull StrokeParams previousParams, @NotNull StrokeParams nextParams, boolean dofEnabled) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(previousParams, "previousParams");
        Intrinsics.checkNotNullParameter(nextParams, "nextParams");
        return new StrokeApplyPlan(!(previousParams.getEnabled() && nextParams.getEnabled() && StrokeParams.INSTANCE.c(nextParams, previousParams)), Dispatchers.getIO(), Integer.valueOf(R$string.watch_face_video_ai_matting));
    }

    @Override // com.oplus.aiunit.vision.vnb
    @Nullable
    public Object n(@NotNull DiscardChangesRequest ja6Var, @NotNull Continuation<? super Unit> continuation) {
        yr6.a.d("ImageEditActionStrategy", "discardChanges widgetId=" + ja6Var.getItem().getWidgetId());
        osh.a(ja6Var.getFileStore());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // com.oplus.aiunit.vision.vnb
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object o(@NotNull ApplyStrokeRequest gm0Var, @NotNull Continuation<? super TemplateImageItem> continuation) {
        ImageEditActionStrategy$applyStroke$1 imageEditActionStrategy$applyStroke$1;
        TemplateImageItem templateImageItem;
        if (continuation instanceof ImageEditActionStrategy$applyStroke$1) {
            imageEditActionStrategy$applyStroke$1 = (ImageEditActionStrategy$applyStroke$1) continuation;
            int i = imageEditActionStrategy$applyStroke$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                imageEditActionStrategy$applyStroke$1.label = i - Integer.MIN_VALUE;
            } else {
                imageEditActionStrategy$applyStroke$1 = new ImageEditActionStrategy$applyStroke$1(this, continuation);
            }
        }
        ImageEditActionStrategy$applyStroke$1 imageEditActionStrategy$applyStroke$12 = imageEditActionStrategy$applyStroke$1;
        Object obj = imageEditActionStrategy$applyStroke$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = imageEditActionStrategy$applyStroke$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateImageItem templateImageItemB = gm0Var.getItem();
            StrokeParams strokeParamsC = gm0Var.getParams();
            yr6 yr6Var = yr6.a;
            yr6Var.d("ImageEditActionStrategy", "applyStroke begin widgetId=" + templateImageItemB.getWidgetId() + " enabled=" + strokeParamsC.getEnabled() + " style=" + strokeParamsC.getStyle() + " width=" + strokeParamsC.getStrokeWidth());
            if (!strokeParamsC.getEnabled()) {
                return TemplateImageItem.copy$default(templateImageItemB, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -536870913, 2, null);
            }
            CachedContourResult cachedContourResult = this.cachedContour;
            Path contourPath = cachedContourResult != null ? cachedContourResult.getContourPath() : null;
            if (contourPath == null || contourPath.isEmpty()) {
                yr6Var.c("ImageEditActionStrategy", "applyStroke contour not ready widgetId=" + templateImageItemB.getWidgetId());
                return null;
            }
            RenderStrokeUseCase renderStrokeUseCase = this.renderStrokeUseCase;
            nsh nshVarA = gm0Var.getFileStore();
            imageEditActionStrategy$applyStroke$12.L$0 = SpillingKt.nullOutSpilledVariable(gm0Var);
            imageEditActionStrategy$applyStroke$12.L$1 = templateImageItemB;
            imageEditActionStrategy$applyStroke$12.L$2 = SpillingKt.nullOutSpilledVariable(strokeParamsC);
            imageEditActionStrategy$applyStroke$12.L$3 = SpillingKt.nullOutSpilledVariable(contourPath);
            imageEditActionStrategy$applyStroke$12.label = 1;
            Object objH = RenderStrokeUseCase.h(renderStrokeUseCase, templateImageItemB, strokeParamsC, nshVarA, null, contourPath, imageEditActionStrategy$applyStroke$12, 8, null);
            if (objH == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objH;
            templateImageItem = templateImageItemB;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TemplateImageItem templateImageItem2 = (TemplateImageItem) imageEditActionStrategy$applyStroke$12.L$1;
            ResultKt.throwOnFailure(obj);
            templateImageItem = templateImageItem2;
        }
        RenderStrokeUseCase.Result result = (RenderStrokeUseCase.Result) obj;
        if (result == null) {
            yr6.a.c("ImageEditActionStrategy", "applyStroke render failed widgetId=" + templateImageItem.getWidgetId());
            return null;
        }
        yr6 yr6Var2 = yr6.a;
        yr6Var2.d("ImageEditActionStrategy", "applyStroke done widgetId=" + templateImageItem.getWidgetId() + " outline=" + yr6Var2.a(result.getBitmap()) + " path=" + result.getPersistedPath());
        return TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, result.getPersistedPath(), null, null, result.getBitmap(), null, -1, -536870913, 2, null);
    }

    @Override // com.oplus.aiunit.vision.vnb
    @Nullable
    public Object p(@NotNull CommitChangesRequest vh3Var, @NotNull Continuation<? super TemplateImageItem> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new ImageEditActionStrategy$commitChanges$2(vh3Var, this, null), continuation);
    }

    @Override // com.oplus.aiunit.vision.vnb
    public void release() {
        this.cachedContour = null;
        this.cachedBgMaskOpaqueBounds = null;
        this.cachedFgMaskOpaqueBounds = null;
        this.cachedSmartLayoutDebug = null;
        this.imageDetectPipelineUseCase.q();
        this.renderStrokeUseCase.l();
        yr6.a.d("ImageEditActionStrategy", "release");
    }

    public final QueryStrokeCapabilityUseCase s() {
        return (QueryStrokeCapabilityUseCase) this.queryStrokeCapabilityUseCase.getValue();
    }

    @Nullable
    /* renamed from: t, reason: from getter */
    public final MaskOpaqueBounds getCachedBgMaskOpaqueBounds() {
        return this.cachedBgMaskOpaqueBounds;
    }

    @Nullable
    /* renamed from: u, reason: from getter */
    public final CachedContourResult getCachedContour() {
        return this.cachedContour;
    }

    @Nullable
    /* renamed from: v, reason: from getter */
    public final MaskOpaqueBounds getCachedFgMaskOpaqueBounds() {
        return this.cachedFgMaskOpaqueBounds;
    }

    @Nullable
    /* renamed from: w, reason: from getter */
    public final SmartTransform getCachedSmartLayoutDebug() {
        return this.cachedSmartLayoutDebug;
    }

    public final CachedContourResult y(DetectResult detectResult) {
        Path contourPath;
        if (unb.b(detectResult) && (contourPath = detectResult.getContourPath()) != null) {
            return new CachedContourResult(new Path(contourPath), detectResult.getImageWidth(), detectResult.getImageHeight());
        }
        return null;
    }
}
