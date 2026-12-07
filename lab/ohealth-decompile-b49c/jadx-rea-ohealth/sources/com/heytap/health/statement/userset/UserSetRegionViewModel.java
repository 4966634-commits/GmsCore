package com.heytap.health.statement.userset;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.e8o;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f8o;
import com.oplus.aiunit.vision.koe;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes11.dex */
public class UserSetRegionViewModel extends AndroidViewModel {
    public MutableLiveData<List<e8o>> i;

    public UserSetRegionViewModel(@NonNull Application application) {
        super(application);
        this.i = new MutableLiveData<>();
    }

    public String o(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strA = koe.a(String.valueOf(str.charAt(0)));
        return TextUtils.isEmpty(strA) ? "0" : String.valueOf(strA.charAt(0)).toUpperCase();
    }

    public MutableLiveData<List<e8o>> p() {
        return this.i;
    }

    public final List<e8o> r(List<e8o> list) {
        if (list == null) {
            return list;
        }
        String strM = bra.m();
        boolean z = strM.startsWith("zh-") || strM.startsWith("en-");
        f2b.o("UserSetRegionViewModel", "groupAndSort | locale=" + strM + " needSpell=" + z);
        if (!bra.m().startsWith("zh-")) {
            Collections.sort(list, new Comparator() { // from class: com.oplus.aiunit.vision.r8o
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((e8o) obj).b().compareTo(((e8o) obj2).b());
                }
            });
        }
        if (!z) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        char c = 0;
        for (e8o e8oVar : list) {
            String upperCase = strM.startsWith("en-") ? e8oVar.b().substring(0, 1).toUpperCase() : o(e8oVar.b());
            if (upperCase != null) {
                char cCharAt = upperCase.charAt(0);
                if (cCharAt != c) {
                    e8o e8oVar2 = new e8o(upperCase, "", "");
                    e8oVar2.g(true);
                    arrayList.add(e8oVar2);
                }
                arrayList.add(e8oVar);
                c = cCharAt;
            }
        }
        return arrayList;
    }

    public void s(Context context) {
        f2b.o("UserSetRegionViewModel", "UserSetRegionViewModel queryData start");
        this.i.postValue(r(f8o.b(context)));
    }
}
