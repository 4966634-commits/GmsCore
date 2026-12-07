package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/sports/record/details/cards/t;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/SportMetaData;", "metaData", "<init>", "(Lcom/heytap/databaseengine/model/SportMetaData;)V", "Landroid/view/View;", "cardView", "", UserInfo.SEX_FEMALE, "(Landroid/view/View;)V", ExifInterface.LONGITUDE_EAST, "()V", "", "e", "()I", "Landroid/content/Context;", "context", "k", "(Landroid/content/Context;Landroid/view/View;)V", "t", "Lcom/heytap/databaseengine/model/SportMetaData;", "Landroid/widget/TextView;", "u", "Landroid/widget/TextView;", "mTvGrade", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarathonGradeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarathonGradeCard.kt\ncom/heytap/sports/record/details/cards/MarathonGradeCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
/* loaded from: classes7.dex */
public final class t extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final SportMetaData metaData;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public TextView mTvGrade;

    public t(@NotNull SportMetaData metaData) {
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        this.metaData = metaData;
    }

    private final void E() {
        switch (this.metaData.getRecordGrade()) {
            case 1:
                TextView textView = this.mTvGrade;
                if (textView != null) {
                    textView.setText(R$string.sports_record_marathon_grade_challenger);
                    break;
                }
                break;
            case 2:
                TextView textView2 = this.mTvGrade;
                if (textView2 != null) {
                    textView2.setText(R$string.sports_record_marathon_grade_transcend);
                    break;
                }
                break;
            case 3:
                TextView textView3 = this.mTvGrade;
                if (textView3 != null) {
                    textView3.setText(R$string.sports_record_marathon_grade_international);
                    break;
                }
                break;
            case 4:
                TextView textView4 = this.mTvGrade;
                if (textView4 != null) {
                    textView4.setText(R$string.sports_record_marathon_grade_major);
                    break;
                }
                break;
            case 5:
                TextView textView5 = this.mTvGrade;
                if (textView5 != null) {
                    textView5.setText(R$string.sports_record_marathon_grade_major_first);
                    break;
                }
                break;
            case 6:
                TextView textView6 = this.mTvGrade;
                if (textView6 != null) {
                    textView6.setText(R$string.sports_record_marathon_grade_major_second);
                    break;
                }
                break;
            case 7:
                TextView textView7 = this.mTvGrade;
                if (textView7 != null) {
                    textView7.setText(R$string.sports_record_marathon_grade_major_third);
                    break;
                }
                break;
            case 8:
                TextView textView8 = this.mTvGrade;
                if (textView8 != null) {
                    textView8.setText(R$string.sports_record_marathon_grade_major_forth);
                    break;
                }
                break;
            case 9:
                TextView textView9 = this.mTvGrade;
                if (textView9 != null) {
                    textView9.setText(R$string.sports_record_marathon_grade_major_fifth);
                    break;
                }
                break;
            case 10:
                TextView textView10 = this.mTvGrade;
                if (textView10 != null) {
                    textView10.setText(R$string.sports_record_marathon_grade_mass_elite);
                    break;
                }
                break;
            case 11:
                TextView textView11 = this.mTvGrade;
                if (textView11 != null) {
                    textView11.setText(R$string.sports_record_marathon_grade_mass_first);
                    break;
                }
                break;
            case 12:
                TextView textView12 = this.mTvGrade;
                if (textView12 != null) {
                    textView12.setText(R$string.sports_record_marathon_grade_mass_second);
                    break;
                }
                break;
            case 13:
                TextView textView13 = this.mTvGrade;
                if (textView13 != null) {
                    textView13.setText(R$string.sports_record_marathon_grade_mass_third);
                    break;
                }
                break;
            default:
                TextView textView14 = this.mTvGrade;
                if (textView14 != null) {
                    textView14.setText("");
                    break;
                }
                break;
        }
    }

    private final void F(View cardView) {
        this.mTvGrade = (TextView) cardView.findViewById(R$id.iv_marathon_card_grade);
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_activity_record_details_marathon_grade_card;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        if (cardView != null) {
            F(cardView);
        }
        E();
    }
}
