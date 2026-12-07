package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.R;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.base.permission.PermissionsUtil;
import com.heytap.health.base.permission.a;
import com.heytap.health.base.permission.b;
import com.heytap.health.base.permission.wxbpermission.PermissionExplanation;
import com.heytap.health.base.step.StepService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class zde {
    public static final String e = "zde";
    public final d a;
    public final List<String> b;
    public final a.C0319a c;
    public final a.b d;

    public class a implements a.b {
        public a() {
        }

        @Override // com.heytap.health.base.permission.a.b
        public void a() {
            zde.this.y(true);
            if (zde.this.a.i != null) {
                zde.this.a.i.a();
            }
        }

        @Override // com.heytap.health.base.permission.a.b
        public void b() {
            if (zde.this.a.i != null) {
                zde.this.a.i.b();
            }
        }
    }

    public class b implements b.a {
        public final /* synthetic */ AppCompatActivity a;

        public b(AppCompatActivity appCompatActivity) {
            this.a = appCompatActivity;
        }

        @Override // com.heytap.health.base.permission.b.a
        public void a(@NonNull List<String> list, @NonNull List<String> list2) {
            rj8.a(list, list2);
            b(list2);
            c(list);
        }

        public final void b(List<String> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            new d(this.a, zde.this.a.b).p(zde.this.a.f).l(true).s(this.a.getString(com.heytap.health.base.R$string.lib_base_perms_dialog_title)).q(this.a.getString(com.heytap.health.base.R$string.lib_base_go_setting)).m(this.a.getString(com.heytap.health.base.R$string.lib_base_not_yet_permission)).n(zde.this.a.i).t();
        }

        public final void c(List<String> list) {
            new c(list);
            if (list != null && list.size() == zde.this.b.size()) {
                zde.this.a.i.a();
            }
        }
    }

    public static class c {
        public c(List<String> list) {
            if (list == null) {
                return;
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals("android.permission.ACTIVITY_RECOGNITION", it.next())) {
                    ((StepService) u1.c().a("/sports/step").navigation()).init(jf8.a());
                    return;
                }
            }
        }
    }

    public static class d {
        public final AppCompatActivity a;
        public final int b;
        public f i;
        public String c = jf8.a().getString(com.heytap.health.base.R$string.lib_base_sports_permission_notice_t);
        public String d = jf8.a().getString(com.heytap.health.base.R$string.lib_base_not_yet_permission);
        public String e = jf8.a().getString(com.heytap.health.base.R$string.lib_base_sports_permission_notice_pb);
        public final Map<String, e> f = new HashMap();
        public String[] g = new String[0];
        public boolean h = false;
        public boolean j = false;

        public d(AppCompatActivity appCompatActivity, int i) {
            this.a = appCompatActivity;
            this.b = i;
        }

        public d k(boolean z) {
            return this;
        }

        public d l(boolean z) {
            this.h = z;
            return this;
        }

        public d m(String str) {
            this.d = str;
            return this;
        }

        public d n(f fVar) {
            this.i = fVar;
            return this;
        }

        public d o(String[] strArr) {
            this.g = strArr;
            return this;
        }

        public d p(Map<String, e> map) {
            this.f.putAll(map);
            return this;
        }

        public d q(String str) {
            this.e = str;
            return this;
        }

        public d r(boolean z) {
            this.j = z;
            return this;
        }

        public d s(String str) {
            this.c = str;
            return this;
        }

        public zde t() {
            zde zdeVar = new zde(this);
            zdeVar.A();
            return zdeVar;
        }
    }

    public static class e {
        public final String a;
        public final String b;

        public e(String str, String str2) {
            this.a = str2;
            this.b = str;
        }
    }

    public interface f {
        void a();

        void b();
    }

    public static class g {
        public final Context a = jf8.a();

        public boolean a(int i, String str) {
            str.getClass();
            switch (str) {
                case "android.permission.ACCESS_FINE_LOCATION":
                case "android.permission.ACCESS_COARSE_LOCATION":
                case "android.permission.ACCESS_BACKGROUND_LOCATION":
                    return b(str);
                case "android.permission.SYSTEM_ALERT_WINDOW":
                    return com.heytap.health.base.permission.a.b(this.a);
                case "android.permission.READ_MEDIA_VISUAL_USER_SELECTED":
                case "android.permission.READ_MEDIA_IMAGES":
                case "android.permission.READ_MEDIA_VIDEO":
                    return rj8.b(str) >= 100;
                case "android.permission.READ_EXTERNAL_STORAGE":
                case "android.permission.WRITE_EXTERNAL_STORAGE":
                    boolean zC = c();
                    if (Build.VERSION.SDK_INT >= 33) {
                        return true;
                    }
                    return zC;
                default:
                    return PermissionsUtil.b(this.a, str);
            }
        }

        public final boolean b(String str) {
            str.getClass();
            switch (str) {
                case "android.permission.ACCESS_FINE_LOCATION":
                case "android.permission.ACCESS_COARSE_LOCATION":
                    return PermissionsUtil.b(this.a, "android.permission.ACCESS_BACKGROUND_LOCATION") || PermissionsUtil.b(this.a, "android.permission.ACCESS_FINE_LOCATION") || PermissionsUtil.b(this.a, "android.permission.ACCESS_COARSE_LOCATION");
                case "android.permission.ACCESS_BACKGROUND_LOCATION":
                    return PermissionsUtil.b(this.a, str);
                default:
                    return false;
            }
        }

        public final boolean c() {
            return PermissionsUtil.b(this.a, "android.permission.READ_EXTERNAL_STORAGE") || PermissionsUtil.b(this.a, "android.permission.WRITE_EXTERNAL_STORAGE");
        }
    }

    public static boolean j(int i, String str) {
        return new g().a(i, str);
    }

    public static String k(String str) {
        str.getClass();
        switch (str) {
            case "android.permission.ACCESS_FINE_LOCATION":
            case "android.permission.ACCESS_COARSE_LOCATION":
            case "android.permission.ACCESS_BACKGROUND_LOCATION":
                return "LOCATION";
            default:
                return str;
        }
    }

    public static String q(int i, String str) {
        return i + "_" + str;
    }

    public static void x(int i, String str, boolean z) {
        hnh.m("WXB").D(q(i, k(str)), z);
    }

    public void A() {
        t();
        this.b.addAll(l());
        if (this.b.isEmpty()) {
            this.a.i.a();
            return;
        }
        View viewInflate = LayoutInflater.from(this.a.a).inflate(com.heytap.health.base.R$layout.lib_base_perms_granted, (ViewGroup) null);
        p(viewInflate);
        if (this.a.j) {
            if (com.heytap.health.base.permission.a.c(this.b)) {
                u();
                return;
            } else {
                v();
                return;
            }
        }
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this.a.a).setView(viewInflate).setNegativeButton(this.a.d, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.xde
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.r(dialogInterface, i);
            }
        }).setPositiveButton(this.a.e, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.yde
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.s(dialogInterface, i);
            }
        }).create();
        alertDialogCreate.setCancelable(false);
        alertDialogCreate.show();
        try {
            View viewFindViewById = alertDialogCreate.findViewById(R.id.customPanel);
            if (viewFindViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) layoutParams).weight = 1.0f;
                    viewFindViewById.setLayoutParams(layoutParams);
                }
            }
        } catch (Exception e2) {
            f2b.g(e, "PermissionDialog Error is " + e2.getMessage());
        }
    }

    public final void B() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + this.a.a.getPackageName()));
        intent.addFlags(268435456);
        this.a.a.startActivity(intent);
    }

    public final void f(View view, e eVar, LinearLayout linearLayout) {
        View viewInflate = LayoutInflater.from(view.getContext()).inflate(com.heytap.health.base.R$layout.lib_base_perms_granted_item_view, (ViewGroup) null);
        z(viewInflate, eVar);
        linearLayout.addView(viewInflate);
    }

    public final String g(String str) {
        return (TextUtils.equals(str, jf8.a().getString(com.heytap.health.base.R$string.lib_base_sports_permission_notice_t2)) && this.b.contains("android.permission.ACCESS_BACKGROUND_LOCATION")) ? jf8.a().getString(com.heytap.health.base.R$string.lib_base_perms_allow_all_the_time) : str;
    }

    public final String h(HashMap<String, String> map) {
        int size = map.size();
        String str = "";
        if (size <= 0 || size > 4) {
            f2b.g(e, "perms count not valid! it must be in [1,4]!permsCount:" + size);
            return "";
        }
        ArrayList arrayList = new ArrayList(map.keySet());
        if (arrayList.size() == 1) {
            str = String.format(jf8.a().getString(com.heytap.health.base.R$string.lib_base_perms_change_perms_in_settings_has_permission_1), arrayList.get(0));
        } else if (arrayList.size() == 2) {
            str = String.format(jf8.a().getString(com.heytap.health.base.R$string.lib_base_perms_change_perms_in_settings_has_permission_2), arrayList.get(0), arrayList.get(1));
        } else if (arrayList.size() == 3) {
            str = String.format(jf8.a().getString(com.heytap.health.base.R$string.lib_base_perms_change_perms_in_settings_has_permission_3), arrayList.get(0), arrayList.get(1), arrayList.get(2));
        } else if (arrayList.size() == 4) {
            str = String.format(jf8.a().getString(com.heytap.health.base.R$string.lib_base_perms_change_perms_in_settings_has_permission_4), arrayList.get(0), arrayList.get(1), arrayList.get(2), arrayList.get(3));
        }
        return str + "\n";
    }

    public final void i(HashMap<String, String> map, View view, LinearLayout linearLayout) {
        int size = map.size();
        if (size > 0 && size <= 4) {
            ArrayList arrayList = new ArrayList(map.keySet());
            f(view, new e("", arrayList.size() == 1 ? String.format(jf8.a().getString(com.heytap.health.base.R$string.lib_base_perms_change_perms_route_perm1), g((String) arrayList.get(0))) : arrayList.size() == 2 ? String.format(jf8.a().getString(com.heytap.health.base.R$string.lib_base_perms_change_perms_route_perm2), g((String) arrayList.get(0)), g((String) arrayList.get(1))) : arrayList.size() == 3 ? String.format(jf8.a().getString(com.heytap.health.base.R$string.lib_base_perms_change_perms_route_perm3), g((String) arrayList.get(0)), g((String) arrayList.get(1)), g((String) arrayList.get(2))) : arrayList.size() == 4 ? String.format(jf8.a().getString(com.heytap.health.base.R$string.lib_base_perms_change_perms_route_perm4), g((String) arrayList.get(0)), g((String) arrayList.get(1)), g((String) arrayList.get(2)), g((String) arrayList.get(3))) : ""), linearLayout);
            return;
        }
        f2b.g(e, "perms count not valid! it must be in [1,4]!permsCount:" + size);
    }

    public final List<String> l() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.a.f.entrySet().iterator();
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            if (!j(this.a.b, str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public final boolean m() {
        Iterator<String> it = this.b.iterator();
        while (it.hasNext()) {
            if (!n(this.a.a, it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean n(@NonNull Context context, @NonNull String str) {
        return "android.permission.SYSTEM_ALERT_WINDOW".equals(str) ? com.heytap.health.base.permission.a.b(context) : PermissionsUtil.b(context, str);
    }

    public final void o(HashMap<String, String> map, View view, LinearLayout linearLayout) {
        if (m()) {
            String strH = h(map);
            ((TextView) view.findViewById(com.heytap.health.base.R$id.dialog_title)).setText(view.getContext().getString(com.heytap.health.base.R$string.lib_base_sports_permission_notice_t));
            ((TextView) view.findViewById(com.heytap.health.base.R$id.dialog_sub_title)).setText(strH);
            linearLayout.setVisibility(8);
            this.a.m(view.getContext().getString(com.heytap.health.base.R$string.lib_base_not_yet_permission));
            this.a.q(view.getContext().getString(com.heytap.health.base.R$string.lib_base_perms_agree_and_use));
            return;
        }
        if (this.a.h) {
            i(map, view, linearLayout);
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            f(view, new e(entry.getKey(), entry.getValue()), linearLayout);
        }
    }

    public final void p(View view) {
        if (this.a == null) {
            f2b.g(e, "builder == null, do nothing");
            return;
        }
        ((TextView) view.findViewById(com.heytap.health.base.R$id.dialog_title)).setText(this.a.c);
        TextView textView = (TextView) view.findViewById(com.heytap.health.base.R$id.dialog_sub_title);
        if (this.a.h) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(view.getContext().getResources().getQuantityString(com.heytap.health.base.R$plurals.lib_base_perms_change_perms_in_settings, Math.max(this.b.size(), 1)));
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(com.heytap.health.base.R$id.contents);
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> it = this.b.iterator();
        while (it.hasNext()) {
            e eVar = (e) this.a.f.get(it.next());
            if (eVar != null) {
                map.put(eVar.b, eVar.a);
            }
        }
        o(map, view, linearLayout);
    }

    public final /* synthetic */ void r(DialogInterface dialogInterface, int i) {
        if (this.a.i != null) {
            this.a.i.b();
        }
    }

    public final /* synthetic */ void s(DialogInterface dialogInterface, int i) {
        if (com.heytap.health.base.permission.a.c(this.b)) {
            u();
        } else {
            v();
        }
    }

    public final void t() {
        if (this.a.g == null || this.a.g.length == 0) {
            return;
        }
        for (String str : this.a.g) {
            String[] strArrB = PermissionExplanation.b(str, this.a.b);
            if (strArrB != null) {
                this.a.f.put(str, new e(strArrB[0], strArrB[1]));
            }
        }
    }

    public final void u() {
        y(true);
        this.c.j(this.d);
    }

    public final void v() {
        if (this.a.h) {
            if (this.a.i != null) {
                this.a.i.b();
            }
            B();
            return;
        }
        for (String str : this.b) {
            f2b.o(e, "set granted perms app granted:" + str);
            x(this.a.b, str, true);
        }
        w(this.a.a);
    }

    public final void w(AppCompatActivity appCompatActivity) {
        new com.heytap.health.base.permission.b(this.a.a.getSupportFragmentManager()).c((String[]) this.b.toArray(new String[0]), new b(appCompatActivity));
    }

    public final void y(boolean z) {
        for (String str : this.b) {
            f2b.o(e, "set granted perms app granted:" + str);
            x(this.a.b, str, z);
        }
    }

    public final void z(View view, e eVar) {
        TextView textView = (TextView) view.findViewById(com.heytap.health.base.R$id.content_title);
        TextView textView2 = (TextView) view.findViewById(com.heytap.health.base.R$id.content_content);
        if (TextUtils.isEmpty(eVar.b)) {
            textView.setVisibility(8);
        } else {
            textView.setText(eVar.b);
        }
        if (TextUtils.isEmpty(eVar.a)) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(eVar.a);
        }
    }

    public zde(d dVar) {
        this.b = new ArrayList();
        this.a = dVar;
        this.c = new a.C0319a(dVar.a);
        this.d = new a();
    }
}
