package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.PhysicalFitness;
import com.heytap.databaseengine.model.SportMetaData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.sport.view.SportLevelProgressBar;
import com.heytap.sports.R$color;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.record.details.cards.CardioCapacityCard;
import com.heytap.sports.record.details.vm.SportRecordViewModel;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.vision.cy2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.i55;
import com.oplus.aiunit.vision.m68;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oth;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 N2\u00020\u0001:\u0001OB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0016\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0019\u0010#\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0018H\u0002¢\u0006\u0004\b%\u0010\u001aJ\u0019\u0010(\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0018H\u0002¢\u0006\u0004\b*\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010\u0019R\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010L\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010?R\u0016\u0010M\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010?¨\u0006P"}, d2 = {"Lcom/heytap/sports/record/details/cards/CardioCapacityCard;", "Lcom/heytap/sports/record/details/cards/e0;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", "Lcom/oplus/aiunit/vision/m68;", "fragmentScroll", "<init>", "(Lcom/heytap/databaseengine/model/OneTimeSport;Lcom/oplus/aiunit/vision/m68;)V", "", "value", "Landroid/text/SpannableString;", "sp", "", UserInfo.SEX_OTHER, "(Ljava/lang/String;Landroid/text/SpannableString;)V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "I", "()Z", "state", "N", "(I)V", "Q", "()V", "P", "Lcom/heytap/databaseengine/model/UserInfo;", "info", "J", "(Lcom/heytap/databaseengine/model/UserInfo;)V", "L", "Lcom/heytap/databaseengine/model/PhysicalFitness;", "result", "K", "(Lcom/heytap/databaseengine/model/PhysicalFitness;)V", "H", "t", "Lcom/heytap/databaseengine/model/OneTimeSport;", "u", "Lcom/oplus/aiunit/vision/m68;", "v", "Landroid/view/View;", "mFailureLayout", "w", "mResultLayout", "Landroid/widget/TextView;", "x", "Landroid/widget/TextView;", "mCardioCapacityLevelExplainTV", "y", "mOxygenUptakeMaxTV", "Lcom/heytap/health/sport/view/SportLevelProgressBar;", "z", "Lcom/heytap/health/sport/view/SportLevelProgressBar;", "mOxygenUptakeMaxPG", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Z", "mIsMale", "B", "mAge", "", "C", UserInfo.SEX_FEMALE, "mOxygenUptakeMax", "Lcom/heytap/sports/record/details/vm/SportRecordViewModel;", "D", "Lcom/heytap/sports/record/details/vm/SportRecordViewModel;", "sportRecordViewModel", ExifInterface.LONGITUDE_EAST, "mUseGomore", "hasGomoreData", "G", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class CardioCapacityCard extends e0 {
    public static final int H = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public boolean mIsMale;

    /* renamed from: B, reason: from kotlin metadata */
    public int mAge;

    /* renamed from: C, reason: from kotlin metadata */
    public float mOxygenUptakeMax;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public SportRecordViewModel sportRecordViewModel;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean mUseGomore;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean hasGomoreData;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final OneTimeSport oneTimeSport;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final m68 fragmentScroll;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public View mFailureLayout;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public View mResultLayout;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public TextView mCardioCapacityLevelExplainTV;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public TextView mOxygenUptakeMaxTV;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public SportLevelProgressBar mOxygenUptakeMaxPG;

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/sports/record/details/cards/CardioCapacityCard$b", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", "Landroid/text/TextPaint;", "ds", "updateDrawState", "(Landroid/text/TextPaint;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends ClickableSpan {
        public final /* synthetic */ View b;

        public b(View view) {
            this.b = view;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            CardioCapacityCard.this.fragmentScroll.a();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            Intrinsics.checkNotNullParameter(ds, "ds");
            super.updateDrawState(ds);
            ds.setColor(this.b.getContext().getColor(R$color.sports_FF266BF5));
            ds.setUnderlineText(false);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public CardioCapacityCard(@NotNull OneTimeSport oneTimeSport, @NotNull m68 fragmentScroll) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        Intrinsics.checkNotNullParameter(fragmentScroll, "fragmentScroll");
        this.oneTimeSport = oneTimeSport;
        this.fragmentScroll = fragmentScroll;
        this.mUseGomore = Intrinsics.areEqual("WATCH2", oneTimeSport.getDeviceType());
    }

    public static final Unit M(CardioCapacityCard cardioCapacityCard, UserInfo userInfo) {
        cardioCapacityCard.J(userInfo);
        return Unit.INSTANCE;
    }

    private final void O(String value, SpannableString sp) {
        String string = sp.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, value, 0, false, 6, (Object) null);
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) string, value, 0, false, 6, (Object) null) + value.length();
        sp.setSpan(new RelativeSizeSpan(1.7142857f), iIndexOf$default, iIndexOf$default2, 17);
        sp.setSpan(new TypefaceSpan(SysFontMode.SYS_OPPO_SANS_MEDIUM), iIndexOf$default, iIndexOf$default2, 17);
        sp.setSpan(new StyleSpan(1), iIndexOf$default, iIndexOf$default2, 17);
    }

    public final boolean H() {
        if (!hnh.m("sport_debug_mode_sp").g("sport_debug_isOpen")) {
            return false;
        }
        float fK = hnh.m("sport_debug_mode_sp").k("sport_debug_vo2", 1.0f);
        this.mOxygenUptakeMax = fK;
        if (fK <= 0.0f) {
            N(1);
            return true;
        }
        Q();
        N(2);
        return true;
    }

    public final boolean I() {
        if (this.oneTimeSport.getDeviceType() == null) {
            f2b.o("CardioCapacityCard", "oneTimeSport or DeviceType null");
            return false;
        }
        if (CollectionsKt.mutableListOf("Phone", "mobile", "").contains(this.oneTimeSport.getDeviceType())) {
            return false;
        }
        if (Intrinsics.areEqual("WATCH2", this.oneTimeSport.getDeviceType())) {
            return true;
        }
        L();
        return true;
    }

    public final void J(UserInfo info) {
        SportLevelProgressBar sportLevelProgressBar;
        if (info == null) {
            f2b.c("CardioCapacityCard", "userInfo == null");
            N(1);
            return;
        }
        String birthday = info.getBirthday();
        if (birthday == null || birthday.length() == 0) {
            birthday = UserInfo.BIRTHDAY_DEFAULT;
        }
        this.mAge = (int) ((this.oneTimeSport.getStartTimestamp() - i55.h(birthday, "yyyy-MM-dd")) / 31536000000L);
        boolean zAreEqual = Intrinsics.areEqual("M", info.getSex());
        this.mIsMale = zAreEqual;
        List<Float> list = CollectionsKt.toList(cy2.a.f(zAreEqual, this.mAge));
        View view = this.mFailureLayout;
        if (view != null && (sportLevelProgressBar = (SportLevelProgressBar) view.findViewById(R$id.no_data_chart_progress)) != null) {
            if (ml0.o(sportLevelProgressBar.getContext())) {
                sportLevelProgressBar.s(1308622847, false);
                sportLevelProgressBar.o(-1, false);
            } else {
                sportLevelProgressBar.s(1291845632, false);
                sportLevelProgressBar.o(ViewCompat.MEASURED_STATE_MASK, false);
            }
            sportLevelProgressBar.q(C.SANS_SERIF_NAME, null);
            sportLevelProgressBar.t(oth.a(sportLevelProgressBar.getContext(), 8.0f), false);
            SportLevelProgressBar.h(sportLevelProgressBar, false, false, 2, null);
            sportLevelProgressBar.r(list, true);
        }
        SportLevelProgressBar sportLevelProgressBar2 = this.mOxygenUptakeMaxPG;
        if (sportLevelProgressBar2 != null) {
            sportLevelProgressBar2.r(list, true);
        }
        if (H()) {
            return;
        }
        if (!this.mUseGomore) {
            if (this.mOxygenUptakeMax <= 0.0f) {
                N(1);
                return;
            } else {
                N(2);
                Q();
                return;
            }
        }
        SportRecordViewModel sportRecordViewModel = this.sportRecordViewModel;
        if (sportRecordViewModel != null) {
            Object mContext = getMContext();
            Intrinsics.checkNotNull(mContext, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            MutableLiveData<PhysicalFitness> mutableLiveDataR = sportRecordViewModel.R((LifecycleOwner) mContext, this.oneTimeSport.getClientDataId());
            if (mutableLiveDataR != null) {
                Object mContext2 = getMContext();
                Intrinsics.checkNotNull(mContext2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                mutableLiveDataR.observe((LifecycleOwner) mContext2, new c(new CardioCapacityCard$onUserInfo$2(this)));
            }
        }
    }

    public final void K(PhysicalFitness result) {
        if (result != null && result.getWorkoutStatus() == 1 && result.getVo2Max() > 0.0f) {
            this.hasGomoreData = true;
            this.mOxygenUptakeMax = result.getVo2Max();
            N(2);
            Q();
            return;
        }
        if (!L() || this.mOxygenUptakeMax <= 0.0f) {
            return;
        }
        N(2);
        Q();
    }

    public final boolean L() {
        try {
            SportMetaData sportMetaData = (SportMetaData) GsonUtil.a(this.oneTimeSport.getMetaData(), SportMetaData.class);
            if ((sportMetaData != null ? sportMetaData.getVo2MaxExtra() : null) != null) {
                this.mOxygenUptakeMax = sportMetaData.getVo2MaxExtra().getVo2max();
                return true;
            }
            N(1);
            return false;
        } catch (Exception e) {
            f2b.o("CardioCapacityCard", "parse vo2max exception");
            f2b.c("CardioCapacityCard", "parse vo2max exception：" + e.getMessage());
            return false;
        }
    }

    public final void N(int state) {
        View view = this.mFailureLayout;
        if (view != null) {
            view.setVisibility(state == 1 ? 0 : 8);
        }
        View view2 = this.mResultLayout;
        if (view2 != null) {
            view2.setVisibility(state == 2 ? 0 : 8);
        }
    }

    public final void P() {
        cy2 cy2Var = cy2.a;
        int iFirst = ArraysKt.first(cy2Var.e());
        int iFirst2 = ArraysKt.first(cy2Var.d());
        List<Float> listF = cy2Var.f(this.mIsMale, this.mAge);
        int size = listF.size() - 2;
        while (true) {
            if (size <= 0) {
                break;
            }
            if (this.mOxygenUptakeMax > listF.get(size).floatValue()) {
                cy2 cy2Var2 = cy2.a;
                iFirst2 = cy2Var2.d()[size];
                iFirst = cy2Var2.e()[size];
                break;
            }
            size--;
        }
        TextView textView = this.mCardioCapacityLevelExplainTV;
        if (textView != null) {
            textView.setText(iFirst2);
        }
        TextView textView2 = this.mOxygenUptakeMaxTV;
        if (textView2 != null) {
            String string = new BigDecimal(String.valueOf(this.mOxygenUptakeMax)).setScale(1, RoundingMode.DOWN).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String string2 = textView2.getContext().getString(iFirst);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string3 = textView2.getContext().getString(R$string.sports_health_record_vo2max_level_value_format);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String str = String.format(string3, Arrays.copyOf(new Object[]{string2, string}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            SpannableString spannableString = new SpannableString(str);
            O(string2, spannableString);
            textView2.setText(spannableString);
        }
    }

    public final void Q() {
        P();
        SportLevelProgressBar sportLevelProgressBar = this.mOxygenUptakeMaxPG;
        if (sportLevelProgressBar != null) {
            sportLevelProgressBar.p(this.mOxygenUptakeMax, true);
        }
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public int e() {
        return R$layout.sports_activity_record_details_cardio_capacity_card;
    }

    @Override // com.heytap.sports.record.details.cards.e0, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        super.k(context, cardView);
        if (!I()) {
            if (cardView != null) {
                cardView.setVisibility(8);
            }
            l(false);
            return;
        }
        if (cardView != null) {
            this.mFailureLayout = cardView.findViewById(R$id.ll_loaded_data_failure);
            this.mResultLayout = cardView.findViewById(R$id.ll_loaded_data);
            this.mCardioCapacityLevelExplainTV = (TextView) cardView.findViewById(R$id.tv_cardio_capacity_level_explain);
            this.mOxygenUptakeMaxTV = (TextView) cardView.findViewById(R$id.tv_cardio_capacity_level);
            SportLevelProgressBar sportLevelProgressBar = (SportLevelProgressBar) cardView.findViewById(R$id.chart_progress);
            if (sportLevelProgressBar != null) {
                if (ml0.o(context)) {
                    sportLevelProgressBar.s(1308622847, false);
                    sportLevelProgressBar.o(-1, false);
                } else {
                    sportLevelProgressBar.s(1291845632, false);
                    sportLevelProgressBar.o(ViewCompat.MEASURED_STATE_MASK, false);
                }
                sportLevelProgressBar.q(C.SANS_SERIF_NAME, null);
                sportLevelProgressBar.t(oth.a(context, 8.0f), false);
            } else {
                sportLevelProgressBar = null;
            }
            this.mOxygenUptakeMaxPG = sportLevelProgressBar;
            String string = cardView.getContext().getString(R$string.sports_cardio_capacity_invalid_click);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string2 = cardView.getContext().getString(R$string.sports_vo2max_nodata_hint);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str = String.format(string2, Arrays.copyOf(new Object[]{string}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, string, 0, false, 6, (Object) null);
            int length = string.length() + iIndexOf$default;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) str);
            spannableStringBuilder.setSpan(new b(cardView), iIndexOf$default, length, 34);
            TextView textView = (TextView) cardView.findViewById(R$id.tv_cardio_capacity_no_level_explain);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(spannableStringBuilder);
        }
        N(1);
        FragmentActivity fragmentActivity = (FragmentActivity) getMContext();
        if (fragmentActivity != null) {
            SportRecordViewModel sportRecordViewModel = (SportRecordViewModel) new ViewModelProvider(fragmentActivity).get(SportRecordViewModel.class);
            this.sportRecordViewModel = sportRecordViewModel;
            sportRecordViewModel.Q().observe(fragmentActivity, new c(new Function1() { // from class: com.oplus.aiunit.vision.zx2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return CardioCapacityCard.M(this.i, (UserInfo) obj);
                }
            }));
        }
        SportLevelProgressBar sportLevelProgressBar2 = this.mOxygenUptakeMaxPG;
        if (sportLevelProgressBar2 != null) {
            sportLevelProgressBar2.p(this.mOxygenUptakeMax, false);
        }
    }
}
