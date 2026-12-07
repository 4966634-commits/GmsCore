package com.heytap.health.data_migration.ui.fragments;

import android.annotation.SuppressLint;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.data_migration.R$id;
import com.heytap.health.data_migration.R$layout;
import com.heytap.health.data_migration.ui.activity.SenderActivity;
import com.heytap.health.data_migration.ui.fragments.SelectDataFragment;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.yv0;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0005J\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0016\u0010\rJ+\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00170\u001fH\u0002¢\u0006\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010$R\u0018\u0010+\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010$R\u0018\u0010-\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010$R\u0018\u0010/\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010$R\u0018\u00101\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010$R\u0018\u00103\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010$R\u0018\u00104\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010$R\u0018\u00106\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010$R\u0018\u00108\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010$R\u0018\u0010:\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010$R\u0018\u0010<\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010$¨\u0006="}, d2 = {"Lcom/heytap/health/data_migration/ui/fragments/SelectDataFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "h0", "()I", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "initData", "Landroid/widget/CompoundButton;", "buttonView", "", "isChecked", "onCheckedChanged", "(Landroid/widget/CompoundButton;Z)V", "v", "onClick", "", "type", "Lkotlin/Function1;", "callback", "t0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "H0", "()Z", "", "u0", "()Ljava/util/List;", "Landroid/widget/CheckBox;", "n", "Landroid/widget/CheckBox;", "mAllCheck", "o", "mDailyCheck", TtmlNode.TAG_P, "mSleepCheck", "q", "mHeartCheck", "r", "mPressureCheck", CmcdData.STREAMING_FORMAT_SS, "mO2Check", "t", "mRecordCheck", "u", "mRelaxCheck", "mCsCheck", "w", "mHrvCheck", "x", "mWtCheck", "y", "mEcgCheck", "z", "m60sCheck", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SelectDataFragment extends BaseFragment implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public CheckBox mAllCheck;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public CheckBox mDailyCheck;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public CheckBox mSleepCheck;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public CheckBox mHeartCheck;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public CheckBox mPressureCheck;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public CheckBox mO2Check;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public CheckBox mRecordCheck;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public CheckBox mRelaxCheck;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public CheckBox mCsCheck;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public CheckBox mHrvCheck;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public CheckBox mWtCheck;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public CheckBox mEcgCheck;

    /* renamed from: z, reason: from kotlin metadata */
    @Nullable
    public CheckBox m60sCheck;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/data_migration/ui/fragments/SelectDataFragment$a", "Lcom/oplus/aiunit/vision/yv0;", "Lcom/heytap/databaseengine/model/CommonBackBean;", "result", "", Constants.JS_VIP_NEXT_BTN_PRESS, "(Lcom/heytap/databaseengine/model/CommonBackBean;)V", "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends yv0<CommonBackBean> {
        public final /* synthetic */ Function1<Boolean, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Boolean, Unit> function1) {
            this.i = function1;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean result) {
            f2b.c("SelectDataFragment", "next() called with: result = " + result);
            if ((result != null ? result.getObj() : null) == null) {
                this.i.invoke(Boolean.FALSE);
                return;
            }
            if (result.getErrorCode() == 0 && (result.getObj() instanceof List)) {
                Object obj = result.getObj();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<*>");
                if (!((List) obj).isEmpty()) {
                    this.i.invoke(Boolean.TRUE);
                    return;
                }
            }
            this.i.invoke(Boolean.FALSE);
        }
    }

    public static final void A0(SelectDataFragment selectDataFragment) {
        selectDataFragment.g0(R$id.container_wt).setVisibility(8);
    }

    public static final Unit B0(final SelectDataFragment selectDataFragment, boolean z) {
        f2b.c("SelectDataFragment", "initData() DATA_MOVING_TYPE_ECG called " + z);
        if (!z) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.mzh
                @Override // java.lang.Runnable
                public final void run() {
                    SelectDataFragment.D0(this.i);
                }
            });
            selectDataFragment.mEcgCheck = null;
        }
        return Unit.INSTANCE;
    }

    public static final void D0(SelectDataFragment selectDataFragment) {
        selectDataFragment.g0(R$id.container_ecg).setVisibility(8);
    }

    public static final Unit F0(final SelectDataFragment selectDataFragment, boolean z) {
        f2b.c("SelectDataFragment", "initData() DATA_MOVING_TYPE_60S called " + z);
        if (!z) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.kzh
                @Override // java.lang.Runnable
                public final void run() {
                    SelectDataFragment.G0(this.i);
                }
            });
            selectDataFragment.m60sCheck = null;
        }
        return Unit.INSTANCE;
    }

    public static final void G0(SelectDataFragment selectDataFragment) {
        selectDataFragment.g0(R$id.container_60s).setVisibility(8);
    }

    public static final Unit w0(final SelectDataFragment selectDataFragment, boolean z) {
        f2b.c("SelectDataFragment", "initData() DATA_MOVING_TYPE_HRV called " + z);
        if (!z) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.lzh
                @Override // java.lang.Runnable
                public final void run() {
                    SelectDataFragment.x0(this.i);
                }
            });
            selectDataFragment.mHrvCheck = null;
        }
        return Unit.INSTANCE;
    }

    public static final void x0(SelectDataFragment selectDataFragment) {
        selectDataFragment.g0(R$id.container_hrv).setVisibility(8);
    }

    public static final Unit y0(final SelectDataFragment selectDataFragment, boolean z) {
        f2b.c("SelectDataFragment", "initData() DATA_MOVING_TYPE_WT called " + z);
        if (!z) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.nzh
                @Override // java.lang.Runnable
                public final void run() {
                    SelectDataFragment.A0(this.i);
                }
            });
            selectDataFragment.mWtCheck = null;
        }
        return Unit.INSTANCE;
    }

    public final boolean H0() {
        CheckBox checkBox = this.mDailyCheck;
        if (checkBox != null && !checkBox.isChecked()) {
            return false;
        }
        CheckBox checkBox2 = this.mSleepCheck;
        if (checkBox2 != null && !checkBox2.isChecked()) {
            return false;
        }
        CheckBox checkBox3 = this.mHeartCheck;
        if (checkBox3 != null && !checkBox3.isChecked()) {
            return false;
        }
        CheckBox checkBox4 = this.mPressureCheck;
        if (checkBox4 != null && !checkBox4.isChecked()) {
            return false;
        }
        CheckBox checkBox5 = this.mO2Check;
        if (checkBox5 != null && !checkBox5.isChecked()) {
            return false;
        }
        CheckBox checkBox6 = this.mRecordCheck;
        if (checkBox6 != null && !checkBox6.isChecked()) {
            return false;
        }
        CheckBox checkBox7 = this.mRelaxCheck;
        if (checkBox7 != null && !checkBox7.isChecked()) {
            return false;
        }
        CheckBox checkBox8 = this.mCsCheck;
        if (checkBox8 != null && !checkBox8.isChecked()) {
            return false;
        }
        CheckBox checkBox9 = this.mHrvCheck;
        if (checkBox9 != null && !checkBox9.isChecked()) {
            return false;
        }
        CheckBox checkBox10 = this.mWtCheck;
        if (checkBox10 != null && !checkBox10.isChecked()) {
            return false;
        }
        CheckBox checkBox11 = this.mEcgCheck;
        if (checkBox11 != null && !checkBox11.isChecked()) {
            return false;
        }
        CheckBox checkBox12 = this.m60sCheck;
        return checkBox12 == null || checkBox12.isChecked();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.fragment_select_data;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        t0("9", new Function1() { // from class: com.oplus.aiunit.vision.gzh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelectDataFragment.w0(this.i, ((Boolean) obj).booleanValue());
            }
        });
        t0("10", new Function1() { // from class: com.oplus.aiunit.vision.hzh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelectDataFragment.y0(this.i, ((Boolean) obj).booleanValue());
            }
        });
        t0("11", new Function1() { // from class: com.oplus.aiunit.vision.izh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelectDataFragment.B0(this.i, ((Boolean) obj).booleanValue());
            }
        });
        t0(UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT, new Function1() { // from class: com.oplus.aiunit.vision.jzh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SelectDataFragment.F0(this.i, ((Boolean) obj).booleanValue());
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        this.mAllCheck = (CheckBox) g0(R$id.check_all);
        this.mDailyCheck = (CheckBox) g0(R$id.check_daily);
        this.mSleepCheck = (CheckBox) g0(R$id.check_sleep);
        this.mHeartCheck = (CheckBox) g0(R$id.check_heart);
        this.mPressureCheck = (CheckBox) g0(R$id.check_pressure);
        this.mO2Check = (CheckBox) g0(R$id.check_o2);
        this.mRecordCheck = (CheckBox) g0(R$id.check_record);
        this.mRelaxCheck = (CheckBox) g0(R$id.check_relax);
        this.mCsCheck = (CheckBox) g0(R$id.check_cs);
        this.mHrvCheck = (CheckBox) g0(R$id.check_hrv);
        this.mWtCheck = (CheckBox) g0(R$id.check_wt);
        this.mEcgCheck = (CheckBox) g0(R$id.check_ecg);
        this.m60sCheck = (CheckBox) g0(R$id.check_60s);
        CheckBox checkBox = this.mAllCheck;
        if (checkBox != null) {
            checkBox.setOnCheckedChangeListener(this);
        }
        CheckBox checkBox2 = this.mDailyCheck;
        if (checkBox2 != null) {
            checkBox2.setOnCheckedChangeListener(this);
        }
        CheckBox checkBox3 = this.mSleepCheck;
        if (checkBox3 != null) {
            checkBox3.setOnCheckedChangeListener(this);
        }
        CheckBox checkBox4 = this.mHeartCheck;
        if (checkBox4 != null) {
            checkBox4.setOnCheckedChangeListener(this);
        }
        CheckBox checkBox5 = this.mPressureCheck;
        if (checkBox5 != null) {
            checkBox5.setOnCheckedChangeListener(this);
        }
        CheckBox checkBox6 = this.mO2Check;
        if (checkBox6 != null) {
            checkBox6.setOnCheckedChangeListener(this);
        }
        CheckBox checkBox7 = this.mRecordCheck;
        if (checkBox7 != null) {
            checkBox7.setOnCheckedChangeListener(this);
        }
        CheckBox checkBox8 = this.mRelaxCheck;
        if (checkBox8 != null) {
            checkBox8.setOnCheckedChangeListener(this);
        }
        CheckBox checkBox9 = this.mCsCheck;
        if (checkBox9 != null) {
            checkBox9.setOnCheckedChangeListener(this);
        }
        CheckBox checkBox10 = this.mHrvCheck;
        if (checkBox10 != null) {
            checkBox10.setOnCheckedChangeListener(this);
        }
        CheckBox checkBox11 = this.mWtCheck;
        if (checkBox11 != null) {
            checkBox11.setOnCheckedChangeListener(this);
        }
        CheckBox checkBox12 = this.mEcgCheck;
        if (checkBox12 != null) {
            checkBox12.setOnCheckedChangeListener(this);
        }
        CheckBox checkBox13 = this.m60sCheck;
        if (checkBox13 != null) {
            checkBox13.setOnCheckedChangeListener(this);
        }
        g0(R$id.send_button).setOnClickListener(this);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(@NotNull CompoundButton buttonView, boolean isChecked) {
        Intrinsics.checkNotNullParameter(buttonView, "buttonView");
        if (buttonView.getId() == R$id.check_all) {
            CheckBox checkBox = this.mDailyCheck;
            if (checkBox != null) {
                checkBox.setChecked(isChecked);
            }
            CheckBox checkBox2 = this.mSleepCheck;
            if (checkBox2 != null) {
                checkBox2.setChecked(isChecked);
            }
            CheckBox checkBox3 = this.mHeartCheck;
            if (checkBox3 != null) {
                checkBox3.setChecked(isChecked);
            }
            CheckBox checkBox4 = this.mPressureCheck;
            if (checkBox4 != null) {
                checkBox4.setChecked(isChecked);
            }
            CheckBox checkBox5 = this.mO2Check;
            if (checkBox5 != null) {
                checkBox5.setChecked(isChecked);
            }
            CheckBox checkBox6 = this.mRecordCheck;
            if (checkBox6 != null) {
                checkBox6.setChecked(isChecked);
            }
            CheckBox checkBox7 = this.mRelaxCheck;
            if (checkBox7 != null) {
                checkBox7.setChecked(isChecked);
            }
            CheckBox checkBox8 = this.mCsCheck;
            if (checkBox8 != null) {
                checkBox8.setChecked(isChecked);
            }
            CheckBox checkBox9 = this.mHrvCheck;
            if (checkBox9 != null) {
                checkBox9.setChecked(isChecked);
            }
            CheckBox checkBox10 = this.mWtCheck;
            if (checkBox10 != null) {
                checkBox10.setChecked(isChecked);
            }
            CheckBox checkBox11 = this.mEcgCheck;
            if (checkBox11 != null) {
                checkBox11.setChecked(isChecked);
            }
            CheckBox checkBox12 = this.m60sCheck;
            if (checkBox12 != null) {
                checkBox12.setChecked(isChecked);
            }
        } else {
            CheckBox checkBox13 = this.mAllCheck;
            if (checkBox13 != null) {
                checkBox13.setOnCheckedChangeListener(null);
            }
            CheckBox checkBox14 = this.mAllCheck;
            if (checkBox14 != null) {
                checkBox14.setChecked(H0());
            }
            CheckBox checkBox15 = this.mAllCheck;
            if (checkBox15 != null) {
                checkBox15.setOnCheckedChangeListener(this);
            }
        }
        g0(R$id.send_button).setEnabled(!u0().isEmpty());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        List<String> listU0 = u0();
        f2b.c("SelectDataFragment", "onClick result = " + listU0);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.heytap.health.data_migration.ui.activity.SenderActivity");
        ((SenderActivity) activity).Da(listU0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @SuppressLint({"AutoDispose"})
    public final void t0(String type, Function1<? super Boolean, Unit> callback) {
        f2b.c("SelectDataFragment", "checkDataExists() called with: type = " + type + ", callback = " + callback);
        DataReadOption dataReadOption = new DataReadOption();
        dataReadOption.setSsoid(bm.a().getSsoid());
        dataReadOption.setCount(1);
        dataReadOption.setEndTime(System.currentTimeMillis());
        int iHashCode = type.hashCode();
        int i = 1074;
        if (iHashCode != 57) {
            switch (iHashCode) {
                case 1567:
                    if (type.equals("10")) {
                        i = 1064;
                        break;
                    }
                    break;
                case 1568:
                    if (type.equals("11")) {
                        i = 1012;
                        break;
                    }
                    break;
                case 1569:
                    if (type.equals(UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT)) {
                        i = 1051;
                        break;
                    }
                    break;
            }
        } else {
            type.equals("9");
        }
        dataReadOption.setDataTable(i);
        SportHealthDataAPI.getInstance().readSportHealthData(dataReadOption).D0(mqh.d()).subscribe(new a(callback));
    }

    public final List<String> u0() {
        ArrayList arrayList = new ArrayList();
        CheckBox checkBox = this.mDailyCheck;
        if (checkBox != null && checkBox.isChecked()) {
            arrayList.add("1");
        }
        CheckBox checkBox2 = this.mHeartCheck;
        if (checkBox2 != null && checkBox2.isChecked()) {
            arrayList.add("2");
        }
        CheckBox checkBox3 = this.mSleepCheck;
        if (checkBox3 != null && checkBox3.isChecked()) {
            arrayList.add("3");
        }
        CheckBox checkBox4 = this.mPressureCheck;
        if (checkBox4 != null && checkBox4.isChecked()) {
            arrayList.add("4");
        }
        CheckBox checkBox5 = this.mO2Check;
        if (checkBox5 != null && checkBox5.isChecked()) {
            arrayList.add("5");
        }
        CheckBox checkBox6 = this.mRecordCheck;
        if (checkBox6 != null && checkBox6.isChecked()) {
            arrayList.add("6");
        }
        CheckBox checkBox7 = this.mRelaxCheck;
        if (checkBox7 != null && checkBox7.isChecked()) {
            arrayList.add("7");
        }
        CheckBox checkBox8 = this.mCsCheck;
        if (checkBox8 != null && checkBox8.isChecked()) {
            arrayList.add("8");
        }
        CheckBox checkBox9 = this.mHrvCheck;
        if (checkBox9 != null && checkBox9.isChecked()) {
            arrayList.add("9");
        }
        CheckBox checkBox10 = this.mWtCheck;
        if (checkBox10 != null && checkBox10.isChecked()) {
            arrayList.add("10");
        }
        CheckBox checkBox11 = this.mEcgCheck;
        if (checkBox11 != null && checkBox11.isChecked()) {
            arrayList.add("11");
        }
        CheckBox checkBox12 = this.m60sCheck;
        if (checkBox12 != null && checkBox12.isChecked()) {
            arrayList.add(UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT);
        }
        return arrayList;
    }
}
