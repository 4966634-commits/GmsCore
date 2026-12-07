package com.airbnb.lottie.compose;

import android.content.Context;
import androidx.compose.runtime.MutableState;
import com.oplus.aiunit.vision.l4b;
import com.oplus.aiunit.vision.x3b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.airbnb.lottie.compose.RememberLottieCompositionKt$rememberLottieComposition$3", f = "rememberLottieComposition.kt", i = {0, 0, 1, 1}, l = {90, 92}, m = "invokeSuspend", n = {"exception", "failedCount", "exception", "failedCount"}, s = {"L$0", "I$0", "L$0", "I$0"})
/* loaded from: classes9.dex */
public final class RememberLottieCompositionKt$rememberLottieComposition$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $cacheKey;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $fontAssetsFolder;
    final /* synthetic */ String $fontFileExtension;
    final /* synthetic */ String $imageAssetsFolder;
    final /* synthetic */ Function3<Integer, Throwable, Continuation<? super Boolean>, Object> $onRetry;
    final /* synthetic */ MutableState<LottieCompositionResultImpl> $result$delegate;
    final /* synthetic */ l4b $spec;
    int I$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RememberLottieCompositionKt$rememberLottieComposition$3(Function3<? super Integer, ? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> function3, Context context, l4b l4bVar, String str, String str2, String str3, String str4, MutableState<LottieCompositionResultImpl> mutableState, Continuation<? super RememberLottieCompositionKt$rememberLottieComposition$3> continuation) {
        super(2, continuation);
        this.$onRetry = function3;
        this.$context = context;
        this.$spec = l4bVar;
        this.$imageAssetsFolder = str;
        this.$fontAssetsFolder = str2;
        this.$fontFileExtension = str3;
        this.$cacheKey = str4;
        this.$result$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new RememberLottieCompositionKt$rememberLottieComposition$3(this.$onRetry, this.$context, this.$spec, this.$imageAssetsFolder, this.$fontAssetsFolder, this.$fontFileExtension, this.$cacheKey, this.$result$delegate, continuation);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:6|(3:49|7|8)|45|31|32|33|16|(2:(1:19)(5:24|47|26|27|28)|30)|25|39|(1:42)|43|44) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (r14 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        if (((java.lang.Boolean) r14).booleanValue() != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008e, code lost:
    
        if (r14 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x008e -> B:45:0x0091). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00a8 -> B:33:0x009f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        int i;
        Throwable th;
        RememberLottieCompositionKt$rememberLottieComposition$3 rememberLottieCompositionKt$rememberLottieComposition$3;
        Throwable th2;
        RememberLottieCompositionKt$rememberLottieComposition$3 rememberLottieCompositionKt$rememberLottieComposition$32;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            i = 0;
            th = null;
            if (!RememberLottieCompositionKt.s(this.$result$delegate).j()) {
            }
            rememberLottieCompositionKt$rememberLottieComposition$3 = this;
            if (!RememberLottieCompositionKt.s(rememberLottieCompositionKt$rememberLottieComposition$3.$result$delegate).i()) {
                RememberLottieCompositionKt.s(rememberLottieCompositionKt$rememberLottieComposition$3.$result$delegate).g(th);
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = this.I$0;
            Throwable th3 = (Throwable) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                rememberLottieCompositionKt$rememberLottieComposition$32 = this;
            } catch (Throwable th4) {
                th2 = th4;
                rememberLottieCompositionKt$rememberLottieComposition$32 = this;
                int i4 = i3;
                th = th2;
                i = i4 + 1;
                this = rememberLottieCompositionKt$rememberLottieComposition$32;
                if (!RememberLottieCompositionKt.s(this.$result$delegate).j()) {
                }
                rememberLottieCompositionKt$rememberLottieComposition$3 = this;
                if (!RememberLottieCompositionKt.s(rememberLottieCompositionKt$rememberLottieComposition$3.$result$delegate).i()) {
                }
                return Unit.INSTANCE;
            }
            RememberLottieCompositionKt.s(rememberLottieCompositionKt$rememberLottieComposition$32.$result$delegate).f((x3b) obj);
            int i5 = i3;
            th = th3;
            i = i5;
            this = rememberLottieCompositionKt$rememberLottieComposition$32;
            if (!RememberLottieCompositionKt.s(this.$result$delegate).j()) {
                if (i != 0) {
                    Function3<Integer, Throwable, Continuation<? super Boolean>, Object> function3 = this.$onRetry;
                    Integer numBoxInt = Boxing.boxInt(i);
                    Intrinsics.checkNotNull(th);
                    this.L$0 = th;
                    this.I$0 = i;
                    this.label = 1;
                    obj = function3.invoke(numBoxInt, th, this);
                } else {
                    Throwable th5 = th;
                    i3 = i;
                    th3 = th5;
                    try {
                    } catch (Throwable th6) {
                        Throwable th7 = th6;
                        rememberLottieCompositionKt$rememberLottieComposition$32 = this;
                        th2 = th7;
                        int i42 = i3;
                        th = th2;
                        i = i42 + 1;
                        this = rememberLottieCompositionKt$rememberLottieComposition$32;
                        if (!RememberLottieCompositionKt.s(this.$result$delegate).j()) {
                        }
                        rememberLottieCompositionKt$rememberLottieComposition$3 = this;
                        if (!RememberLottieCompositionKt.s(rememberLottieCompositionKt$rememberLottieComposition$3.$result$delegate).i()) {
                        }
                        return Unit.INSTANCE;
                    }
                    Context context = this.$context;
                    l4b l4bVar = this.$spec;
                    String strJ = RememberLottieCompositionKt.j(this.$imageAssetsFolder);
                    String strJ2 = RememberLottieCompositionKt.j(this.$fontAssetsFolder);
                    String strI = RememberLottieCompositionKt.i(this.$fontFileExtension);
                    String str = this.$cacheKey;
                    this.L$0 = th3;
                    this.I$0 = i3;
                    this.label = 2;
                    rememberLottieCompositionKt$rememberLottieComposition$32 = this;
                    obj = RememberLottieCompositionKt.m(context, l4bVar, strJ, strJ2, strI, str, rememberLottieCompositionKt$rememberLottieComposition$32);
                }
                return coroutine_suspended;
            }
            rememberLottieCompositionKt$rememberLottieComposition$3 = this;
            if (!RememberLottieCompositionKt.s(rememberLottieCompositionKt$rememberLottieComposition$3.$result$delegate).i() && th != null) {
                RememberLottieCompositionKt.s(rememberLottieCompositionKt$rememberLottieComposition$3.$result$delegate).g(th);
            }
            return Unit.INSTANCE;
        }
        i = this.I$0;
        th = (Throwable) this.L$0;
        ResultKt.throwOnFailure(obj);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((RememberLottieCompositionKt$rememberLottieComposition$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
