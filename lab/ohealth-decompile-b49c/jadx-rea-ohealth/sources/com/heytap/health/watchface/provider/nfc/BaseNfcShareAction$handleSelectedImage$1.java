package com.heytap.health.watchface.provider.nfc;

import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.provider.nfc.BaseNfcShareAction$handleSelectedImage$1", f = "BaseNfcShareAction.kt", i = {0}, l = {358}, m = "invokeSuspend", n = {"$this$runBlocking"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nBaseNfcShareAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseNfcShareAction.kt\ncom/heytap/health/watchface/provider/nfc/BaseNfcShareAction$handleSelectedImage$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,760:1\n1563#2:761\n1634#2,3:762\n*S KotlinDebug\n*F\n+ 1 BaseNfcShareAction.kt\ncom/heytap/health/watchface/provider/nfc/BaseNfcShareAction$handleSelectedImage$1\n*L\n347#1:761\n347#1:762,3\n*E\n"})
/* loaded from: classes2.dex */
public final class BaseNfcShareAction$handleSelectedImage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Boolean>>, Object> {
    final /* synthetic */ String $baseCachePath;
    final /* synthetic */ float $cropPreviewScale;
    final /* synthetic */ CoroutineDispatcher $dispatcher;
    final /* synthetic */ boolean $isSupportLivePhoto;
    final /* synthetic */ int $screenHeight;
    final /* synthetic */ int $screenWidth;
    final /* synthetic */ List<ImageItem> $selectImageItems;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BaseNfcShareAction this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseNfcShareAction$handleSelectedImage$1(List<? extends ImageItem> list, CoroutineDispatcher coroutineDispatcher, BaseNfcShareAction baseNfcShareAction, int i, int i2, String str, float f, boolean z, Continuation<? super BaseNfcShareAction$handleSelectedImage$1> continuation) {
        super(2, continuation);
        this.$selectImageItems = list;
        this.$dispatcher = coroutineDispatcher;
        this.this$0 = baseNfcShareAction;
        this.$screenWidth = i;
        this.$screenHeight = i2;
        this.$baseCachePath = str;
        this.$cropPreviewScale = f;
        this.$isSupportLivePhoto = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseNfcShareAction$handleSelectedImage$1 baseNfcShareAction$handleSelectedImage$1 = new BaseNfcShareAction$handleSelectedImage$1(this.$selectImageItems, this.$dispatcher, this.this$0, this.$screenWidth, this.$screenHeight, this.$baseCachePath, this.$cropPreviewScale, this.$isSupportLivePhoto, continuation);
        baseNfcShareAction$handleSelectedImage$1.L$0 = obj;
        return baseNfcShareAction$handleSelectedImage$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Boolean>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<Boolean>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        List<ImageItem> list = this.$selectImageItems;
        CoroutineDispatcher coroutineDispatcher = this.$dispatcher;
        BaseNfcShareAction baseNfcShareAction = this.this$0;
        int i2 = this.$screenWidth;
        int i3 = this.$screenHeight;
        String str = this.$baseCachePath;
        float f = this.$cropPreviewScale;
        boolean z = this.$isSupportLivePhoto;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            boolean z2 = z;
            ArrayList arrayList2 = arrayList;
            CoroutineDispatcher coroutineDispatcher2 = coroutineDispatcher;
            arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, coroutineDispatcher2, null, new BaseNfcShareAction$handleSelectedImage$1$1$1(baseNfcShareAction, (ImageItem) it.next(), i2, i3, str, f, z2, null), 2, null));
            coroutineDispatcher = coroutineDispatcher2;
            arrayList = arrayList2;
            z = z2;
        }
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.label = 1;
        Object objAwaitAll = AwaitKt.awaitAll(arrayList, this);
        return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Boolean>> continuation) {
        return ((BaseNfcShareAction$handleSelectedImage$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
