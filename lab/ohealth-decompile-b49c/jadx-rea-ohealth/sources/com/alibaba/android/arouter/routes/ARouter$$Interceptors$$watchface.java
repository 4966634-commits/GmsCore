package com.alibaba.android.arouter.routes;

import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.template.IInterceptor;
import com.alibaba.android.arouter.facade.template.IInterceptorGroup;
import com.heytap.health.watch.watchface.business.flexible.FlexibleRouterInterceptor;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.VideoRouterInterceptor;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u00020\u00052\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\u0018\u00010\u0007H\u0016¨\u0006\u000b"}, d2 = {"com/alibaba/android/arouter/routes/ARouter$$Interceptors$$watchface", "Lcom/alibaba/android/arouter/facade/template/IInterceptorGroup;", "<init>", "()V", "loadInto", "", "interceptor", "", "", "Ljava/lang/Class;", "Lcom/alibaba/android/arouter/facade/template/IInterceptor;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class ARouter$$Interceptors$$watchface implements IInterceptorGroup {
    public static final int $stable = 0;

    @Override // com.alibaba.android.arouter.facade.template.IInterceptorGroup
    public void loadInto(@Nullable Map<Integer, Class<? extends IInterceptor>> interceptor) {
        if (interceptor == null) {
            return;
        }
        interceptor.put(3, FlexibleRouterInterceptor.class);
        interceptor.put(4, VideoRouterInterceptor.class);
    }
}
