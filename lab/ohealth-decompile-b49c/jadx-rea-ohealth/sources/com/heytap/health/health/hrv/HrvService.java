package com.heytap.health.health.hrv;

import android.content.Context;
import android.view.View;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.oplus.aiunit.vision.HrvDateRangeStat;
import com.oplus.aiunit.vision.RelativeDateRange;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/heytap/health/health/hrv/HrvService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "Lcom/oplus/aiunit/vision/srg;", "dateRange", "Lcom/oplus/aiunit/vision/fj9;", "Y2", "(Lcom/oplus/aiunit/vision/srg;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "", "", "click", "Landroid/view/View;", "h0", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Landroid/view/View;", "", "skipToday", "v1", "(Ljava/lang/Object;)V", "health_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface HrvService extends IProvider {
    @Nullable
    Object Y2(@NotNull RelativeDateRange relativeDateRange, @NotNull Continuation<? super HrvDateRangeStat> continuation);

    @NotNull
    View h0(@NotNull Context context, @NotNull Function1<? super Boolean, Unit> click);

    void v1(@NotNull Object skipToday);
}
