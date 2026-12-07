package com.heytap.facekit.api;

import com.oplus.aiunit.vision.WatchFaceParseResult;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Result;", "Lcom/oplus/aiunit/vision/wxo;", "result", "", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes8.dex */
final class FaceKitService$loadWatchFace$1 extends Lambda implements Function1<Result<? extends WatchFaceParseResult>, Unit> {
    final /* synthetic */ Function1<Throwable, Unit> $onFailure;
    final /* synthetic */ Function1<WatchFaceParseResult, Unit> $onSuccess;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FaceKitService$loadWatchFace$1(Function1<? super WatchFaceParseResult, Unit> function1, Function1<? super Throwable, Unit> function12) {
        super(1);
        this.$onSuccess = function1;
        this.$onFailure = function12;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Result<? extends WatchFaceParseResult> result) {
        m4831invoke(result.getValue());
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m4831invoke(@NotNull Object obj) {
        Function1<WatchFaceParseResult, Unit> function1 = this.$onSuccess;
        Function1<Throwable, Unit> function12 = this.$onFailure;
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(obj);
        if (thM4892exceptionOrNullimpl == null) {
            function1.invoke(obj);
        } else {
            function12.invoke(thM4892exceptionOrNullimpl);
        }
    }
}
