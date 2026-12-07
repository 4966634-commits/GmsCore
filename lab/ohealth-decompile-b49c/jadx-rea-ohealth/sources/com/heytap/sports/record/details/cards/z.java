package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.format.DateUtils;
import android.text.style.RelativeSizeSpan;
import android.text.style.TypefaceSpan;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.res.ResourcesCompat;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.material.timepicker.TimeModel;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.Vo2MaxExtra;
import com.heytap.health.base.R$font;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$plurals;
import com.heytap.sports.R$string;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.nk8;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00122\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J5\u0010\u001c\u001a\u00020\u001b2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\u00122\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120\u0019\"\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/heytap/sports/record/details/cards/z;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;)V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "recoveryTime", "", ExifInterface.LONGITUDE_EAST, "(Landroid/content/Context;J)Ljava/lang/String;", "", UserInfo.SEX_FEMALE, "(Landroid/content/Context;I)Ljava/lang/CharSequence;", "formatStr", "", "value", "Landroid/text/SpannableString;", "G", "(Landroid/content/Context;Ljava/lang/String;[Ljava/lang/String;)Landroid/text/SpannableString;", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "getOneTimeSport", "()Lcom/heytap/databaseengine/model/OneTimeSport;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecoveryTimeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoveryTimeCard.kt\ncom/heytap/sports/record/details/cards/RecoveryTimeCard\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,162:1\n13472#2,2:163\n*S KotlinDebug\n*F\n+ 1 RecoveryTimeCard.kt\ncom/heytap/sports/record/details/cards/RecoveryTimeCard\n*L\n143#1:163,2\n*E\n"})
/* loaded from: classes7.dex */
public final class z extends e0 {

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    public z(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        this.oneTimeSport = oneTimeSport;
    }

    public final String E(Context context, long recoveryTime) {
        if (context == null) {
            return "";
        }
        return DateUtils.formatDateTime(context, recoveryTime, 8) + " " + DateUtils.formatDateTime(context, recoveryTime, 1);
    }

    public final CharSequence F(Context context, int recoveryTime) throws Resources.NotFoundException {
        int i = recoveryTime / 1440;
        int i2 = recoveryTime % 1440;
        int i3 = i2 / 60;
        int i4 = i2 % 60;
        String strH = c3d.h(i);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i4)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        if (context == null) {
            return "";
        }
        if (recoveryTime < 60) {
            String string = context.getString(R$string.sports_record_recovery_time_unit_min);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return G(context, string, str2);
        }
        if (recoveryTime < 1440) {
            if (i4 <= 0) {
                String string2 = context.getString(R$string.sports_record_recovery_time_unit_hour);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return G(context, string2, str);
            }
            String string3 = context.getString(R$string.sports_record_recovery_time_unit_hour_min);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return G(context, string3, str, str2);
        }
        if (i3 <= 0 && i4 <= 0) {
            String quantityString = context.getResources().getQuantityString(R$plurals.sports_record_recovery_time_unit_day, i);
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            return G(context, quantityString, strH);
        }
        if (i4 <= 0) {
            String string4 = context.getString(R$string.sports_record_recovery_time_unit_day_hour);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return G(context, string4, strH, str);
        }
        String string5 = context.getString(R$string.sports_record_recovery_time_unit_day_hour_min);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return G(context, string5, strH, str, str2);
    }

    public final SpannableString G(Context context, String formatStr, String... value) {
        Typeface font = context == null ? null : ResourcesCompat.getFont(context, R$font.d_din_bold);
        int length = value.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            int length2 = value[i].length();
            Character[] chArr = new Character[length2];
            for (int i2 = 0; i2 < length2; i2++) {
                chArr[i2] = Character.valueOf((char) (i + 97));
            }
            strArr[i] = ArraysKt.joinToString$default(chArr, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArrCopyOf = Arrays.copyOf(strArr, length);
        String str = String.format(formatStr, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Object[] objArrCopyOf2 = Arrays.copyOf(value, value.length);
        String str2 = String.format(formatStr, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        SpannableString spannableString = new SpannableString(str2);
        for (int i3 = 0; i3 < length; i3++) {
            String str3 = strArr[i3];
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, str3, 0, false, 6, (Object) null);
            if (iIndexOf$default != -1) {
                int length3 = str3.length() + iIndexOf$default;
                spannableString.setSpan(new RelativeSizeSpan(2.34f), iIndexOf$default, length3, 17);
                if (font != null) {
                    spannableString.setSpan(new TypefaceSpan(font), iIndexOf$default, length3, 17);
                }
            }
        }
        return spannableString;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_activity_record_details_recovery_time_card;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        int recoveryTime;
        Vo2MaxExtra vo2MaxExtra;
        String string;
        super.k(context, cardView);
        SportMetaData sportMetaData = (SportMetaData) nk8.a(this.oneTimeSport.getMetaData(), SportMetaData.class);
        RunExtra runExtra = (RunExtra) nk8.a(sportMetaData != null ? sportMetaData.getRunExtra() : null, RunExtra.class);
        if (CollectionsKt.listOf((Object[]) new String[]{"Watch", "WATCH2"}).contains(this.oneTimeSport.getDeviceType())) {
            recoveryTime = runExtra != null ? runExtra.getRecoveryTime() : 0;
        } else {
            recoveryTime = ((sportMetaData == null || (vo2MaxExtra = sportMetaData.getVo2MaxExtra()) == null) ? 0 : vo2MaxExtra.getRecoveryTime()) * 60;
        }
        if (recoveryTime <= 0) {
            if (cardView != null) {
                cardView.setVisibility(8);
            }
            l(false);
            return;
        }
        TextView textView = cardView != null ? (TextView) cardView.findViewById(R$id.recovery_tv) : null;
        if (textView != null) {
            textView.setText(F(context, recoveryTime / 60));
        }
        TextView textView2 = cardView != null ? (TextView) cardView.findViewById(R$id.recovery_des_tv) : null;
        if (textView2 != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            if (context == null || (string = context.getString(R$string.sprots_record_recovery_time_des)) == null) {
                string = "%s";
            }
            String str = String.format(string, Arrays.copyOf(new Object[]{E(context, this.oneTimeSport.getEndTimestamp() + (recoveryTime * 1000))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView2.setText(str);
        }
    }
}
