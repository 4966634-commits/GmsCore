package com.heytap.sports.record.details;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$menu;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.oplus.aiunit.vision.heh;
import com.oplus.aiunit.vision.neh;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.zci;

@Route(path = "/sports/RecordDetailShareActivity")
/* loaded from: classes7.dex */
public class RecordDetailShareActivity extends BaseActivity {
    public COUIButton i;
    public ImageView j;
    public Bitmap k;

    public class a extends neh<Object> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.neh
        public void s0(Object obj) {
            if (obj != null) {
                RecordDetailShareActivity.this.k = (Bitmap) obj;
                RecordDetailShareActivity.this.j.setImageBitmap(RecordDetailShareActivity.this.k);
            }
            t0("VIEW_SHOT_MSG");
            dispose();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RecordDetailShareActivity.this.k != null) {
                zci.d().f(RecordDetailShareActivity.this, oth.c(RecordDetailShareActivity.this.k, 18), "40201");
            }
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.sports_activity_record_details_share);
        u1.c().e(this);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.sports_share));
        this.mToolbar.setIsTitleCenterStyle(true);
        initToolbar(this.mToolbar, false);
        ImageView imageView = (ImageView) findViewById(R$id.share_bm);
        this.j = imageView;
        imageView.bringToFront();
        if (!heh.b().c("VIEW_SHOT_MSG")) {
            finish();
        }
        heh.b().e("VIEW_SHOT_MSG", new a());
        COUIButton cOUIButton = (COUIButton) findViewById(R$id.btn_share);
        this.i = cOUIButton;
        cOUIButton.bringToFront();
        this.i.setOnClickListener(new b());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.lib_base_share_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != com.heytap.health.base.R$id.menu_cancel) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }
}
