package com.heytap.health.sport;

import android.app.Activity;
import android.content.Intent;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.base.BaseActivity;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00062\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0013H&¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/heytap/health/sport/IWatchSportAutoJumpService;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "Landroid/app/Activity;", "activity", "Landroid/content/Intent;", "intent", "", "b1", "(Landroid/app/Activity;Landroid/content/Intent;)V", "", "startTimestamp", "endTimestamp", "k3", "(JJ)V", "Ljava/lang/Class;", "Lcom/heytap/health/base/base/BaseActivity;", "launcherAct", "u3", "(Ljava/lang/Class;)V", "", "D0", "(Landroid/content/Intent;)Z", CityBean.FLAG, "H0", "(Z)V", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public interface IWatchSportAutoJumpService extends IProvider {
    boolean D0(@Nullable Intent intent);

    void H0(boolean flag);

    void b1(@NotNull Activity activity, @Nullable Intent intent);

    void k3(long startTimestamp, long endTimestamp);

    void u3(@NotNull Class<? extends BaseActivity> launcherAct);
}
