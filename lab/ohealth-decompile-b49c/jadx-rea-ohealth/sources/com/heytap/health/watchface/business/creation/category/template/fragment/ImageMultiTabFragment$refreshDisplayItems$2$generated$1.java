package com.heytap.health.watchface.business.creation.category.template.fragment;

import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.klc;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001*\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Pair;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageMultiTabFragment$refreshDisplayItems$2$generated$1", f = "ImageMultiTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nImageMultiTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageMultiTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageMultiTabFragment$refreshDisplayItems$2$generated$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,415:1\n1617#2,9:416\n1869#2:425\n1870#2:427\n1626#2:428\n1#3:426\n*S KotlinDebug\n*F\n+ 1 ImageMultiTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/ImageMultiTabFragment$refreshDisplayItems$2$generated$1\n*L\n305#1:416,9\n305#1:425\n305#1:427\n305#1:428\n305#1:426\n*E\n"})
/* loaded from: classes2.dex */
public final class ImageMultiTabFragment$refreshDisplayItems$2$generated$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Pair<? extends Integer, ? extends String>>>, Object> {
    final /* synthetic */ File $cacheDir;
    final /* synthetic */ int $fallbackH;
    final /* synthetic */ int $fallbackW;
    final /* synthetic */ List<Integer> $pendingIndices;
    int label;
    final /* synthetic */ ImageMultiTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageMultiTabFragment$refreshDisplayItems$2$generated$1(List<Integer> list, ImageMultiTabFragment imageMultiTabFragment, File file, int i, int i2, Continuation<? super ImageMultiTabFragment$refreshDisplayItems$2$generated$1> continuation) {
        super(2, continuation);
        this.$pendingIndices = list;
        this.this$0 = imageMultiTabFragment;
        this.$cacheDir = file;
        this.$fallbackW = i;
        this.$fallbackH = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageMultiTabFragment$refreshDisplayItems$2$generated$1(this.$pendingIndices, this.this$0, this.$cacheDir, this.$fallbackW, this.$fallbackH, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Pair<? extends Integer, ? extends String>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<Pair<Integer, String>>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<Integer> list = this.$pendingIndices;
        ImageMultiTabFragment imageMultiTabFragment = this.this$0;
        File file = this.$cacheDir;
        int i = this.$fallbackW;
        int i2 = this.$fallbackH;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.getOrNull(imageMultiTabFragment.allTemplateItems, iIntValue);
            Pair pair = null;
            if (templateImageItem != null) {
                klc klcVar = klc.a;
                Intrinsics.checkNotNull(file);
                String strE = klcVar.e(file, templateImageItem, i, i2);
                if (strE != null) {
                    pair = TuplesKt.to(Boxing.boxInt(iIntValue), strE);
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Pair<Integer, String>>> continuation) {
        return ((ImageMultiTabFragment$refreshDisplayItems$2$generated$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
