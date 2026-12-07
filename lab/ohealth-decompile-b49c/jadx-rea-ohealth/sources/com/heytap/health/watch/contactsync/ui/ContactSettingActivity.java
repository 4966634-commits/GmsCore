package com.heytap.health.watch.contactsync.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.ContactsContract;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.permission.PermissionsUtil;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.base.view.dialog.BaseNearAlertDialog;
import com.heytap.health.watch.contactsync.R$drawable;
import com.heytap.health.watch.contactsync.R$id;
import com.heytap.health.watch.contactsync.R$layout;
import com.heytap.health.watch.contactsync.R$menu;
import com.heytap.health.watch.contactsync.R$plurals;
import com.heytap.health.watch.contactsync.R$string;
import com.heytap.health.watch.contactsync.ui.adapter.ContactSettingAdapter;
import com.heytap.health.watch.contactsync.ui.bean.ContactItemBean;
import com.heytap.health.watch.contactsync.ui.model.ContactViewModel;
import com.heytap.health.watch.contactsync.ui.state.AState;
import com.heytap.health.watch.contactsync.ui.state.StateContext;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.qde;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Route(path = "/contacysync/ContactSettingActivity")
/* loaded from: classes2.dex */
public class ContactSettingActivity extends BaseActivity implements View.OnClickListener, PermissionsUtil.PermissionCallbacks, ContactSettingAdapter.a, Handler.Callback {
    public ContactSettingAdapter k;
    public Button l;
    public ContactViewModel m;
    public MenuItem n;
    public TextView o;
    public MenuItem p;
    public StateContext q;
    public TextView r;
    public MenuItem s;
    public COUINavigationView t;
    public ItemTouchHelper u;
    public String v;
    public Drawable w;
    public ArrayList<ContactItemBean> x;
    public Handler i = new Handler(Looper.getMainLooper(), this);
    public boolean j = true;
    public ContentObserver y = new b(null);

