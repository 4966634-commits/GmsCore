package com.heytap.health.settings.watch.sporthealthsettings.activity.customize;

import android.R;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.Group;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.panel.COUIListBottomSheetDialog;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$id;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.permission.b;
import com.heytap.health.base.view.dialog.BaseNearBottomSheetDialog;
import com.heytap.health.device_settings.impl.R$drawable;
import com.heytap.health.device_settings.impl.R$layout;
import com.heytap.health.device_settings.impl.R$menu;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.CustomizeActivity;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.adapter.CustomizeAdapter;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.bean.CustomizeNameBean;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.model.CustomizeViewModel;
import com.oplus.aiunit.vision.bc6;
import com.oplus.aiunit.vision.bg4;
import com.oplus.aiunit.vision.cg4;
import com.oplus.aiunit.vision.ch4;
import com.oplus.aiunit.vision.ed0;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fla;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.ufd;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.zg4;
import com.support.dialog.R$style;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class CustomizeActivity extends BaseActivity implements View.OnClickListener, ufd<CustomizeBean> {
    public static int L = 101;
    public static int M = 103;
    public String A;
    public String B;
    public BottomSheetDialog C;
    public EditText D;
    public View E;
    public int F;
    public AlertDialog G;
    public boolean H;
    public Group I;
    public String[] k;
    public TextView m;
    public TextView n;
    public CustomizeAdapter o;
    public b p;
    public CustomizeViewModel q;
    public CustomizeNameBean r;
    public List<Integer> s;
    public Group t;
    public Button u;
    public Button w;
    public View x;
    public View y;
    public List<CustomizeBean> z;
    public final int i = 1;
    public final int j = 2;
    public int l = -1;
    public int v = 2;

    public class a implements TextWatcher {
        public final /* synthetic */ Drawable i;

        public a(Drawable drawable) {
            this.i = drawable;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            CustomizeActivity.this.D.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, TextUtils.isEmpty(editable.toString()) ? null : this.i, (Drawable) null);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public static /* synthetic */ void Ba(COUIBottomSheetDialog cOUIBottomSheetDialog, View.OnClickListener onClickListener, View view) {
        cOUIBottomSheetDialog.dismiss();
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    private void Fa() {
        BottomSheetDialog bottomSheetDialog = this.C;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.dismiss();
        }
    }

    private void Ga() {
        if (!Ja(this.m)) {
            iin.e(getString(R$string.settings_customize_sport_first_input_name));
            return;
        }
        if (!lo4.managerApi.isConnected(this.A)) {
            iin.e(getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
            return;
        }
        if (this.r == null) {
            CustomizeNameBean customizeNameBean = new CustomizeNameBean(UUID.randomUUID().toString());
            this.r = customizeNameBean;
            customizeNameBean.setMaxSelect(this.F);
        }
        this.r.setName(this.m.getText().toString().trim());
        this.r.setStyle(this.s.get(this.l).intValue());
        this.r.setCustomizeBeans(this.o.t());
        Intent intent = new Intent();
        intent.putExtra("bundle_data", this.r);
        setResult(-1, intent);
        finish();
    }

    private void Ia() {
        List<CustomizeBean> customizeBeans;
        CustomizeNameBean customizeNameBean = this.r;
        if (customizeNameBean != null) {
            this.v = 1;
            Ea(this.m, customizeNameBean.getName(), 2);
            int style = this.r.getStyle();
            String strL = ch4.l(Integer.valueOf(style));
            if (!TextUtils.isEmpty(strL)) {
                Ea(this.n, strL, 2);
                Iterator<Integer> it = this.s.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (style == it.next().intValue()) {
                        this.l = i;
                        break;
                    }
                    i++;
                }
            }
            customizeBeans = this.r.getCustomizeBeans();
            this.z = new ArrayList(customizeBeans);
            this.t.setVisibility(this.H ? 8 : 0);
        } else {
            this.v = 2;
            this.m.setTag(1);
            this.n.setTag(1);
            this.t.setVisibility(8);
            customizeBeans = null;
        }
        this.u.setVisibility(8);
        this.q.B(customizeBeans).observe(this, new Observer() { // from class: com.oplus.aiunit.vision.mg4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Pa((List) obj);
            }
        });
        db();
    }

    private void bb() {
        Ya(getString(R$string.settings_customize_sport_dialog_change_tip), getString(R$string.settings_customize_sport_cancel), null, getString(R$string.settings_customize_sport_continue), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hg4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Ua(view);
            }
        });
    }

    private void h() {
        AlertDialog alertDialog = this.G;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    private void init() {
        try {
            this.r = (CustomizeNameBean) getIntent().getSerializableExtra("bundle_data");
            this.A = getIntent().getStringExtra("currentMac");
            this.B = getIntent().getStringExtra("settingsDeviceMacType");
            this.F = getIntent().getIntExtra("bundle_max_add", 0);
            this.H = bg4.a(this.B).v0();
        } catch (Exception e) {
            f2b.f(e.getMessage());
        }
    }

    private void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.settings_customize_title_sport));
        initToolbar(this.mToolbar, true);
        this.I = (Group) findViewById(com.heytap.health.device_settings.impl.R$id.group_exercisetype);
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) findViewById(com.heytap.health.device_settings.impl.R$id.rv_customize_list);
        cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        CustomizeAdapter customizeAdapter = new CustomizeAdapter(this.B);
        this.o = customizeAdapter;
        customizeAdapter.setOnItemClickListener(this);
        cOUIRecyclerView.setAdapter(this.o);
        this.n = (TextView) findViewById(com.heytap.health.device_settings.impl.R$id.tv_customize_exercisetype_content);
        this.m = (TextView) findViewById(com.heytap.health.device_settings.impl.R$id.tv_customize_exercisename_content);
        Button button = (Button) findViewById(com.heytap.health.device_settings.impl.R$id.btn_customize_done);
        this.u = button;
        button.setOnClickListener(this);
        Button button2 = (Button) findViewById(com.heytap.health.device_settings.impl.R$id.btn_customize_add);
        this.w = button2;
        button2.setOnClickListener(this);
        findViewById(com.heytap.health.device_settings.impl.R$id.view_customize_name).setOnClickListener(this);
        findViewById(com.heytap.health.device_settings.impl.R$id.view_customize_type).setOnClickListener(this);
        this.t = (Group) findViewById(com.heytap.health.device_settings.impl.R$id.group_customize_data);
        this.y = findViewById(com.heytap.health.device_settings.impl.R$id.iv_customize_exercisename_arraw);
        this.x = findViewById(com.heytap.health.device_settings.impl.R$id.iv_customize_exercisetype_arraw);
        if (!((Boolean) ur5.e(this.B).a(new cg4())).booleanValue()) {
            this.w.setVisibility(8);
        }
        CustomizeViewModel customizeViewModel = (CustomizeViewModel) ViewModelProviders.of(this).get(CustomizeViewModel.class);
        this.q = customizeViewModel;
        this.k = customizeViewModel.A();
        this.s = this.q.z();
    }

    private void j0() {
        Ya(getString(R$string.settings_customize_sport_delete_tip), getString(R$string.settings_customize_sport_cancel), null, getString(R$string.settings_customize_sport_delete), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jg4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Sa(view);
            }
        });
    }

    private void l() {
        if (zg4.h()) {
            if (this.G == null) {
                this.G = new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Rotating).setCancelable(false).setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.oplus.aiunit.vision.qg4
                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                        return CustomizeActivity.oa(dialogInterface, i, keyEvent);
                    }
                }).create();
            }
            this.G.setTitle(getResources().getString(R$string.settings_customize_sport_getdataing));
            if (isDestroyed()) {
                return;
            }
            ed0.a(this.G);
        }
    }

    public static /* synthetic */ boolean oa(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return true;
        }
        dialogInterface.dismiss();
        return true;
    }

    public static /* synthetic */ void ra(COUIBottomSheetDialog cOUIBottomSheetDialog, View.OnClickListener onClickListener, View view) {
        cOUIBottomSheetDialog.dismiss();
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void Ea(TextView textView, String str, int i) {
        textView.setText(str);
        if (Ka()) {
            textView.setTextColor(ContextCompat.getColor(this, R$color.lib_base_color_gray));
        } else {
            textView.setTextColor(ContextCompat.getColor(this, com.heytap.health.device_settings.impl.R$color.settings_customize_settings_customize_blue));
        }
        textView.setTag(Integer.valueOf(i));
    }

    @NotNull
    public final View Ha() {
        View view = this.E;
        if (view != null) {
            if (view.getParent() != null) {
                ((ViewGroup) this.E.getParent()).removeView(this.E);
            }
            ((ImageView) this.E.findViewById(com.heytap.health.device_settings.impl.R$id.iv_dialog_close)).setImageResource(R$drawable.device_settings_customize_close);
            ((ImageView) this.E.findViewById(com.heytap.health.device_settings.impl.R$id.iv_dialog_next)).setImageResource(R$drawable.device_settings_customize_next);
            return this.E;
        }
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.settings_customize_dialog_inputname, (ViewGroup) new CoordinatorLayout(this), false);
        this.E = viewInflate;
        EditText editText = (EditText) viewInflate.findViewById(com.heytap.health.device_settings.impl.R$id.et_dialog_content);
        this.D = editText;
        editText.setHint(getString(R$string.settings_customize_sport_name_max_new, 23));
        this.D.addTextChangedListener(new a(ContextCompat.getDrawable(this, R$drawable.device_settings_edit_text_delete_icon_normal)));
        this.D.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.dg4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.i.Ma(view2, motionEvent);
            }
        });
        this.E.findViewById(com.heytap.health.device_settings.impl.R$id.iv_dialog_close).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eg4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.i.Na(view2);
            }
        });
        this.E.findViewById(com.heytap.health.device_settings.impl.R$id.iv_dialog_next).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fg4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.i.La(view2);
            }
        });
        return this.E;
    }

    public final boolean Ja(View view) {
        return view.getTag() != null && 2 == ((Integer) view.getTag()).intValue();
    }

    public final boolean Ka() {
        return this.v == 1;
    }

    public final /* synthetic */ void La(View view) {
        CustomizeNameBean customizeNameBean = this.r;
        String ssid = customizeNameBean != null ? customizeNameBean.getSsid() : "";
        final String strTrim = this.D.getText().toString().trim();
        this.q.F(this.A, strTrim, ssid, new Runnable() { // from class: com.oplus.aiunit.vision.ig4
            @Override // java.lang.Runnable
            public final void run() {
                this.i.Oa(strTrim);
            }
        });
    }

    public final /* synthetic */ boolean Ma(View view, MotionEvent motionEvent) {
        RectF rectF;
        if (motionEvent.getAction() != 1) {
            return false;
        }
        int measuredHeight = this.D.getMeasuredHeight() / 2;
        Drawable drawable = this.D.getCompoundDrawablesRelative()[2];
        if (drawable != null) {
            int intrinsicHeight = drawable.getIntrinsicHeight() / 2;
            rectF = new RectF(this.D.getWidth() - this.D.getCompoundPaddingEnd(), measuredHeight - intrinsicHeight, this.D.getWidth() - this.D.getPaddingEnd(), measuredHeight + intrinsicHeight);
        } else {
            rectF = null;
        }
        if (rectF == null || !rectF.contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        this.D.setText("");
        return false;
    }

    public final /* synthetic */ void Na(View view) {
        Fa();
    }

    public final /* synthetic */ void Oa(String str) {
        Fa();
        Ea(this.m, str, 2);
        fb();
    }

    public final /* synthetic */ void Pa(List list) {
        this.o.w(list, this.v);
        fb();
    }

    public final /* synthetic */ void Qa(LiveData liveData, CustomizeBean customizeBean) {
        h();
        cb(customizeBean, true);
        liveData.removeObservers(this);
    }

    public final /* synthetic */ void Ra(LiveData liveData, CustomizeBean customizeBean) {
        h();
        cb(customizeBean, false);
        liveData.removeObservers(this);
    }

    public final /* synthetic */ void Sa(View view) {
        if (!lo4.managerApi.isConnected(this.A)) {
            iin.e(getString(R$string.settings_toast_disconnected_with_watch));
            return;
        }
        this.q.x(this.r);
        setResult(L);
        finish();
    }

    public final /* synthetic */ void Ta(DialogInterface dialogInterface, int i) {
        this.l = i;
        Ea(this.n, this.k[i], 2);
        Ea(this.m, getString(R$string.settings_customize_sport_input_name), 1);
        if (this.t.getVisibility() == 8) {
            this.t.setVisibility(this.H ? 8 : 0);
            if (((Boolean) ur5.e(this.B).a(new cg4())).booleanValue()) {
                this.w.setVisibility(0);
            }
            this.u.setVisibility(0);
        }
        Integer num = this.s.get(this.l);
        this.F = ch4.k(num.intValue());
        this.q.w(num.intValue(), this.B);
        dialogInterface.dismiss();
    }

    public final /* synthetic */ void Ua(View view) {
        Za(false);
    }

    public final /* synthetic */ void Va(boolean z, CustomizeBean customizeBean, int i, int i2, Intent intent) {
        if (i == M) {
            if (i2 != -1) {
                if (i2 == L) {
                    this.q.y(customizeBean);
                    return;
                }
                return;
            }
            try {
                CustomizeBean customizeBean2 = (CustomizeBean) intent.getSerializableExtra("bundle_data");
                f2b.c("CustomizeActivity", "isAdd:" + z + "    CustomizeData result:" + customizeBean2);
                if (z) {
                    this.q.v(customizeBean2);
                } else {
                    this.q.E(customizeBean2);
                }
            } catch (Exception e) {
                f2b.f(e.getMessage());
            }
        }
    }

    public final /* synthetic */ void Wa(View view) {
        finish();
    }

    @Override // com.oplus.aiunit.vision.ufd
    /* renamed from: Xa, reason: merged with bridge method [inline-methods] */
    public void V8(int i, CustomizeBean customizeBean) {
        if (Ka()) {
            return;
        }
        f2b.c("CustomizeActivity", "onItemClick");
        l();
        CustomizeBean customizeBean2 = new CustomizeBean(customizeBean.getIndex());
        customizeBean2.setCustomizeDataBeans(new ArrayList(customizeBean.getCustomizeDataBeans()));
        final LiveData<CustomizeBean> liveDataC = this.q.C(customizeBean2, this.o.t(), this.s.get(this.l).intValue());
        liveDataC.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.gg4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ra(liveDataC, (CustomizeBean) obj);
            }
        });
    }

    public final void Ya(String str, String str2, final View.OnClickListener onClickListener, String str3, final View.OnClickListener onClickListener2) {
        final BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(this, com.support.panel.R$style.DefaultBottomSheetDialog);
        TextView textView = new TextView(this);
        textView.setGravity(17);
        textView.setTextColor(ContextCompat.getColor(this, R.color.black));
        int iA = bc6.a(this, 30.0f);
        textView.setPaddingRelative(iA, bc6.a(this, 24.0f), iA, bc6.a(this, 12.0f));
        textView.setTextSize(16.0f);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-1, oth.a(jf8.a(), 100.0f)));
        textView.setText(str);
        baseNearBottomSheetDialog.setContentView(textView);
        baseNearBottomSheetDialog.setBottomButtonBar(false, str2, new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ng4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomizeActivity.Ba(baseNearBottomSheetDialog, onClickListener, view);
            }
        }, null, null, str3, new View.OnClickListener() { // from class: com.oplus.aiunit.vision.og4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomizeActivity.ra(baseNearBottomSheetDialog, onClickListener2, view);
            }
        });
        baseNearBottomSheetDialog.setCanceledOnTouchOutside(true);
        baseNearBottomSheetDialog.getBehavior().setDraggable(false);
        baseNearBottomSheetDialog.show();
    }

    public final void Za(boolean z) {
        if (z && (Ja(this.m) || this.o.getJ() > 0)) {
            bb();
            return;
        }
        COUIListBottomSheetDialog.Builder singleChoiceItems = new COUIListBottomSheetDialog.Builder(this, com.heytap.health.base.R$style.lib_base_AppTheme).setTitle((CharSequence) getString(R$string.settings_customize_sport_type)).setSingleChoiceItems((CharSequence[]) this.k, this.l, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.rg4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.Ta(dialogInterface, i);
            }
        });
        COUIListBottomSheetDialog cOUIListBottomSheetDialogCreateDialog = singleChoiceItems.createDialog();
        ((COUIBottomSheetDialog) singleChoiceItems.getBottomSheetDialog()).getBehavior().setDraggable(false);
        cOUIListBottomSheetDialogCreateDialog.show();
    }

    public final void ab() {
        this.C = new BottomSheetDialog(this, com.heytap.health.device_settings.impl.R$style.customize_bottomdialog);
        View viewHa = Ha();
        this.C.setCancelable(false);
        this.C.setContentView(viewHa);
        View viewFindViewById = this.C.getDelegate().findViewById(com.google.android.material.R.id.design_bottom_sheet);
        if (viewFindViewById != null) {
            BottomSheetBehavior.from(viewFindViewById).setHideable(false);
        }
        if (this.D != null) {
            String strTrim = Ja(this.m) ? this.m.getText().toString().trim() : "";
            this.D.setText(strTrim);
            this.D.setSelection(strTrim.length());
            fla.b(this.D);
        }
        this.C.show();
    }

    public final void cb(final CustomizeBean customizeBean, final boolean z) {
        Intent intent = new Intent(this, (Class<?>) CustomizeDataActivity.class);
        intent.putExtra("bundle_data", customizeBean);
        intent.putExtra("currentMac", this.A);
        intent.putExtra("bundle_customize_sport_type", this.s.get(this.l));
        intent.putExtra("bundle_max_add", this.F);
        this.p.d(intent, M, new b.InterfaceC0321b() { // from class: com.oplus.aiunit.vision.pg4
            @Override // com.heytap.health.base.permission.b.InterfaceC0321b
            public final void d(int i, int i2, Intent intent2) {
                this.a.Va(z, customizeBean, i, i2, intent2);
            }
        });
    }

    public final void db() {
        boolean z = this.r != null && this.H;
        this.I.setVisibility(z ? 8 : 0);
        int i = Ka() ? 8 : 0;
        this.x.setVisibility(z ? 8 : i);
        this.y.setVisibility(i);
        int i2 = this.l != -1 ? i : 8;
        if (((Boolean) ur5.e(this.B).a(new cg4())).booleanValue()) {
            this.w.setVisibility(i2);
        }
    }

    public boolean eb() {
        if (this.u.getVisibility() != 0 || !this.u.isEnabled()) {
            return true;
        }
        Ya(getString(R$string.settings_customize_sport_exit_tip), getString(R$string.settings_customize_sport_exit), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kg4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.Wa(view);
            }
        }, getString(R$string.settings_customize_sport_continue_edit), null);
        return false;
    }

    public final void fb() {
        if (this.r == null) {
            this.u.setEnabled(Ja(this.m));
            return;
        }
        boolean z = Ja(this.m) ? !this.r.getName().equals(this.m.getText().toString().trim()) : false;
        if (!z && this.z != null) {
            z = !this.o.t().equals(this.z);
        }
        this.u.setEnabled(z);
    }

    public final boolean gb(int i) {
        if (!((Boolean) ur5.e(this.B).a(new cg4())).booleanValue()) {
            return false;
        }
        Integer num = this.s.get(this.l);
        return num.intValue() == 1001 ? i < 3 : num.intValue() == 1002 ? i < 2 : num.intValue() == 1003 && i < 1;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (eb()) {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (Ka()) {
            return;
        }
        int id = view.getId();
        if (id == com.heytap.health.device_settings.impl.R$id.btn_customize_add) {
            f2b.c("CustomizeActivity", "add customize");
            l();
            int j = this.o.getJ();
            if (!gb(j)) {
                iin.e(String.format(getString(R$string.settings_customize_sport_add_max_page), Integer.valueOf(j)));
                return;
            } else {
                final LiveData<CustomizeBean> liveDataC = this.q.C(new CustomizeBean(j + 1), this.o.t(), this.s.get(this.l).intValue());
                liveDataC.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.lg4
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        this.i.Qa(liveDataC, (CustomizeBean) obj);
                    }
                });
                return;
            }
        }
        if (id == com.heytap.health.device_settings.impl.R$id.btn_customize_done) {
            Ga();
            return;
        }
        if (id != com.heytap.health.device_settings.impl.R$id.view_customize_name) {
            if (id == com.heytap.health.device_settings.impl.R$id.view_customize_type) {
                Za(true);
            }
        } else if (this.l == -1) {
            iin.e(getString(R$string.settings_customize_sport_first_select_type));
        } else {
            ab();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_customize);
        this.p = new b(getSupportFragmentManager());
        init();
        initView();
        Ia();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (this.r != null) {
            getMenuInflater().inflate(R$menu.settings_custiomize_title_menu, menu);
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == com.heytap.health.device_settings.impl.R$id.menu_edit) {
            f2b.c("CustomizeActivity", "edit customize");
            this.mToolbar.getMenu().setGroupVisible(0, false);
            this.v = 2;
            this.o.z(2);
            TextView textView = this.m;
            Ea(textView, textView.getText().toString().trim(), 2);
            TextView textView2 = this.n;
            Ea(textView2, textView2.getText().toString().trim(), 2);
            db();
            this.u.setVisibility(0);
            this.u.setEnabled(false);
        } else if (menuItem.getItemId() == com.heytap.health.device_settings.impl.R$id.menu_delete) {
            f2b.c("CustomizeActivity", "delete customize");
            j0();
        } else if (menuItem.getItemId() == 16908332 && !eb()) {
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
