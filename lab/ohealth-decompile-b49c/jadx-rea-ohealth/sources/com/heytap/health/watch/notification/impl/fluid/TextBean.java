package com.heytap.health.watch.notification.impl.fluid;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Parcelize
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003JE\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001J\u0006\u0010(\u001a\u00020\u0006J\u0013\u0010)\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020\u0006HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001J\u0016\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000f\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016¨\u00063"}, d2 = {"Lcom/heytap/health/watch/notification/impl/fluid/TextBean;", "Landroid/os/Parcelable;", "text", "", DBPhysicalMentalAchievement.LEVEL, "color", "", "targetCountDownTime", "", "startText", "", "step", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJZI)V", "getText", "()Ljava/lang/String;", "getLevel", "setLevel", "(Ljava/lang/String;)V", "getColor", "()I", "setColor", "(I)V", "getTargetCountDownTime", "()J", "setTargetCountDownTime", "(J)V", "getStartText", "()Z", "setStartText", "(Z)V", "getStep", "setStep", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TextBean implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TextBean> CREATOR = new a();
    private int color;

    @NotNull
    private String level;
    private boolean startText;
    private int step;
    private long targetCountDownTime;

    @NotNull
    private final String text;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<TextBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TextBean(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TextBean[] newArray(int i) {
            return new TextBean[i];
        }
    }

    public TextBean(@NotNull String text, @NotNull String level, int i, long j, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(level, "level");
        this.text = text;
        this.level = level;
        this.color = i;
        this.targetCountDownTime = j;
        this.startText = z;
        this.step = i2;
    }

    public static /* synthetic */ TextBean copy$default(TextBean textBean, String str, String str2, int i, long j, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = textBean.text;
        }
        if ((i3 & 2) != 0) {
            str2 = textBean.level;
        }
        if ((i3 & 4) != 0) {
            i = textBean.color;
        }
        if ((i3 & 8) != 0) {
            j = textBean.targetCountDownTime;
        }
        if ((i3 & 16) != 0) {
            z = textBean.startText;
        }
        if ((i3 & 32) != 0) {
            i2 = textBean.step;
        }
        long j2 = j;
        int i4 = i;
        return textBean.copy(str, str2, i4, j2, z, i2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLevel() {
        return this.level;
    }

    /* renamed from: component3, reason: from getter */
    public final int getColor() {
        return this.color;
    }

    /* renamed from: component4, reason: from getter */
    public final long getTargetCountDownTime() {
        return this.targetCountDownTime;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getStartText() {
        return this.startText;
    }

    /* renamed from: component6, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    @NotNull
    public final TextBean copy(@NotNull String text, @NotNull String level, int color, long targetCountDownTime, boolean startText, int step) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(level, "level");
        return new TextBean(text, level, color, targetCountDownTime, startText, step);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextBean)) {
            return false;
        }
        TextBean textBean = (TextBean) other;
        return Intrinsics.areEqual(this.text, textBean.text) && Intrinsics.areEqual(this.level, textBean.level) && this.color == textBean.color && this.targetCountDownTime == textBean.targetCountDownTime && this.startText == textBean.startText && this.step == textBean.step;
    }

    public final int getColor() {
        return this.color;
    }

    @NotNull
    public final String getLevel() {
        return this.level;
    }

    public final boolean getStartText() {
        return this.startText;
    }

    public final int getStep() {
        return this.step;
    }

    public final long getTargetCountDownTime() {
        return this.targetCountDownTime;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((((((((this.text.hashCode() * 31) + this.level.hashCode()) * 31) + Integer.hashCode(this.color)) * 31) + Long.hashCode(this.targetCountDownTime)) * 31) + Boolean.hashCode(this.startText)) * 31) + Integer.hashCode(this.step);
    }

    public final void setColor(int i) {
        this.color = i;
    }

    public final void setLevel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.level = str;
    }

    public final void setStartText(boolean z) {
        this.startText = z;
    }

    public final void setStep(int i) {
        this.step = i;
    }

    public final void setTargetCountDownTime(long j) {
        this.targetCountDownTime = j;
    }

    @NotNull
    public String toString() {
        return "TextBean(text=" + this.text + ", level=" + this.level + ", color=" + this.color + ", targetCountDownTime=" + this.targetCountDownTime + ", startText=" + this.startText + ", step=" + this.step + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.text);
        dest.writeString(this.level);
        dest.writeInt(this.color);
        dest.writeLong(this.targetCountDownTime);
        dest.writeInt(this.startText ? 1 : 0);
        dest.writeInt(this.step);
    }

    public /* synthetic */ TextBean(String str, String str2, int i, long j, boolean z, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, (i3 & 8) != 0 ? 0L : j, (i3 & 16) != 0 ? false : z, (i3 & 32) != 0 ? 1 : i2);
    }
}
