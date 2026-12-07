package com.heytap.health.watchface.business.creation.category.template.editor;

import android.content.Context;
import android.net.Uri;
import com.heytap.health.watchface.business.creation.category.template.editor.LocalMediaResolver;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.bt6;
import com.oplus.aiunit.vision.nsh;
import com.oplus.aiunit.vision.tgj;
import com.oplus.aiunit.vision.yr6;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/LocalMediaResolver$b;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/editor/LocalMediaResolver$b;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.editor.LocalMediaResolver$invoke$2", f = "LocalMediaResolver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nLocalMediaResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalMediaResolver.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/LocalMediaResolver$invoke$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,422:1\n1#2:423\n*E\n"})
/* loaded from: classes2.dex */
public final class LocalMediaResolver$invoke$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LocalMediaResolver.LocalizeResult>, Object> {
    final /* synthetic */ nsh $fileStore;
    final /* synthetic */ TemplateImageItem $templateItem;
    final /* synthetic */ Uri $uri;
    int label;
    final /* synthetic */ LocalMediaResolver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalMediaResolver$invoke$2(nsh nshVar, TemplateImageItem templateImageItem, Uri uri, LocalMediaResolver localMediaResolver, Continuation<? super LocalMediaResolver$invoke$2> continuation) {
        super(2, continuation);
        this.$fileStore = nshVar;
        this.$templateItem = templateImageItem;
        this.$uri = uri;
        this.this$0 = localMediaResolver;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalMediaResolver$invoke$2(this.$fileStore, this.$templateItem, this.$uri, this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String sourceUri;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        File root = this.$fileStore.getRoot();
        bt6 bt6Var = bt6.a;
        TemplateImageItem templateImageItem = this.$templateItem;
        String strF = bt6Var.f(templateImageItem != null ? templateImageItem.getWidgetId() : null);
        yr6.a.d("MediaEditPick", "invoke uri=" + this.$uri + " widgetId=" + strF + " slotRoot=" + root);
        Uri uriB = this.$uri;
        if (uriB == null) {
            TemplateImageItem templateImageItem2 = this.$templateItem;
            if (templateImageItem2 == null || (sourceUri = templateImageItem2.getSourceUri()) == null) {
                uriB = null;
                if (uriB == null) {
                    tgj tgjVar = tgj.a;
                    TemplateImageItem templateImageItem3 = this.$templateItem;
                    File fileB = tgjVar.b(null, root, templateImageItem3 != null ? templateImageItem3.getWidgetId() : null);
                    Uri uriFromFile = fileB != null ? Uri.fromFile(fileB) : null;
                    if (uriFromFile == null) {
                        throw new IllegalStateException("uri and templateItem.sourceUri both empty");
                    }
                    uriB = uriFromFile;
                }
            } else {
                if (StringsKt.isBlank(sourceUri)) {
                    sourceUri = null;
                }
                if (sourceUri != null) {
                    uriB = LocalMediaResolver.INSTANCE.b(sourceUri);
                }
                if (uriB == null) {
                }
            }
        }
        Context context = this.this$0.appContext;
        Intrinsics.checkNotNullExpressionValue(context, "access$getAppContext$p(...)");
        return bt6Var.c(context, uriB) ? this.this$0.s(uriB, this.$templateItem, this.$fileStore, strF) : this.this$0.q(uriB, this.$templateItem, this.$fileStore, strF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LocalMediaResolver.LocalizeResult> continuation) {
        return ((LocalMediaResolver$invoke$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
