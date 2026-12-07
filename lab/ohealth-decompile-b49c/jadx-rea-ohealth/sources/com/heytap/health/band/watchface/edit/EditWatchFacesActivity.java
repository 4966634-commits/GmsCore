package com.heytap.health.band.watchface.edit;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$menu;
import com.heytap.health.band.R$plurals;
import com.heytap.health.band.R$string;
import com.heytap.health.band.watchface.edit.EditWatchFacesAdapter;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.cto;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.inp;
import com.oplus.aiunit.vision.n11;
import com.oplus.aiunit.vision.r11;
import com.oplus.aiunit.vision.u11;
import com.oplus.aiunit.vision.v11;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public class EditWatchFacesActivity extends BaseActivity implements EditWatchFacesAdapter.e {
    public MenuItem i;
    public EditWatchFacesAdapter j;
    public ItemTouchHelper k;
    public List<cto> m;
    public String n;
    public boolean o;
    public List<cto> l = new ArrayList();
    public r11 p = new a();

    public class a extends n11 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void a(String str, List<cto> list) {
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void c(String str, List<cto> list) {
            EditWatchFacesActivity.this.m = list;
            EditWatchFacesActivity.this.j.I(list);
            EditWatchFacesActivity.this.i.setEnabled(false);
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void d(String str, List<cto> list, int i) {
            EditWatchFacesActivity.this.m = list;
            EditWatchFacesActivity.this.j.I(list);
            EditWatchFacesActivity.this.i.setEnabled(false);
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void e(String str, List<cto> list) {
            EditWatchFacesActivity.this.j.J(list);
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void f(String str, int i, int i2) {
            if (i == 1 || i == 3) {
                EditWatchFacesActivity.this.j.I(EditWatchFacesActivity.this.m);
                iin.e(v11.e(i2));
            }
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void g(String str, List<cto> list) {
            if (str.equals(EditWatchFacesActivity.this.n)) {
                EditWatchFacesActivity.this.j.J(list);
            }
        }
    }

    public class b implements EditWatchFacesAdapter.f {
        public b() {
        }

        @Override // com.heytap.health.band.watchface.edit.EditWatchFacesAdapter.f
        public void a(List<cto> list) {
            EditWatchFacesActivity.this.l = list;
            if (list.size() > 0) {
                EditWatchFacesActivity.this.i.setEnabled(true);
            } else {
                EditWatchFacesActivity.this.i.setEnabled(false);
            }
        }

        @Override // com.heytap.health.band.watchface.edit.EditWatchFacesAdapter.f
        public void u(List<cto> list) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                arrayList.add(list.get(i).j().getWatchDialId());
            }
            u11.v(EditWatchFacesActivity.this.n).Q(arrayList, EditWatchFacesActivity.this.p);
        }
    }

    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            ArrayList<String> arrayListXa = EditWatchFacesActivity.this.xa();
            u11.v(EditWatchFacesActivity.this.n).n(arrayListXa, EditWatchFacesActivity.this.p);
            EditWatchFacesActivity.this.Aa(arrayListXa);
            dialogInterface.dismiss();
        }
    }

    private void j0() {
        new AlertDismissDialog.Builder(this).setTitle(getResources().getQuantityString(R$plurals.band_face_remove_form_my_message, xa().size())).setPositiveButton(getString(R$string.band_face_remove_form_my), new d()).setNegativeButton(getString(R$string.band_oobe_phone_wear_cancle), new c()).create().show();
    }

    public static Intent ya(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) EditWatchFacesActivity.class);
        intent.putExtra(IDeviceEvent.FLAG_MAC, str);
        return intent;
    }

    private void za() {
        List<cto> listY = u11.v(this.n).y();
        this.m = listY;
        if (listY == null) {
            u11.v(this.n).x(this.p);
        } else {
            this.j.I(listY);
            u11.v(this.n).i(this.p);
        }
    }

    public final void Aa(List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            sb.append(Consistents.CONTACT_DOS);
        }
        dxg.h("1001321", sb.toString().substring(0, r1.length() - 1));
    }

    @Override // com.heytap.health.band.watchface.edit.EditWatchFacesAdapter.e
    public void b(RecyclerView.ViewHolder viewHolder) {
        cto ctoVarY;
        int adapterPosition = viewHolder.getAdapterPosition();
        EditWatchFacesAdapter editWatchFacesAdapter = this.j;
        if (editWatchFacesAdapter != null && (ctoVarY = editWatchFacesAdapter.y(adapterPosition)) != null) {
            HashMap map = new HashMap();
            map.put("type", String.valueOf(ctoVarY.m()));
            map.put("second", String.valueOf(adapterPosition));
            dxg.g("1001322", map);
        }
        this.o = true;
        this.k.startDrag(viewHolder);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.band_face_edit));
        initToolbar(this.mToolbar, true);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.rv_face);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.j = new EditWatchFacesAdapter(this, this, this.n);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new SimpleItemTouchHelperCallBack(this.j));
        this.k = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(recyclerView);
        this.j.F(new b());
        recyclerView.setAdapter(this.j);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().getDecorView().setBackgroundColor(getColor(R$color.lib_base_white));
        setContentView(R$layout.band_face_edit);
        String stringExtra = getIntent().getStringExtra(IDeviceEvent.FLAG_MAC);
        this.n = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            finish();
        } else {
            initView();
            za();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.band_face_menu_overview_edit, menu);
        MenuItem menuItemFindItem = menu.findItem(R$id.menu_submit);
        this.i = menuItemFindItem;
        menuItemFindItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            u11.v(this.n).H(this.p);
        } catch (Exception e) {
            inp.e("EditWatchFacesActivity", "onDestroy Exception " + e);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        if (menuItem.getItemId() == R$id.menu_submit) {
            j0();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public final ArrayList<String> xa() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < this.l.size(); i++) {
            arrayList.add(this.l.get(i).j().getWatchDialId());
        }
        return arrayList;
    }
}
