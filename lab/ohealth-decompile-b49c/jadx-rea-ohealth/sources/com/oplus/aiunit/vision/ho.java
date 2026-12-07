package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.heytap.health.base.view.ShadowLayout;
import com.heytap.health.operations.bean.MedalListBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class ho extends nf9 implements jo, AdapterView.OnItemClickListener, View.OnClickListener {
    public io j;
    public Context k;
    public ShadowLayout l;
    public GridView m;
    public a n;

    public static class a extends BaseAdapter {
        public Context i;
        public List<MedalListBean> j;

        public a(List<MedalListBean> list, Context context) {
            c(list);
            this.i = context;
        }

        @Override // android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MedalListBean getItem(int i) {
            return this.j.get(i);
        }

        public final void c(List<MedalListBean> list) {
            this.j = list;
        }

        public void d(List<MedalListBean> list) {
            c(list);
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.j.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(com.heytap.health.home.impl.R$layout.home_card_achievement_item, viewGroup, false);
            }
            ImageView imageView = (ImageView) view.findViewById(com.heytap.health.home.impl.R$id.achievement_image);
            MedalListBean item = getItem(i);
            if (item.getGrayImageUrl() == null) {
                imageView.setImageResource(com.heytap.health.home.impl.R$drawable.home_medal_default_bg);
                return view;
            }
            String grayImageUrl = "";
            if (item.getGetResult() == 1) {
                if (item.getImageUrl() != null) {
                    grayImageUrl = item.getImageUrl();
                }
            } else if (item.getGrayImageUrl() != null) {
                grayImageUrl = item.getGrayImageUrl();
            }
            xyg xygVar = new xyg();
            int i2 = com.heytap.health.home.impl.R$drawable.home_medal_default_bg;
            m3a.i(this.i, grayImageUrl, imageView, xygVar.d0(i2).j(i2));
            COUIHintRedDot cOUIHintRedDot = (COUIHintRedDot) view.findViewById(com.heytap.health.home.impl.R$id.achievement_red_dot);
            if (!item.homeNeedRedDot()) {
                cOUIHintRedDot.setVisibility(8);
                return view;
            }
            cOUIHintRedDot.setPointMode(1);
            cOUIHintRedDot.setVisibility(0);
            return view;
        }
    }

    public ho(Context context) {
        super(context);
        this.k = context;
    }

    private void m() {
        this.j = new ir(this.k, this);
        e();
    }

    private void n(View view) {
        this.l = (ShadowLayout) view.findViewById(com.heytap.health.home.impl.R$id.card_achievement_layout);
        this.m = (GridView) view.findViewById(com.heytap.health.home.impl.R$id.achievement_grid);
        this.l.setOnClickListener(this);
        this.m.setOnItemClickListener(this);
        a aVar = new a(q(), this.k);
        this.n = aVar;
        this.m.setAdapter((ListAdapter) aVar);
    }

    @Override // com.oplus.aiunit.vision.jo
    public void D5(List<MedalListBean> list) {
        f2b.u("AchievementCard", "updateAchievements()");
        if (list == null || list.isEmpty()) {
            list = new ArrayList<>();
            for (int i = 0; i < 4; i++) {
                list.add(new MedalListBean());
            }
        }
        this.n.d(list);
        this.n.notifyDataSetChanged();
    }

    @Override // com.oplus.aiunit.vision.nf9
    public void b() {
        super.b();
        this.j.onDestroy();
    }

    @Override // com.oplus.aiunit.vision.nf9
    public void c(boolean z) {
        super.c(z);
        if (z) {
            return;
        }
        e();
    }

    @Override // com.oplus.aiunit.vision.nf9
    public void e() {
        super.e();
        this.j.k0();
    }

    @Override // com.oplus.aiunit.vision.nf9
    public void g() {
        super.g();
    }

    @Override // com.oplus.aiunit.vision.nf9
    public void j() {
        super.j();
        m();
    }

    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void o(int i) {
        String code = this.n.getItem(i).getCode();
        MedalListBean item = this.n.getItem(i);
        if (TextUtils.isEmpty(code)) {
            iin.d(this.k.getString(com.heytap.health.home.impl.R$string.home_achievement_error));
        } else {
            this.j.W(item);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == com.heytap.health.home.impl.R$id.card_achievement_layout) {
            this.j.w();
        }
    }

    @Override // com.oplus.aiunit.vision.mf9
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(com.heytap.health.home.impl.R$layout.home_card_achievement, viewGroup, false);
        n(viewInflate);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, final int i, long j) {
        if (!xye.f()) {
            o(i);
        } else {
            xye.g(new iv9() { // from class: com.oplus.aiunit.vision.go
                @Override // com.oplus.aiunit.vision.iv9
                public final void a() {
                    this.a.o(i);
                }
            });
            xye.i();
        }
    }

    public List<MedalListBean> q() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new MedalListBean());
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.pf1
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public void setPresenter(io ioVar) {
        this.j = ioVar;
    }
}
