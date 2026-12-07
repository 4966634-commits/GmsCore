package com.oplus.aiunit.vision;

import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class sa2 {
    public static int a(int i, int i2) {
        if (i == 1) {
            return 4;
        }
        if (i2 == 0) {
            return 1;
        }
        return i2 == i - 1 ? 3 : 2;
    }

    public static int b(Preference preference) {
        PreferenceGroup parent = preference.getParent();
        int i = 0;
        if (parent == null) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < parent.getPreferenceCount(); i2++) {
            Preference preference2 = parent.getPreference(i2);
            if (preference2.isVisible()) {
                arrayList.add(preference2);
            }
        }
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            if (preference == arrayList.get(i3)) {
                i = i3;
                break;
            }
            i3++;
        }
        Preference preference3 = i > 0 ? (Preference) arrayList.get(i - 1) : null;
        Preference preference4 = i < size - 1 ? (Preference) arrayList.get(i + 1) : null;
        int i4 = (preference3 == null || !c(parent, preference3)) ? 1 : 2;
        return (preference4 == null || !c(parent, preference4)) ? i4 == 1 ? 4 : 3 : i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean c(PreferenceGroup preferenceGroup, Preference preference) {
        return preferenceGroup instanceof PreferenceScreen ? (preference instanceof ta2) && ((ta2) preference).c() : !(preference instanceof PreferenceCategory);
    }

    public static void d(View view, int i) {
        if (view instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view).setPositionInGroup(i);
        }
    }
}
