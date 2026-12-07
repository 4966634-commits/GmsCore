package com.heytap.facekit.api;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "result", "Lkotlin/Result;", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFaceKitService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceKitService.kt\ncom/heytap/facekit/api/FaceKitService$packWatchFace$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,185:1\n1#2:186\n*E\n"})
/* loaded from: classes8.dex */
final class FaceKitService$packWatchFace$1 extends Lambda implements Function1<Result<? extends Unit>, Unit> {
    final /* synthetic */ Function1<Throwable, Unit> $onFailure;
    final /* synthetic */ Function0<Unit> $onSuccess;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FaceKitService$packWatchFace$1(Function1<? super Throwable, Unit> function1, Function0<Unit> function0) {
        super(1);
        this.$onFailure = function1;
        this.$onSuccess = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Result<? extends Unit> result) {
        m4832invoke(result.getValue());
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m4832invoke(@NotNull Object obj) {
        Function0<Unit> function0 = this.$onSuccess;
        Function1<Throwable, Unit> function1 = this.$onFailure;
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(obj);
        if (thM4892exceptionOrNullimpl != null) {
            function1.invoke(thM4892exceptionOrNullimpl);
        } else {
            function0.invoke();
        }
    }
}
