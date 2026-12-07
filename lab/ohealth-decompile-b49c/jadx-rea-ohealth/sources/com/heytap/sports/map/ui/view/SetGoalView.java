package com.heytap.sports.map.ui.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.health.ui.widget.listselector.BaseListSelector;
import com.heytap.sports.R$array;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.move.activity.SetGoalActivity;
import com.oplus.aiunit.vision.bac;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fq2;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.ihm;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pm6;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.yv0;
import java.util.ArrayList;

@Keep
/* loaded from: classes7.dex */
public class SetGoalView extends RelativeLayout {
    private static final int BASIC_DEFAULT_VALUE = 0;
    private static final int CALORIE = 1;
    private static final int DURATION = 2;
    private static final String LOG_TAG = "SetGoalView";
    private static final int MILEAGE = 0;
    private static final int MODE_RUN_TYPE_COUNT_INDEX = 2;
    private SetGoalActivity mActivity;
    private fq2 mCalorieGoalPresenter;
    private String[] mContentDisplayedValues;
    private BaseListSelector mContentPicker;
    private Context mContext;
    private pm6 mDurationGoalPresenter;
    private bac mMileageGoalPresenter;
    private d mOnGoalChangeListener;
    private BaseListSelector.j mOnTitleValueChangeListener;
    private int[] mSelectedContentValues;
    private int mSportMode;
    private String[] mSportSettingHistory;
    private BaseListSelector mTitlePicker;

    public class a implements BaseListSelector.j {
        public a() {
        }

        @Override // com.heytap.health.ui.widget.listselector.BaseListSelector.j
        public void a(BaseListSelector baseListSelector, int i, int i2) {
            if (i == i2 || SetGoalView.this.mOnGoalChangeListener == null) {
                return;
            }
            SetGoalView.this.mOnGoalChangeListener.a(SetGoalView.this.getTypeIndex(), SetGoalView.this.getDisplayedStringValue());
        }
    }

