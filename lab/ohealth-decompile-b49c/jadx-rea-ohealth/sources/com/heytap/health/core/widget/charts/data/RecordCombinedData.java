package com.heytap.health.core.widget.charts.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/core/widget/charts/data/RecordCombinedData;", "", "type", "", "timeStampedDataList", "", "Lcom/heytap/health/core/widget/charts/data/RecordTimeStampedData;", "minValue", "", "maxValue", "<init>", "(Ljava/lang/String;Ljava/util/List;FF)V", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getTimeStampedDataList", "()Ljava/util/List;", "setTimeStampedDataList", "(Ljava/util/List;)V", "getMinValue", "()F", "setMinValue", "(F)V", "getMaxValue", "setMaxValue", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class RecordCombinedData {
    private float maxValue;
    private float minValue;

    @NotNull
    private List<RecordTimeStampedData> timeStampedDataList;

    @NotNull
    private String type;

    public RecordCombinedData(@NotNull String type, @NotNull List<RecordTimeStampedData> timeStampedDataList, float f, float f2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(timeStampedDataList, "timeStampedDataList");
        this.type = type;
        this.timeStampedDataList = timeStampedDataList;
        this.minValue = f;
        this.maxValue = f2;
    }

    public final float getMaxValue() {
        return this.maxValue;
    }

    public final float getMinValue() {
        return this.minValue;
    }

    @NotNull
    public final List<RecordTimeStampedData> getTimeStampedDataList() {
        return this.timeStampedDataList;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final void setMaxValue(float f) {
        this.maxValue = f;
    }

    public final void setMinValue(float f) {
        this.minValue = f;
    }

    public final void setTimeStampedDataList(@NotNull List<RecordTimeStampedData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.timeStampedDataList = list;
    }

    public final void setType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }
}
