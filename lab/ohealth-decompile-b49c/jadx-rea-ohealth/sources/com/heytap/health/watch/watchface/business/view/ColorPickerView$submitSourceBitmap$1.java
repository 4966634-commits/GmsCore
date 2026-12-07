package com.heytap.health.watch.watchface.business.view;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.oin;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.business.view.ColorPickerView$submitSourceBitmap$1", f = "ColorPickerView.kt", i = {0, 0, 0}, l = {378}, m = "invokeSuspend", n = {"$this$launch", "tones", "eyedropperColor"}, s = {"L$0", "L$1", "L$2"})
@SourceDebugExtension({"SMAP\nColorPickerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorPickerView.kt\ncom/heytap/health/watch/watchface/business/view/ColorPickerView$submitSourceBitmap$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,854:1\n1#2:855\n*E\n"})
/* loaded from: classes2.dex */
public final class ColorPickerView$submitSourceBitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $appCtx;
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ Bitmap $eyedropperSrc;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ColorPickerView this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watch.watchface.business.view.ColorPickerView$submitSourceBitmap$1$1", f = "ColorPickerView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nColorPickerView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorPickerView.kt\ncom/heytap/health/watch/watchface/business/view/ColorPickerView$submitSourceBitmap$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,854:1\n1#2:855\n*E\n"})
    /* renamed from: com.heytap.health.watch.watchface.business.view.ColorPickerView$submitSourceBitmap$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Integer $eyedropperColor;
        final /* synthetic */ List<Integer> $tones;
        int label;
        final /* synthetic */ ColorPickerView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ColorPickerView colorPickerView, List<Integer> list, Integer num, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = colorPickerView;
            this.$tones = list;
            this.$eyedropperColor = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$tones, this.$eyedropperColor, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.toneAdapter.N(this.$tones);
            this.this$0.activeListToneColor = null;
            this.this$0.activeListToneIndex = -1;
            this.this$0.s0(null);
            this.this$0.v0(null);
            this.this$0.t0(false, false);
            Function1 function1 = this.this$0.onTonesExtracted;
            if (function1 != null) {
                function1.invoke(this.$tones);
            }
            Integer num = this.$eyedropperColor;
            if (num != null) {
                ColorPickerView colorPickerView = this.this$0;
                int iIntValue = num.intValue();
                Function1 function12 = colorPickerView.onEyedropperColorResolved;
                if (function12 != null) {
                    function12.invoke(Boxing.boxInt(iIntValue));
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColorPickerView$submitSourceBitmap$1(Bitmap bitmap, ColorPickerView colorPickerView, Bitmap bitmap2, Context context, Continuation<? super ColorPickerView$submitSourceBitmap$1> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.this$0 = colorPickerView;
        this.$eyedropperSrc = bitmap2;
        this.$appCtx = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ColorPickerView$submitSourceBitmap$1 colorPickerView$submitSourceBitmap$1 = new ColorPickerView$submitSourceBitmap$1(this.$bitmap, this.this$0, this.$eyedropperSrc, this.$appCtx, continuation);
        colorPickerView$submitSourceBitmap$1.L$0 = obj;
        return colorPickerView$submitSourceBitmap$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Integer numH0;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<Integer> listA = oin.a(this.$bitmap, this.this$0.maxToneCount);
            Bitmap bitmap = this.$eyedropperSrc;
            if (bitmap == null) {
                numH0 = null;
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    return Unit.INSTANCE;
                }
                CoroutineContext coroutineContextC = fw8.a.c("ColorPicker");
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, listA, numH0, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(listA);
                this.L$2 = SpillingKt.nullOutSpilledVariable(numH0);
                this.label = 1;
                if (BuildersKt.withContext(coroutineContextC, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (bitmap.isRecycled()) {
                    bitmap = null;
                }
                if (bitmap != null) {
                    ColorPickerView colorPickerView = this.this$0;
                    Context context = this.$appCtx;
                    Intrinsics.checkNotNull(context);
                    numH0 = colorPickerView.h0(context, bitmap);
                }
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ColorPickerView$submitSourceBitmap$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
