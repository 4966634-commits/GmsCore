package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import android.net.Uri;
import com.oplus.aiunit.vision.hnp;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.AvcDecoderConcurrency$measure$2", f = "AvcDecoderConcurrency.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AvcDecoderConcurrency$measure$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<Uri> $uris;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AvcDecoderConcurrency$measure$2(Context context, List<? extends Uri> list, Continuation<? super AvcDecoderConcurrency$measure$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uris = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AvcDecoderConcurrency$measure$2(this.$context, this.$uris, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AvcDecoderConcurrency avcDecoderConcurrency = AvcDecoderConcurrency.a;
        Pair pairG = avcDecoderConcurrency.g(this.$context, this.$uris);
        int iIntValue = ((Number) pairG.component1()).intValue();
        int iIntValue2 = ((Number) pairG.component2()).intValue();
        int iE = avcDecoderConcurrency.e(iIntValue);
        int iE2 = avcDecoderConcurrency.e(iIntValue2);
        int i = avcDecoderConcurrency.i(iE, iE2);
        if (i <= 0) {
            throw new IllegalStateException("avc decoder probe produced no instance size=" + iE + "x" + iE2);
        }
        hnp.d("AvcDecoderConcurrency", "avc concurrency=" + i + " size=" + iE + "x" + iE2 + " source=probe");
        return Boxing.boxInt(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((AvcDecoderConcurrency$measure$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
