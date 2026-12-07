package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0016\u0010\f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/kj2;", "Lcom/heytap/health/core/widget/charts/formatter/MarkerViewValueFormatter;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "getTitleLabel", "(Lcom/github/mikephil/charting/data/Entry;)Ljava/lang/String;", "getContentLabel", "datePattern", "", "b", "(Ljava/lang/String;)V", "Lcom/heytap/health/cervical_vertebra/bean/CSData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/github/mikephil/charting/data/Entry;)Lcom/heytap/health/cervical_vertebra/bean/CSData;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/String;", "hourUnit", "c", "minuteUnit", "d", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class kj2 extends MarkerViewValueFormatter {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public String hourUnit;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public String minuteUnit;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public String datePattern;

    public kj2(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.datePattern = "yyyMMMd";
        this.hourUnit = context.getString(com.heytap.health.cervical_vertebra.R$string.health_cs_unit_hour);
        this.minuteUnit = context.getString(com.heytap.health.cervical_vertebra.R$string.health_cs_unit_minute);
    }

    public final CSData a(Entry entry) {
        Object data = entry.getData();
        if (data instanceof CSData) {
            return (CSData) data;
        }
        return null;
    }

    public final void b(@NotNull String datePattern) {
        Intrinsics.checkNotNullParameter(datePattern, "datePattern");
        this.datePattern = datePattern;
    }

    @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
    @Nullable
    public String getContentLabel(@NotNull Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        CSData cSDataA = a(entry);
        String str = "";
        if (cSDataA == null) {
            return "";
        }
        int goodSeconds = ((cSDataA.getGoodSeconds() + cSDataA.getMildSeconds()) + cSDataA.getHeavySeconds()) / 60;
        int i = goodSeconds / 60;
        int i2 = goodSeconds % 60;
        if (i <= 0) {
            if (i2 <= 0) {
                return "--" + this.minuteUnit;
            }
            return c3d.h(i2) + this.minuteUnit;
        }
        String strH = c3d.h(i);
        String str2 = this.hourUnit;
        if (i2 > 0) {
            str = c3d.h(i2) + this.minuteUnit;
        }
        return strH + str2 + str;
    }

    @Override // com.heytap.health.core.widget.charts.formatter.MarkerViewValueFormatter
    @Nullable
    public String getTitleLabel(@NotNull Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        CSData cSDataA = a(entry);
        return cSDataA == null ? "" : vv8.a.c(cSDataA.getDate(), this.datePattern);
    }
}
