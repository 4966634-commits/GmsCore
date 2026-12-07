package com.heytap.health.zxing;

import android.R;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.MediaStore;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.permission.b;
import com.heytap.health.zxing.view.CusCameraView;
import com.oplus.aiunit.vision.b5f;
import com.oplus.aiunit.vision.nje;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.zde;
import com.oplus.aiunit.vision.zzh;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public abstract class BaseCaptureActivity extends BaseActivity implements b5f, Handler.Callback {
    public Handler i = new Handler(Looper.getMainLooper(), this);
    public CusCameraView j;
    public Button k;
    public TextView l;
    public String m;
    public b n;

    public class a implements zde.f {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            BaseCaptureActivity.this.j.u();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
            BaseCaptureActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ca(View view) throws PackageManager.NameNotFoundException {
        Ja();
    }

    private void Ea(Intent intent) {
        this.j.r(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        ua();
    }

    public final void Aa() throws PackageManager.NameNotFoundException {
        boolean zA = nje.a(this);
        Intent intent = new Intent();
        if (zA) {
            intent.setAction("android.intent.action.PICK");
            intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
        } else {
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("image/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent = Intent.createChooser(intent, "Selection Picture");
        }
        this.n.d(intent, 100, new b.InterfaceC0321b() { // from class: com.oplus.aiunit.vision.c51
            @Override // com.heytap.health.base.permission.b.InterfaceC0321b
            public final void d(int i, int i2, Intent intent2) {
                this.a.Da(i, i2, intent2);
            }
        });
    }

    public final /* synthetic */ void Ba() {
        wa();
        this.mToolbar.post(new Runnable() { // from class: com.oplus.aiunit.vision.e51
            @Override // java.lang.Runnable
            public final void run() {
                this.i.wa();
            }
        });
    }

    public final /* synthetic */ void Da(int i, int i2, Intent intent) {
        if (i == 100 && i2 == -1 && intent != null) {
            Ea(intent);
        }
    }

    public int Fa() {
        return 0;
    }

    public void Ga(long j) {
        this.i.removeCallbacksAndMessages(null);
        this.i.sendEmptyMessageDelayed(1, j);
    }

    public CusCameraView Ha() {
        return new CusCameraView(this);
    }

    public void Ia(String str) {
        this.m = str;
        this.l.setText(str);
        this.l.setTextColor(-2130706433);
    }

    public void Ja() throws PackageManager.NameNotFoundException {
        Aa();
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        Ia(this.m);
        return true;
    }

    public void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.health.base.R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle("");
        this.mToolbar.setIsTitleCenterStyle(true);
        this.mToolbar.setTitleTextColor(Color.parseColor("#FFFFFFFF"));
        this.mToolbar.setForceDarkAllowed(false);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mToolbar.getLayoutParams();
        marginLayoutParams.topMargin = oth.g();
        this.mToolbar.setLayoutParams(marginLayoutParams);
        setSupportActionBar(this.mToolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(false);
        }
        ta();
        this.mToolbar.setNavigationIcon((Drawable) null);
        this.j.setQRResultCallback(this);
        Button btBottomView = this.j.getBtBottomView();
        this.k = btBottomView;
        btBottomView.setVisibility(va());
        this.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.a51
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.lambda$initView$0(view);
            }
        });
        this.l = this.j.getTvTip();
        View photoView = this.j.getPhotoView();
        if (photoView != null) {
            photoView.setVisibility(Fa());
            photoView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.b51
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws PackageManager.NameNotFoundException {
                    this.i.Ca(view);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.oplus.aiunit.vision.v31
    public boolean isNavigationBarColorTransparent() {
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.addFlags(128);
        window.setBackgroundDrawableResource(R.color.transparent);
        CusCameraView cusCameraViewHa = Ha();
        this.j = cusCameraViewHa;
        setContentView(cusCameraViewHa);
        this.n = new b(getSupportFragmentManager());
        initView();
        ya();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.lib_zxing_menu_scan_cancel, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R$id.cancel_select) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    public final void ta() {
        if (this.mToolbar == null) {
            return;
        }
        wa();
        this.mToolbar.post(new Runnable() { // from class: com.oplus.aiunit.vision.d51
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Ba();
            }
        });
    }

    public void ua() {
    }

    public int va() {
        return 8;
    }

    public final void wa() {
        if (this.mToolbar == null) {
            return;
        }
        za("setIsDrawableMaterialEffect", false);
        za("setIfInBlurWindow", false);
        this.mToolbar.setBackground(null);
        this.mToolbar.setBackgroundColor(0);
        if (Build.VERSION.SDK_INT >= 31) {
            this.mToolbar.setRenderEffect(null);
        }
    }

    public abstract int xa();

    public void ya() {
        LinkedList linkedList = new LinkedList();
        linkedList.add("android.permission.CAMERA");
        new zde.d(this, xa()).o((String[]) linkedList.toArray(new String[0])).r(zzh.a().b()).n(new a()).t();
    }

    public final void za(String str, boolean z) {
        COUIToolbar cOUIToolbar = this.mToolbar;
        if (cOUIToolbar == null) {
            return;
        }
        try {
            cOUIToolbar.getClass().getMethod(str, Boolean.TYPE).invoke(this.mToolbar, Boolean.valueOf(z));
        } catch (Throwable unused) {
        }
    }
}
