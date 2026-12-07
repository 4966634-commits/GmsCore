package com.heytap.health.home.rankpage;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.RecyclerTopLineView;
import com.heytap.health.home.impl.R$id;
import com.heytap.health.home.impl.R$layout;
import com.heytap.health.home.impl.R$menu;
import com.heytap.health.home.impl.R$string;
import com.heytap.health.home.rankpage.RankListBean;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hlf;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ilf;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.xyg;
import java.util.ArrayList;
import java.util.List;

@Route(path = "/home/RankPage")
/* loaded from: classes10.dex */
public class RankPage extends BaseActivity implements ilf {
    public RecyclerTopLineView i;
    public a j;
    public RecyclerView k;
    public LinearLayout l;
    public LinearLayout m;
    public ImageView n;
    public int o;
    public String p;
    public String q;
    public String r;
    public String s;
    public String t;
    public String u;
    public boolean v = false;
    public long w = 0;
    public hlf x;

    public static class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        public Context i;
        public RankListBean j;
        public List<RankListBean.a> k;
        public String l;
        public String m;
        public int n;

        /* renamed from: com.heytap.health.home.rankpage.RankPage$a$a, reason: collision with other inner class name */
        public static class C0354a extends RecyclerView.ViewHolder {
            public ConstraintLayout i;
            public TextView j;
            public ImageView k;
            public COUIRoundImageView l;
            public TextView m;
            public TextView n;

            public C0354a(@NonNull View view) {
                super(view);
                this.i = (ConstraintLayout) view.findViewById(R$id.rank_item_layout);
                this.j = (TextView) view.findViewById(R$id.rank_text);
                this.k = (ImageView) view.findViewById(R$id.rank_image);
                this.l = (COUIRoundImageView) view.findViewById(R$id.rank_avatar);
                this.m = (TextView) view.findViewById(R$id.rank_name);
                this.n = (TextView) view.findViewById(R$id.rank_step);
            }
        }

        public static class b extends RecyclerView.ViewHolder {
            public View i;
            public TextView j;
            public ImageView k;
            public COUIRoundImageView l;
            public TextView m;
            public TextView n;

            public b(@NonNull View view) {
                super(view);
                View viewFindViewById = view.findViewById(R$id.rank_user);
                this.i = viewFindViewById;
                this.j = (TextView) viewFindViewById.findViewById(R$id.rank_text);
                this.k = (ImageView) this.i.findViewById(R$id.rank_image);
                this.l = (COUIRoundImageView) this.i.findViewById(R$id.rank_avatar);
                this.m = (TextView) this.i.findViewById(R$id.rank_name);
                this.n = (TextView) this.i.findViewById(R$id.rank_step);
            }
        }

        public a(RankListBean rankListBean, Context context) {
            f2b.c("RankAdapter", "RankAdapter()");
            w(rankListBean);
            this.i = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(RankListBean rankListBean) {
            f2b.c("RankAdapter", "updateRankList()");
            this.j = rankListBean;
            this.k = rankListBean.getRankList();
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.k.size() + 1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            return i == 0 ? 1 : 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
            f2b.c("RankAdapter", "onBindViewHolder()");
            if (viewHolder.getItemViewType() == 1) {
                b bVar = (b) viewHolder;
                if (this.j.isUserListResult() && this.n != 0) {
                    v(bVar.k, bVar.j, this.j.getRank());
                } else if (this.n == 0) {
                    bVar.j.setText(R$string.home_rank_page_rank_zero_rank);
                } else {
                    bVar.j.setText("500+");
                }
                bVar.m.setText(this.m);
                bVar.n.setText(d3d.e(this.n));
                Context context = this.i;
                String str = this.l;
                COUIRoundImageView cOUIRoundImageView = bVar.l;
                xyg xygVar = new xyg();
                int i2 = R$drawable.lib_base_avatar_def;
                m3a.f(context, str, cOUIRoundImageView, xygVar.d0(i2).j(i2).o0(true));
                return;
            }
            C0354a c0354a = (C0354a) viewHolder;
            RankListBean.a aVarU = u(i);
            v(c0354a.k, c0354a.j, aVarU.c());
            c0354a.m.setText(aVarU.b());
            c0354a.n.setText(d3d.e(aVarU.d() <= 99999 ? aVarU.d() : 99999));
            Context context2 = this.i;
            String strA = aVarU.a();
            COUIRoundImageView cOUIRoundImageView2 = c0354a.l;
            xyg xygVar2 = new xyg();
            int i3 = R$drawable.lib_base_avatar_def;
            m3a.f(context2, strA, cOUIRoundImageView2, xygVar2.d0(i3).j(i3).o0(true));
            if (i == getJ() - 1) {
                c0354a.i.setPadding(c0354a.i.getPaddingLeft(), 0, c0354a.i.getPaddingRight(), 16);
            } else {
                c0354a.i.setPadding(c0354a.i.getPaddingLeft(), 0, c0354a.i.getPaddingRight(), 0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            f2b.c("RankAdapter", "onCreateViewHolder()");
            return i == 1 ? new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.home_rank_list_header, viewGroup, false)) : new C0354a(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.home_rank_list_item, viewGroup, false));
        }

        public final RankListBean.a u(int i) {
            return this.k.get(i - 1);
        }

