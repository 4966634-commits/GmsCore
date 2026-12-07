package com.heytap.sports.record;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.format.DateUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.account.AccountUserInfo;
import com.heytap.health.sport.R$drawable;
import com.heytap.health.sport.R$id;
import com.heytap.health.sport.R$layout;
import com.heytap.health.sport.R$string;
import com.heytap.health.sport.R$style;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sporthealth.blib.basic.BasicViewModel;
import com.heytap.sporthealth.blib.basic.ui.BasicActivity;
import com.heytap.sporthealth.blib.weiget.jlayout.MultiStateLayout;
import com.heytap.sports.record.vbean.FitCourseRecordVBean;
import com.heytap.sports.record.vbean.FitSwimRecordVBean;
import com.oplus.aiunit.vision.adi;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.cwk;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.ggl;
import com.oplus.aiunit.vision.ouj;
import com.oplus.aiunit.vision.qei;
import com.oplus.aiunit.vision.wxn;
import com.oplus.aiunit.vision.yyk;

/* loaded from: classes7.dex */
public class ShareTrainActivity extends BasicActivity<BasicViewModel<FitCourseRecordVBean>, FitCourseRecordVBean> implements adi {
    public qei A;
    public long B;
    public Parcelable o;
    public COUIRoundImageView p;
    public COUIRoundImageView q;
    public TextView r;
    public TextView s;
    public TextView t;
    public TextView u;
    public TextView v;
    public TextView w;
    public int x = -1;
    public final String y = "6";
    public final String z = "7";