    public class b extends yv0<CommonBackBean> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) throws Resources.NotFoundException {
            if (commonBackBean.getErrorCode() != 0) {
                f2b.g(SetGoalView.LOG_TAG, "userGoalInfo errorCode : " + commonBackBean.getErrorCode());
                SetGoalView.this.updateDefaultContent();
                return;
            }
            f2b.c(SetGoalView.LOG_TAG, "userGoalInfo is: " + commonBackBean.getObj());
            ArrayList arrayList = (ArrayList) commonBackBean.getObj();
            if (commonBackBean.getObj() == null || arrayList.get(0) == null || ((UserGoalInfo) arrayList.get(0)).getValue() == null) {
                SetGoalView.this.updateDefaultContent();
                return;
            }
            try {
                SetGoalView.this.mSportSettingHistory = ((UserGoalInfo) arrayList.get(0)).getValue().split("%");
                SetGoalView setGoalView = SetGoalView.this;
                setGoalView.updateContentDisplayedValue(Integer.parseInt(setGoalView.mSportSettingHistory[0]));
                SetGoalView setGoalView2 = SetGoalView.this;
                setGoalView2.setContentIndex(Integer.parseInt(setGoalView2.mSportSettingHistory[2]));
                if (SetGoalView.this.mSportMode == 2 || SetGoalView.this.mSportMode == 10) {
                    SetGoalView setGoalView3 = SetGoalView.this;
                    setGoalView3.setTypeIndex(Integer.parseInt(setGoalView3.mSportSettingHistory[0]));
                }
                SetGoalView.this.mOnGoalChangeListener.a(Integer.parseInt(SetGoalView.this.mSportSettingHistory[0]), SetGoalView.this.getDisplayedStringValue());
            } catch (NumberFormatException e) {
                f2b.g(SetGoalView.LOG_TAG, "getDefaultGoalFromDB NumberFormatException" + e.getMessage());
                SetGoalView.this.updateDefaultContent();
            }
        }
    }

    public class c implements BaseListSelector.j {
        public c() {
        }

        @Override // com.heytap.health.ui.widget.listselector.BaseListSelector.j
        public void a(BaseListSelector baseListSelector, int i, int i2) throws Resources.NotFoundException {
            if (i != i2) {
                SetGoalView.this.updateContentDisplayedValue(i2);
                SetGoalView setGoalView = SetGoalView.this;
                setGoalView.setContentIndex(setGoalView.mSelectedContentValues[i2]);
                if (SetGoalView.this.mOnGoalChangeListener != null) {
                    SetGoalView.this.mOnGoalChangeListener.a(SetGoalView.this.getTypeIndex(), SetGoalView.this.getDisplayedStringValue());
                }
            }
        }
    }

    public interface d {
        void a(int i, String str);
    }

    public SetGoalView(@NonNull Context context) {
        this(context, null);
    }

    private void initView(Context context) {
        f2b.c(LOG_TAG, "initView");
        this.mContext = context;
        View.inflate(context, R$layout.sports_view_set_goal, this);
    }

    private void saveRunGoal(int i, int i2) {
        int typeIndex = getTypeIndex();
        if (typeIndex == 0) {
            saveSportGoalToDB(i2, "0%" + bac.c(i) + "%" + getContentIndex());
            return;
        }
        if (typeIndex == 1) {
            saveSportGoalToDB(i2, "1%" + fq2.a(i) + "%" + getContentIndex());
            return;
        }
        if (typeIndex != 2) {
            return;
        }
        saveSportGoalToDB(i2, "2%" + ((i + 1) * 10) + "%" + getContentIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateContentDisplayedValue(int i) throws Resources.NotFoundException {
        int iB;
        String[] strArrD;
        f2b.c(LOG_TAG, "updateContentDisplayedValue :" + i);
        if (i == 0) {
            iB = this.mMileageGoalPresenter.b();
            String[] strArrD2 = this.mMileageGoalPresenter.d();
            this.mContentPicker.setScaleDisplayText(false);
            strArrD = strArrD2;
        } else if (i == 1) {
            if (bra.l()) {
                this.mContentPicker.setScaleDisplayText(false);
            } else {
                this.mContentPicker.setScaleDisplayText(true);
            }
            iB = this.mCalorieGoalPresenter.c();
            strArrD = this.mCalorieGoalPresenter.d();
        } else {
            if (i != 2) {
                return;
            }
            this.mContentPicker.setScaleDisplayText(false);
            iB = this.mDurationGoalPresenter.a();
            strArrD = this.mDurationGoalPresenter.b();
        }
        this.mContentPicker.setMaxValue(iB - 1);
        this.mContentPicker.setDisplayedValues(strArrD);
        this.mContentPicker.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDefaultContent() throws Resources.NotFoundException {
        if (this.mSportMode == 1) {
            updateContentDisplayedValue(1);
            setContentIndex(this.mSelectedContentValues[1]);
            setTypeIndex(0);
            this.mOnGoalChangeListener.a(1, getDisplayedStringValue());
            return;
        }
        updateContentDisplayedValue(0);
        setContentIndex(this.mSelectedContentValues[0]);
        setTypeIndex(0);
        this.mOnGoalChangeListener.a(0, getDisplayedStringValue());
    }

    public String getContentDisplayValue() {
        String[] displayedValues = this.mContentPicker.getDisplayedValues();
        this.mContentDisplayedValues = displayedValues;
        return displayedValues[getContentIndex()];
    }

    public int getContentIndex() {
        return this.mContentPicker.getValue();
    }

    public String getDisplayedStringValue() {
        int contentIndex = getContentIndex();
        int i = this.mSportMode;
        if (i == 1) {
            return this.mCalorieGoalPresenter.b(contentIndex);
        }
        if (i != 2 && i != 10) {
            return null;
        }
        int typeIndex = getTypeIndex();
        if (typeIndex == 0) {
            return this.mMileageGoalPresenter.a(contentIndex);
        }
        if (typeIndex == 1) {
            return this.mCalorieGoalPresenter.b(contentIndex);
        }
        if (typeIndex == 2) {
            return getContentDisplayValue();
        }
        return null;
    }

    public double getDoubleValue() {
        int typeIndex = getTypeIndex();
        if (this.mSportMode != 1 && typeIndex == 0) {
            return bac.c(getContentIndex());
        }
        return fq2.a(getContentIndex());
    }

    public long getLongValue() {
        return (getContentIndex() + 1) * 10;
    }

    public void getSportGoalFromDB(int i) {
        f2b.c(LOG_TAG, "getDefaultGoalFromDB");
        String ssoid = bm.a().getSsoid();
        f2b.c(LOG_TAG, "ssoid: " + ssoid);
        ((wdd) SportHealthDataAPI.getInstance().getUserGoalInfo(ssoid, i).h0(oc0.b()).P0(kfh.a(this.mActivity))).subscribe(new b());
    }

    public int getTypeIndex() {
        return this.mTitlePicker.getValue();
    }

    public void initBasicDataInfo(int i) throws Resources.NotFoundException {
        this.mSportMode = i;
        this.mTitlePicker.setMinValue(0);
        int i2 = this.mSportMode;
        if (i2 == 1) {
            getSportGoalFromDB(3);
            this.mTitlePicker.setMaxValue(0);
        } else if (i2 == 2) {
            getSportGoalFromDB(2);
            this.mTitlePicker.setMaxValue(2);
            f2b.c(LOG_TAG, "init typeIndex :  1");
        } else if (i2 == 10) {
            getSportGoalFromDB(4);
            this.mTitlePicker.setMaxValue(2);
        }
        this.mTitlePicker.setDisplayedValues(getResources().getStringArray(fwk.K() ? this.mSportMode == 1 ? R$array.sports_walk_goal_type_for_selector_british : R$array.sports_run_goal_type_for_selector_british : this.mSportMode == 1 ? R$array.sports_walk_goal_type_for_selector : R$array.sports_run_goal_type_for_selector));
        this.mContentPicker.setMinValue(0);
    }

    @Override // android.view.View
    public void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        this.mTitlePicker = (BaseListSelector) findViewById(R$id.sports_set_goal_type_picker);
        this.mContentPicker = (BaseListSelector) findViewById(R$id.sports_set_goal_content_picker);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mTitlePicker.getLayoutParams();
        if (bra.h()) {
            layoutParams.setMarginStart(0);
            this.mTitlePicker.setLayoutParams(layoutParams);
        } else if (bra.k("my")) {
            layoutParams.setMarginStart(oth.a(this.mContext, 35.0f));
            this.mTitlePicker.setLayoutParams(layoutParams);
            this.mContentPicker.setmMinWidth(oth.a(this.mContext, 166.0f));
        }
        this.mTitlePicker.setOnValueChangedListener(this.mOnTitleValueChangeListener);
        this.mContentPicker.setOnValueChangedListener(new a());
        this.mContentPicker.setmComputeMaxWidth(false);
        if (bra.l()) {
            this.mContentPicker.setMaxWith(getResources().getStringArray(R$array.sports_goal_mileage_content_for_selector));
        } else {
            this.mContentPicker.setMaxWith(getResources().getStringArray(R$array.sports_goal_calorie_content_for_selector));
        }
        this.mSelectedContentValues = getResources().getIntArray(R$array.sports_goal_content_default_index_for_selector);
        this.mMileageGoalPresenter = new bac(this.mContext);
        this.mCalorieGoalPresenter = new fq2(this.mContext);
        this.mDurationGoalPresenter = new pm6(this.mContext);
    }

    public void saveSportGoal() {
        int contentIndex = getContentIndex();
        int i = this.mSportMode;
        if (i == 1) {
            saveSportGoalToDB(3, "1%" + fq2.a(contentIndex) + "%" + getContentIndex());
            return;
        }
        if (i == 2) {
            saveRunGoal(contentIndex, 2);
        } else if (i == 10) {
            saveRunGoal(contentIndex, 4);
        }
    }

    public void saveSportGoalToDB(int i, String str) {
        ihm.a(i, str);
    }

    public void setContentIndex(int i) {
        this.mContentPicker.setValue(i);
    }

    public void setOnGoalChangeListener(d dVar) {
        this.mOnGoalChangeListener = dVar;
    }

    public void setTypeIndex(int i) {
        this.mTitlePicker.setValue(i);
    }

    public SetGoalView(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SetGoalView(@NonNull Context context, @NonNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mOnTitleValueChangeListener = new c();
        initView(context);
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                this.mActivity = (SetGoalActivity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
    }
}