        public final void v(ImageView imageView, TextView textView, int i) {
            if (i <= 3) {
                imageView.setVisibility(0);
                textView.setVisibility(4);
            } else {
                imageView.setVisibility(4);
                textView.setVisibility(0);
            }
            if (i == 1) {
                com.bumptech.glide.a.t(this.i).j().O0(Integer.valueOf(com.heytap.health.home.impl.R$drawable.home_medal_golden)).I0(imageView);
                return;
            }
            if (i == 2) {
                com.bumptech.glide.a.t(this.i).j().O0(Integer.valueOf(com.heytap.health.home.impl.R$drawable.home_medal_silver)).I0(imageView);
            } else if (i != 3) {
                textView.setText(d3d.e(i));
            } else {
                com.bumptech.glide.a.t(this.i).j().O0(Integer.valueOf(com.heytap.health.home.impl.R$drawable.home_medal_copper)).I0(imageView);
            }
        }

        public final void x(String str, String str2, int i) {
            f2b.c("RankAdapter", "updateUserInfo()");
            this.m = str;
            this.l = str2;
            if (i > 99999) {
                this.n = 99999;
            } else {
                this.n = i;
            }
            notifyItemChanged(0);
        }
    }

    private void initView() {
        this.mToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        String string = getString(R$string.home_rank_page_title);
        Intent intent = getIntent();
        try {
            if (intent.getExtras() != null) {
                if (intent.getStringExtra("area") == null) {
                    this.mToolbar.setTitle(R$string.home_data_location_null);
                } else {
                    this.s = intent.getStringExtra("area");
                    this.o = intent.getIntExtra("step", 0);
                    this.t = intent.getStringExtra("city");
                    this.u = intent.getStringExtra("adcode");
                    String str = this.s;
                    if (str == null || str.equals("")) {
                        this.mToolbar.setTitle(String.format(string, this.t));
                    } else {
                        this.mToolbar.setTitle(String.format(string, this.s));
                    }
                }
            }
        } catch (Exception e) {
            f2b.h("RankPage", e.getMessage(), e);
        }
        initToolbar(this.mToolbar, true);
        this.i = (RecyclerTopLineView) findViewById(R$id.rank_divider_line);
        this.k = (RecyclerView) findViewById(R$id.rank_list);
        this.j = new a(new RankListBean(false, 0, new ArrayList()), this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getApplicationContext());
        linearLayoutManager.setOrientation(1);
        this.k.setLayoutManager(linearLayoutManager);
        this.k.setAdapter(this.j);
        this.i.c(this, this.k);
        this.l = (LinearLayout) findViewById(R$id.rank_loading_layout);
        this.m = (LinearLayout) findViewById(R$id.rank_error_layout);
        this.n = (ImageView) findViewById(R$id.rank_error_ic);
        this.x.start();
        this.x.G();
        this.x.K(this.u, this.o);
    }

    private void oa() {
        this.x = new RankPresenter(this, this);
    }

    @Override // com.oplus.aiunit.vision.ilf
    public void K0(boolean z) {
        f2b.c("RankPage", "showLoadingView isShow : " + z);
        this.l.setVisibility(z ? 0 : 8);
        this.k.setVisibility(z ? 8 : 0);
    }

    @Override // com.oplus.aiunit.vision.ilf
    public void K1(boolean z) {
        f2b.c("RankPage", "showErrorView()");
        if (z) {
            iin.e(getString(R$string.home_rank_page_toast_error));
            return;
        }
        this.v = false;
        this.k.setVisibility(8);
        this.m.setVisibility(0);
        Object drawable = this.n.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // com.oplus.aiunit.vision.ilf
    public void L8(String str, String str2) {
        this.p = str;
        this.r = str2;
        this.j.x(str, str2, this.o);
    }

    @Override // com.oplus.aiunit.vision.ilf
    public void Q2(RankListBean rankListBean) {
        f2b.c("RankPage", "updateRankList()");
        if (rankListBean == null) {
            return;
        }
        f2b.c("RankPage", "rank test : isUserListResult : " + rankListBean.isUserListResult() + " mSteps : " + this.o);
        if (rankListBean.isUserListResult() && this.o != 0) {
            this.q = String.format(getString(R$string.home_rank_page_share_city_info), this.t, this.s, d3d.e(rankListBean.getRank()));
            this.v = true;
        } else if (this.o == 0) {
            this.v = false;
        } else {
            this.q = String.format(getString(R$string.home_rank_page_share_city_info), this.t, this.s, "500+");
            this.v = true;
        }
        this.k.setVisibility(0);
        this.m.setVisibility(8);
        this.j.w(rankListBean);
        invalidateOptionsMenu();
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.home_rank_page);
        oa();
        initView();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.home_rank_tab_menu, menu);
        menu.findItem(R$id.menu_share).setVisible(this.v);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.x.onDestroy();
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.w > 500) {
            if (menuItem.getItemId() == R$id.menu_share) {
                f2b.c("RankPage", "rank share : " + this.p);
                if (this.v) {
                    this.x.s(this.o, this.p, this.q, this.r);
                }
            }
            this.w = jCurrentTimeMillis;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.x.f();
    }

    @Override // com.oplus.aiunit.vision.pf1
    /* renamed from: pa, reason: merged with bridge method [inline-methods] */
    public void setPresenter(hlf hlfVar) {
        this.x = hlfVar;
    }
}
