package com.heytap.health.watchface.business.creation.category.template.editor.image;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.image.ImageEditFragment$bindBorderPlate$1$hydrated$1", f = "ImageEditFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nImageEditFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment$bindBorderPlate$1$hydrated$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,677:1\n1563#2:678\n1634#2,3:679\n*S KotlinDebug\n*F\n+ 1 ImageEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/ImageEditFragment$bindBorderPlate$1$hydrated$1\n*L\n151#1:678\n151#1:679,3\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageEditFragment$bindBorderPlate$1$hydrated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends TemplateImageItem>>, Object> {
    final /* synthetic */ List<TemplateImageItem> $others;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditFragment$bindBorderPlate$1$hydrated$1(List<TemplateImageItem> list, Continuation<? super ImageEditFragment$bindBorderPlate$1$hydrated$1> continuation) {
        super(2, continuation);
        this.$others = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditFragment$bindBorderPlate$1$hydrated$1(this.$others, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends TemplateImageItem>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<TemplateImageItem>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<TemplateImageItem> list = this.$others;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(TemplateImageItem.validBitmap$default((TemplateImageItem) it.next(), null, 1, null));
        }
        return arrayList;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<TemplateImageItem>> continuation) {
        return ((ImageEditFragment$bindBorderPlate$1$hydrated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
