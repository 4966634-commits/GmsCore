package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Build;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.watchface.base.BaseWatchFaceActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.base.BaseVideoActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/kv4;", "", "<init>", "()V", "Lcom/heytap/health/base/base/BaseActivity;", "curActivity", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/base/base/BaseActivity;)V", "c", "", "b", "()Z", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDarkModeUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DarkModeUtil.kt\ncom/heytap/health/watch/watchface/utils/DarkModeUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n774#2:37\n865#2,2:38\n*S KotlinDebug\n*F\n+ 1 DarkModeUtil.kt\ncom/heytap/health/watch/watchface/utils/DarkModeUtil\n*L\n21#1:37\n21#1:38,2\n*E\n"})
/* loaded from: classes2.dex */
public final class kv4 {

    @NotNull
    public static final kv4 a = new kv4();

    public final void a(@NotNull BaseActivity curActivity) {
        Intrinsics.checkNotNullParameter(curActivity, "curActivity");
        curActivity.getDelegate().setLocalNightMode(2);
    }

    public final boolean b() {
        if (xim.z()) {
            return Build.VERSION.SDK_INT >= 31 && xim.z();
        }
        return true;
    }

    public final void c(@NotNull BaseActivity curActivity) {
        Object next;
        Intrinsics.checkNotNullParameter(curActivity, "curActivity");
        Stack<Activity> stackM = bt.j().m();
        Intrinsics.checkNotNullExpressionValue(stackM, "getStacks(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : stackM) {
            Activity activity = (Activity) obj;
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Activity activity2 = (Activity) next;
            if ((activity2 instanceof BaseWatchFaceActivity) || (activity2 instanceof BaseVideoActivity)) {
                if (activity2 != curActivity) {
                    break;
                }
            }
        }
        boolean z = next != null;
        hnp.a("DarkModeUtil", "restoreUnspecifiedNightMode  isExist " + z);
        if (z) {
            return;
        }
        curActivity.getDelegate().setLocalNightMode(-100);
    }
}
