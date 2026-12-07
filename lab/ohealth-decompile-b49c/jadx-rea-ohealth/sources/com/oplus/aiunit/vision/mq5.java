package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.processor.bean.AppListBean;
import java.util.HashSet;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/mq5;", "", "Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "appListBean", "", "appListChange", "(Lcom/heytap/health/devicemanager/processor/bean/AppListBean;)V", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "set", "m5", "(Ljava/util/HashSet;)V", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface mq5 {
    void appListChange(@NotNull AppListBean appListBean);

    void m5(@NotNull HashSet<Integer> set);
}
