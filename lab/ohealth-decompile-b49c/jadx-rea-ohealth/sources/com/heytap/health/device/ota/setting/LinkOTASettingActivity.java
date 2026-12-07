package com.heytap.health.device.ota.setting;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.health.base.R$id;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.device.ota.R$layout;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.oplus.aiunit.vision.d26;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.ur5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import heytap.health.device.protocol.ota.OTAProto$Settings;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class LinkOTASettingActivity extends BaseActivity {
    public COUISwitch i;
    public String j;
    public String k;
    public String l;
    public final jp4.a m = new a();

    public class a implements jp4.a {
        public a() {
        }

        public final /* synthetic */ void b(OTAProto$Settings oTAProto$Settings) {
            if (LinkOTASettingActivity.this.i.v()) {
                LinkOTASettingActivity.this.i.H();
            }
            LinkOTASettingActivity.this.i.setChecked(oTAProto$Settings.getOtaAutoUpdate() == 2);
        }

        @Override // com.oplus.aiunit.vision.jp4.a
        public void onMessageReceived(String str, MessageEvent messageEvent) {
            if (TextUtils.equals(str, LinkOTASettingActivity.this.j)) {
                try {
                    final OTAProto$Settings from = OTAProto$Settings.parseFrom(messageEvent.getData());
                    f2b.c("LinkOTASettingActivity", "receive device status: " + from.getOtaAutoUpdate());
                    if (LinkOTASettingActivity.this.i != null) {
                        LinkOTASettingActivity.this.i.post(new Runnable() { // from class: com.oplus.aiunit.vision.yua
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.i.b(from);
                            }
                        });
                    }
                } catch (InvalidProtocolBufferException e) {
                    f2b.g("LinkOTASettingActivity", e.getMessage());
                }
            }
        }
    }

    public class b implements COUISwitch.d {
        public b() {
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() throws Resources.NotFoundException {
            ip4 ip4Var = lo4.managerApi;
            if (!ip4Var.isConnected(LinkOTASettingActivity.this.j) && !ip4Var.isConnected(LinkOTASettingActivity.this.k)) {
                iin.e(LinkOTASettingActivity.this.getString(R$string.lib_base_device_disconnected_retry_later));
                LinkOTASettingActivity.this.i.H();
                LinkOTASettingActivity.this.i.toggle();
            } else if (!ip4Var.isStubModule()) {
                lo4.devicePrimary.messageApi.b(new MessageEvent(27, 15, OTAProto$Settings.newBuilder().setOtaAutoUpdate(LinkOTASettingActivity.this.i.isChecked() ? 1 : 2).build().toByteArray()));
                LinkOTASettingActivity.this.i.H();
            } else {
                ur5.e(LinkOTASettingActivity.this.l).a(new Function1() { // from class: com.oplus.aiunit.vision.zua
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return this.i.d((DeviceModel) obj);
                    }
                });
                LinkOTASettingActivity.this.i.H();
                LinkOTASettingActivity.this.i.toggle();
            }
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }

        public final /* synthetic */ Object d(DeviceModel deviceModel) {
            if (deviceModel.R7()) {
                iin.e(LinkOTASettingActivity.this.getString(R$string.lib_base_disconnect_on_stub_module));
                return null;
            }
            iin.e(LinkOTASettingActivity.this.getString(R$string.lib_base_on_low_smart_module));
            return null;
        }
    }

    private void initView() {
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        COUISwitch cOUISwitch = (COUISwitch) findViewById(com.heytap.health.device.ota.R$id.loading_switch);
        this.i = cOUISwitch;
        cOUISwitch.setLoadingStyle(true);
        this.mToolbar.setTitle(com.heytap.health.device.ota.R$string.device_ota_auto_update);
        this.mToolbar.setIsTitleCenterStyle(false);
        initToolbar(this.mToolbar, true);
        this.i.setOnLoadingStateChangedListener(new b());
    }

    private boolean sa() {
        Intent intent = getIntent();
        if (intent == null) {
            f2b.v("LinkOTASettingActivity", "intent is null, return");
            return false;
        }
        this.j = oea.h(intent, "settingsDeviceMac");
        this.k = oea.h(intent, "settingsDeviceBleMac");
        this.l = oea.h(intent, "settingsDeviceMacType");
        if (!TextUtils.isEmpty(this.j) && !TextUtils.isEmpty(this.l)) {
            return true;
        }
        f2b.v("LinkOTASettingActivity", "macAddress or mDeviceModel is empty, return");
        return false;
    }

    private void ta() {
        d26 d26Var = lo4.devicePrimary;
        d26Var.messageApi.e(27, 15, this.m);
        d26Var.messageApi.b(new MessageEvent(27, 14, null));
    }

    public static void ua(Context context, String str, String str2, String str3) {
        Intent intent = new Intent(context, (Class<?>) LinkOTASettingActivity.class);
        intent.putExtra("settingsDeviceMac", str);
        intent.putExtra("settingsDeviceBleMac", str2);
        intent.putExtra("settingsDeviceMacType", str3);
        context.startActivity(intent);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.device_ota_link_setting_activity);
        if (!sa()) {
            finish();
        } else {
            initView();
            ta();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        lo4.devicePrimary.messageApi.r(27, 15, this.m);
        super.onDestroy();
    }
}
