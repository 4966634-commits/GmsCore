package com.heytap.health.statement.userset;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.international.R;
import com.heytap.health.statement.UserAgreementActivity;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.e8o;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j63;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes11.dex */
public class UserRegionActivity extends BaseActivity implements View.OnClickListener {
    public List<e8o> i;
    public e8o j;
    public TextView k;

    private void pa() {
        UserSetRegionViewModel userSetRegionViewModel = (UserSetRegionViewModel) ViewModelProviders.of(this).get(UserSetRegionViewModel.class);
        userSetRegionViewModel.p().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.c8o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.qa((List) obj);
            }
        });
        userSetRegionViewModel.s(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qa(List list) {
        f2b.c("UserRegionActivity", "userSetRegionItems size = " + list.size());
        this.i = list;
        sa();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.continue_button) {
            e8o e8oVar = this.j;
            if (e8oVar != null) {
                j63.k(e8oVar.a());
                ta(this.j.a());
                f2b.q(getApplicationContext());
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.b8o
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.finish();
                    }
                }, 500L);
                return;
            }
            return;
        }
        if (view.getId() == R.id.btn_exit) {
            bt.j().i();
        } else if (view.getId() == R.id.container_country) {
            Intent intent = new Intent(this, (Class<?>) UserSetRegionListActivity.class);
            intent.putExtra("type", getIntent().getIntExtra("type", -1));
            startActivity(intent);
            finish();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        changeFullScreenState(true);
        super.onCreate(bundle);
        changeStatusBarStyle(this, getColor(R.color.settings_page_bg_F3F4F6));
        setContentView(R.layout.app_activity_user_region);
        this.k = (TextView) findViewById(R.id.text_country);
        findViewById(R.id.container_country).setOnClickListener(this);
        pa();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        f2b.c("UserRegionActivity", "onNewIntent");
        pa();
    }

    public final void ra(e8o e8oVar) {
        if (e8oVar == null) {
            return;
        }
        String strB = e8oVar.b();
        if (!TextUtils.isEmpty(e8oVar.c())) {
            strB = String.format("%s (%s)", e8oVar.b(), e8oVar.c());
        }
        this.k.setText(strB);
    }

    public final void sa() {
        String country = Locale.getDefault().getCountry();
        f2b.c("UserRegionActivity", "showCurrentCountry() called country = " + country);
        Iterator<e8o> it = this.i.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            e8o next = it.next();
            if (Objects.equals(country, next.a())) {
                this.j = next;
                break;
            }
        }
        if (this.j == null && this.i.size() > 0) {
            this.j = this.i.get(1);
        }
        ra(this.j);
    }

    public final void ta(String str) {
        f2b.o("UserRegionActivity", "UserSetRegionActivity startUserAgreementActivity");
        Intent intent = new Intent(this, (Class<?>) UserAgreementActivity.class);
        intent.putExtra("country_code", str);
        intent.putExtra("type", getIntent().getIntExtra("type", -1));
        intent.putExtra("back_type", 1);
        Intent intent2 = getIntent();
        if (intent2 != null) {
            boolean booleanExtra = intent2.getBooleanExtra("HAS_DEEPLINK", false);
            f2b.c("UserRegionActivity", "startUserAgreementActivity hasDeeplink " + booleanExtra + ", uri " + intent2.getData());
            if (booleanExtra) {
                intent.putExtra("HAS_DEEPLINK", true);
                intent.setData(intent2.getData());
                Bundle extras = intent2.getExtras();
                if (extras != null) {
                    intent.putExtras(extras);
                }
            }
        }
        startActivity(intent);
    }
}
