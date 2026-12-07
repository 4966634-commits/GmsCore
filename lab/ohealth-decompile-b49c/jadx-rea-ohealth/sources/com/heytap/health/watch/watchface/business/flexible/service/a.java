package com.heytap.health.watch.watchface.business.flexible.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.flexible.service.FlexibleBgTaskService;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.xmp;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ:\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2#\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0013\u001a\u00020\u00062'\u0010\u000e\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ8\u0010\u001e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\u001e\u0010\u0010J2\u0010!\u001a\u00020\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00060\u000bH\u0002¢\u0006\u0004\b!\u0010\u0014R\u0018\u0010$\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/service/a;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleProcessingTask;", "task", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleProcessingTask;)V", "", "uniqueId", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "callback", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "tasks", "q", "(Lkotlin/jvm/functions/Function1;)V", "obj", "Lcom/oplus/aiunit/vision/xmp$c;", "onStatusCallback", "j", "(Ljava/lang/Object;Lcom/oplus/aiunit/vision/xmp$c;)V", "u", "(Ljava/lang/Object;)V", "", "status", "o", "Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleBgTaskService;", NotificationCompat.CATEGORY_SERVICE, "n", "b", "Lcom/heytap/health/watch/watchface/business/flexible/service/FlexibleBgTaskService;", "mTaskService", "Landroid/content/ServiceConnection;", "c", "Landroid/content/ServiceConnection;", "mServiceConnection", "d", "Z", "mBoundService", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static FlexibleBgTaskService mTaskService;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static ServiceConnection mServiceConnection;

    /* renamed from: d, reason: from kotlin metadata */
    public static boolean mBoundService;

    @NotNull
    public static final a a = new a();
    public static final int e = 8;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/health/watch/watchface/business/flexible/service/a$a", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "className", "Landroid/os/IBinder;", NotificationCompat.CATEGORY_SERVICE, "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "componentName", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.flexible.service.a$a, reason: collision with other inner class name */
    public static final class ServiceConnectionC0421a implements ServiceConnection {
        public final /* synthetic */ Function1<FlexibleBgTaskService, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public ServiceConnectionC0421a(Function1<? super FlexibleBgTaskService, Unit> function1) {
            this.i = function1;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder service) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(service, "service");
            a aVar = a.a;
            a.mTaskService = ((FlexibleBgTaskService.b) service).getI();
            a.mBoundService = true;
            FlexibleBgTaskService flexibleBgTaskService = a.mTaskService;
            if (flexibleBgTaskService != null) {
                this.i.invoke(flexibleBgTaskService);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            a.mTaskService = null;
            a.mBoundService = false;
        }
    }

    public static final Unit k(Object obj, xmp.c cVar, FlexibleBgTaskService it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.e(obj, cVar);
        return Unit.INSTANCE;
    }

    public static final Unit m(Task task, FlexibleBgTaskService it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.c(task);
        return Unit.INSTANCE;
    }

    public static final Unit p(Function1 function1, String str, FlexibleBgTaskService it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(Boolean.valueOf(it.i(str)));
        return Unit.INSTANCE;
    }

    public static final Unit r(Function1 function1, FlexibleBgTaskService it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FlexibleBgTaskService flexibleBgTaskService = mTaskService;
        if (flexibleBgTaskService != null) {
            function1.invoke(flexibleBgTaskService.k());
        }
        return Unit.INSTANCE;
    }

    public static final Unit t(Function1 function1, String str, FlexibleBgTaskService it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FlexibleBgTaskService flexibleBgTaskService = mTaskService;
        function1.invoke(flexibleBgTaskService != null ? flexibleBgTaskService.l(str) : null);
        return Unit.INSTANCE;
    }

    public static final Unit v(Object obj, FlexibleBgTaskService it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.o(obj);
        return Unit.INSTANCE;
    }

    public final void j(@NotNull final Object obj, @NotNull final xmp.c onStatusCallback) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(onStatusCallback, "onStatusCallback");
        n(new Function1() { // from class: com.oplus.aiunit.vision.tw7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return com.heytap.health.watch.watchface.business.flexible.service.a.k(obj, onStatusCallback, (FlexibleBgTaskService) obj2);
            }
        });
    }

    public final void l(@NotNull final Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        n(new Function1() { // from class: com.oplus.aiunit.vision.uw7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.watch.watchface.business.flexible.service.a.m(task, (FlexibleBgTaskService) obj);
            }
        });
    }

    public final void n(Function1<? super FlexibleBgTaskService, Unit> callback) {
        FlexibleBgTaskService flexibleBgTaskService = mTaskService;
        if (flexibleBgTaskService != null) {
            Intrinsics.checkNotNull(flexibleBgTaskService);
            callback.invoke(flexibleBgTaskService);
        } else {
            ServiceConnectionC0421a serviceConnectionC0421a = new ServiceConnectionC0421a(callback);
            Context contextA = jf8.a();
            contextA.bindService(new Intent(contextA, (Class<?>) FlexibleBgTaskService.class), serviceConnectionC0421a, 1);
            mServiceConnection = serviceConnectionC0421a;
        }
    }

    public final void o(@NotNull final String uniqueId, @NotNull final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        n(new Function1() { // from class: com.oplus.aiunit.vision.qw7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.watch.watchface.business.flexible.service.a.p(callback, uniqueId, (FlexibleBgTaskService) obj);
            }
        });
    }

    public final void q(@NotNull final Function1<? super List<Task>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        n(new Function1() { // from class: com.oplus.aiunit.vision.rw7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.watch.watchface.business.flexible.service.a.r(callback, (FlexibleBgTaskService) obj);
            }
        });
    }

    public final void s(@NotNull final String uniqueId, @NotNull final Function1<? super Task, Unit> callback) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        n(new Function1() { // from class: com.oplus.aiunit.vision.sw7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.watch.watchface.business.flexible.service.a.t(callback, uniqueId, (FlexibleBgTaskService) obj);
            }
        });
    }

    public final void u(@NotNull final Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        n(new Function1() { // from class: com.oplus.aiunit.vision.pw7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return com.heytap.health.watch.watchface.business.flexible.service.a.v(obj, (FlexibleBgTaskService) obj2);
            }
        });
    }
}
