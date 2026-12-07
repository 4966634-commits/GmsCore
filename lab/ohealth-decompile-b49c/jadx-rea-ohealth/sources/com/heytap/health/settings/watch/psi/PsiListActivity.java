package com.heytap.health.settings.watch.psi;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.oplus.aiunit.vision.f2b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class PsiListActivity extends BaseActivity {
    public ListView i;
    public String l;
    public List<String> j = new ArrayList();
    public List<String> k = new ArrayList();
    public BaseAdapter m = new a();

    public class a extends BaseAdapter {
        public a() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return PsiListActivity.this.k.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return PsiListActivity.this.k.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return 0L;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            b bVar;
            if (view == null) {
                view = LayoutInflater.from(PsiListActivity.this).inflate(R$layout.settings_watch_more_settings_item_common, (ViewGroup) null);
                bVar = new b();
                bVar.a = (TextView) view.findViewById(R$id.tv_title);
                view.setTag(bVar);
            } else {
                bVar = (b) view.getTag();
            }
            bVar.a.setText(String.valueOf(getItem(i)));
            return view;
        }
    }

    public static class b {
        public TextView a;

        public b() {
        }
    }

    private void init() throws IOException {
        initView();
        this.l = getString(R$string.settings_psi_path);
        f2b.o("PsiActivity", "init | mPath=" + this.l);
        sa();
    }

    private void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.settings_psi));
        initToolbar(this.mToolbar, true);
        ListView listView = (ListView) findViewById(R$id.listview);
        this.i = listView;
        listView.setAdapter((ListAdapter) this.m);
        this.i.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.oplus.aiunit.vision.c4f
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
                this.i.ra(adapterView, view, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ra(AdapterView adapterView, View view, int i, long j) {
        PsiDetailActivity.pa(this, "file:///android_asset/" + this.l + "/" + String.valueOf(this.j.get(i)).replace(" ", "_") + ".html", String.valueOf(this.m.getItem(i)));
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws IOException {
        super.onCreate(bundle);
        setContentView(R$layout.settings_activity_psi);
        init();
    }

    public final String qa(String str) {
        String string = TextUtils.equals(str, "Health and Safety") ? getString(R$string.settings_Health_and_Safety) : TextUtils.equals(str, "Safety Precautions") ? getString(R$string.settings_Safety_Precautions) : TextUtils.equals(str, "Statement") ? getString(R$string.settings_Statement) : str;
        f2b.o("PsiActivity", "convertTitle name=" + str + " title=" + string);
        return string;
    }

    public final void sa() throws IOException {
        String[] list = new String[0];
        try {
            list = getAssets().list(this.l);
        } catch (IOException unused) {
        }
        if (list != null) {
            for (String str : list) {
                String strReplace = str.substring(0, str.lastIndexOf(".")).replace("_", " ");
                String strQa = qa(strReplace);
                this.j.add(strReplace);
                this.k.add(strQa);
                f2b.o("PsiActivity", "loadFileFromAssets f=" + str + " name=" + strReplace + " title=" + strQa);
            }
        }
        this.m.notifyDataSetChanged();
    }
}
