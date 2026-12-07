package com.heytap.health.settings.me.setting;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.SportDataDetail;
import com.heytap.databaseengine.model.SportDataStat;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.ui.widget.listselector.BaseListSelector;
import com.oplus.aiunit.vision.ac0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.kel;
import com.oplus.aiunit.vision.sv0;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.yv0;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class SportDataInsertActivity extends BaseActivity implements View.OnClickListener {
    public EditText k;
    public EditText l;
    public EditText m;
    public EditText n;
    public EditText o;
    public COUISwitch p;
    public COUIButton q;
    public Integer[] i = {Integer.valueOf(R$id.insert_debug_ll_dabiao), Integer.valueOf(R$id.insert_debug_ll_date), Integer.valueOf(R$id.insert_debug_ll_duration), Integer.valueOf(R$id.insert_debug_ll_mode), Integer.valueOf(R$id.insert_debug_ll_step), Integer.valueOf(R$id.insert_debug_ll_time)};
    public List<LinearLayout> j = new ArrayList();
    public boolean r = false;
    public long s = 0;
    public int t = 1;
    public long u = 0;
    public int v = 12;
    public long w = 30;
    public int x = 20190101;

    public class a extends yv0<CommonBackBean> {

        /* renamed from: com.heytap.health.settings.me.setting.SportDataInsertActivity$a$a, reason: collision with other inner class name */
        public class RunnableC0378a implements Runnable {
            public final /* synthetic */ CommonBackBean i;

            public RunnableC0378a(CommonBackBean commonBackBean) {
                this.i = commonBackBean;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.i.getErrorCode() == 0) {
                    iin.e("插入成功");
                } else {
                    iin.e("插入失败");
                }
            }
        }

        public a() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.g("SportDataInsertActivity", "insertSportStatsData errorCode is: " + commonBackBean.getErrorCode());
            SportDataInsertActivity.this.runOnUiThread(new RunnableC0378a(commonBackBean));
            f2b.c("SportDataInsertActivity", "insertSportStatsData Object is: " + commonBackBean.getObj().toString());
        }
    }

    public class b extends yv0<CommonBackBean> {

        public class a implements Runnable {
            public final /* synthetic */ CommonBackBean i;

            public a(CommonBackBean commonBackBean) {
                this.i = commonBackBean;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.i.getErrorCode() == 0) {
                    iin.e("插入成功");
                } else {
                    iin.e("插入失败");
                }
            }
        }

        public b() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            SportDataInsertActivity.this.runOnUiThread(new a(commonBackBean));
            f2b.c("SportDataInsertActivity", "insertSportDetailData : errorCode = " + commonBackBean.getErrorCode());
            f2b.c("SportDataInsertActivity", "insertSportStatsData Object is: " + commonBackBean.getObj().toString());
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public final /* synthetic */ BaseListSelector i;
        public final /* synthetic */ String[] j;

        public c(BaseListSelector baseListSelector, String[] strArr) {
            this.i = baseListSelector;
            this.j = strArr;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            f2b.c("SportDataInsertActivity", "value:" + this.i.getValue());
            SportDataInsertActivity.this.k.setText(this.j[this.i.getValue()]);
            SportDataInsertActivity.this.t = this.i.getValue() + 1;
            f2b.c("SportDataInsertActivity", "state:" + SportDataInsertActivity.this.t);
        }
    }

    private void initView() {
        changeStatusBarStyle(Color.parseColor("#FFF7F7F7"));
        for (Integer num : this.i) {
            this.j.add((LinearLayout) findViewById(num.intValue()));
        }
        Iterator<LinearLayout> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().setOnClickListener(this);
        }
        this.p = (COUISwitch) findViewById(R$id.insert_debug_switch_dabiao);
        this.k = (EditText) findViewById(R$id.insert_debug_et_mode);
        this.l = (EditText) findViewById(R$id.insert_debug_edit_date);
        this.o = (EditText) findViewById(R$id.insert_debug_edit_time);
        this.m = (EditText) findViewById(R$id.insert_debug_edit_step);
        this.n = (EditText) findViewById(R$id.insert_debug_edit_duration);
        this.q = (COUIButton) findViewById(R$id.insert_debug_insert);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.settings_developer_model);
        this.q.setOnClickListener(this);
        initToolbar(this.mToolbar, true);
        this.mToolbar.setTitle("插入数据");
    }

    private void sa() {
        this.u = h55.o(System.currentTimeMillis());
        f2b.g("SportDataInsertActivity", "initData() datStartTimeStamp: " + this.u);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        int id = view.getId();
        if (id == this.i[0].intValue()) {
            this.p.setChecked(!this.r);
            this.r = this.p.isChecked();
            return;
        }
        if (id == this.i[1].intValue()) {
            this.l.callOnClick();
            return;
        }
        if (id == this.i[2].intValue()) {
            this.n.callOnClick();
            return;
        }
        if (id == this.i[3].intValue()) {
            ra();
            return;
        }
        if (id == this.i[4].intValue()) {
            this.m.callOnClick();
        } else if (id == this.i[5].intValue()) {
            this.o.callOnClick();
        } else if (id == R$id.insert_debug_insert) {
            ta();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_activity_insertdata_debugmode);
        initView();
        sa();
    }

    public final void ra() throws Resources.NotFoundException {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(com.heytap.health.ui.R$layout.lib_core_list_select_dialog_view, (ViewGroup) null);
        BaseListSelector baseListSelector = (BaseListSelector) viewInflate;
        String[] strArr = {"详情数据", "每日统计数据"};
        baseListSelector.setDisplayedValues(strArr);
        baseListSelector.setMaxValue(1);
        baseListSelector.setMinValue(0);
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.mContext);
        cOUIAlertDialogBuilder.setTitle("选择运动模式").setView(viewInflate).setNegativeButton("取消", (DialogInterface.OnClickListener) null).setPositiveButton("确定", new c(baseListSelector, strArr));
        cOUIAlertDialogBuilder.create().show();
    }

    public final void ta() {
        this.w = this.n.getText().toString().isEmpty() ? 30L : Integer.parseInt(this.n.getText().toString()) * 60 * 1000;
        this.s = this.m.getText().toString().isEmpty() ? DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT : Integer.parseInt(this.m.getText().toString());
        this.x = this.m.getText().toString().isEmpty() ? 20190712 : Integer.parseInt(this.l.getText().toString());
        this.v = this.m.getText().toString().isEmpty() ? 12 : Integer.parseInt(this.o.getText().toString());
        int i = this.t;
        if (i == 1) {
            ua();
        } else if (i == 2) {
            va();
        }
    }

    public final void ua() {
        ArrayList arrayList = new ArrayList();
        double dF = kel.f(this.s, this.t);
        double dC = kel.c(this.s, this.t, AudioStats.AUDIO_AMPLITUDE_NONE);
        long jA = h55.a(this.x);
        int i = this.v;
        long j = jA + (3600000 * i);
        long j2 = (((i * 60) + this.w) * 60000) + j;
        f2b.g("SportDataInsertActivity", "time:" + j);
        f2b.g("SportDataInsertActivity", "timeend:" + j2);
        SportDataDetail sportDataDetail = new SportDataDetail();
        sportDataDetail.setSsoid(hnh.l().t("user_ssoid"));
        sportDataDetail.setDeviceUniqueId(xim.i());
        sportDataDetail.setSportMode(1);
        sportDataDetail.setSteps((int) this.s);
        sportDataDetail.setDistance((int) (dF * 1000.0d));
        sportDataDetail.setCalories((long) (dC * 1000.0d));
        sportDataDetail.setAltitudeOffset(0);
        sportDataDetail.setDeviceType("Phone");
        sportDataDetail.setStartTimestamp(h55.h(j));
        sportDataDetail.setEndTimestamp(h55.h(j2));
        sportDataDetail.setSyncStatus(0);
        arrayList.add(sportDataDetail);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1001);
        dataInsertOption.setDatas(arrayList);
        f2b.c("SportDataInsertActivity", "insertSportDetailData: " + dataInsertOption.toString());
        ((wdd) SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).P0(sv0.b(ac0.j(this, Lifecycle.Event.ON_DESTROY)))).subscribe(new b());
    }

    public final void va() {
        double dF = kel.f(this.s, this.t);
        double dC = kel.c(this.s, this.t, AudioStats.AUDIO_AMPLITUDE_NONE);
        ArrayList arrayList = new ArrayList();
        SportDataStat sportDataStat = new SportDataStat();
        sportDataStat.setSsoid(hnh.l().t("user_ssoid"));
        sportDataStat.setDeviceUniqueId(xim.i());
        sportDataStat.setDate(this.x);
        sportDataStat.setTotalSteps((int) this.s);
        sportDataStat.setSportMode(-2);
        sportDataStat.setTotalDistance((int) (dF * 1000.0d));
        sportDataStat.setTotalCalories((long) (dC * 1000.0d));
        sportDataStat.setTotalAltitudeOffset(0);
        sportDataStat.setTotalDuration(3600000L);
        sportDataStat.setSyncStatus(0);
        sportDataStat.setTimezone(h55.s(null));
        sportDataStat.setCurrentDayStepsGoal(8000);
        sportDataStat.setStepsGoalComplete(1);
        arrayList.add(sportDataStat);
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1002);
        dataInsertOption.setDatas(arrayList);
        f2b.c("SportDataInsertActivity", "insertSportStatsData is: " + dataInsertOption.toString());
        ((wdd) SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).P0(sv0.b(ac0.j(this, Lifecycle.Event.ON_DESTROY)))).subscribe(new a());
    }
}
