package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.InstallBgTaskService;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallRecordParams;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oca;
import com.oplus.aiunit.vision.rum;
import com.oplus.aiunit.vision.xmp;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ:\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2#\u0010\u0010\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ8\u0010\u001e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u001e\u0010\u0012J2\u0010!\u001a\u00020\b2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\b0\rH\u0002¢\u0006\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/a;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallProcessingTask;", "task", "Lcom/oplus/aiunit/vision/xmp$c;", "onStatusCallback", "", "k", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallProcessingTask;Lcom/oplus/aiunit/vision/xmp$c;)V", "", "uniqueId", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "callback", "q", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "deviceMac", "", TtmlNode.TAG_P, "(Ljava/lang/String;)I", "obj", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/Object;Lcom/oplus/aiunit/vision/xmp$c;)V", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/Object;)V", "", "status", "n", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallBgTaskService;", NotificationCompat.CATEGORY_SERVICE, CmcdData.OBJECT_TYPE_MANIFEST, "(Lkotlin/jvm/functions/Function1;)V", "b", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallBgTaskService;", "mTaskService", "Landroid/content/ServiceConnection;", "c", "Landroid/content/ServiceConnection;", "mServiceConnection", "d", "Z", "mBoundService", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInstallBgTaskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InstallBgTaskManager.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallBgTaskManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,144:1\n1788#2,3:145\n1791#2:149\n774#2:150\n865#2,2:151\n200#3:148\n*S KotlinDebug\n*F\n+ 1 InstallBgTaskManager.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/InstallBgTaskManager\n*L\n98#1:145,3\n98#1:149\n86#1:150\n86#1:151,2\n100#1:148\n*E\n"})
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static InstallBgTaskService mTaskService;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static ServiceConnection mServiceConnection;

    /* renamed from: d, reason: from kotlin metadata */
    public static boolean mBoundService;

    @NotNull
    public static final a a = new a();
    public static final int e = 8;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/manager/a$a", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "className", "Landroid/os/IBinder;", NotificationCompat.CATEGORY_SERVICE, "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "componentName", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.a$a, reason: collision with other inner class name */
    public static final class ServiceConnectionC0429a implements ServiceConnection {
        public final /* synthetic */ Function1<InstallBgTaskService, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public ServiceConnectionC0429a(Function1<? super InstallBgTaskService, Unit> function1) {
            this.i = function1;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder service) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(service, "service");
            a aVar = a.a;
            a.mTaskService = ((InstallBgTaskService.b) service).getI();
            a.mBoundService = true;
            InstallBgTaskService installBgTaskService = a.mTaskService;
            if (installBgTaskService != null) {
                this.i.invoke(installBgTaskService);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            a.mTaskService = null;
            a.mBoundService = false;
        }
    }

    public static final Unit j(Object obj, xmp.c cVar, InstallBgTaskService it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.e(obj, cVar);
        return Unit.INSTANCE;
    }

    public static final Unit l(Task task, xmp.c cVar, InstallBgTaskService it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.c(task, cVar);
        return Unit.INSTANCE;
    }

    public static final Unit o(Function1 function1, String str, InstallBgTaskService it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(Boolean.valueOf(it.g(str)));
        return Unit.INSTANCE;
    }

    public static final Unit r(Function1 function1, String str, InstallBgTaskService it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InstallBgTaskService installBgTaskService = mTaskService;
        function1.invoke(installBgTaskService != null ? installBgTaskService.j(str) : null);
        return Unit.INSTANCE;
    }

    public static final Unit t(Object obj, InstallBgTaskService it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.l(obj);
        return Unit.INSTANCE;
    }

    public final void i(@NotNull final Object obj, @NotNull final xmp.c onStatusCallback) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(onStatusCallback, "onStatusCallback");
        m(new Function1() { // from class: com.oplus.aiunit.vision.fca
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.a.j(obj, onStatusCallback, (InstallBgTaskService) obj2);
            }
        });
    }

    public final void k(@NotNull final Task task, @Nullable final xmp.c onStatusCallback) {
        Intrinsics.checkNotNullParameter(task, "task");
        m(new Function1() { // from class: com.oplus.aiunit.vision.eca
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.a.l(task, onStatusCallback, (InstallBgTaskService) obj);
            }
        });
    }

    public final void m(Function1<? super InstallBgTaskService, Unit> callback) {
        InstallBgTaskService installBgTaskService = mTaskService;
        if (installBgTaskService != null) {
            Intrinsics.checkNotNull(installBgTaskService);
            callback.invoke(installBgTaskService);
        } else {
            ServiceConnectionC0429a serviceConnectionC0429a = new ServiceConnectionC0429a(callback);
            Context contextA = jf8.a();
            contextA.bindService(new Intent(contextA, (Class<?>) InstallBgTaskService.class), serviceConnectionC0429a, 1);
            mServiceConnection = serviceConnectionC0429a;
        }
    }

    public final void n(@NotNull final String uniqueId, @NotNull final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        m(new Function1() { // from class: com.oplus.aiunit.vision.cca
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.a.o(callback, uniqueId, (InstallBgTaskService) obj);
            }
        });
    }

    public final int p(@NotNull String deviceMac) {
        TemplateInstallRecordParams templateInstallRecordParamsB;
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        InstallBgTaskService installBgTaskService = mTaskService;
        int i = 0;
        if (installBgTaskService == null) {
            return 0;
        }
        List<Task> listI = installBgTaskService.i();
        if ((listI instanceof Collection) && listI.isEmpty()) {
            return 0;
        }
        for (Task task : listI) {
            if (Intrinsics.areEqual(task.getDeviceMac(), deviceMac)) {
                oca installTaskEventHandler = task.getInstallTaskEventHandler();
                if (!(installTaskEventHandler instanceof rum)) {
                    installTaskEventHandler = null;
                }
                rum rumVar = (rum) installTaskEventHandler;
                if (rumVar != null && (templateInstallRecordParamsB = rumVar.getRecordParams()) != null && templateInstallRecordParamsB.isLinkageTemplate() && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    public final void q(@NotNull final String uniqueId, @NotNull final Function1<? super Task, Unit> callback) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        m(new Function1() { // from class: com.oplus.aiunit.vision.dca
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.a.r(callback, uniqueId, (InstallBgTaskService) obj);
            }
        });
    }

    public final void s(@NotNull final Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        m(new Function1() { // from class: com.oplus.aiunit.vision.bca
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.a.t(obj, (InstallBgTaskService) obj2);
            }
        });
    }
}
