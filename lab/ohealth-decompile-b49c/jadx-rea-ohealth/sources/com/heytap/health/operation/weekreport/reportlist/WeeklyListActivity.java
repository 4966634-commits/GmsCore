package com.heytap.health.operation.weekreport.reportlist;

import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.RecyclerTopLineView;
import com.heytap.health.operation.R$drawable;
import com.heytap.health.operation.R$id;
import com.heytap.health.operation.R$layout;
import com.heytap.health.operation.R$string;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.op9;
import com.oplus.aiunit.vision.pf1;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.ygp;
import com.oplus.aiunit.vision.zgp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;

@Route(path = "/operation/weekreport/reportlist/WeeklyListActivity")
/* loaded from: classes10.dex */
public class WeeklyListActivity extends BaseActivity implements pf1 {
    public RecyclerView i;
    public a j;
    public ArrayList<HashMap<String, String>> k = new ArrayList<>();
    public String l = null;
    public RelativeLayout m;
    public ImageView n;
    public TextView o;
    public RecyclerTopLineView p;
    public ygp q;

    public class a extends RecyclerView.Adapter {

        /* renamed from: com.heytap.health.operation.weekreport.reportlist.WeeklyListActivity$a$a, reason: collision with other inner class name */
        public class ViewOnClickListenerC0368a implements View.OnClickListener {
            public final /* synthetic */ int i;

            public ViewOnClickListenerC0368a(int i) {
                this.i = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WeeklyListActivity weeklyListActivity = WeeklyListActivity.this;
                weeklyListActivity.l = (String) ((HashMap) weeklyListActivity.k.get(this.i)).get("weekCode");
                u1.c().a("/operation/report/WeekReportWebViewActivity").withString("weekCode", WeeklyListActivity.this.l).navigation();
            }
        }

        public class b extends RecyclerView.ViewHolder {
            public TextView i;
            public ImageView j;
            public ConstraintLayout k;
            public COUIHintRedDot l;
            public TextView m;

