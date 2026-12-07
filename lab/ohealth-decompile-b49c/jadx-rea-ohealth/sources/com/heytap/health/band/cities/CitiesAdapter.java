package com.heytap.health.band.cities;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.rdn;
import java.util.ArrayList;
import java.util.TimeZone;

/* loaded from: classes8.dex */
public class CitiesAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public ArrayList<CityBean> i = new ArrayList<>();
    public LinearLayoutManager j;
    public c k;

    public class a implements View.OnClickListener {
        public final /* synthetic */ CityBean i;

        public a(CityBean cityBean) {
            this.i = cityBean;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CitiesAdapter.this.k.a(this.i);
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;

        public b(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (TextView) view.findViewById(R$id.tv_desc);
        }
    }

    public interface c {
        void a(CityBean cityBean);
    }

    public CitiesAdapter(LinearLayoutManager linearLayoutManager) {
        this.j = linearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.i.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        b bVar = (b) viewHolder;
        CityBean cityBeanT = t(i);
        bVar.i.setText(cityBeanT.getName());
        bVar.j.setText(rdn.i(rdn.d(TimeZone.getTimeZone(cityBeanT.getTimezone_id()))));
        if (this.k != null) {
            bVar.itemView.setOnClickListener(new a(cityBeanT));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_item_city, viewGroup, false));
    }

    public void setOnItemClickListener(c cVar) {
        this.k = cVar;
    }

    public CityBean t(int i) {
        return this.i.get(i);
    }

    public void u(ArrayList<CityBean> arrayList) {
        this.i.clear();
        if (arrayList != null) {
            this.i.addAll(arrayList);
        }
        notifyDataSetChanged();
    }

    public void v(String str) {
        LinearLayoutManager linearLayoutManager = this.j;
        ArrayList<CityBean> arrayList = this.i;
        if (arrayList == null || arrayList.isEmpty() || linearLayoutManager == null || TextUtils.isEmpty(str)) {
            return;
        }
        String strSubstring = str.substring(0, 1);
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            String first_spell = this.i.get(i).getFirst_spell();
            String first_letter = this.i.get(i).getFirst_letter();
            String strSubstring2 = TextUtils.isEmpty(first_spell) ? "" : first_spell.substring(0, 1);
            f2b.c("CitiesAdapter", "scrollToSection() called with: index = [" + str + "] firstSpell=" + first_spell + " cityFirstSpell=" + strSubstring2 + " letter=" + first_letter);
            if (strSubstring.equalsIgnoreCase(first_letter) || strSubstring.equalsIgnoreCase(strSubstring2)) {
                linearLayoutManager.scrollToPositionWithOffset(i, 0);
                return;
            }
        }
    }
}
