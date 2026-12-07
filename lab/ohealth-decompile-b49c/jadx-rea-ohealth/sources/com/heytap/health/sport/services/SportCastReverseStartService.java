package com.heytap.health.sport.services;

import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.oplus.aiunit.vision.l2k;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004JK\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/heytap/health/sport/services/SportCastReverseStartService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "", "J", "()Z", "Landroid/content/Context;", "context", "", "endpoint", "sportMode", "goalType", "goalValue", "", "courseId", "Lcom/oplus/aiunit/vision/l2k;", "callback", "", "j1", "(Landroid/content/Context;IIIILjava/lang/String;Lcom/oplus/aiunit/vision/l2k;)V", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public interface SportCastReverseStartService extends IProvider {
    boolean J();

    void j1(@NotNull Context context, int endpoint, int sportMode, int goalType, int goalValue, @Nullable String courseId, @Nullable l2k callback);
}
