package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import android.animation.LayoutTransition;
import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.picker.COUITimeLimitPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.preference.COUIInputPreference;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.coui.appcompat.rotateview.COUIRotateView;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseViewSizeControl;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$menu;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepRestEditFragInner;
import com.heytap.health.settings.watch.widget.WeekPicker;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.heytap.wsport.data.SleepSettingBean;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.pcj;
import com.oplus.aiunit.vision.w0h;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0013\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ]\u0010\u0019\u001a\u00020\f*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u00122\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00142\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\f0\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u0012*\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\f*\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001b\u0010,\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u0010058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepRestEditFragInner;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepAllRestViewModel;", "Lcom/heytap/health/base/base/BaseViewSizeControl;", "Lcom/heytap/sporthealth/blib/helper/PrefDsl;", "Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;", "sleepRest", "<init>", "(Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;)V", "", "B1", "()Z", "", "z1", "()V", "Lcom/coui/appcompat/preference/COUIPreferenceCategory;", "", DBHealthReviewPlan.TITLE, "Lkotlin/Pair;", "timePair", "Lkotlin/Function1;", "", "onShowSelectedTime", "Lkotlin/Function2;", "onTimeChange", "C1", "(Lcom/coui/appcompat/preference/COUIPreferenceCategory;ILkotlin/Pair;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "O2", "(I)Lkotlin/Pair;", "Landroidx/preference/PreferenceScreen;", "w0", "(Landroidx/preference/PreferenceScreen;)V", "s0", "()Ljava/lang/Integer;", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "q", "Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;", "r", "Lkotlin/Lazy;", "A1", "()Lcom/heytap/wsport/data/SleepSettingBean$SleepRest;", "sleepRestData", CmcdData.STREAMING_FORMAT_SS, "Ljava/lang/String;", "restName", "t", "I", "bedTime", "u", "wakeUpTime", "Landroidx/lifecycle/MutableLiveData;", "v", "Landroidx/lifecycle/MutableLiveData;", "userDefinedDate", "w", "Z", "excludeHoliday", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepRestEditFrag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepRestEditFrag.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepRestEditFragInner\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,228:1\n200#2:229\n58#3,23:230\n93#3,3:253\n256#4,2:256\n256#4,2:258\n*S KotlinDebug\n*F\n+ 1 SleepRestEditFrag.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepRestEditFragInner\n*L\n185#1:229\n80#1:230,23\n80#1:253,3\n159#1:256,2\n165#1:258,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepRestEditFragInner extends BasicPreferenceFragment<SleepAllRestViewModel> implements BaseViewSizeControl, PrefDsl {

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public final SleepSettingBean.SleepRest sleepRest;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy sleepRestData;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public String restName;

    /* renamed from: t, reason: from kotlin metadata */
    public int bedTime;

    /* renamed from: u, reason: from kotlin metadata */
    public int wakeUpTime;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public MutableLiveData<Integer> userDefinedDate;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean excludeHoliday;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0012¸\u0006\u0011"}, d2 = {"androidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", CmcdData.STREAMING_FORMAT_SS, "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", TtmlNode.START, DataCollection.COUNT, TtmlNode.ANNOTATION_POSITION_AFTER, "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", TtmlNode.ANNOTATION_POSITION_BEFORE, "onTextChanged", "androidx/core/widget/TextViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1", "core-ktx_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 SleepRestEditFrag.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepRestEditFragInner\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$2\n*L\n1#1,97:1\n81#2,2:98\n71#3:100\n77#4:101\n*E\n"})
    public static final class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable s) {
            SleepRestEditFragInner.this.restName = String.valueOf(s);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepRestEditFragInner$onOptionsItemSelected$1", f = "SleepRestEditFrag.kt", i = {0, 1, 1}, l = {204, 214}, m = "invokeSuspend", n = {"isCreate", "toEdit", "isCreate"}, s = {"Z$0", "L$0", "Z$0"})
    @SourceDebugExtension({"SMAP\nSleepRestEditFrag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepRestEditFrag.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepRestEditFragInner$onOptionsItemSelected$1\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,228:1\n200#2:229\n*S KotlinDebug\n*F\n+ 1 SleepRestEditFrag.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepRestEditFragInner$onOptionsItemSelected$1\n*L\n222#1:229\n*E\n"})
    /* renamed from: com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepRestEditFragInner$onOptionsItemSelected$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        boolean Z$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SleepRestEditFragInner.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x00ad, code lost:
        
            if (r9 == r0) goto L18;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0117  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            SleepSettingBean.SleepRest sleepRest;
            boolean zBooleanValue;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zB1 = SleepRestEditFragInner.this.B1();
                if (zB1) {
                    SleepRestEditFragInner.this.A1().setName(SleepRestEditFragInner.this.restName);
                    SleepRestEditFragInner.this.A1().setBedTime(SleepRestEditFragInner.this.bedTime);
                    SleepRestEditFragInner.this.A1().setWakeUpTime(SleepRestEditFragInner.this.wakeUpTime);
                    SleepSettingBean.SleepRest sleepRestA1 = SleepRestEditFragInner.this.A1();
                    T value = SleepRestEditFragInner.this.userDefinedDate.getValue();
                    Intrinsics.checkNotNull(value);
                    sleepRestA1.setUserDefinedDate(((Number) value).intValue());
                    SleepRestEditFragInner.this.A1().setExcludeHoliday(SleepRestEditFragInner.this.excludeHoliday ? 1 : 0);
                    SleepRestEditFragInner.this.A1().setCreateTime(System.currentTimeMillis() / 1000);
                    SleepAllRestViewModel sleepAllRestViewModelQ0 = SleepRestEditFragInner.this.q0();
                    SleepSettingBean.SleepRest sleepRestA12 = SleepRestEditFragInner.this.A1();
                    this.Z$0 = zB1;
                    this.label = 1;
                    obj = sleepAllRestViewModelQ0.L0(sleepRestA12, this);
                } else {
                    SleepSettingBean.SleepRest sleepRest2 = new SleepSettingBean.SleepRest();
                    SleepRestEditFragInner sleepRestEditFragInner = SleepRestEditFragInner.this;
                    sleepRest2.setCreateTime(sleepRestEditFragInner.A1().getCreateTime());
                    sleepRest2.setName(sleepRestEditFragInner.restName);
                    sleepRest2.setBedTime(sleepRestEditFragInner.bedTime);
                    sleepRest2.setWakeUpTime(sleepRestEditFragInner.wakeUpTime);
                    T value2 = sleepRestEditFragInner.userDefinedDate.getValue();
                    Intrinsics.checkNotNull(value2);
                    sleepRest2.setUserDefinedDate(((Number) value2).intValue());
                    sleepRest2.setExcludeHoliday(sleepRestEditFragInner.excludeHoliday ? 1 : 0);
                    SleepAllRestViewModel sleepAllRestViewModelQ02 = SleepRestEditFragInner.this.q0();
                    this.L$0 = sleepRest2;
                    this.Z$0 = zB1;
                    this.label = 2;
                    obj = sleepAllRestViewModelQ02.O0(sleepRest2, this);
                    if (obj != coroutine_suspended) {
                        sleepRest = sleepRest2;
                        zBooleanValue = ((Boolean) obj).booleanValue();
                        if (zBooleanValue) {
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                zBooleanValue = ((Boolean) obj).booleanValue();
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sleepRest = (SleepSettingBean.SleepRest) this.L$0;
                ResultKt.throwOnFailure(obj);
                zBooleanValue = ((Boolean) obj).booleanValue();
                if (zBooleanValue) {
                    SleepRestEditFragInner.this.A1().update(sleepRest);
                }
            }
            if (zBooleanValue) {
                Fragment parentFragment = SleepRestEditFragInner.this.getParentFragment();
                Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = (COUIBottomSheetDialogFragment) (parentFragment2 instanceof COUIBottomSheetDialogFragment ? parentFragment2 : null);
                if (cOUIBottomSheetDialogFragment != null) {
                    cOUIBottomSheetDialogFragment.dismiss();
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SleepRestEditFragInner() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static final Unit B2(SleepRestEditFragInner sleepRestEditFragInner, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        ViewDsl.F4(sleepRestEditFragInner, textView, null, 1, null);
        textView.setText(R$string.device_settings_rest_repeat);
        return Unit.INSTANCE;
    }

    public static final Unit E2(final SleepRestEditFragInner sleepRestEditFragInner, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.A4(sleepRestEditFragInner, category, false, new Function1() { // from class: com.oplus.aiunit.vision.qaj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.G2(this.i, (COUIInputPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit G2(SleepRestEditFragInner sleepRestEditFragInner, COUIInputPreference input) {
        Intrinsics.checkNotNullParameter(input, "$this$input");
        input.p().setTitle(w0h.j(R$string.settings_sleep_user_habits));
        input.r(w0h.j(R$string.device_settings_sleep_user_rest_name));
        input.p().getEditText().setText(sleepRestEditFragInner.restName);
        input.p().getEditText().setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(14)});
        COUIEditText editText = input.p().getEditText();
        Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
        editText.addTextChangedListener(sleepRestEditFragInner.new a());
        return Unit.INSTANCE;
    }

    public static final Unit H2(final SleepRestEditFragInner sleepRestEditFragInner, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        sleepRestEditFragInner.C1(category, R$string.settings_star_time_title, sleepRestEditFragInner.O2(sleepRestEditFragInner.A1().getBedTime()), new Function1() { // from class: com.oplus.aiunit.vision.laj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.J2(objectRef, (String) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.maj
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SleepRestEditFragInner.K2(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        sleepRestEditFragInner.C1(category, R$string.settings_end_time_title, sleepRestEditFragInner.O2(sleepRestEditFragInner.A1().getWakeUpTime()), new Function1() { // from class: com.oplus.aiunit.vision.naj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.L2(objectRef, (String) obj);
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.oaj
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SleepRestEditFragInner.M2(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String J2(Ref.ObjectRef objectRef, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        objectRef.element = it;
        return it;
    }

    public static final Unit K2(SleepRestEditFragInner sleepRestEditFragInner, int i, int i2) {
        sleepRestEditFragInner.bedTime = pcj.i(i, i2);
        return Unit.INSTANCE;
    }

    public static final Unit L1(final SleepRestEditFragInner sleepRestEditFragInner, final int i, final MutableLiveData mutableLiveData, final Function1 function1, final Function2 function2, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        layoutDsl.setClickable(false);
        layoutDsl.setLayoutTransition(new LayoutTransition());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ViewDsl.B8(sleepRestEditFragInner, layoutDsl, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.w9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.N1(this.i, i, mutableLiveData, function1, objectRef, (COUICheckedLinearLayout) obj);
            }
        }, 3, null);
        sleepRestEditFragInner.timeLimitPicker(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.x9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.m2(objectRef, mutableLiveData, function2, (COUITimeLimitPicker) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String L2(Ref.ObjectRef objectRef, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((String) objectRef.element).compareTo(it) < 0) {
            return it;
        }
        return w0h.j(R$string.settings_sleep_user_habit_tomorrow_date_desc) + " " + it;
    }

    public static final Unit M2(SleepRestEditFragInner sleepRestEditFragInner, int i, int i2) {
        sleepRestEditFragInner.wakeUpTime = pcj.i(i, i2);
        return Unit.INSTANCE;
    }

    public static final Unit N1(final SleepRestEditFragInner sleepRestEditFragInner, final int i, final MutableLiveData mutableLiveData, final Function1 function1, final Ref.ObjectRef objectRef, final COUICheckedLinearLayout row) {
        Intrinsics.checkNotNullParameter(row, "$this$row");
        ViewDsl.E0(sleepRestEditFragInner, row, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.baj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.R1(this.i, i, mutableLiveData, function1, (COUICheckedLinearLayout) obj);
            }
        }, 3, null);
        sleepRestEditFragInner.rotate(row, new Function1() { // from class: com.oplus.aiunit.vision.daj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.Z1(row, objectRef, (COUIRotateView) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final SleepSettingBean.SleepRest N2(SleepRestEditFragInner sleepRestEditFragInner) {
        SleepSettingBean.SleepRest sleepRest = sleepRestEditFragInner.sleepRest;
        return sleepRest == null ? sleepRestEditFragInner.q0().P0() : sleepRest;
    }

    public static final Unit R1(final SleepRestEditFragInner sleepRestEditFragInner, final int i, final MutableLiveData mutableLiveData, final Function1 function1, COUICheckedLinearLayout column) {
        Intrinsics.checkNotNullParameter(column, "$this$column");
        sleepRestEditFragInner.textView(column, new Function1() { // from class: com.oplus.aiunit.vision.eaj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.S1(this.i, i, (TextView) obj);
            }
        });
        sleepRestEditFragInner.textView(column, new Function1() { // from class: com.oplus.aiunit.vision.faj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.U1(this.i, mutableLiveData, function1, (TextView) obj);
            }
        });
        ViewDsl.I1(sleepRestEditFragInner, column, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.gaj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.Y1((LinearLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit S1(SleepRestEditFragInner sleepRestEditFragInner, int i, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        sleepRestEditFragInner.preferenceTitleStyle(textView, Float.valueOf(16.0f));
        textView.setText(i);
        return Unit.INSTANCE;
    }

    public static final Unit U1(SleepRestEditFragInner sleepRestEditFragInner, MutableLiveData mutableLiveData, final Function1 function1, final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        sleepRestEditFragInner.preferenceSummaryStyle(textView, Float.valueOf(16.0f));
        sleepRestEditFragInner.r0(mutableLiveData, new Observer() { // from class: com.oplus.aiunit.vision.iaj
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SleepRestEditFragInner.X1(textView, function1, (Pair) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void X1(TextView textView, Function1 function1, Pair pair) {
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{pair.getFirst(), pair.getSecond()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText((CharSequence) function1.invoke(str));
    }

    public static final Unit Y1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static final Unit Z1(COUICheckedLinearLayout cOUICheckedLinearLayout, final Ref.ObjectRef objectRef, final COUIRotateView rotate) {
        Intrinsics.checkNotNullParameter(rotate, "$this$rotate");
        cOUICheckedLinearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.haj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepRestEditFragInner.h2(rotate, objectRef, view);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h2(COUIRotateView cOUIRotateView, Ref.ObjectRef objectRef, View view) {
        cOUIRotateView.setExpanded(!cOUIRotateView.e());
        View view2 = (View) objectRef.element;
        if (view2 != null) {
            view2.setVisibility(cOUIRotateView.e() ? 0 : 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit m2(Ref.ObjectRef objectRef, final MutableLiveData mutableLiveData, final Function2 function2, COUITimeLimitPicker timeLimitPicker) {
        Intrinsics.checkNotNullParameter(timeLimitPicker, "$this$timeLimitPicker");
        objectRef.element = timeLimitPicker;
        timeLimitPicker.setVisibility(8);
        T value = mutableLiveData.getValue();
        Intrinsics.checkNotNull(value);
        timeLimitPicker.setCurrentHour((Integer) ((Pair) value).getFirst());
        T value2 = mutableLiveData.getValue();
        Intrinsics.checkNotNull(value2);
        timeLimitPicker.setCurrentMinute((Integer) ((Pair) value2).getSecond());
        timeLimitPicker.setIs24HourView(Boolean.TRUE);
        timeLimitPicker.setTextVisibility(false);
        timeLimitPicker.setOnTimeChangedListener(new COUITimeLimitPicker.i() { // from class: com.oplus.aiunit.vision.aaj
            @Override // com.coui.appcompat.picker.COUITimeLimitPicker.i
            public final void a(COUITimeLimitPicker cOUITimeLimitPicker, int i, int i2) {
                SleepRestEditFragInner.n2(mutableLiveData, function2, cOUITimeLimitPicker, i, i2);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void n2(MutableLiveData mutableLiveData, Function2 function2, COUITimeLimitPicker cOUITimeLimitPicker, int i, int i2) {
        mutableLiveData.setValue(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)));
        function2.invoke(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static final Unit p2(final SleepRestEditFragInner sleepRestEditFragInner, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.W5(sleepRestEditFragInner, category, 0, false, false, new Function1() { // from class: com.oplus.aiunit.vision.paj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.s2(this.i, (LinearLayout) obj);
            }
        }, 7, null);
        return Unit.INSTANCE;
    }

    public static final Unit s2(final SleepRestEditFragInner sleepRestEditFragInner, LinearLayout layoutDsl) {
        Intrinsics.checkNotNullParameter(layoutDsl, "$this$layoutDsl");
        layoutDsl.setClickable(false);
        sleepRestEditFragInner.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.t9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.B2(this.i, (TextView) obj);
            }
        });
        sleepRestEditFragInner.textView(layoutDsl, new Function1() { // from class: com.oplus.aiunit.vision.u9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.t2(this.i, (TextView) obj);
            }
        });
        ViewDsl.S8(sleepRestEditFragInner, layoutDsl, 0, w0h.b(16.0f), 0, null, 13, null);
        sleepRestEditFragInner.view(layoutDsl, -1, -2, new Function0() { // from class: com.oplus.aiunit.vision.v9j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SleepRestEditFragInner.x2(this.i);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit t2(SleepRestEditFragInner sleepRestEditFragInner, final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        ViewDsl.M4(sleepRestEditFragInner, textView, null, 1, null);
        Context contextRequireContext = sleepRestEditFragInner.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setTextColor(sleepRestEditFragInner.themeColor(contextRequireContext));
        sleepRestEditFragInner.r0(sleepRestEditFragInner.userDefinedDate, new Observer() { // from class: com.oplus.aiunit.vision.z9j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SleepRestEditFragInner.w2(textView, (Integer) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void w2(TextView textView, Integer num) {
        WeekPicker.Companion companion = WeekPicker.INSTANCE;
        Intrinsics.checkNotNull(num);
        textView.setText(companion.b(num.intValue()));
    }

    public static final View x2(final SleepRestEditFragInner sleepRestEditFragInner) {
        Context contextRequireContext = sleepRestEditFragInner.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Integer value = sleepRestEditFragInner.userDefinedDate.getValue();
        Intrinsics.checkNotNull(value);
        return new WeekPicker(contextRequireContext, value.intValue(), new Function1() { // from class: com.oplus.aiunit.vision.y9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.z2(this.i, ((Integer) obj).intValue());
            }
        });
    }

    public static final Unit z2(SleepRestEditFragInner sleepRestEditFragInner, int i) {
        sleepRestEditFragInner.userDefinedDate.setValue(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public final SleepSettingBean.SleepRest A1() {
        return (SleepSettingBean.SleepRest) this.sleepRestData.getValue();
    }

    public final boolean B1() {
        return this.sleepRest == null;
    }

    public final void C1(COUIPreferenceCategory cOUIPreferenceCategory, final int i, Pair<Integer, Integer> pair, final Function1<? super String, String> function1, final Function2<? super Integer, ? super Integer, Unit> function2) {
        final MutableLiveData mutableLiveData = new MutableLiveData(pair);
        PrefDsl.W5(this, cOUIPreferenceCategory, 0, false, false, new Function1() { // from class: com.oplus.aiunit.vision.s9j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.L1(this.i, i, mutableLiveData, function1, function2, (LinearLayout) obj);
            }
        }, 7, null);
    }

    public final Pair<Integer, Integer> O2(int i) {
        return TuplesKt.to(Integer.valueOf((i >> 8) & 255), Integer.valueOf(i & 255));
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == R$id.cancel) {
            Fragment parentFragment = getParentFragment();
            Fragment parentFragment2 = parentFragment != null ? parentFragment.getParentFragment() : null;
            COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = (COUIBottomSheetDialogFragment) (parentFragment2 instanceof COUIBottomSheetDialogFragment ? parentFragment2 : null);
            if (cOUIBottomSheetDialogFragment != null) {
                cOUIBottomSheetDialogFragment.dismiss();
            }
        } else {
            Integer value = this.userDefinedDate.getValue();
            if (value != null && value.intValue() == 0) {
                iin.d(getString(R$string.device_settings_must_select_one_day));
                return true;
            }
            if (this.restName.length() == 0) {
                iin.d(getString(R$string.device_settings_input_rest_name_tips));
                return true;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3, null);
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    @NotNull
    public Integer s0() {
        return Integer.valueOf(R$menu.settings_menu_panel_edit);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        z1();
        getToolbar().setIsTitleCenterStyle(true);
        x0(false);
        u0();
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.caj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.E2(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.jaj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.H2(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.kaj
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepRestEditFragInner.p2(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }

    public final void z1() {
        String name = A1().getName();
        if (name == null) {
            name = "";
        }
        this.restName = name;
        this.bedTime = A1().getBedTime();
        this.wakeUpTime = A1().getWakeUpTime();
        this.userDefinedDate.setValue(Integer.valueOf(A1().getUserDefinedDate()));
        this.excludeHoliday = A1().getExcludeHoliday() == 1;
    }

    public SleepRestEditFragInner(@Nullable SleepSettingBean.SleepRest sleepRest) {
        this.sleepRest = sleepRest;
        this.sleepRestData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.r9j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SleepRestEditFragInner.N2(this.i);
            }
        });
        this.restName = "";
        this.userDefinedDate = new MutableLiveData<>();
    }

    public /* synthetic */ SleepRestEditFragInner(SleepSettingBean.SleepRest sleepRest, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : sleepRest);
    }
}
