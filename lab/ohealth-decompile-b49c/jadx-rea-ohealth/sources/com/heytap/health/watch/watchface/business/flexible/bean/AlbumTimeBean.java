package com.heytap.health.watch.watchface.business.flexible.bean;

import android.content.res.Resources;
import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.R$array;
import com.oplus.aiunit.vision.jf8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0017R\"\u0010\u001b\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0014\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u0017R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00100#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumTimeBean;", "Lcom/heytap/health/watch/watchface/business/flexible/bean/b;", "<init>", "()V", "bean", "", "copyFrom", "(Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumTimeBean;)V", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "timeStyle", "I", "getTimeStyle", "setTimeStyle", "(I)V", "position", "getPosition", "setPosition", "timeColor", "Ljava/lang/String;", "getTimeColor", "setTimeColor", "(Ljava/lang/String;)V", "timeType", "getTimeType", "setTimeType", "", "colorList", "[Ljava/lang/String;", "getColorList", "()[Ljava/lang/String;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class AlbumTimeBean extends b {

    @NotNull
    public static final String TAG = "AlbumTimeBean";

    @NotNull
    private final transient String[] colorList;
    private int position;

    @NotNull
    private String timeColor;
    private int timeStyle;
    private int timeType;
    public static final int $stable = 8;

    public AlbumTimeBean() throws Resources.NotFoundException {
        super("tag_album_time");
        this.timeColor = "#FFFFFFFF";
        String[] stringArray = jf8.a().getResources().getStringArray(R$array.watch_face_flexible_time_colors);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        this.colorList = stringArray;
    }

    public final void copyFrom(@NotNull AlbumTimeBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.timeStyle = bean.timeStyle;
        this.position = bean.position;
        this.timeColor = bean.timeColor;
        this.timeType = bean.timeType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(AlbumTimeBean.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.flexible.bean.AlbumTimeBean");
        AlbumTimeBean albumTimeBean = (AlbumTimeBean) other;
        return this.timeStyle == albumTimeBean.timeStyle && this.position == albumTimeBean.position && Intrinsics.areEqual(this.timeColor, albumTimeBean.timeColor) && this.timeType == albumTimeBean.timeType;
    }

    @NotNull
    public final String[] getColorList() {
        return this.colorList;
    }

    public final int getPosition() {
        return this.position;
    }

    @NotNull
    public final String getTimeColor() {
        return this.timeColor;
    }

    public final int getTimeStyle() {
        return this.timeStyle;
    }

    public final int getTimeType() {
        return this.timeType;
    }

    public int hashCode() {
        return (((((this.timeStyle * 31) + this.position) * 31) + this.timeColor.hashCode()) * 31) + this.timeType;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setTimeColor(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.timeColor = str;
    }

    public final void setTimeStyle(int i) {
        this.timeStyle = i;
    }

    public final void setTimeType(int i) {
        this.timeType = i;
    }

    @NotNull
    public String toString() {
        return "AlbumTimeBean(timeStyle=" + this.timeStyle + ", position=" + this.position + ", timeColor='" + this.timeColor + "', timeType=" + this.timeType + ")";
    }
}
