package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sleep.bean.SleepDayBean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R$\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/y2j;", "Lcom/oplus/aiunit/vision/oui;", "Landroid/content/Context;", "context", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "sleepDayBean", "<init>", "(Landroid/content/Context;Lcom/heytap/health/sleep/bean/SleepDayBean;)V", "", "d", "()Z", "", "b", "()Ljava/lang/String;", "", "c", "()Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "Lcom/oplus/aiunit/vision/y6j;", "Lcom/oplus/aiunit/vision/y6j;", "getMainSleep", "()Lcom/oplus/aiunit/vision/y6j;", "setMainSleep", "(Lcom/oplus/aiunit/vision/y6j;)V", "mainSleep", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class y2j extends oui {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final SleepDayBean sleepDayBean;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public SleepMainBean mainSleep;

    public y2j(@NotNull Context context, @NotNull SleepDayBean sleepDayBean) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sleepDayBean, "sleepDayBean");
        this.context = context;
        this.sleepDayBean = sleepDayBean;
    }

    @Override // com.oplus.aiunit.vision.oui
    @NotNull
    public String b() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_deep_time_less_desc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SleepMainBean sleepMainBean = this.mainSleep;
        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(sleepMainBean != null ? Integer.valueOf(sleepMainBean.getDeepSleepScale()) : null)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.oplus.aiunit.vision.oui
    @NotNull
    public List<String> c() {
        ArrayList arrayList = new ArrayList();
        String string = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_deep_time_less_desc_4);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(string);
        String string2 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_deep_time_less_desc_5);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        arrayList.add(string2);
        String string3 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_deep_time_less_desc_6);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        arrayList.add(string3);
        String string4 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_deep_time_less_desc_7);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        arrayList.add(string4);
        String string5 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_deep_time_less_desc_8);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        arrayList.add(string5);
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.oui
    public boolean d() {
        SleepMainBean mainSleep = this.sleepDayBean.getMainSleep();
        this.mainSleep = mainSleep;
        if (mainSleep != null) {
            Intrinsics.checkNotNull(mainSleep);
            if (mainSleep.getTotalSleepTime() > 0) {
                SleepMainBean sleepMainBean = this.mainSleep;
                Intrinsics.checkNotNull(sleepMainBean);
                if (sleepMainBean.getDeepSleepScale() < 20) {
                    return true;
                }
            }
        }
        return false;
    }
}
