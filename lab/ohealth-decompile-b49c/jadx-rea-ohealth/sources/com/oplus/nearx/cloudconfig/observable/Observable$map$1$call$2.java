package com.oplus.nearx.cloudconfig.observable;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.rfd;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "it", "", "invoke"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes10.dex */
final class Observable$map$1$call$2 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ Function1 $subscriber;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Observable$map$1$call$2(Function1 function1) {
        super(1);
        this.$subscriber = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke2(th);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Throwable it) {
        Intrinsics.checkParameterIsNotNull(it, "it");
        Function1 function1 = this.$subscriber;
        if (function1 instanceof rfd) {
            ((rfd) function1).onError(it);
        }
    }
}
