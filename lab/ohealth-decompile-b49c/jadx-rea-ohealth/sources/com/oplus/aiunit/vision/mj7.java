package com.oplus.aiunit.vision;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.foundation.BasicTooltipDefaults;
import androidx.core.os.HandlerCompat;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.protocol.PermissionProto$Permission;
import com.oplus.aiunit.vision.es5;
import com.oplus.aiunit.vision.kjc;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\fR\u0016\u0010\u0014\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/mj7;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)V", "", "reason", TtmlNode.TAG_P, "(Ljava/lang/String;)V", "", "k", "()Z", "o", CmcdData.OBJECT_TYPE_MANIFEST, "b", "Z", "isInit", "Landroid/os/Handler;", "c", "Landroid/os/Handler;", "mHandler", "d", "Ljava/lang/String;", "MSG_TOKEN", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeaturePermissionSyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeaturePermissionSyncManager.kt\ncom/heytap/device/data/FeaturePermissionSyncManager\n+ 2 Handler.kt\nandroidx/core/os/HandlerKt\n*L\n1#1,120:1\n38#2,7:121\n*S KotlinDebug\n*F\n+ 1 FeaturePermissionSyncManager.kt\ncom/heytap/device/data/FeaturePermissionSyncManager\n*L\n79#1:121,7\n*E\n"})
/* loaded from: classes8.dex */
public final class mj7 {

    /* renamed from: b, reason: from kotlin metadata */
    public static boolean isInit;

    @NotNull
    public static final mj7 a = new mj7();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Handler mHandler = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final String MSG_TOKEN = "FeaturePermissionSyncMsg";

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "run", "androidx/core/os/HandlerKt$postDelayed$runnable$1"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Handler.kt\nandroidx/core/os/HandlerKt$postDelayed$runnable$1\n+ 2 FeaturePermissionSyncManager.kt\ncom/heytap/device/data/FeaturePermissionSyncManager\n*L\n1#1,69:1\n80#2,6:70\n*E\n"})
    public static final class b implements Runnable {
        public final /* synthetic */ String i;

        public b(String str) {
            this.i = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ThreadUtils.doInBackground("FeaturePS", new c(this.i));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Runnable {
        public final /* synthetic */ String i;

        public c(String str) {
            this.i = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (lo4.managerApi.isCurrentConnected()) {
                mj7.a.m(this.i);
            }
        }
    }

    @JvmStatic
    public static final void g(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (isInit) {
            return;
        }
        isInit = true;
        Object systemService = context.getSystemService("appops");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AppOpsManager");
        ((AppOpsManager) systemService).startWatchingMode("android:read_external_storage", context.getPackageName(), new AppOpsManager.OnOpChangedListener() { // from class: com.oplus.aiunit.vision.hj7
            @Override // android.app.AppOpsManager.OnOpChangedListener
            public final void onOpChanged(String str, String str2) {
                mj7.h(str, str2);
            }
        });
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ij7
            @Override // java.lang.Runnable
            public final void run() {
                mj7.i();
            }
        });
    }

    public static final void h(String str, String str2) {
        f2b.o("FeaturePermissionManager", "startWatchingMode -> permission change");
        a.p("Permission changed");
    }

    public static final void i() {
        lo4.devicePrimary.nodeApi.c().observeForever(new a(new Function1() { // from class: com.oplus.aiunit.vision.kj7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return mj7.j((OobeStatusBean) obj);
            }
        }));
    }

    public static final Unit j(OobeStatusBean state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.isOobeFinish()) {
            a.p("On device connect");
        }
        return Unit.INSTANCE;
    }

    public static final boolean l(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.D8(es5.BaseDevice.a.b.c);
    }

    public static final void n(kjc.a aVar) {
        Intrinsics.checkNotNull(aVar);
        f2b.o("FeaturePermissionManager", "sendAllFeaturePermission resultCode: " + aVar.a());
    }

    public final boolean k() {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (currentConnectId != null) {
            return ((Boolean) ur5.d(currentConnectId).a(new Function1() { // from class: com.oplus.aiunit.vision.lj7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(mj7.l((uv5) obj));
                }
            })).booleanValue();
        }
        return false;
    }

    public final void m(String reason) {
        f2b.o("FeaturePermissionManager", "Send feature permission to watch, reason=" + reason);
        PermissionProto$Permission.FeatureItem.Builder builderNewBuilder = PermissionProto$Permission.FeatureItem.newBuilder();
        builderNewBuilder.setFeatureType(PermissionProto$Permission.FeaturesType.DEVICE_SCHEDULE);
        PermissionProto$Permission.PermissionItem.Builder builderNewBuilder2 = PermissionProto$Permission.PermissionItem.newBuilder();
        builderNewBuilder2.setStatus(zde.j(11, "android.permission.READ_CALENDAR"));
        builderNewBuilder2.setPermission(PermissionProto$Permission.PermissionsType.READ_CALENDAR);
        builderNewBuilder.addPermissions(builderNewBuilder2);
        PermissionProto$Permission.PermissionItem.Builder builderNewBuilder3 = PermissionProto$Permission.PermissionItem.newBuilder();
        builderNewBuilder3.setStatus(zde.j(11, "android.permission.WRITE_CALENDAR"));
        builderNewBuilder3.setPermission(PermissionProto$Permission.PermissionsType.WRITE_CALENDAR);
        builderNewBuilder.addPermissions(builderNewBuilder3);
        PermissionProto$Permission.Builder builderNewBuilder4 = PermissionProto$Permission.newBuilder();
        builderNewBuilder4.addFeatures(builderNewBuilder.build());
        jz0.n().B(new MessageEvent(1, 100, builderNewBuilder4.build().toByteArray()), new kjc() { // from class: com.oplus.aiunit.vision.jj7
            @Override // com.oplus.aiunit.vision.kjc
            public final void a(kjc.a aVar) {
                mj7.n(aVar);
            }
        });
    }

    public final void o(String reason) {
        Handler handler = mHandler;
        String str = MSG_TOKEN;
        handler.removeCallbacksAndMessages(str);
        b bVar = new b(reason);
        if (str == null) {
            handler.postDelayed(bVar, BasicTooltipDefaults.TooltipDuration);
        } else {
            HandlerCompat.postDelayed(handler, bVar, str, BasicTooltipDefaults.TooltipDuration);
        }
    }

    public final void p(String reason) {
        if (k()) {
            o(reason);
        } else {
            f2b.o("FeaturePermissionManager", "Current device not need permission info");
        }
    }
}
