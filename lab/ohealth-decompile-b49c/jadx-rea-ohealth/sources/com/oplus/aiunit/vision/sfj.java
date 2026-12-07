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

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/sfj;", "Lcom/oplus/aiunit/vision/oui;", "Landroid/content/Context;", "context", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "sleepDayBean", "", "minMinute", "<init>", "(Landroid/content/Context;Lcom/heytap/health/sleep/bean/SleepDayBean;I)V", "", "d", "()Z", "", "b", "()Ljava/lang/String;", "", "c", "()Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "I", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class sfj extends oui {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final SleepDayBean sleepDayBean;

    /* renamed from: c, reason: from kotlin metadata */
    public final int minMinute;

    public sfj(@NotNull Context context, @NotNull SleepDayBean sleepDayBean, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sleepDayBean, "sleepDayBean");
        this.context = context;
        this.sleepDayBean = sleepDayBean;
        this.minMinute = i;
    }

    @Override // com.oplus.aiunit.vision.oui
    @NotNull
    public String b() {
        String strC = j55.c(this.sleepDayBean.getTotalSleepTime(), false);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_time_less_desc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{strC}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.oplus.aiunit.vision.oui
    @NotNull
    public List<String> c() {
        ArrayList arrayList = new ArrayList();
        String string = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_time_less_desc_1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(string);
        String string2 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_time_less_desc_2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        arrayList.add(string2);
        String string3 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_time_less_desc_3);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        arrayList.add(string3);
        String string4 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_time_less_desc_4);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        arrayList.add(string4);
        String string5 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_time_less_desc_5);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        arrayList.add(string5);
        String string6 = this.context.getString(com.heytap.health.sleep.R$string.health_sleep_time_less_desc_6);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        arrayList.add(string6);
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.oui
    public boolean d() {
        return ((int) this.sleepDayBean.getTotalSleepTime()) < this.minMinute;
    }
}
