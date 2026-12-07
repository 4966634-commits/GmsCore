package com.heytap.sports.recommend.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Parcelize
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0003J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Lcom/heytap/sports/recommend/bean/Questionnaire;", "Landroid/os/Parcelable;", "answerTimestamp", "", "source", "Lcom/heytap/sports/recommend/bean/ModifySource;", "ans", "", "Lcom/heytap/sports/recommend/bean/MotionQuestion;", "<init>", "(ILcom/heytap/sports/recommend/bean/ModifySource;Ljava/util/List;)V", "getAnswerTimestamp", "()I", "getSource", "()Lcom/heytap/sports/recommend/bean/ModifySource;", "getAns", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "describeContents", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class Questionnaire implements Parcelable {

    @NotNull
    private final List<MotionQuestion> ans;
    private final int answerTimestamp;

    @NotNull
    private final ModifySource source;

    @NotNull
    public static final Parcelable.Creator<Questionnaire> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<Questionnaire> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Questionnaire createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ModifySource modifySourceValueOf = ModifySource.valueOf(parcel.readString());
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(MotionQuestion.CREATOR.createFromParcel(parcel));
            }
            return new Questionnaire(i, modifySourceValueOf, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Questionnaire[] newArray(int i) {
            return new Questionnaire[i];
        }
    }

    public Questionnaire() {
        this(0, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Questionnaire copy$default(Questionnaire questionnaire, int i, ModifySource modifySource, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = questionnaire.answerTimestamp;
        }
        if ((i2 & 2) != 0) {
            modifySource = questionnaire.source;
        }
        if ((i2 & 4) != 0) {
            list = questionnaire.ans;
        }
        return questionnaire.copy(i, modifySource, list);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAnswerTimestamp() {
        return this.answerTimestamp;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final ModifySource getSource() {
        return this.source;
    }

    @NotNull
    public final List<MotionQuestion> component3() {
        return this.ans;
    }

    @NotNull
    public final Questionnaire copy(int answerTimestamp, @NotNull ModifySource source, @NotNull List<MotionQuestion> ans) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(ans, "ans");
        return new Questionnaire(answerTimestamp, source, ans);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Questionnaire)) {
            return false;
        }
        Questionnaire questionnaire = (Questionnaire) other;
        return this.answerTimestamp == questionnaire.answerTimestamp && this.source == questionnaire.source && Intrinsics.areEqual(this.ans, questionnaire.ans);
    }

    @NotNull
    public final List<MotionQuestion> getAns() {
        return this.ans;
    }

    public final int getAnswerTimestamp() {
        return this.answerTimestamp;
    }

    @NotNull
    public final ModifySource getSource() {
        return this.source;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.answerTimestamp) * 31) + this.source.hashCode()) * 31) + this.ans.hashCode();
    }

    @NotNull
    public String toString() {
        return "Questionnaire(answerTimestamp=" + this.answerTimestamp + ", source=" + this.source + ", ans=" + this.ans + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.answerTimestamp);
        dest.writeString(this.source.name());
        List<MotionQuestion> list = this.ans;
        dest.writeInt(list.size());
        Iterator<MotionQuestion> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public Questionnaire(int i, @NotNull ModifySource source, @NotNull List<MotionQuestion> ans) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(ans, "ans");
        this.answerTimestamp = i;
        this.source = source;
        this.ans = ans;
    }

    public /* synthetic */ Questionnaire(int i, ModifySource modifySource, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? ModifySource.NOT_MODIFY : modifySource, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list);
    }
}
