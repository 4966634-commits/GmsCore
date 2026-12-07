package feedbackg;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.customer.feedback.sdk.R;
import com.customer.feedback.sdk.util.LogUtil;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.f7q;
import com.oplus.aiunit.vision.z6q;

/* loaded from: classes12.dex */
public class feedbacke extends Dialog {
    public Bundle i;
    public c j;
    public b k;
    public a l;
    public LinearLayout m;
    public TextView n;
    public TextView o;
    public TextView p;
    public TextView q;
    public View r;
    public Context s;

    public interface a {
        void a();
    }

    public interface b {
        void a();
    }

    public interface c {
        void a();
    }

    public feedbacke(@NonNull Context context) {
        super(context);
        this.s = context;
    }

    public void a(Activity activity) {
        int identifier;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (((int) ((activity.getWindow().getWindowManager().getDefaultDisplay().getWidth() / getContext().getResources().getDisplayMetrics().density) + 0.5f)) >= 640) {
            attributes.width = ol0.d.a(getContext(), 360.0f);
        } else {
            attributes.width = ol0.d.a(getContext(), 320.0f);
        }
        if (ol0.d.a == 0 && (identifier = activity.getResources().getIdentifier("status_bar_height", ResourcesUtil.ResourceType.DIMEN, "android")) > 0) {
            ol0.d.a = activity.getResources().getDimensionPixelSize(identifier);
        }
        attributes.y = (-ol0.d.a) / 2;
        window.setAttributes(attributes);
        window.setDimAmount(0.4f);
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public void b(boolean z) throws Resources.NotFoundException {
        Resources resources;
        Resources resources2 = this.s.getResources();
        int color = resources2.getColor(R.color.dialog_text_color_night);
        int color2 = getContext().getResources().getColor(R.color.dialog_text_color_light);
        int iG = z6q.g();
        if (iG == -1) {
            resources = this.s.getResources();
            String lowerCase = Build.BRAND.toLowerCase();
            LogUtil.d("FbUtils", "getBrandTextColor band");
            lowerCase.getClass();
            switch (lowerCase) {
                case "oneplus":
                    iG = resources.getColor(R.color.theme_color_oneplus);
                    break;
                case "realme":
                    iG = resources.getColor(R.color.theme_color_realme);
                    break;
                case "oppo":
                    iG = resources.getColor(R.color.theme_color_oppo);
                    break;
                default:
                    iG = resources.getColor(R.color.black_color);
                    break;
            }
        }
        this.q.setTextColor(iG);
        this.p.setTextColor(iG);
        if (z) {
            ol0.d.h(this.m, getContext().getDrawable(R.drawable.fb_dialog_bg_night));
            this.n.setTextColor(color);
            this.o.setTextColor(color);
            this.r.setBackgroundColor(resources2.getColor(R.color.feedback_dialog_separator_line_night));
            return;
        }
        ol0.d.h(this.m, getContext().getDrawable(R.drawable.fb_dialog_bg_light));
        this.n.setTextColor(color2);
        this.o.setTextColor(color2);
        this.r.setBackgroundColor(resources2.getColor(R.color.feedback_dialog_separator_line_light));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setCanceledOnTouchOutside(false);
        setContentView(R.layout.feedback_alert_dialog);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            Context context = this.s;
            String str = f7q.a;
            if (context == null) {
                window.setGravity(80);
            } else {
                int i = context.getResources().getConfiguration().screenWidthDp;
                int i2 = context.getResources().getConfiguration().screenHeightDp;
                boolean z = i > 840 && i2 > 480;
                boolean z2 = i2 > 840 && i > 600;
                if (z || z2) {
                    window.setGravity(17);
                }
            }
        }
        this.m = (LinearLayout) findViewById(R.id.rl_bg);
        this.n = (TextView) findViewById(R.id.tv_title);
        this.o = (TextView) findViewById(R.id.tv_content);
        this.p = (TextView) findViewById(R.id.tv_negative);
        this.q = (TextView) findViewById(R.id.tv_positive);
        this.r = findViewById(R.id.dialog_separator);
        Bundle bundle2 = this.i;
        if (bundle2 != null) {
            String string = bundle2.getString("TITLE", "");
            if (TextUtils.isEmpty(string)) {
                this.n.setVisibility(8);
            } else {
                this.n.setVisibility(0);
                this.n.setText(string);
            }
            String string2 = bundle2.getString("MESSAGE", "");
            if (TextUtils.isEmpty(string2)) {
                this.o.setVisibility(8);
            } else {
                this.o.setVisibility(0);
                this.o.setText(string2);
            }
            String string3 = bundle2.getString("POSITIVE", "");
            if (TextUtils.isEmpty(string3)) {
                this.q.setVisibility(8);
            } else {
                this.q.setVisibility(0);
                this.q.setText(string3);
            }
            String string4 = bundle2.getString("NEGATIVE", "");
            if (TextUtils.isEmpty(string4)) {
                this.p.setVisibility(8);
            } else {
                this.p.setVisibility(0);
                this.p.setText(string4);
            }
        }
        if (this.p.getVisibility() == 0 && this.k != null) {
            this.p.setOnClickListener(new feedbackg.a(this));
        }
        if (this.q.getVisibility() == 0 && this.j != null) {
            this.q.setOnClickListener(new feedbackg.b(this));
        }
        if (this.l != null) {
            setOnKeyListener(new feedbackg.c(this));
        }
        setOnCancelListener(new d(this));
    }
}
