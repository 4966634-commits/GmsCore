package com.heytap.health.settings.watch.moresettings;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.watch.moresettings.a;
import com.heytap.sporthealth.blib.adapter.JVBrecvAdapter;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.weiget.CardViewBean;
import com.heytap.sporthealth.blib.weiget.RecycleCardView;
import com.heytap.sporthealth.blib.weiget.jlayout.MultiStateLayout;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gx3;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.w26;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import java.util.ArrayList;
import java.util.List;

@Route(path = "/settings/watch/MoreSettingsActivity")
/* loaded from: classes11.dex */
public class MoreSettingsActivity extends BaseActivity implements a.b, OnViewClickListener<CardViewBean> {
    public String i = "MoreSettingsActivity";
    public JVBrecvAdapter<CardViewBean> j;
    public a.InterfaceC0381a k;
    public String l;
    public Bundle m;
    public int n;
    public String o;

    @Override // com.heytap.health.settings.watch.moresettings.a.b
    public int F2() {
        return this.n;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R$layout.settings_activity_more_settings);
        qa(bundle);
        this.k = new b(this, this.m);
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        int iG = oth.g();
        COUIToolbar cOUIToolbar = this.mToolbar;
        cOUIToolbar.setPadding(cOUIToolbar.getPaddingLeft(), this.mToolbar.getPaddingTop() + iG, this.mToolbar.getPaddingRight(), this.mToolbar.getPaddingBottom());
        getWindow().getDecorView().setBackgroundColor(zb2.a(this, R$attr.couiColorBackgroundWithCard));
        this.mToolbar.setTitle(getResources().getString(R$string.device_settings_more_function));
        initToolbar(this.mToolbar, true);
        this.j = ((RecycleCardView) findViewById(R$id.rv_more_settings)).h(pa(this.n), MultiStateLayout.g(16.0f), this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.k.onDestroy();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        this.k.U();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.m.putString("settingsDeviceMac", this.l);
        this.m.putString("settingsDeviceMacType", this.o);
        this.m.putInt("band_device_bt_status", this.n);
        bundle.putBundle("settingsDeviceMacBundle", this.m);
    }

    public final List<CardViewBean> pa(int i) {
        ArrayList arrayList = new ArrayList(this.k.N());
        if (!UserDeviceInfo.isConnectedByOppo(i)) {
            arrayList.add(0, new gx3(i, this.l));
        }
        return arrayList;
    }

    public final void qa(Bundle bundle) {
        Intent intent = getIntent();
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        if (intent != null) {
            Bundle bundleExtra = intent.getBundleExtra("settingsDeviceMacBundle");
            this.m = bundleExtra;
            if (bundleExtra == null) {
                finish();
                return;
            }
            this.o = bundleExtra.getString("settingsDeviceMacType");
            String string = this.m.getString("settingsDeviceMac");
            this.l = string;
            if (TextUtils.isEmpty(string)) {
                finish();
            }
            this.n = this.m.getInt("band_device_bt_status");
            f2b.c(this.i, "initExtra    mDeviceModel:" + this.o + ",mCurrentNodeId:" + this.l + ",mCurrentBtStatus:" + this.n);
        }
    }

    public void sa(int i) {
        if (UserDeviceInfo.isConnecteding(i)) {
            return;
        }
        f2b.c(this.i, "onBluetoothConnectClicked:" + this.l);
        this.k.v(this.l);
    }

    public void ta(int i, int i2, int i3) {
        if (a.a(this.o, i3) && !UserDeviceInfo.isConnected(i2)) {
            iin.e(getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
            return;
        }
        a.InterfaceC0381a interfaceC0381a = this.k;
        if (interfaceC0381a != null) {
            interfaceC0381a.j0(i3);
        }
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.OnViewClickListener
    /* renamed from: ua, reason: merged with bridge method [inline-methods] */
    public void onItemClicked(View view, CardViewBean cardViewBean) {
        if (cardViewBean instanceof gx3) {
            sa(this.n);
        } else if (cardViewBean.getClickedItem() instanceof w26) {
            ta(0, this.n, ((w26) cardViewBean.getClickedItem()).getType());
        }
    }

    @Override // com.heytap.health.settings.watch.moresettings.a.b
    public void v2(final int i) {
        f2b.o(this.i, "updateBlueToothStatus " + i);
        this.n = i;
        if (this.j != null) {
            runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.rec
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.ra(i);
                }
            });
        }
    }

    /* renamed from: va, reason: merged with bridge method [inline-methods] */
    public final void ra(int i) {
        JVBrecvAdapter<CardViewBean> jVBrecvAdapter = this.j;
        if (jVBrecvAdapter == null || this.k == null) {
            return;
        }
        List<D> dataList = jVBrecvAdapter.getDataList();
        boolean z = !dataList.isEmpty() && (dataList.get(0) instanceof gx3);
        boolean zIsConnectedByOppo = UserDeviceInfo.isConnectedByOppo(i);
        if (zIsConnectedByOppo && z) {
            dataList.remove(0);
            this.j.notifyItemRemoved(0);
        } else if (!zIsConnectedByOppo && !z) {
            dataList.add(0, new gx3(i, this.l));
            this.j.notifyItemInserted(0);
        } else if (z) {
            ((gx3) dataList.get(0)).m(i);
            this.j.notifyItemChanged(0);
        }
    }
}
