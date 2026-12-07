package com.heytap.nearx.cloudconfig.observable;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.pgd;
import com.oplus.aiunit.vision.sfd;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Add missing generic type declarations: [R] */
@Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J#\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/nearx/cloudconfig/observable/Observable$map$1", "Lcom/oplus/aiunit/vision/pgd;", "Lkotlin/Function1;", "", "subscriber", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/jvm/functions/Function1;)V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class Observable$map$1<R> implements pgd<R> {
    public final /* synthetic */ Observable a;
    public final /* synthetic */ Function1 b;

    public Observable$map$1(Observable observable, Function1 function1) {
        this.a = observable;
        this.b = function1;
    }

    @Override // com.oplus.aiunit.vision.pgd
    public void a(@NotNull final Function1<? super R, Unit> subscriber) {
        Intrinsics.checkParameterIsNotNull(subscriber, "subscriber");
        this.a.j(new Function1<T, Unit>() { // from class: com.heytap.nearx.cloudconfig.observable.Observable$map$1$call$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2((Observable$map$1$call$1<T>) obj);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(T t) {
                Observable.INSTANCE.c(subscriber, this.this$0.b.invoke(t));
            }
        }, new Function1<Throwable, Unit>() { // from class: com.heytap.nearx.cloudconfig.observable.Observable$map$1$call$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Throwable it) {
                Intrinsics.checkParameterIsNotNull(it, "it");
                Function1 function1 = subscriber;
                if (function1 instanceof sfd) {
                    ((sfd) function1).onError(it);
                }
            }
        });
    }
}
