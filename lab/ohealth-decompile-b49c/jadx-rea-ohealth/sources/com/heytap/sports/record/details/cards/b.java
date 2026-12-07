package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.C;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.Vo2MaxExtra;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.sport.view.SportLevelProgressBar;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.nv;
import com.oplus.aiunit.vision.oth;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0015\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/heytap/sports/record/details/cards/b;", "Lcom/heytap/sports/record/details/cards/e0;", "", "isGomore", "Lcom/heytap/databaseengine/model/SportMetaData;", "metadata", "<init>", "(ZLcom/heytap/databaseengine/model/SportMetaData;)V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "effect", "oScore", "", UserInfo.SEX_FEMALE, "(Landroid/content/Context;II)Ljava/lang/CharSequence;", "", "aerobic", ExifInterface.LONGITUDE_EAST, "(Landroid/content/Context;F)Ljava/lang/CharSequence;", "", "value", "Landroid/text/SpannableString;", "sp", "G", "(Ljava/lang/String;Landroid/text/SpannableString;)V", "t", "Z", "u", "Lcom/heytap/databaseengine/model/SportMetaData;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class b extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    public final boolean isGomore;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public final SportMetaData metadata;

    public b(boolean z, @Nullable SportMetaData sportMetaData) {
        this.isGomore = z;
        this.metadata = sportMetaData;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence E(Context context, float aerobic) {
        String string;
        String str;
        if (context != null) {
            nv nvVar = nv.a;
            string = context.getString(nvVar.g().get(nvVar.e(aerobic)).intValue());
            if (string == null) {
                string = "";
            }
        }
        if (aerobic < 1.0f) {
            str = "<1.0";
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(aerobic)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format("%s (%s)", Arrays.copyOf(new Object[]{string, str}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        SpannableString spannableString = new SpannableString(str2);
        G(string, spannableString);
        return spannableString;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence F(Context context, int effect, int oScore) {
        String string;
        if (context != null) {
            nv nvVar = nv.a;
            string = context.getString(nvVar.c().get(nvVar.d(effect)).intValue());
            if (string == null) {
                string = "";
            }
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s (%s)", Arrays.copyOf(new Object[]{string, Integer.valueOf(oScore)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableString spannableString = new SpannableString(str);
        G(string, spannableString);
        return spannableString;
    }

    public final void G(String value, SpannableString sp) {
        String string = sp.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, value, 0, false, 6, (Object) null);
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) string, value, 0, false, 6, (Object) null) + value.length();
        sp.setSpan(new RelativeSizeSpan(1.7142857f), StringsKt.indexOf$default((CharSequence) sp, value, 0, false, 6, (Object) null), StringsKt.indexOf$default((CharSequence) sp, value, 0, false, 6, (Object) null) + value.length(), 17);
        sp.setSpan(new TypefaceSpan(SysFontMode.SYS_OPPO_SANS_MEDIUM), iIndexOf$default, iIndexOf$default2, 17);
        sp.setSpan(new StyleSpan(1), iIndexOf$default, iIndexOf$default2, 17);
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_activity_record_details_aerobic_effect_card;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        Vo2MaxExtra vo2MaxExtra;
        super.k(context, cardView);
        View viewA = a(cardView, R$id.tv_title);
        if (viewA != null) {
            viewA.setVisibility(8);
        }
        TextView textView = (TextView) a(cardView, R$id.tv_aerobic);
        SportLevelProgressBar sportLevelProgressBar = (SportLevelProgressBar) a(cardView, R$id.chart_progress);
        TextView textView2 = (TextView) a(cardView, R$id.tv_aerobic_desc);
        if (sportLevelProgressBar != null) {
            sportLevelProgressBar.s(ml0.o(context) ? 1308622847 : 1291845632, false);
        }
        if (sportLevelProgressBar != null) {
            sportLevelProgressBar.o(ml0.o(context) ? -1 : ViewCompat.MEASURED_STATE_MASK, false);
        }
        if (sportLevelProgressBar != null) {
            sportLevelProgressBar.setFont(C.SANS_SERIF_NAME);
        }
        if (sportLevelProgressBar != null) {
            sportLevelProgressBar.t(oth.a(context, 8.0f), false);
        }
        if (this.isGomore) {
            if (sportLevelProgressBar != null) {
                sportLevelProgressBar.r(CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.0f), Float.valueOf(60.0f), Float.valueOf(70.0f), Float.valueOf(80.0f), Float.valueOf(90.0f), Float.valueOf(100.0f)}), false);
            }
            SportMetaData sportMetaData = this.metadata;
            RunExtra runExtra = (RunExtra) GsonUtil.a(sportMetaData != null ? sportMetaData.getRunExtra() : null, RunExtra.class);
            int trainingEffect = runExtra != null ? runExtra.getTrainingEffect() : 0;
            nv nvVar = nv.a;
            int iH = nvVar.h(trainingEffect);
            if (sportLevelProgressBar != null) {
                sportLevelProgressBar.p(iH, true);
            }
            if (textView != null) {
                textView.setText(F(context, trainingEffect, iH));
            }
            if (textView2 != null) {
                textView2.setText(nvVar.b().get(nvVar.d(trainingEffect)).intValue());
                return;
            }
            return;
        }
        SportMetaData sportMetaData2 = this.metadata;
        float aerobicTE = ((int) (((sportMetaData2 == null || (vo2MaxExtra = sportMetaData2.getVo2MaxExtra()) == null) ? 0.0f : vo2MaxExtra.getAerobicTE()) * 10)) / 10.0f;
        if (aerobicTE <= 0.0f) {
            l(false);
            return;
        }
        if (aerobicTE > 5.0f) {
            aerobicTE = 5.0f;
        }
        if (sportLevelProgressBar != null) {
            sportLevelProgressBar.p(aerobicTE < 1.0f ? 0.5f : aerobicTE, true);
        }
        nv nvVar2 = nv.a;
        if (textView != null) {
            textView.setText(E(context, aerobicTE));
        }
        if (textView2 != null) {
            textView2.setText(nvVar2.f().get(nvVar2.e(aerobicTE)).intValue());
        }
    }
}
