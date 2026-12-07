package com.heytap.health.watch.contactsync.ui.model;

import android.database.Cursor;
import android.provider.ContactsContract;
import android.text.TextUtils;
import android.util.LongSparseArray;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.heytap.health.base.base.BaseApplication;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.watch.contactsync.CMDTransportIntentService;
import com.heytap.health.watch.contactsync.db.ContactSyncDatabase;
import com.heytap.health.watch.contactsync.ui.bean.ContactItemBean;
import com.heytap.health.watch.contactsync.ui.model.ContactViewModel;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.azh;
import com.oplus.aiunit.vision.bn4;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.q44;
import com.oplus.aiunit.vision.udd;
import com.oplus.aiunit.vision.zde;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public class ContactViewModel extends BaseViewModel {
    public MutableLiveData<List<ContactItemBean>> j = new MutableLiveData<>();
    public MutableLiveData<Integer> k = new MutableLiveData<>();
    public io.reactivex.rxjava3.disposables.a l;
    public io.reactivex.rxjava3.disposables.a m;
    public io.reactivex.rxjava3.disposables.a n;
    public io.reactivex.rxjava3.disposables.a o;
    public String p;

    public static class ContactViewModelFactory implements ViewModelProvider.Factory {
        public String a;

        public ContactViewModelFactory(String str) {
            this.a = str;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        @NonNull
        public <T extends ViewModel> T create(@NonNull Class<T> cls) {
            return new ContactViewModel(this.a);
        }
    }

    public interface a {
        void a(boolean z);
    }

    public interface b {
        void a(List<ContactItemBean> list);
    }

    public ContactViewModel(String str) {
        this.p = str;
    }

    public static /* synthetic */ void A(a aVar, Boolean bool) {
        aVar.a(bool.booleanValue());
        q44.a("ContactViewModel", "sendSortMessage-->" + bool, new Object[0]);
    }

    public static /* synthetic */ int F(bn4 bn4Var, bn4 bn4Var2) {
        return bn4Var.d() - bn4Var2.d();
    }

    private List<bn4> H(final String str, final List<bn4> list) {
        final ContactSyncDatabase contactSyncDatabaseJ = ContactSyncDatabase.j(jf8.a());
        return (List) contactSyncDatabaseJ.runInTransaction(new Callable() { // from class: com.oplus.aiunit.vision.n44
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ContactViewModel.o(contactSyncDatabaseJ, str, list);
            }
        });
    }

    private void K(io.reactivex.rxjava3.disposables.a aVar) {
        if (aVar != null) {
            aVar.dispose();
        }
    }

    public static /* synthetic */ List o(ContactSyncDatabase contactSyncDatabase, String str, List list) {
        azh azhVarL = contactSyncDatabase.l();
        azhVarL.x(str);
        azhVarL.a(list);
        return list;
    }

    public static /* synthetic */ List p(ContactSyncDatabase contactSyncDatabase, String str, Long[] lArr, List list) {
        azh azhVarL = contactSyncDatabase.l();
        q44.a("ContactViewModel", "delete success!!!-->" + azhVarL.w(str, lArr), new Object[0]);
        q44.a("ContactViewModel", "update success!!!-->" + azhVarL.v(list), new Object[0]);
        return list;
    }

    public static /* synthetic */ void s(b bVar, List list) {
        q44.a("ContactViewModel", "success!!!--->" + list.toString(), new Object[0]);
        bVar.a(list);
    }

    public static /* synthetic */ int u(LongSparseArray longSparseArray, ContactItemBean contactItemBean, ContactItemBean contactItemBean2) {
        return ((Integer) longSparseArray.get(contactItemBean.get_id(), 0)).intValue() - ((Integer) longSparseArray.get(contactItemBean2.get_id(), 0)).intValue();
    }

    public void G(final List<ContactItemBean> list, final b bVar) {
        K(this.n);
        io.reactivex.rxjava3.disposables.a aVarB = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.b44
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.N(list, addVar);
            }
        }).D0(pz8.a()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.c44
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                ContactViewModel.s(bVar, (List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.d44
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                q44.c("ContactViewModel", ((Throwable) obj).getMessage(), new Object[0]);
            }
        });
        this.n = aVarB;
        n(aVarB);
    }

    public final List<bn4> I(final String str, final Long[] lArr, final List<bn4> list) {
        final ContactSyncDatabase contactSyncDatabaseJ = ContactSyncDatabase.j(jf8.b());
        return (List) contactSyncDatabaseJ.runInTransaction(new Callable() { // from class: com.oplus.aiunit.vision.e44
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ContactViewModel.p(contactSyncDatabaseJ, str, lArr, list);
            }
        });
    }

    public MutableLiveData<Integer> L() {
        return this.k;
    }

    public MutableLiveData<List<ContactItemBean>> M() {
        if (zde.j(9, "android.permission.READ_CONTACTS")) {
            K(this.l);
            io.reactivex.rxjava3.disposables.a aVarB = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.i44
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.O(addVar);
                }
            }).D0(pz8.a()).b(new a04() { // from class: com.oplus.aiunit.vision.j44
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.P((List) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.k44
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    q44.c("ContactViewModel", ((Throwable) obj).getMessage(), new Object[0]);
                }
            });
            this.l = aVarB;
            n(aVarB);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new ContactItemBean(3));
            q44.a("ContactViewModel", "no permission", new Object[0]);
            this.j.setValue(arrayList);
        }
        return this.j;
    }

    public final /* synthetic */ void N(List list, add addVar) throws Throwable {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(list);
        Iterator it = arrayList3.iterator();
        int i = 0;
        while (it.hasNext()) {
            ContactItemBean contactItemBean = (ContactItemBean) it.next();
            if (contactItemBean.isSelect()) {
                arrayList.add(Long.valueOf(contactItemBean.get_id()));
                it.remove();
            } else {
                bn4 bn4Var = new bn4(this.p, contactItemBean.get_id());
                bn4Var.e(contactItemBean.getName());
                bn4Var.f(i);
                arrayList2.add(bn4Var);
                i++;
            }
        }
        int size = arrayList.size();
        Long[] lArr = new Long[size];
        for (int i2 = 0; i2 < size; i2++) {
            lArr[i2] = (Long) arrayList.get(i2);
        }
        q44.a("ContactViewModel", "delete id-->" + Arrays.toString(lArr), new Object[0]);
        if (I(this.p, lArr, arrayList2) != null) {
            if (arrayList3.size() == 0) {
                q44.a("ContactViewModel", "no result", new Object[0]);
                arrayList3.add(new ContactItemBean(4));
            }
            list = arrayList3;
        }
        addVar.onNext(list);
        addVar.onComplete();
    }

    public final /* synthetic */ void O(add addVar) throws Throwable {
        q44.a("ContactViewModel", "get sync contact start!!!", new Object[0]);
        List<bn4> listU = U(this.p);
        ArrayList arrayList = new ArrayList();
        if (listU != null && listU.size() > 0) {
            final LongSparseArray longSparseArray = new LongSparseArray(listU.size());
            StringBuilder sb = new StringBuilder("_id in (");
            ArrayList arrayList2 = new ArrayList();
            for (bn4 bn4Var : listU) {
                sb.append("?,");
                arrayList2.add(bn4Var.a() + "");
                longSparseArray.append(bn4Var.a(), Integer.valueOf(bn4Var.d()));
            }
            sb.deleteCharAt(sb.lastIndexOf(Consistents.CONTACT_DOS)).append(")");
            try {
                Cursor cursorQuery = BaseApplication.a().getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, ContactSelectViewModel.q, sb.toString(), (String[]) arrayList2.toArray(new String[0]), null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        try {
                            ContactItemBean contactItemBean = new ContactItemBean(1);
                            String string = cursorQuery.getString(1);
                            if (TextUtils.isEmpty(string)) {
                                string = "";
                            }
                            contactItemBean.setName(string);
                            contactItemBean.set_id(cursorQuery.getInt(0));
                            arrayList.add(contactItemBean);
                        } finally {
                        }
                    }
                    Collections.sort(arrayList, new Comparator() { // from class: com.oplus.aiunit.vision.m44
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return ContactViewModel.u(longSparseArray, (ContactItemBean) obj, (ContactItemBean) obj2);
                        }
                    });
                    q44.a("ContactViewModel", "query size:" + arrayList.size(), new Object[0]);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception e) {
                q44.a("ContactViewModel", "query ContentResolver error!!!" + e.getMessage(), new Object[0]);
            }
        }
        if (arrayList.size() == 0) {
            q44.a("ContactViewModel", "no result", new Object[0]);
            arrayList.add(new ContactItemBean(4));
        }
        addVar.onNext(arrayList);
        addVar.onComplete();
    }

    public final /* synthetic */ void P(List list) throws Throwable {
        this.j.postValue(list);
    }

    public final /* synthetic */ void Q(add addVar) throws Throwable {
        int i = 0;
        q44.a("ContactViewModel", "update contact start!!!", new Object[0]);
        try {
            List<bn4> listQuery = ContactSyncDatabase.j(jf8.b()).l().query(this.p);
            if (listQuery == null || listQuery.size() <= 0) {
                addVar.onComplete();
                return;
            }
            LongSparseArray longSparseArray = new LongSparseArray(listQuery.size());
            StringBuilder sb = new StringBuilder("_id in (");
            ArrayList arrayList = new ArrayList();
            for (bn4 bn4Var : listQuery) {
                sb.append("?,");
                arrayList.add(bn4Var.a() + "");
                longSparseArray.append(bn4Var.a(), Integer.valueOf(bn4Var.d()));
            }
            sb.deleteCharAt(sb.lastIndexOf(Consistents.CONTACT_DOS)).append(")");
            try {
                Cursor cursorQuery = BaseApplication.a().getContentResolver().query(ContactsContract.Contacts.CONTENT_URI, ContactSelectViewModel.q, sb.toString(), (String[]) arrayList.toArray(new String[0]), null);
                try {
                    ArrayList arrayList2 = new ArrayList();
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            bn4 bn4Var2 = new bn4(this.p, cursorQuery.getInt(0));
                            String string = cursorQuery.getString(1);
                            if (TextUtils.isEmpty(string)) {
                                bn4Var2.e("");
                            } else {
                                bn4Var2.e(string);
                            }
                            Integer num = (Integer) longSparseArray.get(bn4Var2.a());
                            if (num != null) {
                                bn4Var2.f(num.intValue());
                            }
                            arrayList2.add(bn4Var2);
                        }
                    }
                    Collections.sort(arrayList2, new Comparator() { // from class: com.oplus.aiunit.vision.l44
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return ContactViewModel.F((bn4) obj, (bn4) obj2);
                        }
                    });
                    if (arrayList2.size() > 0 && arrayList2.size() != listQuery.size()) {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            ((bn4) it.next()).f(i);
                            i++;
                        }
                    }
                    addVar.onNext(arrayList2);
                    addVar.onComplete();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } finally {
                }
            } catch (Exception e) {
                addVar.onError(e);
            }
        } catch (Exception e2) {
            addVar.onError(e2);
        }
    }

    public final /* synthetic */ udd R(List list) throws Throwable {
        List<bn4> listH = H(this.p, list);
        if (listH == null) {
            return ocd.K(new Exception("db update error!!!!"));
        }
        ArrayList arrayList = new ArrayList();
        for (bn4 bn4Var : listH) {
            ContactItemBean contactItemBean = new ContactItemBean(1);
            contactItemBean.setName(bn4Var.c());
            contactItemBean.set_id(bn4Var.a());
            arrayList.add(contactItemBean);
        }
        return ocd.d0(arrayList);
    }

    public final /* synthetic */ void S(List list) throws Throwable {
        this.j.postValue(list);
    }

    public final /* synthetic */ void T(List list, List list2, add addVar) throws Throwable {
        if (list != null && list2.equals(list)) {
            addVar.onNext(Boolean.FALSE);
            addVar.onComplete();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        int i = 0;
        while (it.hasNext()) {
            ContactItemBean contactItemBean = (ContactItemBean) it.next();
            bn4 bn4Var = new bn4(this.p, contactItemBean.get_id());
            bn4Var.e(contactItemBean.getName());
            bn4Var.f(i);
            arrayList.add(bn4Var);
            i++;
        }
        q44.a("ContactViewModel", "update success!!!-->" + Z(arrayList), new Object[0]);
        addVar.onNext(Boolean.TRUE);
        addVar.onComplete();
    }

    public final List<bn4> U(String str) {
        return ContactSyncDatabase.j(jf8.b()).l().query(str);
    }

    public void V() {
        CMDTransportIntentService.h(jf8.b());
    }

    public void W() {
        CMDTransportIntentService.e(jf8.b());
    }

    public void X() {
        CMDTransportIntentService.c(jf8.b());
    }

    public void Y() {
        K(this.m);
        io.reactivex.rxjava3.disposables.a aVarB = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.x34
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.Q(addVar);
            }
        }).N(new g98() { // from class: com.oplus.aiunit.vision.f44
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.R((List) obj);
            }
        }).D0(pz8.a()).b(new a04() { // from class: com.oplus.aiunit.vision.g44
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.S((List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.h44
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                q44.c("ContactViewModel", ((Throwable) obj).getMessage(), new Object[0]);
            }
        });
        this.m = aVarB;
        n(aVarB);
    }

    public final int Z(List<bn4> list) {
        return ContactSyncDatabase.j(jf8.b()).l().v(list);
    }

    public void a0(final List<ContactItemBean> list, final List<ContactItemBean> list2, final a aVar) {
        K(this.o);
        io.reactivex.rxjava3.disposables.a aVarB = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.y34
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.T(list2, list, addVar);
            }
        }).D0(pz8.a()).b(new a04() { // from class: com.oplus.aiunit.vision.z34
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                ContactViewModel.A(aVar, (Boolean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.a44
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                q44.a("ContactViewModel", "sendSortMessage-->" + ((Throwable) obj).getMessage(), new Object[0]);
            }
        });
        this.o = aVarB;
        n(aVarB);
    }
}