    public class a implements Observer<AccountUserInfo> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(AccountUserInfo accountUserInfo) {
            ShareTrainActivity.this.r.setText(accountUserInfo.accountName);
            wxn.c(ShareTrainActivity.this.q, accountUserInfo.avatarUrl);
        }
    }

    public static Bitmap eb(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public Class<BasicViewModel<FitCourseRecordVBean>> Oa() {
        return null;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public int Qa() {
        return 0;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public int Ra() {
        return R$layout.activity_share_train;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public CharSequence Xa() {
        return Ca(R$string.fit_action_share);
    }

    public final void db(Parcelable parcelable) {
        String string = getString(com.heytap.sports.R$string.sports_record_shard_device_default);
        bm.a().m().observe(this, new a());
        if (parcelable instanceof FitCourseRecordVBean) {
            FitCourseRecordVBean fitCourseRecordVBean = (FitCourseRecordVBean) parcelable;
            this.w.setText(ggl.a(fitCourseRecordVBean.courseName));
            this.s.setText(DateUtils.formatDateTime(this, fitCourseRecordVBean.trainStartTime, 21));
            String strDa = Da(R$string.fit_train_time_duation_msg, wxn.d(fitCourseRecordVBean.trainedDuration));
            TextView textView = this.t;
            int i = R$style.fit_train_result_msg_key;
            ouj.b(textView, Consistents.KEY, strDa, i);
            String strDa2 = Da(R$string.fit_train_result_kcal_msg, Integer.valueOf(fitCourseRecordVBean.trainedCalorie / 1000));
            this.p.setImageResource(R$drawable.fit_record_share);
            ouj.b(this.u, Consistents.KEY, strDa2, i);
            ouj.b(this.v, Consistents.KEY, Da(R$string.fit_train_result_times_msg, Integer.valueOf(fitCourseRecordVBean.finishNumber)), i);
            int i2 = fitCourseRecordVBean.trainType;
            ((TextView) findViewById(R$id.fit_share_content)).setText(12 == i2 ? Ca(R$string.fit_share_title_yoga_i) : 35 == i2 ? String.format(string, Ca(R$string.fit_title_free_movement)) : 33 == i2 ? String.format(string, Ca(R$string.fit_title_rowing_machine)) : 32 == i2 ? String.format(string, Ca(R$string.record_title_elliptical_machine)) : 31 == i2 ? String.format(string, Ca(R$string.record_title_badminton)) : 601 == i2 ? String.format(string, Ca(R$string.record_title_cricket)) : 34 == i2 ? String.format(string, Ca(R$string.sports_record_list_title_indoor_bike)) : String.format(string, Ca(com.heytap.health.base.R$string.lib_base_fitness)));
            int i3 = fitCourseRecordVBean.trainType;
            if (i3 == 9) {
                this.x = 9;
                dxg.h("90200", "6");
                return;
            } else {
                if (i3 == 12) {
                    this.x = 12;
                    dxg.h("90200", "7");
                    return;
                }
                return;
            }
        }
        if (parcelable instanceof FitSwimRecordVBean) {
            FitSwimRecordVBean fitSwimRecordVBean = (FitSwimRecordVBean) parcelable;
            int i4 = R$id.fit_share_unit;
            findViewById(i4).setVisibility(0);
            this.w.setTextSize(1, 44.0f);
            this.w.setText(ggl.a(fitSwimRecordVBean.name));
            ((TextView) findViewById(i4)).setText(cwk.d(0));
            this.s.setText(DateUtils.formatDateTime(this, fitSwimRecordVBean.trainStartTime, 21));
            String strDa3 = Da(R$string.fit_train_time_duation_msg, wxn.d(fitSwimRecordVBean.trainedDuration));
            TextView textView2 = this.t;
            int i5 = R$style.fit_train_result_msg_key;
            ouj.b(textView2, Consistents.KEY, strDa3, i5);
            String str = fwk.e(fitSwimRecordVBean.trainedCalorie / 1000) + "\n" + cwk.a();
            this.p.setImageResource(R$drawable.fit_record_detail_watch_swim_share);
            ouj.b(this.u, Consistents.KEY, str, i5);
            ouj.b(this.v, Consistents.KEY, yyk.g(fitSwimRecordVBean.speed) + "\n" + cwk.e(), i5);
            ((TextView) findViewById(R$id.fit_share_content)).setText(String.format(string, getString(R$string.record_title_swim)));
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public void initView() {
        COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) findViewById(R$id.fit_train_result_cover);
        this.p = cOUIRoundImageView;
        cOUIRoundImageView.setBorderRectRadius(MultiStateLayout.g(14.0f));
        this.q = (COUIRoundImageView) findViewById(R$id.fit_train_result_user_avator);
        this.r = (TextView) findViewById(R$id.fit_train_result_username);
        this.s = (TextView) findViewById(R$id.fit_train_result_train_time);
        this.t = (TextView) findViewById(R$id.fit_train_result_time);
        this.u = (TextView) findViewById(R$id.fit_train_result_kcal);
        this.v = (TextView) findViewById(R$id.fit_train_result_times);
        this.w = (TextView) findViewById(R$id.fit_train_result_course_name);
        findViewById(R$id.fit_share_title).setVisibility(0);
        db(this.o);
        findViewById(R$id.fit_train_result_head_layout).setForceDarkAllowed(false);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(com.heytap.sports.R$id.fit_toolbar);
        cOUIToolbar.setPadding(cOUIToolbar.getPaddingLeft(), 10, cOUIToolbar.getPaddingRight(), cOUIToolbar.getPaddingBottom());
        setSupportActionBar(cOUIToolbar);
        cOUIToolbar.setBackgroundColor(-1);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        qei qeiVar = this.A;
        if (qeiVar != null) {
            qeiVar.a(i, i2, intent);
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 4369 && iArr.length > 0 && iArr[0] == 0) {
            toShare(null);
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public void ra(@Nullable Intent intent) {
        super.ra(intent);
        try {
            this.o = intent.getParcelableExtra(Consistents.BUND_TAG);
        } catch (Exception e) {
            f2b.h("analyzeIntent", e.getMessage(), e);
        }
    }

    public void toShare(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.B < 1000) {
            return;
        }
        this.B = jCurrentTimeMillis;
        ConstraintLayout constraintLayout = (ConstraintLayout) this.p.getParent();
        Bitmap bitmapEb = eb(this.p.getDrawable());
        if (this.A == null) {
            this.A = new qei();
        }
        wxn.b(this.A, constraintLayout, bitmapEb, this.x);
    }
}
