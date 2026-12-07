package com.heytap.health.watchface.business.creation.category.template.fragment.sticker;

import android.content.Context;
import com.heytap.health.watchface.business.creation.category.template.fragment.sticker.AidlStickerDataSource;
import com.oplus.aiunit.vision.StickerCategory;
import com.oplus.gallery.openapi.sticker.IExtGalleryStickerOpenService;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lcom/oplus/aiunit/vision/mel;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.sticker.AidlStickerDataSource$loadCategories$2", f = "StickerRepository.kt", i = {0, 1, 1}, l = {208, 215}, m = "invokeSuspend", n = {"appContext", "appContext", "boundService"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes2.dex */
public final class AidlStickerDataSource$loadCategories$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends StickerCategory>>, Object> {
    final /* synthetic */ String $albumTitle;
    final /* synthetic */ Context $context;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ AidlStickerDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AidlStickerDataSource$loadCategories$2(Context context, AidlStickerDataSource aidlStickerDataSource, String str, Continuation<? super AidlStickerDataSource$loadCategories$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.this$0 = aidlStickerDataSource;
        this.$albumTitle = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AidlStickerDataSource$loadCategories$2(this.$context, this.this$0, this.$albumTitle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends StickerCategory>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<StickerCategory>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Context applicationContext;
        AidlStickerDataSource.a aVar;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            applicationContext = this.$context.getApplicationContext();
            AidlStickerDataSource aidlStickerDataSource = this.this$0;
            Intrinsics.checkNotNull(applicationContext);
            this.L$0 = applicationContext;
            this.label = 1;
            obj = aidlStickerDataSource.c(applicationContext, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (AidlStickerDataSource.a) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                List listListOf = CollectionsKt.listOf(new StickerCategory(this.$albumTitle, (List) obj));
                aVar.b();
                return listListOf;
            } catch (Throwable th) {
                th = th;
                aVar.b();
                throw th;
            }
        }
        applicationContext = (Context) this.L$0;
        ResultKt.throwOnFailure(obj);
        AidlStickerDataSource.a aVar2 = (AidlStickerDataSource.a) obj;
        if (aVar2 == null) {
            return CollectionsKt.listOf(new StickerCategory(this.$albumTitle, CollectionsKt.emptyList()));
        }
        try {
            AidlStickerDataSource aidlStickerDataSource2 = this.this$0;
            Intrinsics.checkNotNull(applicationContext);
            IExtGalleryStickerOpenService iExtGalleryStickerOpenService = aVar2.getAndroidx.core.app.NotificationCompat.CATEGORY_SERVICE java.lang.String();
            this.L$0 = SpillingKt.nullOutSpilledVariable(applicationContext);
            this.L$1 = aVar2;
            this.label = 2;
            Object objF = aidlStickerDataSource2.f(applicationContext, iExtGalleryStickerOpenService, "custom", this);
            if (objF != coroutine_suspended) {
                aVar = aVar2;
                obj = objF;
                List listListOf2 = CollectionsKt.listOf(new StickerCategory(this.$albumTitle, (List) obj));
                aVar.b();
                return listListOf2;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            aVar = aVar2;
            aVar.b();
            throw th;
        }
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<StickerCategory>> continuation) {
        return ((AidlStickerDataSource$loadCategories$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
