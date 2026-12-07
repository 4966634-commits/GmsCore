package com.heytap.health.sleep.day.card;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.health.base.R$color;
import com.heytap.health.base.view.dialog.BaseCOUIBottomSheetDialog;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.health_base.R$style;
import com.heytap.health.healthbase.ability.base.DevicesAbilityEnum;
import com.heytap.health.healthbase.view.HealthBubbleView;
import com.heytap.health.healthbase.view.HealthProgressBarView;
import com.heytap.health.sleep.R$drawable;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.heytap.health.sleep.day.SleepHistoryDayFragment;
import com.heytap.health.sleep.day.viewmodel.SleepCardStyleViewModel;
import com.heytap.health.sleep.snore.SnoreBreatheActivity;
import com.heytap.health.sleep.snore.SnoreHistoryActivity;
import com.oplus.aiunit.vision.b1f;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f09;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.j55;
import com.oplus.aiunit.vision.ly8;
import com.oplus.aiunit.vision.mp9;
import com.oplus.aiunit.vision.p76;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.quj;
import com.oplus.aiunit.vision.rlo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 w2\u00020\u0001:\u0001xB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001c\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010\u000eJ\u0017\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0018H\u0002¢\u0006\u0004\b%\u0010&J7\u0010,\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00182\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020'2\u0006\u0010+\u001a\u00020'H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\nR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010:R\u0018\u0010H\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010J\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010GR\u0018\u0010N\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010GR\u0018\u0010P\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010GR\u0018\u0010T\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001c\u0010X\u001a\b\u0012\u0004\u0012\u00020V0U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010>R\u0018\u0010_\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010BR\u0018\u0010a\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010GR\u0016\u0010c\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010^R\u0016\u0010e\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010^R\u0016\u0010g\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010IR\u0016\u0010i\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010^R\u0016\u0010m\u001a\u00020j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010oR\u0018\u0010t\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010v\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010s¨\u0006y"}, d2 = {"Lcom/heytap/health/sleep/day/card/j;", "Lcom/heytap/health/sleep/day/card/h;", "Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;", "fragment", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "familyConfigBean", "<init>", "(Lcom/heytap/health/sleep/day/SleepHistoryDayFragment;Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "", ExifInterface.LONGITUDE_WEST, "()V", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "curSleepDayBean", "X", "(Lcom/heytap/health/sleep/bean/SleepDayBean;)V", "", UserInfo.SEX_OTHER, "()Z", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "o", "(Landroid/content/Context;Landroid/view/View;)V", "", "e", "()I", "itemView", "f", "(Landroid/content/Context;Landroid/view/View;Landroid/view/View;)V", "", "borderStartTime", "borderEndTime", ExifInterface.GPS_DIRECTION_TRUE, "(JJ)V", "w", "type", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(I)V", "Landroid/widget/TextView;", "tvTime", "tvStatus", "tvTip1", "tvTip2", "U", "(ILandroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V", "P", "B", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "getFamilyConfigBean", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "setFamilyConfigBean", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "Landroidx/fragment/app/FragmentActivity;", "C", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "D", "Landroid/view/View;", "rootView", "Landroid/widget/LinearLayout;", ExifInterface.LONGITUDE_EAST, "Landroid/widget/LinearLayout;", "linSnore", "Landroid/widget/RelativeLayout;", UserInfo.SEX_FEMALE, "Landroid/widget/RelativeLayout;", "rlSnoreRisk", "G", "vBottomPadding", "H", "Landroid/widget/TextView;", "tvSnoreRiskLevel", "I", "tvSnoreTip", "L", "tvSnoreTimeStatus", "M", "tvSnoreTimeValue", "Q", "tvAverageSpo2Value", "Lcom/heytap/health/healthbase/view/HealthProgressBarView;", "R", "Lcom/heytap/health/healthbase/view/HealthProgressBarView;", "healthProgressBarView", "", "Lcom/oplus/aiunit/vision/b1f;", "Ljava/util/List;", "progressSegmentList", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "Lcom/heytap/health/healthbase/view/HealthBubbleView;", "bubbleView", "Y", "linAloneSpo2", "Z", "rlSleepSpo2", "d0", "tvAverageSpo2Value2", "e0", "isSupportSnore", "f0", "isOsaEnable", "g0", "snoreTime", "h0", "isOpenSnoring", "", "i0", "Ljava/lang/String;", "spo2Str", "j0", "J", "k0", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "l0", "Lcom/heytap/health/base/view/dialog/BaseCOUIBottomSheetDialog;", "bottomSheetDialog2", "m0", "bottomSheetDialog", "n0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnoreRiskCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnoreRiskCard.kt\ncom/heytap/health/sleep/day/card/SnoreRiskCard\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,442:1\n256#2,2:443\n256#2,2:445\n106#3:447\n78#3,22:448\n106#3:470\n78#3,22:471\n106#3:493\n78#3,22:494\n106#3:516\n78#3,22:517\n*S KotlinDebug\n*F\n+ 1 SnoreRiskCard.kt\ncom/heytap/health/sleep/day/card/SnoreRiskCard\n*L\n153#1:443,2\n154#1:445,2\n178#1:447\n178#1:448,22\n181#1:470\n181#1:471,22\n184#1:493\n184#1:494,22\n187#1:516\n187#1:517,22\n*E\n"})
/* loaded from: classes11.dex */
public final class j extends h {
    public static final int o0 = 8;

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyConfigBean;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public FragmentActivity fragmentActivity;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public View rootView;

    /* renamed from: E, reason: from kotlin metadata */
    @Nullable
    public LinearLayout linSnore;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout rlSnoreRisk;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public View vBottomPadding;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreRiskLevel;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreTip;

    /* renamed from: L, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreTimeStatus;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public TextView tvSnoreTimeValue;

    /* renamed from: Q, reason: from kotlin metadata */
    @Nullable
    public TextView tvAverageSpo2Value;

    /* renamed from: R, reason: from kotlin metadata */
    @Nullable
    public HealthProgressBarView healthProgressBarView;

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public List<b1f> progressSegmentList;

    /* renamed from: X, reason: from kotlin metadata */
    @Nullable
    public HealthBubbleView bubbleView;

    /* renamed from: Y, reason: from kotlin metadata */
    @Nullable
    public LinearLayout linAloneSpo2;

    /* renamed from: Z, reason: from kotlin metadata */
    @Nullable
    public RelativeLayout rlSleepSpo2;

    /* renamed from: d0, reason: from kotlin metadata */
    @Nullable
    public TextView tvAverageSpo2Value2;

    /* renamed from: e0, reason: from kotlin metadata */
    public boolean isSupportSnore;

    /* renamed from: f0, reason: from kotlin metadata */
    public boolean isOsaEnable;

    /* renamed from: g0, reason: from kotlin metadata */
    public int snoreTime;

    /* renamed from: h0, reason: from kotlin metadata */
    public boolean isOpenSnoring;

    /* renamed from: i0, reason: from kotlin metadata */
    @NotNull
    public String spo2Str;

    /* renamed from: j0, reason: from kotlin metadata */
    public long borderStartTime;

    /* renamed from: k0, reason: from kotlin metadata */
    public long borderEndTime;

    /* renamed from: l0, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog bottomSheetDialog2;

    /* renamed from: m0, reason: from kotlin metadata */
    @Nullable
    public BaseCOUIBottomSheetDialog bottomSheetDialog;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/sleep/day/card/j$b", "Lcom/oplus/aiunit/vision/mp9;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements mp9 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.mp9
        public void a() {
            pqc.a().a("moduleid", 6).a("position1", 6).b();
            hnh.m("health_sleep_share_preference").D("snore_risk_bubble_tips", true);
            j.this.W();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull SleepHistoryDayFragment fragment, @Nullable FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean) {
        super(fragment, SleepCardStyleViewModel.SleepCardStyle.SLEEP_ANALYSIS);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.familyConfigBean = familyMoreDataDetailConfigBean;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.fragmentActivity = fragmentActivityRequireActivity;
        this.progressSegmentList = new ArrayList();
        this.spo2Str = "-- %";
    }

    public static final void L(j jVar, View view) {
        jVar.V(0);
    }

    public static final void M(j jVar, View view) {
        jVar.V(1);
    }

    public static final void N(j jVar, View view) {
        jVar.V(1);
    }

    public static final void Q(j jVar, boolean z) {
        jVar.isOsaEnable = z;
        if (z) {
            TextView textView = jVar.tvSnoreTip;
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(0);
            TextView textView2 = jVar.tvSnoreTip;
            Intrinsics.checkNotNull(textView2);
            textView2.setText(R$string.health_sleep_no_snore_level_tip1_v2);
            return;
        }
        TextView textView3 = jVar.tvSnoreTip;
        Intrinsics.checkNotNull(textView3);
        textView3.setVisibility(0);
        TextView textView4 = jVar.tvSnoreTip;
        Intrinsics.checkNotNull(textView4);
        textView4.setText(R$string.health_sleep_no_snore_level_tip2_v2);
    }

    public static final void R(j jVar, SleepDayBean sleepDayBean, View view) {
        if (jVar.O()) {
            return;
        }
        pqc.a().a("moduleid", 6).a("position1", 1).b();
        SnoreHistoryActivity.INSTANCE.b(jVar.fragmentActivity, jVar.borderStartTime, jVar.borderEndTime, sleepDayBean.getCurDayStartTime(), sleepDayBean.getCurDayEndTime());
    }

    public static final void S(j jVar, SleepDayBean sleepDayBean, View view) {
        if (jVar.O()) {
            return;
        }
        Intent intent = new Intent(jVar.fragmentActivity, (Class<?>) SnoreBreatheActivity.class);
        intent.putExtra("startTime", sleepDayBean.getCurDayStartTime());
        intent.putExtra("endTime", sleepDayBean.getCurDayEndTime());
        jVar.fragmentActivity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W() {
        if (this.bottomSheetDialog2 == null) {
            View viewInflate = this.fragmentActivity.getLayoutInflater().inflate(R$layout.health_sleep_snore_risk_bubble_tips_dialog2, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R$id.tv_risk_level1);
            TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_risk_level2);
            TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_risk_level3);
            TextView textView4 = (TextView) viewInflate.findViewById(R$id.tv_risk_level4);
            quj qujVar = quj.a;
            String string = textView.getText().toString();
            int length = string.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) string.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            textView.setText(qujVar.a(string.subSequence(i, length + 1).toString(), "：", 14, R$style.health_font_bold_style));
            quj qujVar2 = quj.a;
            String string2 = textView2.getText().toString();
            int length2 = string2.length() - 1;
            int i2 = 0;
            boolean z3 = false;
            while (i2 <= length2) {
                boolean z4 = Intrinsics.compare((int) string2.charAt(!z3 ? i2 : length2), 32) <= 0;
                if (z3) {
                    if (!z4) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z4) {
                    i2++;
                } else {
                    z3 = true;
                }
            }
            textView2.setText(qujVar2.a(string2.subSequence(i2, length2 + 1).toString(), "：", 14, R$style.health_font_bold_style));
            quj qujVar3 = quj.a;
            String string3 = textView3.getText().toString();
            int length3 = string3.length() - 1;
            int i3 = 0;
            boolean z5 = false;
            while (i3 <= length3) {
                boolean z6 = Intrinsics.compare((int) string3.charAt(!z5 ? i3 : length3), 32) <= 0;
                if (z5) {
                    if (!z6) {
                        break;
                    } else {
                        length3--;
                    }
                } else if (z6) {
                    i3++;
                } else {
                    z5 = true;
                }
            }
            textView3.setText(qujVar3.a(string3.subSequence(i3, length3 + 1).toString(), "：", 14, R$style.health_font_bold_style));
            quj qujVar4 = quj.a;
            String string4 = textView4.getText().toString();
            int length4 = string4.length() - 1;
            int i4 = 0;
            boolean z7 = false;
            while (i4 <= length4) {
                boolean z8 = Intrinsics.compare((int) string4.charAt(!z7 ? i4 : length4), 32) <= 0;
                if (z7) {
                    if (!z8) {
                        break;
                    } else {
                        length4--;
                    }
                } else if (z8) {
                    i4++;
                } else {
                    z7 = true;
                }
            }
            textView4.setText(qujVar4.a(string4.subSequence(i4, length4 + 1).toString(), "：", 14, R$style.health_font_bold_style));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = new BaseCOUIBottomSheetDialog(this.fragmentActivity, com.support.panel.R$style.DefaultBottomSheetDialog);
            this.bottomSheetDialog2 = baseCOUIBottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setTitle(this.fragmentActivity.getString(R$string.health_sleep_snore_risk_bubble_tips));
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.bottomSheetDialog2;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
            baseCOUIBottomSheetDialog2.setContentView(viewInflate);
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = this.bottomSheetDialog2;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.show();
    }

    private final void X(SleepDayBean curSleepDayBean) {
        HealthBubbleView healthBubbleView = this.bubbleView;
        Intrinsics.checkNotNull(healthBubbleView);
        healthBubbleView.setVisibility(8);
        OsaResultBean osaResultBean = curSleepDayBean.getOsaResultBean();
        if (osaResultBean == null || osaResultBean.getOsaLevel() < 0 || hnh.m("health_sleep_share_preference").g("snore_risk_bubble_tips")) {
            return;
        }
        HealthBubbleView healthBubbleView2 = this.bubbleView;
        Intrinsics.checkNotNull(healthBubbleView2);
        healthBubbleView2.setVisibility(0);
    }

    public final boolean O() {
        return this.familyConfigBean != null;
    }

    public final void P() {
        if (O() || !this.isSupportSnore) {
            return;
        }
        ly8.o(new ci3() { // from class: com.oplus.aiunit.vision.eqj
            @Override // com.oplus.aiunit.vision.ci3
            public final void onResult(Object obj) {
                com.heytap.health.sleep.day.card.j.Q(this.a, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void T(long borderStartTime, long borderEndTime) {
        this.borderStartTime = borderStartTime;
        this.borderEndTime = borderEndTime;
    }

    public final void U(int type, TextView tvTime, TextView tvStatus, TextView tvTip1, TextView tvTip2) {
        String string;
        if (type != 0) {
            if (type != 1) {
                return;
            }
            BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = this.bottomSheetDialog;
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            baseCOUIBottomSheetDialog.setTitle(R$string.health_sleep_spo2_average_value);
            tvTime.setText(f09.a(this.spo2Str, 34.0f, 0, "%", 0));
            tvTip1.setText(R$string.health_sleep_spo2_average_value_suggest_v1);
            tvStatus.setVisibility(8);
            tvTip2.setVisibility(8);
            pqc.a().a("moduleid", 6).a("position1", 3).b();
            return;
        }
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.bottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
        baseCOUIBottomSheetDialog2.setTitle(R$string.health_sleep_snore_time);
        if (this.isOpenSnoring) {
            tvTime.setText(j55.e(this.snoreTime, 34.0f, 0, true, 0, true));
            int i = this.snoreTime;
            if (120 <= i && i < 240) {
                string = this.fragmentActivity.getString(R$string.health_sleep_rather_long);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (i >= 240) {
                string = this.fragmentActivity.getString(R$string.health_sleep_over_long);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else if (i > 0) {
                string = this.fragmentActivity.getString(R$string.health_sleep_normal);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = "";
            }
            if (TextUtils.isEmpty(string)) {
                tvStatus.setVisibility(8);
            } else {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String string2 = this.fragmentActivity.getString(R$string.health_sleep_analyze_tip2);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                tvStatus.setText(str);
            }
            tvTip1.setText(R$string.health_sleep_snore_time_desc);
            tvTip2.setVisibility(8);
        } else {
            tvTime.setTextSize(14.0f);
            tvTime.setText(R$string.health_sleep_no_open_record_tip1);
            tvStatus.setVisibility(8);
            tvTip1.setText(R$string.health_sleep_snore_time_desc);
            tvTip2.setVisibility(8);
        }
        pqc.a().a("moduleid", 6).a("position1", 2).b();
    }

    public final void V(int type) {
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog = this.bottomSheetDialog;
        if (baseCOUIBottomSheetDialog != null) {
            Intrinsics.checkNotNull(baseCOUIBottomSheetDialog);
            if (baseCOUIBottomSheetDialog.isShowing()) {
                BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog2 = this.bottomSheetDialog;
                Intrinsics.checkNotNull(baseCOUIBottomSheetDialog2);
                baseCOUIBottomSheetDialog2.dismiss();
            }
        }
        View viewInflate = this.fragmentActivity.getLayoutInflater().inflate(R$layout.health_sleep_day_analyze_dialog, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_time);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_status);
        TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_tip1);
        TextView textView4 = (TextView) viewInflate.findViewById(R$id.tv_tip2);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog3 = new BaseCOUIBottomSheetDialog(this.fragmentActivity, com.support.panel.R$style.DefaultBottomSheetDialog);
        this.bottomSheetDialog = baseCOUIBottomSheetDialog3;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog3);
        baseCOUIBottomSheetDialog3.setContentView(viewInflate);
        Intrinsics.checkNotNull(textView);
        Intrinsics.checkNotNull(textView2);
        Intrinsics.checkNotNull(textView3);
        Intrinsics.checkNotNull(textView4);
        U(type, textView, textView2, textView3, textView4);
        BaseCOUIBottomSheetDialog baseCOUIBottomSheetDialog4 = this.bottomSheetDialog;
        Intrinsics.checkNotNull(baseCOUIBottomSheetDialog4);
        baseCOUIBottomSheetDialog4.show();
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.health_sleep_day_snore_view;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void f(@Nullable Context context, @Nullable View itemView, @Nullable View cardView) {
        super.f(context, itemView, cardView);
        if (cardView != null) {
            rlo.d(getFragment(), cardView);
        }
    }

    @Override // com.oplus.aiunit.vision.ss8
    public void o(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        if (O()) {
            this.isSupportSnore = false;
        } else {
            this.isSupportSnore = new p76().o(DevicesAbilityEnum.SNORE);
        }
        View viewA = a(cardView, R$id.rootView);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.view.View");
        this.rootView = viewA;
        View viewA2 = a(cardView, R$id.lin_snore);
        Intrinsics.checkNotNull(viewA2, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.linSnore = (LinearLayout) viewA2;
        View viewA3 = a(cardView, R$id.rl_snore_risk);
        Intrinsics.checkNotNull(viewA3, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.rlSnoreRisk = (RelativeLayout) viewA3;
        View viewA4 = a(cardView, R$id.bottomPadding);
        Intrinsics.checkNotNull(viewA4, "null cannot be cast to non-null type android.view.View");
        this.vBottomPadding = viewA4;
        View viewA5 = a(cardView, R$id.tv_snore_risk_level);
        Intrinsics.checkNotNull(viewA5, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSnoreRiskLevel = (TextView) viewA5;
        View viewA6 = a(cardView, R$id.tv_snore_tip);
        Intrinsics.checkNotNull(viewA6, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSnoreTip = (TextView) viewA6;
        View viewA7 = a(cardView, R$id.tv_snore_time_value);
        Intrinsics.checkNotNull(viewA7, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSnoreTimeValue = (TextView) viewA7;
        View viewA8 = a(cardView, R$id.tv_snore_time_status);
        Intrinsics.checkNotNull(viewA8, "null cannot be cast to non-null type android.widget.TextView");
        this.tvSnoreTimeStatus = (TextView) viewA8;
        View viewA9 = a(cardView, R$id.tv_average_spo2_value);
        Intrinsics.checkNotNull(viewA9, "null cannot be cast to non-null type android.widget.TextView");
        this.tvAverageSpo2Value = (TextView) viewA9;
        View viewA10 = a(cardView, R$id.lin_alone_spo2);
        Intrinsics.checkNotNull(viewA10, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.linAloneSpo2 = (LinearLayout) viewA10;
        View viewA11 = a(cardView, R$id.rl_sleep_spo2);
        Intrinsics.checkNotNull(viewA11, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.rlSleepSpo2 = (RelativeLayout) viewA11;
        View viewA12 = a(cardView, R$id.tv_average_spo2_value2);
        Intrinsics.checkNotNull(viewA12, "null cannot be cast to non-null type android.widget.TextView");
        this.tvAverageSpo2Value2 = (TextView) viewA12;
        View viewA13 = a(cardView, R$id.bubble_view);
        Intrinsics.checkNotNull(viewA13, "null cannot be cast to non-null type com.heytap.health.healthbase.view.HealthBubbleView");
        this.bubbleView = (HealthBubbleView) viewA13;
        View viewA14 = a(cardView, R$id.rv_snore_time);
        Intrinsics.checkNotNull(viewA14, "null cannot be cast to non-null type android.view.View");
        View viewA15 = a(cardView, R$id.rv_average_spo2_value1);
        Intrinsics.checkNotNull(viewA15, "null cannot be cast to non-null type android.view.View");
        View viewA16 = a(cardView, R$id.rv_average_spo2_value2);
        Intrinsics.checkNotNull(viewA16, "null cannot be cast to non-null type android.view.View");
        viewA14.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zpj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.j.L(this.i, view);
            }
        });
        viewA15.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.aqj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.j.M(this.i, view);
            }
        });
        viewA16.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bqj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.sleep.day.card.j.N(this.i, view);
            }
        });
        View viewA17 = a(cardView, R$id.progress_bar_view);
        Intrinsics.checkNotNull(viewA17, "null cannot be cast to non-null type com.heytap.health.healthbase.view.HealthProgressBarView");
        HealthProgressBarView healthProgressBarView = (HealthProgressBarView) viewA17;
        this.healthProgressBarView = healthProgressBarView;
        Intrinsics.checkNotNull(healthProgressBarView);
        healthProgressBarView.setDrawCursor(true);
        HealthProgressBarView healthProgressBarView2 = this.healthProgressBarView;
        Intrinsics.checkNotNull(healthProgressBarView2);
        healthProgressBarView2.setIntervalPx(0);
        HealthProgressBarView healthProgressBarView3 = this.healthProgressBarView;
        Intrinsics.checkNotNull(healthProgressBarView3);
        healthProgressBarView3.setCursorColor(ContextCompat.getColor(this.fragmentActivity, R$color.lib_base_colorBlack));
        HealthProgressBarView healthProgressBarView4 = this.healthProgressBarView;
        Intrinsics.checkNotNull(healthProgressBarView4);
        healthProgressBarView4.setDescribeType(HealthProgressBarView.DescribeTextType.CENTER);
        HealthProgressBarView healthProgressBarView5 = this.healthProgressBarView;
        Intrinsics.checkNotNull(healthProgressBarView5);
        healthProgressBarView5.setCurSorType(HealthProgressBarView.CurSorType.CENTER);
        this.progressSegmentList.add(new b1f(0.0f, 10.0f, this.fragmentActivity.getColor(com.heytap.health.sleep.R$color.health_sleep_7366FF), this.fragmentActivity.getString(R$string.health_sleep_snore_level_normal), ""));
        this.progressSegmentList.add(new b1f(11.0f, 20.0f, this.fragmentActivity.getColor(com.heytap.health.sleep.R$color.health_sleep_FFAF52), this.fragmentActivity.getString(R$string.health_sleep_low_isk), ""));
        this.progressSegmentList.add(new b1f(21.0f, 30.0f, this.fragmentActivity.getColor(com.heytap.health.sleep.R$color.health_sleep_FF813A), this.fragmentActivity.getString(R$string.health_sleep_medium_misk), ""));
        this.progressSegmentList.add(new b1f(31.0f, 40.0f, this.fragmentActivity.getColor(com.heytap.health.sleep.R$color.health_sleep_FF542F), this.fragmentActivity.getString(R$string.health_sleep_high_misk), ""));
        HealthBubbleView healthBubbleView = this.bubbleView;
        Intrinsics.checkNotNull(healthBubbleView);
        healthBubbleView.setOnBubbleClickListener(new b());
        View viewA18 = a(cardView, R$id.iv_go);
        if (viewA18 != null) {
            viewA18.setVisibility(!O() ? 0 : 8);
        }
        View viewA19 = a(cardView, R$id.iv_spo2_go);
        if (viewA19 != null) {
            viewA19.setVisibility(O() ? 8 : 0);
        }
    }

    @Override // com.heytap.health.sleep.day.card.b
    public void w(@NotNull final SleepDayBean curSleepDayBean) {
        byte osaLevel;
        Intrinsics.checkNotNullParameter(curSleepDayBean, "curSleepDayBean");
        super.w(curSleepDayBean);
        OsaResultBean osaResultBean = curSleepDayBean.getOsaResultBean();
        LinearLayout linearLayout = this.linSnore;
        if (linearLayout == null) {
            return;
        }
        Intrinsics.checkNotNull(linearLayout);
        linearLayout.setVisibility(8);
        LinearLayout linearLayout2 = this.linAloneSpo2;
        Intrinsics.checkNotNull(linearLayout2);
        linearLayout2.setVisibility(8);
        if (osaResultBean != null) {
            if (osaResultBean.getOsaLevel() == -3) {
                D(false);
                A();
                return;
            } else if (osaResultBean.getFromType() == 1) {
                D(false);
                A();
                return;
            }
        }
        boolean z = !O() ? !(this.isSupportSnore || osaResultBean != null) : osaResultBean == null;
        boolean z2 = this.isSupportSnore;
        boolean z3 = osaResultBean != null;
        f2b.o("SnoreRiskCard", "refreshView isSupportSnore:" + z2 + " ,:" + z3 + " ,date:" + curSleepDayBean.getTimestamp());
        if (z) {
            D(true);
            A();
            LinearLayout linearLayout3 = this.linSnore;
            Intrinsics.checkNotNull(linearLayout3);
            linearLayout3.setVisibility(0);
            if (this.isSupportSnore) {
                LinearLayout linearLayout4 = this.linSnore;
                Intrinsics.checkNotNull(linearLayout4);
                linearLayout4.setBackgroundResource(R$drawable.health_sleep_bg_round_snore_risk_top);
                View view = this.vBottomPadding;
                Intrinsics.checkNotNull(view);
                view.setVisibility(8);
                HealthBubbleView healthBubbleView = this.bubbleView;
                Intrinsics.checkNotNull(healthBubbleView);
                healthBubbleView.setVisibility(8);
            } else {
                LinearLayout linearLayout5 = this.linSnore;
                Intrinsics.checkNotNull(linearLayout5);
                linearLayout5.setBackgroundResource(R$drawable.health_sleep_bg_round_snore_risk);
                View view2 = this.vBottomPadding;
                Intrinsics.checkNotNull(view2);
                view2.setVisibility(0);
                X(curSleepDayBean);
            }
        } else {
            LinearLayout linearLayout6 = this.linSnore;
            Intrinsics.checkNotNull(linearLayout6);
            linearLayout6.setVisibility(8);
            if (curSleepDayBean.hasBloodOxData()) {
                LinearLayout linearLayout7 = this.linAloneSpo2;
                Intrinsics.checkNotNull(linearLayout7);
                linearLayout7.setVisibility(0);
                D(true);
            } else {
                D(false);
            }
            A();
        }
        this.snoreTime = 0;
        this.isOpenSnoring = false;
        if (osaResultBean != null) {
            osaLevel = osaResultBean.getOsaLevel();
            if (osaResultBean.getSnoreResultBean() != null) {
                this.snoreTime = (osaResultBean.getSnoreResultBean().getSnoreSumTimeMs() / 1000) / 60;
            }
            this.isOpenSnoring = bwa.b(osaResultBean.getRecordTimeInterval(), 1);
        } else {
            osaLevel = -100;
        }
        HealthProgressBarView healthProgressBarView = this.healthProgressBarView;
        Intrinsics.checkNotNull(healthProgressBarView);
        healthProgressBarView.setVisibility(0);
        TextView textView = this.tvSnoreTip;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(8);
        if (osaLevel == 0) {
            HealthProgressBarView healthProgressBarView2 = this.healthProgressBarView;
            Intrinsics.checkNotNull(healthProgressBarView2);
            healthProgressBarView2.setData(this.progressSegmentList, 5.0f);
            TextView textView2 = this.tvSnoreRiskLevel;
            Intrinsics.checkNotNull(textView2);
            textView2.setText(R$string.health_sleep_snore_level_normal);
        } else if (osaLevel == 1) {
            HealthProgressBarView healthProgressBarView3 = this.healthProgressBarView;
            Intrinsics.checkNotNull(healthProgressBarView3);
            healthProgressBarView3.setData(this.progressSegmentList, 15.0f);
            TextView textView3 = this.tvSnoreRiskLevel;
            Intrinsics.checkNotNull(textView3);
            textView3.setText(R$string.health_sleep_low_isk);
        } else if (osaLevel == 2) {
            HealthProgressBarView healthProgressBarView4 = this.healthProgressBarView;
            Intrinsics.checkNotNull(healthProgressBarView4);
            healthProgressBarView4.setData(this.progressSegmentList, 25.0f);
            TextView textView4 = this.tvSnoreRiskLevel;
            Intrinsics.checkNotNull(textView4);
            textView4.setText(R$string.health_sleep_medium_misk);
        } else if (osaLevel == 3) {
            HealthProgressBarView healthProgressBarView5 = this.healthProgressBarView;
            Intrinsics.checkNotNull(healthProgressBarView5);
            healthProgressBarView5.setData(this.progressSegmentList, 35.0f);
            TextView textView5 = this.tvSnoreRiskLevel;
            Intrinsics.checkNotNull(textView5);
            textView5.setText(R$string.health_sleep_high_misk);
        } else {
            TextView textView6 = this.tvSnoreRiskLevel;
            Intrinsics.checkNotNull(textView6);
            textView6.setText(R$string.health_sleep_no_assessment);
            TextView textView7 = this.tvSnoreRiskLevel;
            Intrinsics.checkNotNull(textView7);
            textView7.setTextColor(this.fragmentActivity.getColor(com.heytap.health.ui.R$color.black_85alpha));
            HealthProgressBarView healthProgressBarView6 = this.healthProgressBarView;
            Intrinsics.checkNotNull(healthProgressBarView6);
            healthProgressBarView6.setVisibility(8);
            if (osaLevel == -1 && this.isSupportSnore) {
                P();
            }
        }
        TextView textView8 = this.tvSnoreTimeStatus;
        Intrinsics.checkNotNull(textView8);
        textView8.setVisibility(0);
        int i = this.snoreTime;
        if (120 <= i && i < 240) {
            TextView textView9 = this.tvSnoreTimeStatus;
            Intrinsics.checkNotNull(textView9);
            textView9.setText(R$string.health_sleep_rather_long);
            TextView textView10 = this.tvSnoreTimeStatus;
            Intrinsics.checkNotNull(textView10);
            textView10.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
        } else if (i >= 240) {
            TextView textView11 = this.tvSnoreTimeStatus;
            Intrinsics.checkNotNull(textView11);
            textView11.setText(R$string.health_sleep_over_long);
            TextView textView12 = this.tvSnoreTimeStatus;
            Intrinsics.checkNotNull(textView12);
            textView12.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_slight);
        } else if (i > 0) {
            TextView textView13 = this.tvSnoreTimeStatus;
            Intrinsics.checkNotNull(textView13);
            textView13.setText(R$string.health_sleep_normal);
            TextView textView14 = this.tvSnoreTimeStatus;
            Intrinsics.checkNotNull(textView14);
            textView14.setBackgroundResource(R$drawable.health_sleep_bg_sleep_label_normal);
        } else {
            TextView textView15 = this.tvSnoreTimeStatus;
            Intrinsics.checkNotNull(textView15);
            textView15.setVisibility(8);
        }
        if (this.isOpenSnoring) {
            TextView textView16 = this.tvSnoreTimeValue;
            Intrinsics.checkNotNull(textView16);
            textView16.setText(j55.c(this.snoreTime, true));
        } else {
            TextView textView17 = this.tvSnoreTimeValue;
            Intrinsics.checkNotNull(textView17);
            textView17.setText(R$string.health_sleep_no_open_record_tip);
        }
        this.spo2Str = curSleepDayBean.getShowAverageBlood() > 0 ? c3d.f(curSleepDayBean.getShowAverageBlood()) : "-- %";
        TextView textView18 = this.tvAverageSpo2Value;
        Intrinsics.checkNotNull(textView18);
        textView18.setText(this.spo2Str);
        TextView textView19 = this.tvAverageSpo2Value2;
        Intrinsics.checkNotNull(textView19);
        textView19.setText(this.spo2Str);
        RelativeLayout relativeLayout = this.rlSnoreRisk;
        Intrinsics.checkNotNull(relativeLayout);
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cqj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                com.heytap.health.sleep.day.card.j.R(this.i, curSleepDayBean, view3);
            }
        });
        RelativeLayout relativeLayout2 = this.rlSleepSpo2;
        Intrinsics.checkNotNull(relativeLayout2);
        relativeLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.dqj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                com.heytap.health.sleep.day.card.j.S(this.i, curSleepDayBean, view3);
            }
        });
    }
}
