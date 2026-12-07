package com.heytap.health.watch.contactsync.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.material.bottomnavigation.BottomNavigationView;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.watch.contactsync.R$drawable;
import com.heytap.health.watch.contactsync.R$id;
import com.heytap.health.watch.contactsync.R$layout;
import com.heytap.health.watch.contactsync.R$menu;
import com.heytap.health.watch.contactsync.R$plurals;
import com.heytap.health.watch.contactsync.ui.ContactSelectActivity;
import com.heytap.health.watch.contactsync.ui.adapter.ContactSelectAdapter;
import com.heytap.health.watch.contactsync.ui.bean.ContactItemBean;
import com.heytap.health.watch.contactsync.ui.model.ContactSelectViewModel;
import com.oplus.aiunit.vision.ela;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.lo4;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class ContactSelectActivity extends BaseActivity implements View.OnClickListener {
    public ContactSelectAdapter i;
    public ContactSelectViewModel j;
    public EditText k;
    public TextView l;
    public Group m;
    public TextView n;
    public TextView o;
    public COUINavigationView p;
    public MenuItem q;
    public View r;
    public View s;
    public List<ContactItemBean> t;
    public View u;
    public String v;
    public Drawable w;

    public class a implements RecyclerView.OnItemTouchListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public boolean onInterceptTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            ela.a(ContactSelectActivity.this.k);
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onRequestDisallowInterceptTouchEvent(boolean z) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        public void onTouchEvent(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        }
    }

    public class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ContactSelectActivity.this.za(editable.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public class c implements BottomNavigationView.b {
        public c() {
        }

        public final /* synthetic */ void b() {
            ContactSelectActivity.this.setResult(-1);
            ContactSelectActivity.this.finish();
        }

        @Override // com.coui.appcompat.material.navigation.NavigationBarView.c
        public boolean onNavigationItemSelected(@NotNull MenuItem menuItem) {
            if (menuItem.getItemId() == R$id.bottom_menu) {
                if (!lo4.managerApi.isConnected(ContactSelectActivity.this.v)) {
                    iin.e(ContactSelectActivity.this.getResources().getString(R$string.lib_base_device_disconnected_retry_later));
                    return true;
                }
                ContactSelectActivity.this.j.y(new Runnable() { // from class: com.oplus.aiunit.vision.l24
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.b();
                    }
                });
            }
            return true;
        }
    }

    public static void Ba(AppCompatActivity appCompatActivity, ArrayList<ContactItemBean> arrayList, String str) {
        Intent intent = new Intent(appCompatActivity, (Class<?>) ContactSelectActivity.class);
        intent.putExtra("bundle_preselect", arrayList);
        intent.putExtra("currentMac", str);
        appCompatActivity.startActivityForResult(intent, 100);
    }

    private void init() {
        this.t = (ArrayList) getIntent().getSerializableExtra("bundle_preselect");
        this.v = getIntent().getStringExtra("currentMac");
    }

    private void initView() {
        this.u = findViewById(R$id.cl_contactselect_search);
        this.k = (EditText) findViewById(R$id.et_contactselect_search);
        this.l = (TextView) findViewById(R$id.tv_contactselect_searchtip);
        this.n = (TextView) findViewById(R$id.tv_contactselect_allcontact);
        this.o = (TextView) findViewById(R$id.tv_contactselect_cancel);
        this.m = (Group) findViewById(R$id.group_contactselect_top);
        this.r = findViewById(R$id.iv_contactselect_clear);
        View viewFindViewById = findViewById(R$id.view_mask);
        this.s = viewFindViewById;
        viewFindViewById.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.i24
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ContactSelectActivity.oa(view, motionEvent);
            }
        });
        Drawable drawable = ContextCompat.getDrawable(this, R$drawable.watch_contactsync_add_icon);
        this.w = drawable;
        drawable.setAlpha(38);
        COUINavigationView cOUINavigationView = (COUINavigationView) findViewById(R$id.bottom_navigation_view);
        this.p = cOUINavigationView;
        cOUINavigationView.f(R$menu.watch_contactsync_bottom_menu);
        this.p.setVisibility(8);
        MenuItem menuItemFindItem = this.p.getMenu().findItem(R$id.bottom_menu);
        this.q = menuItemFindItem;
        menuItemFindItem.setTitle(getResources().getString(com.heytap.health.watch.contactsync.R$string.watch_contactsync_finishadd));
        this.q.setIcon(this.w);
        this.q.setEnabled(false);
        this.j = (ContactSelectViewModel) ViewModelProviders.of(this, new ContactSelectViewModel.ContactSelectViewModelFactory(this, this.t, this.v)).get(ContactSelectViewModel.class);
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) findViewById(R$id.rv_search_list);
        cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        cOUIRecyclerView.addItemDecoration(new ContactItemDecoration(this));
        cOUIRecyclerView.addOnItemTouchListener(new a());
        ContactSelectAdapter contactSelectAdapter = new ContactSelectAdapter(this.j);
        this.i = contactSelectAdapter;
        cOUIRecyclerView.setAdapter(contactSelectAdapter);
        this.j.j.observe(this, new Observer() { // from class: com.oplus.aiunit.vision.j24
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) throws Resources.NotFoundException {
                this.i.xa((List) obj);
            }
        });
        this.j.x().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.k24
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.ya((List) obj);
            }
        });
    }

    public static /* synthetic */ boolean oa(View view, MotionEvent motionEvent) {
        return true;
    }

    private void va() {
        this.j.C();
    }

    public final void Aa(boolean z) {
        if (z) {
            ela.b(this.k);
            this.m.setVisibility(8);
            this.u.setVisibility(0);
            this.s.setVisibility(0);
            return;
        }
        this.k.setText("");
        ela.a(this.k);
        this.m.setVisibility(0);
        this.u.setVisibility(8);
        this.s.setVisibility(8);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.m.getVisibility() == 8) {
            Aa(false);
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.tv_contactselect_searchtip) {
            Aa(true);
            return;
        }
        if (id == R$id.tv_contactselect_cancel) {
            finish();
        } else if (id == R$id.tv_contactselect_search_cancel) {
            Aa(false);
        } else if (id == R$id.iv_contactselect_clear) {
            this.k.setText("");
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.watch_contactsync_contactselect);
        init();
        initView();
        wa();
        va();
    }

    public final void wa() {
        this.o.setOnClickListener(this);
        this.l.setOnClickListener(this);
        this.r.setOnClickListener(this);
        findViewById(R$id.tv_contactselect_search_cancel).setOnClickListener(this);
        this.k.addTextChangedListener(new b());
        this.p.setOnNavigationItemSelectedListener(new c());
    }

    public final /* synthetic */ void xa(List list) throws Resources.NotFoundException {
        int i = 0;
        if (((ContactItemBean) list.get(0)).getItemType() == 1) {
            int size = list.size();
            if (this.p.getVisibility() != 0) {
                this.p.setVisibility(0);
            }
            i = size;
        } else if (this.p.getVisibility() != 8) {
            this.p.setVisibility(8);
        }
        String quantityString = getResources().getQuantityString(R$plurals.watch_contactsync_contacts_search, i, Integer.valueOf(i));
        this.l.setText(quantityString);
        this.k.setHint(quantityString);
        this.i.w(list);
    }

    public final /* synthetic */ void ya(List list) {
        int size = list.size();
        this.n.setText(size == 0 ? getResources().getString(com.heytap.health.watch.contactsync.R$string.watch_contactsync_select_contact) : getResources().getQuantityString(R$plurals.watch_contactsync_select_number_contacts, size, Integer.valueOf(size)));
        if (size > 30) {
            iin.e(getString(com.heytap.health.watch.contactsync.R$string.watch_contactsync_select_max, 30));
        }
        boolean z = (size == 0 || size > 30 || size == this.t.size()) ? false : true;
        this.q.setEnabled(z);
        if (z) {
            this.w.setAlpha(255);
        } else {
            this.w.setAlpha(38);
        }
        this.q.setIcon(this.w);
    }

    public final void za(String str) {
        if (TextUtils.isEmpty(str)) {
            this.s.setVisibility(0);
            this.r.setVisibility(8);
        } else {
            this.s.setVisibility(8);
            this.r.setVisibility(0);
        }
        ContactSelectViewModel contactSelectViewModel = this.j;
        if (contactSelectViewModel != null) {
            contactSelectViewModel.D(str);
        }
    }
}
