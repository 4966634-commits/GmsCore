package com.heytap.sports.record.details.cards.widget;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt$AnimatedFlameImage$1$1$decoded$1", f = "SportRecordHeaderCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSportRecordHeaderCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordHeaderCompose.kt\ncom/heytap/sports/record/details/cards/widget/SportRecordHeaderComposeKt$AnimatedFlameImage$1$1$decoded$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1449:1\n1617#2,9:1450\n1869#2:1459\n1870#2:1461\n1626#2:1462\n1#3:1460\n*S KotlinDebug\n*F\n+ 1 SportRecordHeaderCompose.kt\ncom/heytap/sports/record/details/cards/widget/SportRecordHeaderComposeKt$AnimatedFlameImage$1$1$decoded$1\n*L\n1320#1:1450,9\n1320#1:1459\n1320#1:1461\n1320#1:1462\n1320#1:1460\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordHeaderComposeKt$AnimatedFlameImage$1$1$decoded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Bitmap>>, Object> {
    final /* synthetic */ List<String> $framePaths;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordHeaderComposeKt$AnimatedFlameImage$1$1$decoded$1(List<String> list, Continuation<? super SportRecordHeaderComposeKt$AnimatedFlameImage$1$1$decoded$1> continuation) {
        super(2, continuation);
        this.$framePaths = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordHeaderComposeKt$AnimatedFlameImage$1$1$decoded$1(this.$framePaths, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Bitmap>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<Bitmap>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<String> list = this.$framePaths;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile((String) it.next());
            if (bitmapDecodeFile != null) {
                arrayList.add(bitmapDecodeFile);
            }
        }
        return arrayList;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Bitmap>> continuation) {
        return ((SportRecordHeaderComposeKt$AnimatedFlameImage$1$1$decoded$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
