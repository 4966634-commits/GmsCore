package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.a;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailBaseFrag;
import java.io.Serializable;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0002\f\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/pda;", "", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "", "isFromFamily", "Ljava/time/LocalDate;", "c", "(Landroidx/fragment/app/Fragment;Z)Ljava/time/LocalDate;", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroidx/fragment/app/Fragment;)Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "mode", "", "b", "(Landroidx/fragment/app/Fragment;ZLcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;)J", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class pda {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0004J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0004¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/pda$b;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "b", "", "toString", "()Ljava/lang/String;", "hashCode", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "getStep", "step", "getGoal", "goal", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.pda$b, reason: from toString */
    public static final /* data */ class StepAndGoal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int step;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int goal;

        /* renamed from: a, reason: from getter */
        public final int getStep() {
            return this.step;
        }

        /* renamed from: b, reason: from getter */
        public final int getGoal() {
            return this.goal;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StepAndGoal)) {
                return false;
            }
            StepAndGoal stepAndGoal = (StepAndGoal) other;
            return this.step == stepAndGoal.step && this.goal == stepAndGoal.goal;
        }

        public int hashCode() {
            return (Integer.hashCode(this.step) * 31) + Integer.hashCode(this.goal);
        }

        @NotNull
        public String toString() {
            return "StepAndGoal(step=" + this.step + ", goal=" + this.goal + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BaseItemView.CARD_MODE.values().length];
            try {
                iArr[BaseItemView.CARD_MODE.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BaseItemView.CARD_MODE.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BaseItemView.CARD_MODE.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Nullable
    public final FamilyMoreDataDetailConfigBean a(@NotNull Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Bundle arguments = fragment.getArguments();
        return (FamilyMoreDataDetailConfigBean) (arguments != null ? arguments.getSerializable("ARGUMENT_MORE_DATA_DETAIL") : null);
    }

    public final long b(@NotNull Fragment fragment, boolean isFromFamily, @NotNull BaseItemView.CARD_MODE mode) {
        long jM;
        Intent intent;
        String stringExtra;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mode, "mode");
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBeanA = a(fragment);
        LocalDate localDateC = c(fragment, isFromFamily);
        f2b.o("StepDetailIntentHandler", "parseJumpTime isFromFamily:" + isFromFamily + ", jumpDate:" + localDateC);
        int i = c.$EnumSwitchMapping$0[mode.ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (!isFromFamily) {
                    LocalDate localDateMinusDays = localDateC.minusDays(30L);
                    Intrinsics.checkNotNullExpressionValue(localDateMinusDays, "minusDays(...)");
                    return com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(localDateMinusDays);
                }
                Intrinsics.checkNotNull(familyMoreDataDetailConfigBeanA);
                LocalDate localDateMinusDays2 = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(familyMoreDataDetailConfigBeanA.getDayTime()).minusDays(30L);
                Intrinsics.checkNotNullExpressionValue(localDateMinusDays2, "minusDays(...)");
                return com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(localDateMinusDays2);
            }
            if (i != 3) {
                return System.currentTimeMillis();
            }
            if (!isFromFamily) {
                LocalDate localDateMinusMonths = localDateC.withDayOfMonth(1).minusMonths(11L);
                Intrinsics.checkNotNullExpressionValue(localDateMinusMonths, "minusMonths(...)");
                return com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(localDateMinusMonths);
            }
            Intrinsics.checkNotNull(familyMoreDataDetailConfigBeanA);
            LocalDate localDateMinusMonths2 = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(familyMoreDataDetailConfigBeanA.getDayTime()).withDayOfMonth(1).minusMonths(11L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusMonths2, "minusMonths(...)");
            return com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(localDateMinusMonths2);
        }
        FragmentActivity activity = fragment.getActivity();
        int i2 = (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("jump_week_ago")) == null) ? -1 : Integer.parseInt(stringExtra);
        if (isFromFamily) {
            Intrinsics.checkNotNull(familyMoreDataDetailConfigBeanA);
            jM = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.e(com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(familyMoreDataDetailConfigBeanA.getDayTime()), i2));
        } else if (i2 != -1) {
            LocalDate localDateMinusDays3 = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(StepDetailBaseFrag.INSTANCE.a()).minusDays(6L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays3, "minusDays(...)");
            jM = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(localDateMinusDays3);
        } else {
            LocalDate localDateMinusDays4 = localDateC.minusDays(6L);
            Intrinsics.checkNotNullExpressionValue(localDateMinusDays4, "minusDays(...)");
            jM = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.m(localDateMinusDays4);
        }
        f2b.o("StepDetailIntentHandler", "parseJumpTime weekAgo:" + i2 + ", jumpTime:" + com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(jM));
        return jM;
    }

    @NotNull
    public final LocalDate c(@NotNull Fragment fragment, boolean isFromFamily) {
        Intent intent;
        Intent intent2;
        Intent intent3;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (isFromFamily) {
            a.Companion companion = com.heytap.health.step.detail.ui.stephistory2.datamanager.a.INSTANCE;
            FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBeanA = a(fragment);
            Intrinsics.checkNotNull(familyMoreDataDetailConfigBeanA);
            LocalDate localDateJ = companion.j(familyMoreDataDetailConfigBeanA.getDayTime());
            f2b.o("StepDetailIntentHandler", "parseOuterJumpDate jumpDate:" + localDateJ);
            return localDateJ;
        }
        FragmentActivity activity = fragment.getActivity();
        LocalDate localDateJ2 = null;
        Serializable serializableExtra = (activity == null || (intent3 = activity.getIntent()) == null) ? null : intent3.getSerializableExtra("jump_date");
        if (serializableExtra == null) {
            FragmentActivity activity2 = fragment.getActivity();
            String stringExtra = (activity2 == null || (intent2 = activity2.getIntent()) == null) ? null : intent2.getStringExtra("jump_time");
            f2b.o("StepDetailIntentHandler", "parseOuterJumpDate parse str:" + stringExtra);
            if (stringExtra == null || stringExtra.length() == 0) {
                f2b.o("StepDetailIntentHandler", "parseOuterJumpDate parse Long:" + stringExtra);
                FragmentActivity activity3 = fragment.getActivity();
                if (activity3 != null && (intent = activity3.getIntent()) != null) {
                    localDateJ2 = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(intent.getLongExtra("jump_time", System.currentTimeMillis()));
                }
                f2b.o("StepDetailIntentHandler", "parseOuterJumpDate long:" + localDateJ2);
                serializableExtra = localDateJ2;
            } else {
                try {
                    serializableExtra = com.heytap.health.step.detail.ui.stephistory2.datamanager.b.j(Long.parseLong(stringExtra));
                } catch (Exception e) {
                    f2b.g("StepDetailIntentHandler", "parseOuterJumpDate error:" + e.getMessage());
                }
            }
        }
        LocalDate localDate = (LocalDate) serializableExtra;
        if (localDate != null) {
            return localDate;
        }
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        return localDateNow;
    }
}
