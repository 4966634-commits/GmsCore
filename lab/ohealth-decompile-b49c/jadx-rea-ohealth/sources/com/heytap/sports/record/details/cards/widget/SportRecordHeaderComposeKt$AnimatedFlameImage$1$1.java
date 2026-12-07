package com.heytap.sports.record.details.cards.widget;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ImageBitmap;
import com.oplus.aiunit.vision.fw8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt$AnimatedFlameImage$1$1", f = "SportRecordHeaderCompose.kt", i = {}, l = {1319}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSportRecordHeaderCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordHeaderCompose.kt\ncom/heytap/sports/record/details/cards/widget/SportRecordHeaderComposeKt$AnimatedFlameImage$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1449:1\n1563#2:1450\n1634#2,3:1451\n*S KotlinDebug\n*F\n+ 1 SportRecordHeaderCompose.kt\ncom/heytap/sports/record/details/cards/widget/SportRecordHeaderComposeKt$AnimatedFlameImage$1$1\n*L\n1323#1:1450\n1323#1:1451,3\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordHeaderComposeKt$AnimatedFlameImage$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<Bitmap>> $bitmaps$delegate;
    final /* synthetic */ List<String> $framePaths;
    final /* synthetic */ MutableState<List<ImageBitmap>> $imageBitmaps$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordHeaderComposeKt$AnimatedFlameImage$1$1(List<String> list, MutableState<List<Bitmap>> mutableState, MutableState<List<ImageBitmap>> mutableState2, Continuation<? super SportRecordHeaderComposeKt$AnimatedFlameImage$1$1> continuation) {
        super(2, continuation);
        this.$framePaths = list;
        this.$bitmaps$delegate = mutableState;
        this.$imageBitmaps$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordHeaderComposeKt$AnimatedFlameImage$1$1(this.$framePaths, this.$bitmaps$delegate, this.$imageBitmaps$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$framePaths.isEmpty()) {
                SportRecordHeaderComposeKt.E(this.$bitmaps$delegate, CollectionsKt.emptyList());
                SportRecordHeaderComposeKt.G(this.$imageBitmaps$delegate, CollectionsKt.emptyList());
                return Unit.INSTANCE;
            }
            CoroutineContext coroutineContextB = fw8.a.b("FatMaxAnim");
            SportRecordHeaderComposeKt$AnimatedFlameImage$1$1$decoded$1 sportRecordHeaderComposeKt$AnimatedFlameImage$1$1$decoded$1 = new SportRecordHeaderComposeKt$AnimatedFlameImage$1$1$decoded$1(this.$framePaths, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineContextB, sportRecordHeaderComposeKt$AnimatedFlameImage$1$1$decoded$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List list = (List) obj;
        SportRecordHeaderComposeKt.E(this.$bitmaps$delegate, list);
        MutableState<List<ImageBitmap>> mutableState = this.$imageBitmaps$delegate;
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(AndroidImageBitmap_androidKt.asImageBitmap((Bitmap) it.next()));
        }
        SportRecordHeaderComposeKt.G(mutableState, arrayList);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordHeaderComposeKt$AnimatedFlameImage$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