            public b(@NonNull View view) {
                super(view);
                this.i = (TextView) view.findViewById(R$id.weekly_date);
                this.j = (ImageView) view.findViewById(R$id.arrow_icon);
                this.k = (ConstraintLayout) view.findViewById(R$id.weekly_list_item);
                this.l = (COUIHintRedDot) view.findViewById(R$id.red_dot);
                this.m = (TextView) view.findViewById(R$id.weekly_header);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return WeeklyListActivity.this.k.size();
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0159  */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) throws NumberFormatException {
            long j;
            f2b.c("WeeklyListActivity", "onBindViewHolder()");
            b bVar = (b) viewHolder;
            long j2 = 0;
            try {
                j = Long.parseLong((String) ((HashMap) WeeklyListActivity.this.k.get(i)).get("startTime"));
            } catch (NumberFormatException unused) {
                j = 0;
            }
            try {
                j2 = Long.parseLong((String) ((HashMap) WeeklyListActivity.this.k.get(i)).get("endTime"));
            } catch (NumberFormatException unused2) {
                f2b.o("WeeklyListActivity", "weekly time parse occur numberFormatException");
                String strD = op9.d(j, "yyyy");
                String strD2 = op9.d(j, "MMMdd");
                String strD3 = op9.d(j2, "MMMdd");
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) bVar.k.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) bVar.m.getLayoutParams();
                if (i == 0) {
                }
                if (i > 0) {
                }
                WeeklyListActivity.this.q.h0((String) ((HashMap) WeeklyListActivity.this.k.get(i)).get("weekCode"), bVar.l);
                bVar.i.setText(strD2 + " - " + strD3);
                if (ml0.o(WeeklyListActivity.this)) {
                }
                bVar.k.setOnClickListener(new ViewOnClickListenerC0368a(i));
            }
            String strD4 = op9.d(j, "yyyy");
            String strD22 = op9.d(j, "MMMdd");
            String strD32 = op9.d(j2, "MMMdd");
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) bVar.k.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams22 = (RelativeLayout.LayoutParams) bVar.m.getLayoutParams();
            if (i == 0) {
                bVar.m.setText(strD4);
                bVar.m.setVisibility(0);
                layoutParams3.setMargins(72, 24, 72, 0);
                layoutParams22.setMargins(72, 18, 0, 0);
            }
            if (i > 0) {
                Calendar calendar = Calendar.getInstance();
                Calendar calendar2 = Calendar.getInstance();
                try {
                    calendar.setTimeInMillis(Long.parseLong((String) ((HashMap) WeeklyListActivity.this.k.get(i)).get("startTime")));
                    calendar2.setTimeInMillis(Long.parseLong((String) ((HashMap) WeeklyListActivity.this.k.get(i - 1)).get("startTime")));
                } catch (NumberFormatException unused3) {
                    f2b.o("WeeklyListActivity", "weekly start time parse occur numberFormatException");
                }
                f2b.c("WeeklyListActivity", "startYear = " + calendar.get(1) + ", lastYear = " + calendar2.get(1));
                if (calendar.get(1) != calendar2.get(1)) {
                    bVar.m.setText(strD4);
                    bVar.m.setVisibility(0);
                    layoutParams3.setMargins(72, 24, 72, 0);
                    layoutParams22.setMargins(72, 60, 0, 0);
                } else {
                    bVar.m.setVisibility(8);
                    layoutParams3.setMargins(72, 42, 72, 0);
                }
            }
            WeeklyListActivity.this.q.h0((String) ((HashMap) WeeklyListActivity.this.k.get(i)).get("weekCode"), bVar.l);
            bVar.i.setText(strD22 + " - " + strD32);
            if (ml0.o(WeeklyListActivity.this)) {
                bVar.k.setBackground(WeeklyListActivity.this.getResources().getDrawable(R$drawable.operation_item_night_bg));
            }
            bVar.k.setOnClickListener(new ViewOnClickListenerC0368a(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.operation_list_item, viewGroup, false));
        }

        public a() {
        }
    }

    private void initView() {
        this.q = new zgp(this);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.operation_weekly_healthy);
        initToolbar(this.mToolbar, true);
        this.p = (RecyclerTopLineView) findViewById(R$id.divider_line);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.weekly_list);
        this.i = recyclerView;
        recyclerView.setBackground(null);
        this.j = new a();
        this.m = (RelativeLayout) findViewById(R$id.weekly_no_content);
        this.n = (ImageView) findViewById(R$id.weekly_no_content_image);
        this.o = (TextView) findViewById(R$id.weekly_no_content_text);
        ta(1);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getApplicationContext());
        linearLayoutManager.setOrientation(1);
        this.i.setLayoutManager(linearLayoutManager);
        this.i.setAdapter(this.j);
        this.p.c(this, this.i);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.operation_activity_weekly_list);
        u1.c().e(this);
        initView();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.i.setAdapter(this.j);
    }

    public void sa(ArrayList<HashMap<String, String>> arrayList) {
        this.k = arrayList;
    }

    public final void ta(int i) {
        this.q.x(i, 60);
    }

    public void ua() {
        this.m.setVisibility(0);
        if (wrc.f(this)) {
            this.n.setImageDrawable(getDrawable(com.heytap.health.base.R$drawable.lib_base_no_content));
            this.o.setText(R$string.operation_no_weekly);
        } else {
            this.n.setImageDrawable(getDrawable(com.heytap.health.base.R$drawable.lib_base_anim_no_connection));
            this.o.setText(com.heytap.health.base.R$string.lib_base_webview_network_not_connected);
        }
        Object drawable = this.n.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    public void va() {
        this.j.notifyDataSetChanged();
    }

    public void wa(ygp ygpVar) {
        this.q = ygpVar;
    }
}
