package com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder;

import com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.editplaceholder.TemplateEditPlaceholderController$awaitAndShow$2", f = "TemplateEditPlaceholderController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTemplateEditPlaceholderController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditPlaceholderController.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/editplaceholder/TemplateEditPlaceholderController$awaitAndShow$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n1#2:322\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateEditPlaceholderController$awaitAndShow$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ TemplateEditPlaceholderController.Entry $entry;
    final /* synthetic */ TemplateEditPlaceholderController.PlaceholderKey $key;
    int label;
    final /* synthetic */ TemplateEditPlaceholderController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateEditPlaceholderController$awaitAndShow$2(TemplateEditPlaceholderController templateEditPlaceholderController, TemplateEditPlaceholderController.PlaceholderKey placeholderKey, TemplateEditPlaceholderController.Entry entry, Continuation<? super TemplateEditPlaceholderController$awaitAndShow$2> continuation) {
        super(2, continuation);
        this.this$0 = templateEditPlaceholderController;
        this.$key = placeholderKey;
        this.$entry = entry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateEditPlaceholderController$awaitAndShow$2(this.this$0, this.$key, this.$entry, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!this.this$0.holding || !Intrinsics.areEqual(this.this$0.desiredKey, this.$key)) {
            return Boxing.boxBoolean(false);
        }
        TemplateEditPlaceholderController.Entry entry = this.$entry;
        if (entry != null) {
            if (!Intrinsics.areEqual(entry.getKey(), this.$key) || entry.getBitmap().isRecycled()) {
                entry = null;
            }
            if (entry != null) {
                return Boxing.boxBoolean(this.this$0.displayedEntry == entry || this.this$0.F(entry));
            }
        }
        return Boxing.boxBoolean(false);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((TemplateEditPlaceholderController$awaitAndShow$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
