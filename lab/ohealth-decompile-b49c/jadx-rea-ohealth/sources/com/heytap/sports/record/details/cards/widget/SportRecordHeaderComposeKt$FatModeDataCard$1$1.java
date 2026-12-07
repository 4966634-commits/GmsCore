package com.heytap.sports.record.details.cards.widget;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt$FatModeDataCard$1$1", f = "SportRecordHeaderCompose.kt", i = {}, l = {DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_WIDTH}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportRecordHeaderComposeKt$FatModeDataCard$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $appContext;
    final /* synthetic */ boolean $isNightMode;
    final /* synthetic */ MutableState<List<String>> $loadedAnimResList$delegate;
    final /* synthetic */ boolean $shouldPlayFlameAnim;
    Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt$FatModeDataCard$1$1$1", f = "SportRecordHeaderCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt$FatModeDataCard$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ boolean $isNightMode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$appContext = context;
            this.$isNightMode = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$appContext, this.$isNightMode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends String>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<String>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = this.$appContext;
            Intrinsics.checkNotNull(context);
            return SportRecordHeaderComposeKt.K0(context, this.$isNightMode);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordHeaderComposeKt$FatModeDataCard$1$1(boolean z, Context context, boolean z2, MutableState<List<String>> mutableState, Continuation<? super SportRecordHeaderComposeKt$FatModeDataCard$1$1> continuation) {
        super(2, continuation);
        this.$shouldPlayFlameAnim = z;
        this.$appContext = context;
        this.$isNightMode = z2;
        this.$loadedAnimResList$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordHeaderComposeKt$FatModeDataCard$1$1(this.$shouldPlayFlameAnim, this.$appContext, this.$isNightMode, this.$loadedAnimResList$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<List<String>> mutableState;
        MutableState<List<String>> mutableState2;
        List listEmptyList;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableState = this.$loadedAnimResList$delegate;
            if (!this.$shouldPlayFlameAnim) {
                listEmptyList = CollectionsKt.emptyList();
                SportRecordHeaderComposeKt.W(mutableState, listEmptyList);
                return Unit.INSTANCE;
            }
            CoroutineContext coroutineContextB = fw8.a.b("FatMaxAnim");
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$appContext, this.$isNightMode, null);
            this.L$0 = mutableState;
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(coroutineContextB, anonymousClass1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objWithContext;
            mutableState2 = mutableState;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState2 = (MutableState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        List list = (List) obj;
        mutableState = mutableState2;
        listEmptyList = list;
        SportRecordHeaderComposeKt.W(mutableState, listEmptyList);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordHeaderComposeKt$FatModeDataCard$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
