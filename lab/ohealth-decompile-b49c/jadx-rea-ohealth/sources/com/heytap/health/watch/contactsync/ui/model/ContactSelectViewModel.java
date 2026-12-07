package com.heytap.health.watch.contactsync.ui.model;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.watch.contactsync.db.ContactSyncDatabase;
import com.heytap.health.watch.contactsync.ui.bean.ContactItemBean;
import com.heytap.health.watch.contactsync.ui.model.ContactSelectViewModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.azh;
import com.oplus.aiunit.vision.bn4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.q44;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public class ContactSelectViewModel extends BaseViewModel {
    public static final String[] q = {"_id", "display_name"};
    public MutableLiveData<List<ContactItemBean>> j = new MutableLiveData<>();
    public io.reactivex.rxjava3.disposables.a k;
    public Context l;
    public List<ContactItemBean> m;
    public MutableLiveData<List<ContactItemBean>> n;
    public io.reactivex.rxjava3.disposables.a o;
    public String p;

    public static class ContactSelectViewModelFactory implements ViewModelProvider.Factory {
        public Context a;
        public List<ContactItemBean> b;
        public String c;

        public ContactSelectViewModelFactory(Context context, List<ContactItemBean> list, String str) {
            this.a = context;
            this.b = list;
            this.c = str;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends ViewModel> T create(@NonNull Class<T> cls) {
            return new ContactSelectViewModel(this.a, this.b, this.c);
        }
    }

    public class a implements Callable<List<bn4>> {
        public final /* synthetic */ ContactSyncDatabase i;
        public final /* synthetic */ String j;
        public final /* synthetic */ List k;

        public a(ContactSyncDatabase contactSyncDatabase, String str, List list) {
            this.i = contactSyncDatabase;
            this.j = str;
            this.k = list;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<bn4> call() throws Exception {
            azh azhVarL = this.i.l();
            azhVarL.x(this.j);
            azhVarL.a(this.k);
            return this.k;
        }
    }

    public ContactSelectViewModel(Context context, List<ContactItemBean> list, String str) {
        MutableLiveData<List<ContactItemBean>> mutableLiveData = new MutableLiveData<>();
        this.n = mutableLiveData;
        this.l = context;
        this.m = list;
        mutableLiveData.setValue(new ArrayList(this.m));
        this.p = str;
    }

    public static /* synthetic */ void s(Runnable runnable, Integer num) {
        q44.a("ContactSelectViewModel", "insert success!! size:" + num, new Object[0]);
        runnable.run();
    }

    public final /* synthetic */ void A(String str, add addVar) throws Throwable {
        try {
            Cursor cursorQuery = this.l.getContentResolver().query(TextUtils.isEmpty(str) ? ContactsContract.Contacts.CONTENT_URI : Uri.withAppendedPath(ContactsContract.Contacts.CONTENT_FILTER_URI, Uri.encode(str)), q, null, null, "sort_key");
            if (cursorQuery != null) {
                try {
                    ArrayList arrayList = new ArrayList(this.m);
                    ArrayList arrayList2 = new ArrayList(this.n.getValue());
                    q44.a("ContactSelectViewModel", "query-->key:" + str + "     preselectsize:" + arrayList.size(), new Object[0]);
                    ArrayList arrayList3 = new ArrayList();
                    while (cursorQuery.moveToNext()) {
                        ContactItemBean contactItemBean = new ContactItemBean(1);
                        contactItemBean.set_id(cursorQuery.getInt(0));
                        String string = cursorQuery.getString(1);
                        if (TextUtils.isEmpty(string)) {
                            contactItemBean.setName("");
                        } else {
                            contactItemBean.setName(string);
                        }
                        if (arrayList.remove(contactItemBean)) {
                            contactItemBean.setSelect(true);
                            contactItemBean.setPreSelect(true);
                            arrayList2.remove(contactItemBean);
                        } else {
                            contactItemBean.setSelect(arrayList2.remove(contactItemBean));
                        }
                        arrayList3.add(contactItemBean);
                    }
                    if (arrayList3.size() == 0) {
                        arrayList3.add(new ContactItemBean(2));
                    }
                    q44.a("ContactSelectViewModel", "query-->key:" + str + "     query done size:" + arrayList3.size(), new Object[0]);
                    addVar.onNext(arrayList3);
                } finally {
                }
            }
            addVar.onComplete();
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e) {
            addVar.onError(e);
        }
    }

    public final /* synthetic */ void B(List list) throws Throwable {
        this.j.postValue(list);
    }

    public void C() {
        D("");
    }

    public void D(final String str) {
        w(this.k);
        io.reactivex.rxjava3.disposables.a aVarB = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.o24
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.A(str, addVar);
            }
        }).D0(pz8.a()).b(new a04() { // from class: com.oplus.aiunit.vision.p24
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.B((List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.q24
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                q44.c("ContactSelectViewModel", ((Throwable) obj).getMessage(), new Object[0]);
            }
        });
        this.k = aVarB;
        n(aVarB);
    }

    @Override // com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.l = null;
    }

    public List<bn4> v(String str, List<bn4> list) {
        ContactSyncDatabase contactSyncDatabaseJ = ContactSyncDatabase.j(jf8.a());
        return (List) contactSyncDatabaseJ.runInTransaction(new a(contactSyncDatabaseJ, str, list));
    }

    public final void w(io.reactivex.rxjava3.disposables.a aVar) {
        if (aVar != null) {
            aVar.dispose();
        }
    }

    public MutableLiveData<List<ContactItemBean>> x() {
        return this.n;
    }

    public void y(final Runnable runnable) {
        w(this.o);
        io.reactivex.rxjava3.disposables.a aVarB = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.r24
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.z(addVar);
            }
        }).D0(pz8.a()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.s24
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                ContactSelectViewModel.s(runnable, (Integer) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.t24
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                q44.c("ContactSelectViewModel", ((Throwable) obj).getMessage(), new Object[0]);
            }
        });
        this.o = aVarB;
        n(aVarB);
    }

    public final /* synthetic */ void z(add addVar) throws Throwable {
        int i = 0;
        q44.a("ContactSelectViewModel", "insert contact start!!!", new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (ContactItemBean contactItemBean : x().getValue()) {
            bn4 bn4Var = new bn4(this.p, contactItemBean.get_id());
            bn4Var.f(i);
            bn4Var.e(contactItemBean.getName());
            arrayList.add(bn4Var);
            i++;
        }
        List<bn4> listV = v(this.p, arrayList);
        if (listV == null) {
            addVar.onError(new Exception("db insert error!!!"));
        } else {
            addVar.onNext(Integer.valueOf(listV.size()));
            addVar.onComplete();
        }
    }
}
