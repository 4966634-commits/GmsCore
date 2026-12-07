package com.heytap.sports.record.details.cards.widget;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import com.oplus.aiunit.vision.SportHeadCardMainDataState;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.sp3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt$UserInfo$1$1$1$1", f = "SportRecordHeaderCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportRecordHeaderComposeKt$UserInfo$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Bitmap> $avatarBitmap;
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<SportHeadCardMainDataState> $state;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordHeaderComposeKt$UserInfo$1$1$1$1(Context context, MutableState<SportHeadCardMainDataState> mutableState, MutableState<Bitmap> mutableState2, Continuation<? super SportRecordHeaderComposeKt$UserInfo$1$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$state = mutableState;
        this.$avatarBitmap = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordHeaderComposeKt$UserInfo$1$1$1$1(this.$context, this.$state, this.$avatarBitmap, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        m3a.d(this.$context, this.$state.getValue().getAvatar(), 5000, sp3.d(this.$avatarBitmap));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordHeaderComposeKt$UserInfo$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
