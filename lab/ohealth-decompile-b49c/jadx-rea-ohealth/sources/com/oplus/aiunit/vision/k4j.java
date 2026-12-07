package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/k4j;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "sleepDayBean", "", "b", "(Landroid/content/Context;Lcom/heytap/health/sleep/bean/SleepDayBean;)Ljava/lang/String;", "", "age", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)V", "score", "d", "(Landroid/content/Context;I)Ljava/lang/String;", "Lkotlin/Pair;", "c", "(Landroid/content/Context;Lcom/heytap/health/sleep/bean/SleepDayBean;)Lkotlin/Pair;", "I", "minMinute", "maxMinute", "centre", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class k4j {
    public static final int e = 8;

    @NotNull
    public static String f = "";

    /* renamed from: a, reason: from kotlin metadata */
    public int minMinute = TypedValues.CycleType.TYPE_EASING;

    /* renamed from: b, reason: from kotlin metadata */
    public int maxMinute = 540;

    /* renamed from: c, reason: from kotlin metadata */
    public int centre = DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_WIDTH;

    public final void a(int age) {
        if (age <= 2) {
            this.minMinute = 11;
            this.maxMinute = 14;
        } else if (age <= 5) {
            this.minMinute = 10;
            this.maxMinute = 13;
        } else if (age <= 13) {
            this.minMinute = 9;
            this.maxMinute = 11;
        } else if (age <= 17) {
            this.minMinute = 8;
            this.maxMinute = 10;
        } else if (age <= 64) {
            this.minMinute = 7;
            this.maxMinute = 9;
        } else {
            this.minMinute = 7;
            this.maxMinute = 8;
        }
        int i = this.minMinute * 60;
        this.minMinute = i;
        int i2 = this.maxMinute * 60;
        this.maxMinute = i2;
        this.centre = (i + i2) / 2;
    }

    @NotNull
    public final String b(@NotNull Context context, @NotNull SleepDayBean sleepDayBean) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sleepDayBean, "sleepDayBean");
        if (!ml0.p() && f.length() > 0) {
            return f;
        }
        a(sleepDayBean.getAge());
        String strD = d(context, sleepDayBean.getScore());
        Pair<String, String> pairC = c(context, sleepDayBean);
        StringBuilder sb = new StringBuilder();
        sb.append(strD);
        StringsKt.append(sb, pairC.getFirst(), pairC.getSecond());
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final Pair<String, String> c(Context context, SleepDayBean sleepDayBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new sfj(context, sleepDayBean, this.minMinute));
        arrayList.add(new tfj(context, sleepDayBean, this.maxMinute));
        arrayList.add(new o6j(context, sleepDayBean));
        arrayList.add(new y2j(context, sleepDayBean));
        arrayList.add(new wfj(context, sleepDayBean));
        arrayList.add(new xfj(context, sleepDayBean));
        arrayList.add(new x6j(context, sleepDayBean));
        arrayList.add(new k9j(context, sleepDayBean));
        arrayList.add(new g2j(context, sleepDayBean));
        arrayList.add(new z7j(context));
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Pair<String, String> pairA = ((oui) arrayList.get(i)).a();
            if (pairA != null) {
                return pairA;
            }
        }
        return new Pair<>("", "");
    }

    public final String d(Context context, int score) {
        if (score >= 90) {
            String string = context.getString(com.heytap.health.sleep.R$string.health_sleep_score_tip_excellent);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (score >= 80) {
            String string2 = context.getString(com.heytap.health.sleep.R$string.health_sleep_score_tip_well);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (score >= 60) {
            String string3 = context.getString(com.heytap.health.sleep.R$string.health_sleep_score_tip_general);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        String string4 = context.getString(com.heytap.health.sleep.R$string.health_sleep_score_tip_poor);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }
}
