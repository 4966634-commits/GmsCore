package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.graphics.Bitmap;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateStaticStrokeClient;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.hnp;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel$requestStaticStroke$1", f = "ImgTempEditViewModel.kt", i = {0, 1, 1, 1, 1, 1}, l = {265, 301}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "state", "template", "dofBmp", TtmlNode.ATTR_TTS_ORIGIN}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4"})
@SourceDebugExtension({"SMAP\nImgTempEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImgTempEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$requestStaticStroke$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,1806:1\n230#2,5:1807\n230#2,5:1812\n230#2,5:1817\n230#2,5:1822\n*S KotlinDebug\n*F\n+ 1 ImgTempEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$requestStaticStroke$1\n*L\n270#1:1807,5\n300#1:1812,5\n321#1:1817,5\n336#1:1822,5\n*E\n"})
/* loaded from: classes2.dex */
final class ImgTempEditViewModel$requestStaticStroke$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $immediate;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ ImgTempEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImgTempEditViewModel$requestStaticStroke$1(boolean z, ImgTempEditViewModel imgTempEditViewModel, Continuation<? super ImgTempEditViewModel$requestStaticStroke$1> continuation) {
        super(2, continuation);
        this.$immediate = z;
        this.this$0 = imgTempEditViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImgTempEditViewModel$requestStaticStroke$1 imgTempEditViewModel$requestStaticStroke$1 = new ImgTempEditViewModel$requestStaticStroke$1(this.$immediate, this.this$0, continuation);
        imgTempEditViewModel$requestStaticStroke$1.L$0 = obj;
        return imgTempEditViewModel$requestStaticStroke$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0245  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        TemplateImageItem template;
        Object value;
        Object objWithContext;
        ImgTempEditViewModel.UIEditData uIEditData;
        Object value2;
        TemplateStaticStrokeClient.StrokeRenderResult strokeRenderResult;
        Object value3;
        ImgTempEditViewModel.UIEditData uIEditData2;
        TemplateImageItem templateImageItemCopy$default;
        Object value4;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.$immediate) {
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(300L, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                TemplateImageItem templateImageItem = (TemplateImageItem) this.L$2;
                uIEditData = (ImgTempEditViewModel.UIEditData) this.L$1;
                ResultKt.throwOnFailure(obj);
                template = templateImageItem;
                objWithContext = obj;
                strokeRenderResult = (TemplateStaticStrokeClient.StrokeRenderResult) objWithContext;
                if (strokeRenderResult != null) {
                    hnp.g(this.this$0.getTAG(), "requestStaticStroke failed widgetId=" + template.getWidgetId());
                    hnp.g("strokePreview", "requestStaticStroke failed style=" + uIEditData.getStrokeParams().getStyle() + " maskPath=" + template.getDofMaskPath());
                    MutableStateFlow mutableStateFlow = this.this$0._uiState;
                    do {
                        value4 = mutableStateFlow.getValue();
                    } while (!mutableStateFlow.compareAndSet(value4, ImgTempEditViewModel.UIEditData.b((ImgTempEditViewModel.UIEditData) value4, null, null, false, false, false, null, 0, 0, null, null, null, null, null, false, false, false, null, 122879, null)));
                    return Unit.INSTANCE;
                }
                this.this$0.M();
                hnp.d(this.this$0.getTAG(), "requestStaticStroke done widgetId=" + template.getWidgetId() + " path=" + strokeRenderResult.getPersistedPath() + " bmp=" + strokeRenderResult.getBitmap().getWidth() + "x" + strokeRenderResult.getBitmap().getHeight());
                hnp.d("strokePreview", "requestStaticStroke done style=" + uIEditData.getStrokeParams().getStyle() + " bmp=" + strokeRenderResult.getBitmap().getWidth() + "x" + strokeRenderResult.getBitmap().getHeight() + " borderId=" + System.identityHashCode(strokeRenderResult.getBitmap()) + " path=" + strokeRenderResult.getPersistedPath());
                MutableStateFlow mutableStateFlow2 = this.this$0._uiState;
                do {
                    value3 = mutableStateFlow2.getValue();
                    uIEditData2 = (ImgTempEditViewModel.UIEditData) value3;
                    TemplateImageItem template2 = uIEditData2.getTemplate();
                    templateImageItemCopy$default = template2 != null ? TemplateImageItem.copy$default(template2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, uIEditData2.getStrokeParams(), strokeRenderResult.getPersistedPath(), null, null, strokeRenderResult.getBitmap(), null, -1, -805306369, 2, null) : null;
                    if (templateImageItemCopy$default != null) {
                        templateImageItemCopy$default.setBorderDofBitmap(strokeRenderResult.getBitmap());
                    }
                } while (!mutableStateFlow2.compareAndSet(value3, ImgTempEditViewModel.UIEditData.b(uIEditData2, templateImageItemCopy$default, null, false, false, false, null, 0, 0, null, null, null, null, strokeRenderResult.getBitmap(), false, false, false, null, 118782, null)));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        ImgTempEditViewModel.UIEditData uIEditData3 = (ImgTempEditViewModel.UIEditData) this.this$0._uiState.getValue();
        if (!uIEditData3.getStrokeParams().getEnabled()) {
            hnp.a(this.this$0.getTAG(), "requestStaticStroke skip: disabled");
            hnp.d("strokePreview", "requestStaticStroke skip disabled");
            MutableStateFlow mutableStateFlow3 = this.this$0._uiState;
            do {
                value2 = mutableStateFlow3.getValue();
            } while (!mutableStateFlow3.compareAndSet(value2, ImgTempEditViewModel.UIEditData.b((ImgTempEditViewModel.UIEditData) value2, null, null, false, false, false, null, 0, 0, null, null, null, null, null, false, false, false, null, 122879, null)));
            return Unit.INSTANCE;
        }
        if (!uIEditData3.getStrokeCapabilitySupported()) {
            hnp.g(this.this$0.getTAG(), "requestStaticStroke skip: capability unsupported");
            hnp.g("strokePreview", "requestStaticStroke skip capability unsupported");
            return Unit.INSTANCE;
        }
        template = uIEditData3.getTemplate();
        if (template == null) {
            hnp.g("strokePreview", "requestStaticStroke skip template null");
            return Unit.INSTANCE;
        }
        Bitmap dofBitmap = uIEditData3.getDofBitmap();
        if (dofBitmap == null) {
            hnp.g(this.this$0.getTAG(), "requestStaticStroke skip: dofBitmap null widgetId=" + template.getWidgetId());
            hnp.g("strokePreview", "requestStaticStroke skip dofBitmap null");
            return Unit.INSTANCE;
        }
        Bitmap origin = template.getOrigin();
        if (origin == null) {
            hnp.g(this.this$0.getTAG(), "requestStaticStroke skip: origin null widgetId=" + template.getWidgetId());
            hnp.g("strokePreview", "requestStaticStroke skip origin null");
            return Unit.INSTANCE;
        }
        hnp.d(this.this$0.getTAG(), "requestStaticStroke start widgetId=" + template.getWidgetId() + " immediate=" + this.$immediate + " maskPath=" + template.getDofMaskPath());
        MutableStateFlow mutableStateFlow4 = this.this$0._uiState;
        do {
            value = mutableStateFlow4.getValue();
        } while (!mutableStateFlow4.compareAndSet(value, ImgTempEditViewModel.UIEditData.b((ImgTempEditViewModel.UIEditData) value, null, null, false, false, false, null, 0, 0, null, null, null, null, null, true, false, false, null, 122879, null)));
        CoroutineDispatcher io2 = Dispatchers.getIO();
        ImgTempEditViewModel$requestStaticStroke$1$result$1 imgTempEditViewModel$requestStaticStroke$1$result$1 = new ImgTempEditViewModel$requestStaticStroke$1$result$1(this.this$0, dofBitmap, template, origin, uIEditData3, null);
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = uIEditData3;
        this.L$2 = template;
        this.L$3 = SpillingKt.nullOutSpilledVariable(dofBitmap);
        this.L$4 = SpillingKt.nullOutSpilledVariable(origin);
        this.label = 2;
        objWithContext = BuildersKt.withContext(io2, imgTempEditViewModel$requestStaticStroke$1$result$1, this);
        if (objWithContext != coroutine_suspended) {
            uIEditData = uIEditData3;
            strokeRenderResult = (TemplateStaticStrokeClient.StrokeRenderResult) objWithContext;
            if (strokeRenderResult != null) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ImgTempEditViewModel$requestStaticStroke$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
