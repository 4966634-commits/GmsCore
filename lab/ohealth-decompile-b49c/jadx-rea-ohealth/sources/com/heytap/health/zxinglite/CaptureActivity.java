package com.heytap.health.zxinglite;

import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.media3.common.C;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicepair.ui.wearospair.PairGuideActivity;
import com.heytap.health.utils.QuickDiscoveryHelper;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.zxing.BaseCaptureActivity;
import com.heytap.health.zxing.R$id;
import com.oplus.aiunit.vision.cqh;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.n16;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.vnd;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Route(path = "/device_pair/CaptureActivity")
/* loaded from: classes2.dex */
public class CaptureActivity extends BaseCaptureActivity {
    public boolean o = false;

    public static class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public boolean g;
        public String h;
        public String i;

        public String toString() {
            return "ScanQrResult{url='" + this.a + "', mac='" + this.b + "', model='" + this.c + "', sku='" + this.d + "', migrate='" + this.g + "', ticket='" + this.e + "', accountNumber='" + this.f + "', key='" + this.h + "', r='" + this.i + '\'' + AbstractJsonLexerKt.END_OBJ;
        }
    }

    @Override // com.heytap.health.zxing.BaseCaptureActivity
    public int Fa() {
        return 8;
    }

    public final void La() {
        this.i.removeCallbacksAndMessages(null);
        this.i.sendEmptyMessageDelayed(2, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    public final void Ma() {
        g5d.l(true);
        lo4.managerApi.disableTryConnect(true, "capture enter oobe");
    }

    public final a Na(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("id");
            if (!TextUtils.isEmpty(queryParameter)) {
                String queryParameter2 = uri.getQueryParameter("k");
                String queryParameter3 = uri.getQueryParameter("r");
                String queryParameter4 = uri.getQueryParameter("model");
                a aVar = new a();
                aVar.b = queryParameter;
                aVar.c = queryParameter4;
                aVar.h = queryParameter2;
                aVar.i = queryParameter3;
                return aVar;
            }
        } catch (Exception e) {
            f2b.g("CaptureActivity", "parse fail " + e.getMessage());
        }
        return null;
    }

    public void Oa(boolean z) {
        if (z) {
            QuickDiscoveryHelper.h();
        }
        finish();
    }

    @Override // com.oplus.aiunit.vision.b5f
    public boolean P0(cqh cqhVar) {
        try {
        } catch (Exception e) {
            gp4.b("CaptureActivity", "scanResult e = " + e);
        }
        if (this.o) {
            return false;
        }
        this.o = true;
        String strA = cqhVar.a();
        gp4.d("CaptureActivity", "ScanQrResult: original: " + strA);
        a aVarNa = Na(strA);
        gp4.a("CaptureActivity", "ScanQrResult: parse: " + aVarNa);
        if (aVarNa != null) {
            Boolean bool = (Boolean) ur5.e(aVarNa.c).a(new n16());
            if (bool.booleanValue() && !vnd.a.b()) {
                gp4.b("CaptureActivity", "curr phone not support iwatch");
                Ra();
                La();
                return false;
            }
            if ((bool.booleanValue() || BluetoothAdapter.checkBluetoothAddress(aVarNa.b)) && Pa(aVarNa)) {
                return true;
            }
        }
        Ra();
        La();
        return false;
    }

    public boolean Pa(a aVar) {
        String str = aVar.b;
        if (!Qa(aVar.c)) {
            return false;
        }
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(str);
        if (boundDeviceInfoByMac != null && boundDeviceInfoByMac.isCurrTerminal() && boundDeviceInfoByMac.isConnect()) {
            gp4.a("CaptureActivity", "This device is bonded mac=" + d7b.a(str));
            iin.d(getString(R$string.oobe_device_paired_tip));
            Oa(true);
            return true;
        }
        Ma();
        Intent intent = new Intent(this, (Class<?>) PairGuideActivity.class);
        g5d.h(this, aVar.b);
        g5d.i(this, aVar.c);
        intent.putExtras(g5d.e(aVar.b, aVar.c));
        intent.putExtra("device_pair_devicename", (String) ur5.e(aVar.c).a(new Function1() { // from class: com.oplus.aiunit.vision.qt2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ((DeviceModel) obj).i7("");
            }
        }));
        intent.putExtra("device_pair_iwatch_key", aVar.h);
        intent.putExtra("device_pair_iwatch_r", aVar.i);
        startActivity(intent);
        gp4.a("CaptureActivity", "handle QR result = " + aVar);
        Oa(false);
        return true;
    }

    public final boolean Qa(String str) {
        return ((Boolean) ur5.e(str).a(new n16())).booleanValue();
    }

    public final void Ra() {
        iin.e(getString(R$string.download_app_scan_fail_msg));
        Ga(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    @Override // com.heytap.health.zxing.BaseCaptureActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.zxing.BaseCaptureActivity, android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (message.what != 2) {
            return super.handleMessage(message);
        }
        this.o = false;
        return true;
    }

    @Override // com.heytap.health.zxing.BaseCaptureActivity
    public void initView() {
        super.initView();
        Ia(getString(R$string.oobe_scan_qr_code_desc));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        Oa(true);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.heytap.health.zxing.BaseCaptureActivity, com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (16908332 == menuItem.getItemId()) {
            return true;
        }
        if (menuItem.getItemId() == R$id.cancel_select) {
            Oa(true);
            return true;
        }
        initView();
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.heytap.health.zxing.BaseCaptureActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        QuickDiscoveryHelper.e();
    }

    @Override // com.heytap.health.zxing.BaseCaptureActivity
    public int va() {
        return 8;
    }

    @Override // com.heytap.health.zxing.BaseCaptureActivity
    public int xa() {
        return 8;
    }
}
