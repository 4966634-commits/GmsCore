package com.heytap.health.base.permission;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.heytap.health.base.permission.b;
import com.oplus.aiunit.vision.f2b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class ResultFragment extends Fragment {
    public Map<Integer, b.InterfaceC0321b> i = new HashMap();
    public Map<Integer, b.a> j = new HashMap();
    public Map<Integer, b.c> k = new HashMap();

    public void g0(@NonNull String[] strArr, int i, b.a aVar) {
        boolean z = true;
        for (String str : strArr) {
            if (!b.a(getContext(), str)) {
                z = false;
            }
        }
        if (z) {
            aVar.a(Arrays.asList(strArr), Collections.EMPTY_LIST);
        } else {
            this.j.put(Integer.valueOf(i), aVar);
            requestPermissions(strArr, i);
        }
    }

    public void h0(Intent intent, int i, b.InterfaceC0321b interfaceC0321b) {
        this.i.put(Integer.valueOf(i), interfaceC0321b);
        startActivityForResult(intent, i);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        b.InterfaceC0321b interfaceC0321bRemove = this.i.remove(Integer.valueOf(i));
        if (interfaceC0321bRemove != null) {
            interfaceC0321bRemove.d(i, i2, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (iArr.length > 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            boolean z = true;
            for (int i2 = 0; i2 < iArr.length; i2++) {
                if (iArr[i2] == -1) {
                    arrayList.add(strArr[i2]);
                    z = false;
                } else {
                    arrayList2.add(strArr[i2]);
                }
            }
            b.a aVarRemove = this.j.remove(Integer.valueOf(i));
            b.c cVarRemove = this.k.remove(Integer.valueOf(i));
            if (cVarRemove != null) {
                cVarRemove.a(z);
            }
            if (aVarRemove != null) {
                f2b.o("ResultFragment", "onRequestPermissionsResult: deniedList = " + arrayList.toString() + "  grantedList = " + arrayList2.toString());
                aVarRemove.a(arrayList2, arrayList);
            }
        }
    }
}
