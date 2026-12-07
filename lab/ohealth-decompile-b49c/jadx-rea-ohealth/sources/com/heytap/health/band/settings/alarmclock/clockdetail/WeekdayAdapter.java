package com.heytap.health.band.settings.alarmclock.clockdetail;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.heytap.health.band.R$array;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.oplus.aiunit.vision.ed7;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class WeekdayAdapter extends RecyclerView.Adapter<EditViewHolder> {
    public c l;
    public boolean[] j = new boolean[7];
    public boolean[] k = new boolean[7];
    public String[] i = ed7.a(R$array.band_weekday_list);

    public class EditViewHolder extends RecyclerView.ViewHolder {
        public COUICheckBox i;
        public TextView j;

        public EditViewHolder(@NonNull View view) {
            super(view);
            this.i = (COUICheckBox) view.findViewById(R$id.cb_theme);
            this.j = (TextView) view.findViewById(R$id.tv_weekday);
        }
    }

    public class a implements COUICheckBox.c {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // com.coui.appcompat.checkbox.COUICheckBox.c
        public void a(COUICheckBox cOUICheckBox, int i) {
            if (cOUICheckBox.isPressed()) {
                if (i == 2) {
                    WeekdayAdapter.this.j[this.a] = true;
                } else if (i == 0) {
                    WeekdayAdapter.this.j[this.a] = false;
                }
                if (WeekdayAdapter.this.l != null) {
                    c cVar = WeekdayAdapter.this.l;
                    WeekdayAdapter weekdayAdapter = WeekdayAdapter.this;
                    cVar.onChange(!Arrays.equals(weekdayAdapter.j, weekdayAdapter.k));
                }
            }
        }
    }

    public class b implements View.OnClickListener {
        public final /* synthetic */ int i;
        public final /* synthetic */ EditViewHolder j;

        public b(int i, EditViewHolder editViewHolder) {
            this.i = i;
            this.j = editViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean[] zArr = WeekdayAdapter.this.j;
            int i = this.i;
            boolean z = zArr[i];
            zArr[i] = !z;
            this.j.i.setState(!z ? 2 : 0);
            if (WeekdayAdapter.this.l != null) {
                c cVar = WeekdayAdapter.this.l;
                WeekdayAdapter weekdayAdapter = WeekdayAdapter.this;
                cVar.onChange(!Arrays.equals(weekdayAdapter.j, weekdayAdapter.k));
            }
        }
    }

    public interface c {
        void onChange(boolean z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 7;
    }

    public void setOnSelectChangeListener(c cVar) {
        this.l = cVar;
    }

    public boolean[] t() {
        return this.j;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull EditViewHolder editViewHolder, int i) {
        editViewHolder.j.setText(this.i[i]);
        editViewHolder.i.setState(this.j[i] ? 2 : 0);
        editViewHolder.i.setOnStateChangeListener(new a(i));
        editViewHolder.itemView.setOnClickListener(new b(i, editViewHolder));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public EditViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new EditViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.band_item_clock_weekday, viewGroup, false));
    }

    public void w(boolean[] zArr) {
        this.j = zArr;
        this.k = Arrays.copyOf(zArr, zArr.length);
        notifyDataSetChanged();
    }
}
