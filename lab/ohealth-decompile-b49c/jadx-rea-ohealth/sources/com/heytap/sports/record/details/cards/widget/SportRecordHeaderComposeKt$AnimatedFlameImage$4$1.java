package com.heytap.sports.record.details.cards.widget;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.ImageBitmap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt$AnimatedFlameImage$4$1", f = "SportRecordHeaderCompose.kt", i = {}, l = {1345}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportRecordHeaderComposeKt$AnimatedFlameImage$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Integer> $frameIndex$delegate;
    final /* synthetic */ MutableState<List<ImageBitmap>> $imageBitmaps$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordHeaderComposeKt$AnimatedFlameImage$4$1(MutableState<Integer> mutableState, MutableState<List<ImageBitmap>> mutableState2, Continuation<? super SportRecordHeaderComposeKt$AnimatedFlameImage$4$1> continuation) {
        super(2, continuation);
        this.$frameIndex$delegate = mutableState;
        this.$imageBitmaps$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordHeaderComposeKt$AnimatedFlameImage$4$1(this.$frameIndex$delegate, this.$imageBitmaps$delegate, continuation);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002a A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:12:0x002b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r6)
            goto L2b
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
        L1a:
            r6 = 16
            kotlin.time.DurationUnit r1 = kotlin.time.DurationUnit.MILLISECONDS
            long r3 = kotlin.time.DurationKt.toDuration(r6, r1)
            r5.label = r2
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.m6353delayVtjQ1oo(r3, r5)
            if (r6 != r0) goto L2b
            return r0
        L2b:
            androidx.compose.runtime.MutableState<java.lang.Integer> r6 = r5.$frameIndex$delegate
            int r1 = com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt.C0(r6)
            int r1 = r1 + r2
            androidx.compose.runtime.MutableState<java.util.List<androidx.compose.ui.graphics.ImageBitmap>> r3 = r5.$imageBitmaps$delegate
            java.util.List r3 = com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt.A0(r3)
            int r3 = r3.size()
            int r1 = r1 % r3
            com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt.D0(r6, r1)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt$AnimatedFlameImage$4$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordHeaderComposeKt$AnimatedFlameImage$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