    public class a implements Observer<List<ContactItemBean>> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<ContactItemBean> list) throws Resources.NotFoundException {
            if (ContactSettingActivity.this.isDestroyed()) {
                ContactSettingActivity.this.m.M().removeObserver(this);
                return;
            }
            if (list == null || list.isEmpty()) {
                f2b.g("ContactSettingActivity", "itemBeans == null || itemBeans.isEmpty()");
                return;
            }
            ContactSettingActivity.this.cb(list);
            int itemType = list.get(0).getItemType();
            boolean z = itemType == 1;
            AState currState = ContactSettingActivity.this.q.getCurrState();
            if (!currState.isNormal()) {
                if (z) {
                    int i = 0;
                    for (ContactItemBean contactItemBean : ContactSettingActivity.this.k.v()) {
                        for (ContactItemBean contactItemBean2 : list) {
                            if (contactItemBean2.equals(contactItemBean)) {
                                boolean zIsSelect = contactItemBean.isSelect();
                                contactItemBean2.setSelect(zIsSelect);
                                if (zIsSelect) {
                                    i++;
                                }
                            }
                        }
                    }
                    ContactSettingActivity.this.m.L().setValue(Integer.valueOf(i));
                } else {
                    ContactSettingActivity.this.q.changeState(ContactSettingActivity.this.q.getNormalState());
                    ContactSettingActivity contactSettingActivity = ContactSettingActivity.this;
                    contactSettingActivity.Ga(contactSettingActivity.q.getCurrState());
                }
            }
            if (ContactSettingActivity.this.q.getCurrState().isNormal()) {
                if (ContactSettingActivity.this.n != null) {
                    ContactSettingActivity.this.n.setVisible(z);
                }
                if (z) {
                    ContactSettingActivity.this.Sa();
                }
                ContactSettingActivity.this.o.setVisibility(z ? 0 : 8);
                ContactSettingActivity.this.l.setVisibility(itemType != 3 ? 0 : 8);
            }
            ContactSettingActivity.this.k.B(list);
            if (ContactSettingActivity.this.j && currState.isEdit()) {
                ContactSettingActivity.this.Ja();
            }
            ContactSettingActivity.this.j = false;
        }
    }

    public class b extends ContentObserver {
        public b(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            super.onChange(z, uri);
            ContactSettingActivity.this.i.removeCallbacksAndMessages(null);
            ContactSettingActivity.this.i.sendEmptyMessageDelayed(1, 5000L);
        }
    }

    private void Ha() {
        this.m.M().observeForever(new a());
    }

    private void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.watch_contactsync_title));
        ActionMenuView actionMenuView = new ActionMenuView(this);
        this.mToolbar.addView(actionMenuView, 0);
        initToolbar(this.mToolbar, true);
        Menu menu = actionMenuView.getMenu();
        getMenuInflater().inflate(R$menu.watch_contactsync_title_menu_complete, menu);
        MenuItem menuItemFindItem = menu.findItem(R$id.menu_cancel);
        this.p = menuItemFindItem;
        menuItemFindItem.setVisible(false);
        this.r = (TextView) findViewById(R$id.tv_contact_tip);
        TextView textView = (TextView) findViewById(R$id.tv_contact_maxselect);
        this.o = textView;
        textView.setText(getResources().getString(R$string.watch_contactsync_maxselect_tip, 30));
        COUINavigationView cOUINavigationView = (COUINavigationView) findViewById(R$id.bottom_navigation_view);
        this.t = cOUINavigationView;
        cOUINavigationView.f(R$menu.watch_contactsync_bottom_menu);
        Drawable drawable = ContextCompat.getDrawable(this, R$drawable.watch_contacysync_delete);
        this.w = drawable;
        drawable.setAlpha(38);
        MenuItem menuItemFindItem2 = this.t.getMenu().findItem(R$id.bottom_menu);
        this.s = menuItemFindItem2;
        menuItemFindItem2.setTitle(getResources().getString(R$string.watch_contactsync_delete));
        this.s.setIcon(this.w);
        this.s.setEnabled(false);
        Button button = (Button) findViewById(R$id.btn_addcontact);
        this.l = button;
        button.setOnClickListener(this);
        this.m = (ContactViewModel) ViewModelProviders.of(this, new ContactViewModel.ContactViewModelFactory(this.v)).get(ContactViewModel.class);
        RecyclerView recyclerView = (COUIRecyclerView) findViewById(R$id.rv_contact_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        ContactSettingAdapter contactSettingAdapter = new ContactSettingAdapter(this.m);
        this.k = contactSettingAdapter;
        recyclerView.setAdapter(contactSettingAdapter);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new AppItemTouchHelperCallBack(this.k));
        this.u = itemTouchHelper;
        itemTouchHelper.attachToRecyclerView(recyclerView);
        this.k.setAdapterOnClickListener(this);
        this.t.setOnNavigationItemSelectedListener(new BottomNavigationView.b() { // from class: com.oplus.aiunit.vision.w24
            @Override // com.coui.appcompat.material.navigation.NavigationBarView.c
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return this.i.La(menuItem);
            }
        });
        this.p.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.x24
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return this.i.onOptionsItemSelected(menuItem);
            }
        });
        this.m.L().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.y24
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.Ma((Integer) obj);
            }
        });
    }

    @Override // com.heytap.health.watch.contactsync.ui.adapter.ContactSettingAdapter.a
    public void F8(RecyclerView.ViewHolder viewHolder) {
        this.u.startDrag(viewHolder);
    }

    public final void Ga(AState aState) throws Resources.NotFoundException {
        ActionBar supportActionBar = getSupportActionBar();
        f2b.c("ContactSettingActivity", "curr state:" + aState);
        if (aState.isNormal()) {
            this.r.setVisibility(8);
            if (this.k.w()) {
                this.o.setVisibility(8);
            } else {
                this.o.setVisibility(0);
            }
            this.k.H(1);
            this.t.setVisibility(8);
            this.l.setVisibility(0);
            this.p.setVisible(false);
            if (supportActionBar != null) {
                supportActionBar.setDisplayHomeAsUpEnabled(true);
                supportActionBar.setDisplayShowTitleEnabled(true);
            }
        } else {
            this.r.setVisibility(0);
            this.o.setVisibility(8);
            this.k.H(2);
            this.t.setVisibility(0);
            this.l.setVisibility(8);
            this.p.setVisible(true);
            if (supportActionBar != null) {
                supportActionBar.setDisplayHomeAsUpEnabled(false);
                supportActionBar.setDisplayShowTitleEnabled(false);
            }
        }
        bb();
    }

    public final void Ia() throws Resources.NotFoundException {
        bb();
        if (this.q.getCurrState().isEdit()) {
            this.k.H(2);
            Ga(this.q.getCurrState());
        }
    }

    public final void Ja() {
        ArrayList<ContactItemBean> arrayList = this.x;
        if (arrayList == null) {
            this.x = new ArrayList<>(this.k.v());
        } else {
            arrayList.clear();
            this.x.addAll(this.k.v());
        }
    }

    public final /* synthetic */ void Ka(List list) throws Resources.NotFoundException {
        this.k.B(list);
        cb(list);
        this.m.X();
        if (!this.k.w()) {
            this.m.L().postValue(0);
            return;
        }
        Va();
        MenuItem menuItem = this.n;
        if (menuItem != null) {
            menuItem.setVisible(false);
        }
    }

    public final /* synthetic */ boolean La(MenuItem menuItem) {
        if (menuItem.getItemId() != R$id.bottom_menu || Xa()) {
            return true;
        }
        this.m.G(this.k.v(), new ContactViewModel.b() { // from class: com.oplus.aiunit.vision.c34
            @Override // com.heytap.health.watch.contactsync.ui.model.ContactViewModel.b
            public final void a(List list) throws Resources.NotFoundException {
                this.a.Ka(list);
            }
        });
        return true;
    }

    public final /* synthetic */ void Ma(Integer num) {
        this.r.setText(num.intValue() == 0 ? getResources().getString(R$string.watch_contactsync_select_contact) : getResources().getQuantityString(R$plurals.watch_contactsync_select_number_contacts, num.intValue(), num));
        boolean z = num.intValue() != 0;
        this.s.setEnabled(z);
        if (z) {
            this.w.setAlpha(255);
        } else {
            this.w.setAlpha(38);
        }
        this.s.setIcon(this.w);
    }

    public final /* synthetic */ void Na(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        dialogInterface.dismiss();
        Va();
        if (Xa()) {
            Ta();
        } else {
            db();
        }
    }

    public final /* synthetic */ void Oa(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        dialogInterface.dismiss();
        Va();
        Ta();
    }

    public final /* synthetic */ void Pa(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        finish();
    }

    public final /* synthetic */ void Qa(DialogInterface dialogInterface, int i) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", getPackageName(), null));
        startActivity(intent);
        dialogInterface.dismiss();
    }

    public final /* synthetic */ void Ra(boolean z) {
        if (z) {
            this.m.W();
        }
    }

    public final void Sa() {
        Za();
        getContentResolver().registerContentObserver(ContactsContract.Contacts.CONTENT_URI, true, this.y);
    }

    public final void Ta() {
        ArrayList<ContactItemBean> arrayList = this.x;
        boolean z = (arrayList == null || arrayList.isEmpty()) ? false : true;
        f2b.c("ContactSettingActivity", "resetData: " + z);
        if (z) {
            this.k.B(this.x);
        }
    }

    public void Ua(MenuItem menuItem, String str) {
        if (menuItem != null) {
            menuItem.setTitle(str);
        }
    }

    public final void Va() throws Resources.NotFoundException {
        this.q.complete();
        Ga(this.q.getCurrState());
    }

    public final void Wa() throws Resources.NotFoundException {
        if (this.x == null || this.k.v().hashCode() == this.x.hashCode()) {
            Va();
        } else {
            new BaseNearAlertDialog.Builder(this).setTitle(getString(R$string.watch_contactsync_alert_tip)).setPositiveButton(getString(R$string.watch_contactsync_save), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.z24
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
                    this.i.Na(dialogInterface, i);
                }
            }).setNegativeButton(getString(R$string.watch_contactsync_giveup), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.a34
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
                    this.i.Oa(dialogInterface, i);
                }
            }).create().show();
        }
    }

    public final boolean Xa() {
        if (lo4.managerApi.isConnected(this.v)) {
            return false;
        }
        iin.e(getResources().getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
        return true;
    }

    public final void Ya() throws Resources.NotFoundException {
        AlertDismissDialog.Builder builder = new AlertDismissDialog.Builder(this);
        builder.setTitle("").setMessage("").setNegativeButton("", new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.u24
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.Pa(dialogInterface, i);
            }
        }).setPositiveButton("", new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.v24
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.Qa(dialogInterface, i);
            }
        });
        builder.show();
    }

    public final void Za() {
        getContentResolver().unregisterContentObserver(this.y);
    }

    public void ab() {
        this.m.Y();
    }

    public final void bb() throws Resources.NotFoundException {
        String string;
        StateContext stateContext = this.q;
        if (stateContext == null) {
            return;
        }
        AState currState = stateContext.getCurrState();
        if (currState.isNormal()) {
            string = getResources().getString(R$string.watch_contactsync_edit);
        } else if (!currState.isEdit()) {
            return;
        } else {
            string = getResources().getString(R$string.watch_contactsync_save);
        }
        Ua(this.n, string);
    }

    public final void cb(List<ContactItemBean> list) {
        ArrayList<ContactItemBean> arrayList = this.x;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Iterator<ContactItemBean> it = this.x.iterator();
        while (it.hasNext()) {
            if (!list.contains(it.next())) {
                it.remove();
            }
        }
    }

    public final void db() {
        this.m.a0(this.k.v(), this.x, new ContactViewModel.a() { // from class: com.oplus.aiunit.vision.b34
            @Override // com.heytap.health.watch.contactsync.ui.model.ContactViewModel.a
            public final void a(boolean z) {
                this.a.Ra(z);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        ab();
        return true;
    }

    @Override // com.heytap.health.watch.contactsync.ui.adapter.ContactSettingAdapter.a
    public void k1(int i) throws Resources.NotFoundException {
        if (this.q.getCurrState().isNormal()) {
            Ja();
            this.q.doAction(this.k.v(), this.m);
            Ga(this.q.getCurrState());
            this.k.v().get(i).setSelect(true);
            this.m.L().postValue(1);
            this.k.H(2);
        }
    }

    @Override // com.heytap.health.base.permission.PermissionsUtil.PermissionCallbacks
    public void l5(int i, @NonNull List<String> list) throws Resources.NotFoundException {
        if (list.contains("android.permission.READ_CONTACTS")) {
            Ya();
        }
    }

    @Override // com.heytap.health.watch.contactsync.ui.adapter.ContactSettingAdapter.a
    public void l8() {
        qde.c(this).a(100, "android.permission.READ_CONTACTS");
    }

    @Override // com.heytap.health.base.permission.PermissionsUtil.PermissionCallbacks
    public void n9(int i, @NonNull List<String> list) {
        if (list.contains("android.permission.READ_CONTACTS")) {
            this.m.V();
            Sa();
            Ha();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            Ha();
            this.m.X();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws Resources.NotFoundException {
        if (this.q.getCurrState().isNormal()) {
            super.onBackPressed();
        } else {
            Wa();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() != R$id.btn_addcontact || Xa()) {
            return;
        }
        List<ContactItemBean> listV = this.k.v();
        if (listV == null || listV.isEmpty() || listV.get(0).getItemType() != 1) {
            listV = new ArrayList<>();
        }
        ContactSelectActivity.Ba(this, (ArrayList) listV, this.v);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R$layout.watch_contactsync_activity);
        if (bundle != null) {
            this.v = bundle.getString("currentMac", "");
            this.q = (StateContext) bundle.getSerializable("bundle_state");
        } else {
            this.v = getIntent().getStringExtra("currentMac");
            this.q = new StateContext();
        }
        initView();
        Ia();
        Ha();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) throws Resources.NotFoundException {
        getMenuInflater().inflate(R$menu.watch_contactsync_title_edit, menu);
        this.n = menu.findItem(R$id.menu_edit);
        List<ContactItemBean> listV = this.k.v();
        if (listV.size() > 0) {
            this.n.setVisible(listV.get(0).getItemType() == 1);
        }
        bb();
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Za();
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) throws Resources.NotFoundException {
        if (menuItem.getItemId() == R$id.menu_cancel) {
            onBackPressed();
        } else if (!Xa() && menuItem.getItemId() == R$id.menu_edit) {
            if (this.q.getCurrState().isNormal()) {
                Ja();
            } else if (this.q.getCurrState().isEdit()) {
                db();
            }
            this.q.doAction(this.k.v(), this.m);
            Ga(this.q.getCurrState());
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onRequestPermissionsResult(i, strArr, iArr);
        PermissionsUtil.e(i, strArr, iArr, this);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public void onRestoreInstanceState(@NonNull Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        this.v = bundle.getString("currentMac");
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("currentMac", this.v);
        bundle.putSerializable("bundle_state", this.q);
    }
}
