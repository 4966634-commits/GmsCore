package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import android.graphics.Bitmap;
import android.net.Uri;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateVideoMattingCache;
import com.oplus.aiunit.vision.g0n;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.otm;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.ImgTempEditViewModel$onUserPickedVideo$2", f = "ImgTempEditViewModel.kt", i = {}, l = {463}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nImgTempEditViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImgTempEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$onUserPickedVideo$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,1806:1\n230#2,5:1807\n*S KotlinDebug\n*F\n+ 1 ImgTempEditViewModel.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/image/ImgTempEditViewModel$onUserPickedVideo$2\n*L\n474#1:1807,5\n*E\n"})
/* loaded from: classes2.dex */
final class ImgTempEditViewModel$onUserPickedVideo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $bgMask;
    final /* synthetic */ Bitmap $border;
    final /* synthetic */ String $portraitPath;
    final /* synthetic */ String $slotKey;
    final /* synthetic */ String $templateSaveDirPath;
    final /* synthetic */ Uri $uri;
    final /* synthetic */ Bitmap $videoFgMask;
    final /* synthetic */ String $videoUriStr;
    int label;
    final /* synthetic */ ImgTempEditViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImgTempEditViewModel$onUserPickedVideo$2(ImgTempEditViewModel imgTempEditViewModel, Uri uri, String str, String str2, String str3, String str4, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, Continuation<? super ImgTempEditViewModel$onUserPickedVideo$2> continuation) {
        super(2, continuation);
        this.this$0 = imgTempEditViewModel;
        this.$uri = uri;
        this.$slotKey = str;
        this.$templateSaveDirPath = str2;
        this.$videoUriStr = str3;
        this.$portraitPath = str4;
        this.$bgMask = bitmap;
        this.$videoFgMask = bitmap2;
        this.$border = bitmap3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImgTempEditViewModel$onUserPickedVideo$2(this.this$0, this.$uri, this.$slotKey, this.$templateSaveDirPath, this.$videoUriStr, this.$portraitPath, this.$bgMask, this.$videoFgMask, this.$border, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objE;
        Bitmap bitmap;
        Object obj2;
        String str;
        ImgTempEditViewModel.UIEditData uIEditDataB;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateVideoMattingCache templateVideoMattingCacheF = TemplateVideoMattingCache.INSTANCE.f(this.this$0.getApp());
            Uri uri = this.$uri;
            this.label = 1;
            objE = templateVideoMattingCacheF.e(uri, this);
            if (objE == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objE = obj;
        }
        String str2 = (String) objE;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            this.this$0.Y(str2);
        }
        Bitmap bitmapG = this.this$0.G(this.$uri);
        this.this$0.X(bitmapG, this.$slotKey, this.$templateSaveDirPath);
        hnp.d(this.this$0.getTAG(), "onUserPickedVideo uri=" + this.$videoUriStr + " key=" + str2 + " portraitOut=" + this.$portraitPath + " firstFrame=" + (bitmapG != null));
        MutableStateFlow mutableStateFlow = this.this$0._uiState;
        ImgTempEditViewModel imgTempEditViewModel = this.this$0;
        String str3 = this.$templateSaveDirPath;
        Bitmap bitmap2 = this.$bgMask;
        Bitmap bitmap3 = this.$videoFgMask;
        Bitmap bitmap4 = this.$border;
        while (true) {
            Object value = mutableStateFlow.getValue();
            ImgTempEditViewModel.UIEditData uIEditData = (ImgTempEditViewModel.UIEditData) value;
            TemplateImageItem template = uIEditData.getTemplate();
            if (template == null) {
                bitmap = bitmap4;
                obj2 = value;
                str = str3;
            } else {
                String bgShadeMask = template.getBgShadeMask();
                if (bgShadeMask == null || StringsKt.isBlank(bgShadeMask) || bitmapG == null) {
                    bitmap = bitmap4;
                    obj2 = value;
                    str = str3;
                    Bitmap bgMask = template.getBgMask();
                    Bitmap bitmap5 = bgMask == null ? bitmap2 : bgMask;
                    Bitmap fgMask = template.getFgMask();
                    Bitmap videoFgMask = template.getVideoFgMask();
                    Bitmap bitmap6 = videoFgMask == null ? bitmap3 : videoFgMask;
                    Bitmap border = template.getBorder();
                    uIEditDataB = ImgTempEditViewModel.UIEditData.b(uIEditData, TemplateImageItem.copy$default(template, null, null, null, null, null, null, null, null, null, bitmap5, fgMask, bitmap6, border == null ? bitmap : border, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -7681, -1, 3, null), null, false, false, false, null, 0, 0, bitmapG, null, null, null, null, false, false, false, null, 130814, null);
                } else {
                    Bitmap bitmap7 = bitmapG;
                    bitmap = bitmap4;
                    obj2 = value;
                    String strG = g0n.g(g0n.a, imgTempEditViewModel.getApp(), template, str3, bitmap7, null, null, null, template.getBgColor(), 112, null);
                    str = str3;
                    bitmapG = bitmap7;
                    Integer numC = otm.a.c(strG);
                    Bitmap bgMask2 = template.getBgMask();
                    Bitmap bitmap8 = bgMask2 == null ? bitmap2 : bgMask2;
                    Bitmap fgMask2 = template.getFgMask();
                    Bitmap videoFgMask2 = template.getVideoFgMask();
                    Bitmap bitmap9 = videoFgMask2 == null ? bitmap3 : videoFgMask2;
                    Bitmap border2 = template.getBorder();
                    uIEditDataB = ImgTempEditViewModel.UIEditData.b(uIEditData, TemplateImageItem.copy$default(template, null, null, null, null, null, null, null, null, null, bitmap8, fgMask2, bitmap9, border2 == null ? bitmap : border2, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, strG, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -7681, -257, 3, null), null, false, false, false, numC, -1, 0, bitmapG, null, null, null, null, false, false, false, null, 130590, null);
                }
                uIEditData = uIEditDataB;
            }
            if (mutableStateFlow.compareAndSet(obj2, uIEditData)) {
                return Unit.INSTANCE;
            }
            bitmap4 = bitmap;
            str3 = str;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ImgTempEditViewModel$onUserPickedVideo$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
