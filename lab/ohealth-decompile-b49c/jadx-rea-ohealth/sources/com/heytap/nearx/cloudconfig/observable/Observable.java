package com.heytap.nearx.cloudconfig.observable;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import com.oplus.aiunit.vision.cc6;
import com.oplus.aiunit.vision.gtl;
import com.oplus.aiunit.vision.nmf;
import com.oplus.aiunit.vision.pgd;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010!\n\u0002\b\u0007\u0018\u0000 \"*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001&B)\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ-\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000\"\u0004\b\u0001\u0010\n2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J9\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u000b2\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\u00020\u00172\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0015H\u0000¢\u0006\u0004\b$\u0010%R\u0018\u0010(\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001a0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010/¨\u00060"}, d2 = {"Lcom/heytap/nearx/cloudconfig/observable/Observable;", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/oplus/aiunit/vision/pgd;", "onSubscribe", "Lkotlin/Function0;", "", "onDispose", "<init>", "(Lcom/oplus/aiunit/vision/pgd;Lkotlin/jvm/functions/Function0;)V", "R", "Lkotlin/Function1;", "transformer", "f", "(Lkotlin/jvm/functions/Function1;)Lcom/heytap/nearx/cloudconfig/observable/Observable;", "Lcom/heytap/nearx/cloudconfig/observable/Scheduler;", "scheduler", "g", "(Lcom/heytap/nearx/cloudconfig/observable/Scheduler;)Lcom/heytap/nearx/cloudconfig/observable/Observable;", CmcdData.STREAM_TYPE_LIVE, "subscriber", "", StravaActivity.ERROR, "Lcom/oplus/aiunit/vision/cc6;", "j", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/cc6;", "Lcom/oplus/aiunit/vision/gtl;", "", "once", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/gtl;Z)Lcom/oplus/aiunit/vision/cc6;", "d", "()V", "result", "e", "(Ljava/lang/Object;)Z", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/Throwable;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/nearx/cloudconfig/observable/Scheduler;", "subscriberScheduler", "", "b", "Ljava/util/List;", "innerSubscribers", "c", "Lcom/oplus/aiunit/vision/pgd;", "Lkotlin/jvm/functions/Function0;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class Observable<T> {

    /* renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public Scheduler subscriberScheduler;

    /* renamed from: b, reason: from kotlin metadata */
    public final List<gtl<T>> innerSubscribers;

    /* renamed from: c, reason: from kotlin metadata */
    public final pgd<T> onSubscribe;

    /* renamed from: d, reason: from kotlin metadata */
    public final Function0<Unit> onDispose;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0001\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u000f\u001a\u00020\b\"\u0004\b\u0001\u0010\u0004*\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/nearx/cloudconfig/observable/Observable$a;", "", "<init>", "()V", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/pgd;", "onSubscribe", "Lkotlin/Function0;", "", "onDispose", "Lcom/heytap/nearx/cloudconfig/observable/Observable;", "b", "(Lcom/oplus/aiunit/vision/pgd;Lkotlin/jvm/functions/Function0;)Lcom/heytap/nearx/cloudconfig/observable/Observable;", "Lkotlin/Function1;", "result", "c", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.nearx.cloudconfig.observable.Observable$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        @JvmOverloads
        @NotNull
        public final <T> Observable<T> b(@NotNull pgd<T> onSubscribe, @Nullable Function0<Unit> onDispose) {
            Intrinsics.checkParameterIsNotNull(onSubscribe, "onSubscribe");
            return new Observable<>(onSubscribe, onDispose, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final <T> void c(@Nullable Function1<? super T, Unit> function1, T t) {
            if (t == 0 || function1 == null) {
                return;
            }
            function1.invoke(t);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"com/heytap/nearx/cloudconfig/observable/Observable$subscribe$1$1", "Lcom/oplus/aiunit/vision/cc6;", "", "dispose", "()V", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
    public static final class b implements cc6 {
        public final /* synthetic */ Observable b;
        public final /* synthetic */ gtl c;
        public final /* synthetic */ boolean d;

        public b(Observable observable, gtl gtlVar, boolean z) {
            this.b = observable;
            this.c = gtlVar;
            this.d = z;
        }

        @Override // com.oplus.aiunit.vision.cc6
        public void dispose() {
            Function0 function0;
            List list = Observable.this.innerSubscribers;
            synchronized (list) {
                try {
                    if (list.indexOf(this.c) > 0) {
                        list.remove(this.c);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!list.isEmpty() || (function0 = Observable.this.onDispose) == null) {
                return;
            }
        }
    }

    public Observable(pgd<T> pgdVar, Function0<Unit> function0) {
        this.onSubscribe = pgdVar;
        this.onDispose = function0;
        this.innerSubscribers = new CopyOnWriteArrayList();
    }

    public static /* synthetic */ cc6 k(Observable observable, gtl gtlVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return observable.i(gtlVar, z);
    }

    public final void d() {
        this.innerSubscribers.clear();
        Function0<Unit> function0 = this.onDispose;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final boolean e(@NotNull Object result) {
        Intrinsics.checkParameterIsNotNull(result, "result");
        Iterator<T> it = this.innerSubscribers.iterator();
        while (it.hasNext()) {
            INSTANCE.c((gtl) it.next(), result);
        }
        return !r3.isEmpty();
    }

    @NotNull
    public final <R> Observable<R> f(@NotNull Function1<? super T, ? extends R> transformer) {
        Intrinsics.checkParameterIsNotNull(transformer, "transformer");
        Observable<R> observableB = INSTANCE.b(new Observable$map$1(this, transformer), new Function0<Unit>() { // from class: com.heytap.nearx.cloudconfig.observable.Observable$map$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.d();
            }
        });
        Scheduler scheduler = this.subscriberScheduler;
        if (scheduler != null) {
            if (scheduler == null) {
                Intrinsics.throwNpe();
            }
            observableB.l(scheduler);
        }
        return observableB;
    }

    @NotNull
    public final Observable<T> g(@NotNull Scheduler scheduler) {
        Intrinsics.checkParameterIsNotNull(scheduler, "scheduler");
        Observable<T> observableB = INSTANCE.b(new Observable$observeOn$1(this, scheduler), new Function0<Unit>() { // from class: com.heytap.nearx.cloudconfig.observable.Observable$observeOn$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.d();
            }
        });
        Scheduler scheduler2 = this.subscriberScheduler;
        if (scheduler2 != null) {
            if (scheduler2 == null) {
                Intrinsics.throwNpe();
            }
            observableB.l(scheduler2);
        }
        return observableB;
    }

    public final void h(@NotNull Throwable e) {
        Intrinsics.checkParameterIsNotNull(e, "e");
        Iterator<T> it = this.innerSubscribers.iterator();
        while (it.hasNext()) {
            ((gtl) it.next()).onError(e);
        }
    }

    @NotNull
    public final cc6 i(@NotNull gtl<T> subscriber, boolean once) {
        Intrinsics.checkParameterIsNotNull(subscriber, "subscriber");
        if (!this.innerSubscribers.contains(subscriber)) {
            this.innerSubscribers.add(subscriber);
        }
        try {
            this.onSubscribe.a(subscriber);
        } catch (Exception e) {
            h(e);
        }
        b bVar = new b(this, subscriber, once);
        if (once) {
            if (subscriber instanceof nmf) {
                ((nmf) subscriber).a(bVar);
            } else {
                bVar.dispose();
            }
        }
        return bVar;
    }

    @NotNull
    public final cc6 j(@NotNull Function1<? super T, Unit> subscriber, @Nullable Function1<? super Throwable, Unit> error) {
        Intrinsics.checkParameterIsNotNull(subscriber, "subscriber");
        return k(this, new nmf(subscriber, error), false, 2, null);
    }

    @NotNull
    public final Observable<T> l(@NotNull Scheduler scheduler) {
        Intrinsics.checkParameterIsNotNull(scheduler, "scheduler");
        if (!(this.subscriberScheduler == null)) {
            throw new IllegalArgumentException("you already had set target scheduler for subscriber!!");
        }
        this.subscriberScheduler = scheduler;
        return INSTANCE.b(new Observable$subscribeOn$2(this), new Function0<Unit>() { // from class: com.heytap.nearx.cloudconfig.observable.Observable$subscribeOn$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.d();
            }
        });
    }

    public /* synthetic */ Observable(pgd pgdVar, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(pgdVar, function0);
    }
}
