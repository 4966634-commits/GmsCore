package com.heytap.health.watch.notification.impl.ui;

import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import androidx.lifecycle.SavedStateHandle;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sporthealth.blib.basic.BasicStateViewModel;
import com.oplus.aiunit.vision.AppLocalInfo;
import com.oplus.aiunit.vision.NotificationFluidUIBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i38;
import com.oplus.aiunit.vision.jf8;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NotificationFluidViewModel;", "Lcom/heytap/sporthealth/blib/basic/BasicStateViewModel;", "Lcom/oplus/aiunit/vision/yxc;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/oplus/aiunit/vision/ji0;", "items", "f0", "(Ljava/util/List;)Ljava/util/List;", "", "pkg", "Landroid/content/pm/PackageManager;", "pm", "", "h0", "(Ljava/lang/String;Landroid/content/pm/PackageManager;)Z", "", "Landroid/content/pm/ResolveInfo;", "infos", "g0", "(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;", TtmlNode.TAG_P, "Ljava/lang/String;", "tag", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationFluidActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationFluidActivity.kt\ncom/heytap/health/watch/notification/impl/ui/NotificationFluidViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,256:1\n1869#2,2:257\n*S KotlinDebug\n*F\n+ 1 NotificationFluidActivity.kt\ncom/heytap/health/watch/notification/impl/ui/NotificationFluidViewModel\n*L\n226#1:257,2\n*E\n"})
/* loaded from: classes2.dex */
public final class NotificationFluidViewModel extends BasicStateViewModel<NotificationFluidUIBean> {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final String tag;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationFluidViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        this.tag = "NTF_NotificationFluidViewModel";
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super NotificationFluidUIBean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new NotificationFluidViewModel$loadData$2(this, null), continuation);
    }

    public final List<AppLocalInfo> f0(List<AppLocalInfo> items) {
        PackageManager packageManager = jf8.b().getPackageManager();
        for (Map.Entry<String, AppLocalInfo> entry : i38.INSTANCE.c().entrySet()) {
            if (h0(entry.getKey(), packageManager)) {
                items.add(entry.getValue());
            }
        }
        return items;
    }

    public final String g0(String pkg, List<? extends ResolveInfo> infos) {
        PackageManager packageManager = jf8.a().getPackageManager();
        if (packageManager != null && infos != null) {
            for (ResolveInfo resolveInfo : infos) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (StringsKt.equals$default(activityInfo != null ? activityInfo.packageName : null, pkg, false, 2, null)) {
                    return resolveInfo.loadLabel(packageManager).toString();
                }
            }
        }
        return null;
    }

    public final boolean h0(String pkg, PackageManager pm) throws PackageManager.NameNotFoundException {
        String[] strArr;
        if (pm == null) {
            return false;
        }
        try {
            PackageInfo packageInfo = pm.getPackageInfo(pkg, 4096);
            if (packageInfo == null || (strArr = packageInfo.requestedPermissions) == null || !ArraysKt.contains(strArr, "android.permission.POST_PROMOTED_NOTIFICATIONS")) {
                return false;
            }
            f2b.o(this.tag, "matchPermission: match " + pkg);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
