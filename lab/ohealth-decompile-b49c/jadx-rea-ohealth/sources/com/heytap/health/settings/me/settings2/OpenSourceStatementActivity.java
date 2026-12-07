package com.heytap.health.settings.me.settings2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.watchpair.R$string;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ac0;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.sv0;
import com.oplus.aiunit.vision.wdd;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes11.dex */
public class OpenSourceStatementActivity extends BaseActivity {
    public ListView i;
    public List<String> j = new ArrayList();

    public class a extends BaseAdapter {
        @Override // android.widget.Adapter
        public int getCount() {
            return OpenSourceStatementActivity.this.j.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return OpenSourceStatementActivity.this.j.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            b bVar;
            if (view == null) {
                view = LayoutInflater.from(OpenSourceStatementActivity.this).inflate(R$layout.settings_item_open_source_statement, viewGroup, false);
                bVar = new b();
                bVar.a = (TextView) view.findViewById(R$id.text);
                view.setTag(bVar);
            } else {
                bVar = (b) view.getTag();
            }
            bVar.a.setText(String.valueOf(getItem(i)).replace(".txt", ""));
            return view;
        }

        public a() {
        }
    }

    public class b {
        public TextView a;

        public b() {
        }
    }

    private void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(R$string.settings_open_source_statement);
        ListView listView = (ListView) findViewById(R$id.listview);
        this.i = listView;
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.oplus.aiunit.vision.jmd
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                this.i.sa(adapterView, view, i, j);
            }
        });
        initToolbar(this.mToolbar, true);
    }

    private void ua() {
        ((wdd) ocd.V(ra()).D0(mqh.d()).h0(oc0.b()).P0(sv0.b(ac0.j(this, Lifecycle.Event.ON_DESTROY)))).d(new a04() { // from class: com.oplus.aiunit.vision.imd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.ta((List) obj);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.settings_layout_open_source_statements);
        initView();
        ua();
    }

    public final List<String> ra() {
        try {
            return Arrays.asList(getResources().getAssets().list("open_source_statement"));
        } catch (IOException unused) {
            return new ArrayList();
        }
    }

    public final /* synthetic */ void sa(AdapterView adapterView, View view, int i, long j) {
        OpenSourceStatementDetailActivity.oa(this.mContext, this.j.get(i));
    }

    public final /* synthetic */ void ta(List list) throws Throwable {
        this.j.addAll(list);
        Collections.sort(this.j, new Comparator() { // from class: com.oplus.aiunit.vision.kmd
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((String) obj).compareToIgnoreCase((String) obj2);
            }
        });
        this.i.setAdapter((ListAdapter) new a());
    }
}
